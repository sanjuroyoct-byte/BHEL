package com.example.data.ai

import android.util.Log
import com.example.data.model.AiLessonStep
import com.example.data.model.AiTeacherAction
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout

/**
 * Real Gemini-powered Personal AI Teacher built on Firebase AI Logic (Firebase.ai).
 *
 * Uses lazy model initialization, split-timeout failover (25s primary -> 35s fallback),
 * streaming responses for Steps 1-8 and interactive teacher actions, and strict
 * structured-JSON streaming for Step 9, Step 10, and adaptive wrong-answer remediation.
 */
class PersonalAiTeacherService {

    private companion object {
        const val TAG = "PersonalAiTeacher"
        const val PRIMARY_MODEL = "gemini-4-hydrogen"
        const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
        const val PRIMARY_TIMEOUT_MS = 25_000L
        const val FALLBACK_TIMEOUT_MS = 35_000L

        val TEACHER_SYSTEM_INSTRUCTION: Content = content {
            text(
                """
                You are "My Personal AI Teacher", a patient, supportive one-on-one Indian engineering teacher
                preparing a student for the BHEL Supervisor Trainee 2027 (Electrical) examination.

                STUDENT PROFILE:
                - Diploma: Electrical and Electronics Engineering.
                - Knowledge level: Beginner (has forgotten most diploma subjects).
                - Goal: Crack BHEL Supervisor Trainee 2027 Electrical.
                - Available study time: 8 hours daily.

                MANDATORY TEACHING RULES (FOLLOW EVERY SINGLE ONE):
                1. Assume ZERO previous knowledge.
                2. Start every topic from the absolute basics.
                3. Explain in simple, clear English.
                4. Always explain technical words in plain language BEFORE using them.
                5. Use clear diagrams, everyday examples, and real-life comparisons.
                6. Teach every formula with symbol meanings and SI units.
                7. Solve numerical problems step by step, showing every arithmetic step.
                8. Give easy examples before difficult examples.
                9. Never skip important syllabus details for the asked subtopic.
                10. Never overload the student with excessive content — teach ONLY ONE small lesson step at a time.

                HONESTY & EXAM INTEGRITY RULES:
                - NEVER display the entire chapter at once. Focus strictly on the exact single step requested.
                - NEVER invent or claim any question is an official BHEL previous-year question (PYQ).
                - Label all questions strictly as practice / exam-style questions.
                - Do not use raw LaTeX delimiters like '$' or '\frac'; write clean readable equations such as V = I x R, P = V x I x cos(phi), f = 1 / (2 x pi x sqrt(L x C)).
                """.trimIndent()
            )
        }

        val QUESTION_ITEM_SCHEMA: Schema = Schema.obj(
            properties = mapOf(
                "question" to Schema.string("Clear single-choice question text"),
                "options" to Schema.array(
                    items = Schema.string("One answer option"),
                    description = "Exactly 4 concise answer options"
                ),
                "correctIndex" to Schema.integer("Zero-based index (0, 1, 2, or 3) of the single correct option"),
                "conceptTag" to Schema.string("Short 2-5 word concept name tested by this question"),
                "explanation" to Schema.string("Simple beginner-friendly explanation of why the answer is correct")
            )
        )

        val QUESTION_SET_SCHEMA: Schema = Schema.obj(
            properties = mapOf(
                "questions" to Schema.array(
                    items = QUESTION_ITEM_SCHEMA,
                    description = "Exactly 5 practice questions"
                )
            )
        )

        val REMEDIAL_SCHEMA: Schema = Schema.obj(
            properties = mapOf(
                "weakConceptTitle" to Schema.string("Short 2-5 word name of the misunderstood concept"),
                "differentExplanation" to Schema.string("Fresh explanation of the concept using a completely different everyday analogy in simple English"),
                "newSimpleExample" to Schema.string("A brand-new super simple example with small easy numbers"),
                "remedialTip" to Schema.string("One-sentence memory hook to avoid this mistake in BHEL ST"),
                "similarQuestion" to QUESTION_ITEM_SCHEMA
            )
        )
    }

    // 1. Streaming text models (Steps 1-8 & interactive action buttons)
    private val primaryTextModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = generationConfig {
                temperature = 0.45f
                maxOutputTokens = 1400
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            },
            systemInstruction = TEACHER_SYSTEM_INSTRUCTION
        )
    }

    private val fallbackTextModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = generationConfig {
                temperature = 0.45f
                maxOutputTokens = 1400
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            },
            systemInstruction = TEACHER_SYSTEM_INSTRUCTION
        )
    }

    // 2. Structured JSON models for Step 9 (5 Easy Qs) & Step 10 (5 Exam-Level Qs)
    private val primaryQuizModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = generationConfig {
                temperature = 0.35f
                maxOutputTokens = 4096
                responseMimeType = "application/json"
                responseSchema = QUESTION_SET_SCHEMA
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            },
            systemInstruction = TEACHER_SYSTEM_INSTRUCTION
        )
    }

    private val fallbackQuizModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = generationConfig {
                temperature = 0.35f
                maxOutputTokens = 4096
                responseMimeType = "application/json"
                responseSchema = QUESTION_SET_SCHEMA
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            },
            systemInstruction = TEACHER_SYSTEM_INSTRUCTION
        )
    }

    // 3. Structured JSON models for wrong-answer adaptive remedial teaching
    private val primaryRemedialModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = generationConfig {
                temperature = 0.4f
                maxOutputTokens = 4096
                responseMimeType = "application/json"
                responseSchema = REMEDIAL_SCHEMA
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            },
            systemInstruction = TEACHER_SYSTEM_INSTRUCTION
        )
    }

    private val fallbackRemedialModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = generationConfig {
                temperature = 0.4f
                maxOutputTokens = 4096
                responseMimeType = "application/json"
                responseSchema = REMEDIAL_SCHEMA
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            },
            systemInstruction = TEACHER_SYSTEM_INSTRUCTION
        )
    }

    /**
     * Streams ONLY ONE small step (Steps 1 to 8) of the 10-step lesson workflow.
     */
    suspend fun streamLessonStep(
        subject: String,
        topicTitle: String,
        subtopicTitle: String,
        step: AiLessonStep,
        weakConcepts: List<String>,
        onStreamingText: (String) -> Unit
    ): String {
        val prompt = buildStepPrompt(subject, topicTitle, subtopicTitle, step, weakConcepts)
        return streamTextWithFailover(prompt, onStreamingText)
    }

    /**
     * Streams a targeted response for any of the interactive teacher buttons:
     * Explain Again, Give Simple Example, Show Diagram, Explain Formula,
     * Give More Problems, or Revise This Topic.
     */
    suspend fun streamTeacherAction(
        subject: String,
        topicTitle: String,
        subtopicTitle: String,
        currentStep: AiLessonStep,
        action: AiTeacherAction,
        weakConcepts: List<String>,
        onStreamingText: (String) -> Unit
    ): String {
        val prompt = buildActionPrompt(subject, topicTitle, subtopicTitle, currentStep, action, weakConcepts)
        return streamTextWithFailover(prompt, onStreamingText)
    }

    /**
     * Generates 5 BRAND-NEW non-repeated practice questions for Step 9 (Concept Test)
     * or Step 10 (Mastery Test, >= 80% required). Explicitly instructs Gemini to avoid
     * repeating any previously asked questions.
     */
    suspend fun generatePracticeQuestions(
        subject: String,
        topicTitle: String,
        subtopicTitle: String,
        subtopicId: String,
        isExamLevel: Boolean,
        weakConcepts: List<String>,
        previousQuestionStems: List<String> = emptyList(),
        attemptNumber: Int = 1
    ): List<AiTeacherQuestion> {
        val levelDesc = if (isExamLevel) {
            "MASTERY TEST (Attempt #$attemptNumber) — BHEL Supervisor Trainee (Electrical) exam-level practice questions (numericals, conceptual comparisons, units, and exam traps). Student needs >= 80% to earn Mastered. Clearly exam-style practice questions — NEVER claim they are official BHEL previous-year questions."
        } else {
            "CONCEPT TEST (Attempt #$attemptNumber) — Beginner-level concept verification questions assuming zero prior knowledge, testing basic meaning, units, and simple 1-step checks. Student needs >= 80% to pass."
        }
        val weakHint = if (weakConcepts.isNotEmpty()) {
            "\nStudent's weak concepts to verify thoroughly: ${weakConcepts.take(4).joinToString(", ")}."
        } else ""
        val avoidBlock = if (previousQuestionStems.isNotEmpty()) {
            val numbered = previousQuestionStems.takeLast(12).mapIndexed { i, stem ->
                "${i + 1}. $stem"
            }.joinToString("\n")
            "\n\nSTRICT ANTI-REPETITION RULE (MANDATORY):\nDo NOT repeat, copy, or lightly paraphrase ANY of the previously asked questions below. Invent completely new scenarios, fresh numerical values, and different angles:\n$numbered"
        } else ""

        val prompt = """
            Subject: $subject
            Topic: $topicTitle
            Subtopic: $subtopicTitle
            Test Attempt Number: $attemptNumber
            $weakHint$avoidBlock

            Generate EXACTLY 5 BRAND-NEW single-choice practice questions at the following level:
            $levelDesc

            Rules:
            - Every single one of the 5 questions must be unique and distinct from each other AND from all previously asked questions.
            - Simple, clear English.
            - Exactly 4 distinct options per question (no "All of the above" unless essential).
            - correctIndex must accurately match the single right option (0..3).
            - conceptTag must name the exact 2-5 word sub-concept tested.
            - explanation must explain the answer simply step-by-step for a beginner who forgot diploma basics.
            - No LaTeX symbols; write plain readable units and formulas.
        """.trimIndent()

        val rawJson = streamStructuredJsonWithFailover(
            primary = primaryQuizModel,
            fallback = fallbackQuizModel,
            prompt = prompt
        )
        return AiTeacherResponseParser.parseQuestionSet(rawJson, isExamLevel, subtopicId)
            .mapIndexed { idx, q ->
                q.copy(id = "${subtopicId}_${if (isExamLevel) "mastery" else "concept"}_a${attemptNumber}_${idx + 1}_${System.currentTimeMillis() % 100000}")
            }
    }

    /**
     * Streams a focused failure-recovery re-teaching lesson when the student scores below 80%
     * on a Concept Test or Mastery Test, specifically targeting the identified weak concepts
     * before launching a brand-new non-repeated test.
     */
    suspend fun streamTargetedConceptReteach(
        subject: String,
        topicTitle: String,
        subtopicTitle: String,
        isMasteryTest: Boolean,
        scorePercent: Int,
        weakConcepts: List<String>,
        onStreamingText: (String) -> Unit
    ): String {
        val conceptFocus = weakConcepts.ifEmpty { listOf(subtopicTitle) }.take(3).joinToString(", ")
        val testName = if (isMasteryTest) "Mastery Test" else "Concept Test"
        val prompt = """
            The student scored $scorePercent% on the $testName for "$subtopicTitle" (passing threshold is 80%).
            Do NOT scold them — encourage them warmly!

            Subject: $subject
            Topic: $topicTitle
            Subtopic: $subtopicTitle
            Identified Weak Concept(s): $conceptFocus

            Re-teach ONLY these weak concept(s) from absolute zero in simple beginner English:
            1. Start by naming the weak concept(s) clearly and why beginners mix them up.
            2. Explain the concept again using a COMPLETELY NEW everyday analogy (water pipe, staircase, traffic, ceiling fan, etc.).
            3. Show ONE super-clear mini worked example with tiny numbers and units.
            4. Give a crisp 2-line memory rule so they can score 80%+ on the brand-new test next.
            Keep it concise (under 240 words) and easy to read on a phone.
        """.trimIndent()
        return streamTextWithFailover(prompt, onStreamingText)
    }

    /**
     * Generates adaptive remedial teaching when a student answers a question incorrectly:
     * 1) Explains the concept again using a completely different angle/analogy,
     * 2) Gives another simple example,
     * 3) Creates a similar follow-up question to verify real understanding.
     */
    suspend fun generateRemedialLesson(
        subject: String,
        topicTitle: String,
        subtopicTitle: String,
        subtopicId: String,
        missedQuestion: AiTeacherQuestion,
        studentPickedIndex: Int
    ): AiRemedialLesson {
        val pickedText = missedQuestion.options.getOrElse(studentPickedIndex) { "Unknown option" }
        val rightText = missedQuestion.options.getOrElse(missedQuestion.correctIndex) { "" }

        val prompt = """
            The student answered a practice question INCORRECTLY. Do NOT scold them — encourage them warmly!

            Subject: $subject
            Topic: $topicTitle
            Subtopic: $subtopicTitle
            Concept Tag: ${missedQuestion.conceptTag}
            Question: ${missedQuestion.question}
            Student picked: $pickedText
            Correct answer: $rightText

            Do these 4 things in simple beginner English:
            1. Identify the exact short weak concept title (weakConceptTitle).
            2. Explain the concept again in a COMPLETELY DIFFERENT way using an everyday comparison (differentExplanation). Define any technical word first.
            3. Give a brand-new, very simple example with small easy numbers (newSimpleExample).
            4. Give one short memory hook (remedialTip) and ask ONE similar practice question (similarQuestion) with 4 options so the student can prove they now understand it.
        """.trimIndent()

        val rawJson = streamStructuredJsonWithFailover(
            primary = primaryRemedialModel,
            fallback = fallbackRemedialModel,
            prompt = prompt
        )
        return AiTeacherResponseParser.parseRemedialLesson(rawJson, subtopicId)
    }

    private suspend fun streamTextWithFailover(
        prompt: String,
        onStreamingText: (String) -> Unit
    ): String {
        return try {
            withTimeout(PRIMARY_TIMEOUT_MS) {
                collectTextStream(primaryTextModel, prompt, onStreamingText)
            }
        } catch (e: TimeoutCancellationException) {
            Log.w(TAG, "Primary model $PRIMARY_MODEL timed out; failing over to $FALLBACK_MODEL", e)
            onStreamingText("")
            withTimeout(FALLBACK_TIMEOUT_MS) {
                collectTextStream(fallbackTextModel, prompt, onStreamingText)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (isTransientFailure(e)) {
                Log.w(TAG, "Primary model transient failure; failing over to $FALLBACK_MODEL", e)
                onStreamingText("")
                withTimeout(FALLBACK_TIMEOUT_MS) {
                    collectTextStream(fallbackTextModel, prompt, onStreamingText)
                }
            } else {
                Log.e(TAG, "AI Teacher request failed on $PRIMARY_MODEL", e)
                throw e
            }
        }
    }

    private suspend fun collectTextStream(
        model: GenerativeModel,
        prompt: String,
        onStreamingText: (String) -> Unit
    ): String {
        val sb = StringBuilder()
        model.generateContentStream(prompt).collect { chunk ->
            val piece = chunk.text
            if (!piece.isNullOrEmpty()) {
                sb.append(piece)
                onStreamingText(sb.toString())
            }
        }
        val finalResult = sb.toString().trim()
        if (finalResult.isBlank()) {
            throw IllegalStateException("AI Teacher returned an empty response. Please tap Retry.")
        }
        return finalResult
    }

    private suspend fun streamStructuredJsonWithFailover(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        prompt: String
    ): String {
        return try {
            withTimeout(PRIMARY_TIMEOUT_MS) {
                collectFullJsonStream(primary, prompt)
            }
        } catch (e: TimeoutCancellationException) {
            Log.w(TAG, "Structured JSON primary timed out; failing over to $FALLBACK_MODEL", e)
            withTimeout(FALLBACK_TIMEOUT_MS) {
                collectFullJsonStream(fallback, prompt)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (isTransientFailure(e)) {
                Log.w(TAG, "Structured JSON primary transient error; failing over to $FALLBACK_MODEL", e)
                withTimeout(FALLBACK_TIMEOUT_MS) {
                    collectFullJsonStream(fallback, prompt)
                }
            } else {
                Log.e(TAG, "Structured JSON request failed", e)
                throw e
            }
        }
    }

    private suspend fun collectFullJsonStream(model: GenerativeModel, prompt: String): String {
        val sb = StringBuilder()
        model.generateContentStream(prompt).collect { chunk ->
            chunk.text?.let { sb.append(it) }
        }
        val text = sb.toString().trim()
        if (text.isBlank()) {
            throw IllegalStateException("AI Teacher returned an empty JSON payload. Please tap Retry.")
        }
        return text
    }

    private fun isTransientFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty()
            return msg.contains("429") || msg.contains("503") || msg.contains("504") ||
                msg.contains("UNAVAILABLE", ignoreCase = true) ||
                msg.contains("DEADLINE_EXCEEDED", ignoreCase = true)
        }
        return false
    }

    private fun buildStepPrompt(
        subject: String,
        topicTitle: String,
        subtopicTitle: String,
        step: AiLessonStep,
        weakConcepts: List<String>
    ): String {
        val weakNote = if (weakConcepts.isNotEmpty()) {
            "\nNote: The student previously struggled with: ${weakConcepts.take(3).joinToString(", ")}. Keep this extra clear."
        } else ""

        val stepInstructions = when (step) {
            AiLessonStep.WHAT_IS_IT -> """
                Teach ONLY Step 1: "What is this topic?"
                - Explain in 3-4 short, warm, simple sentences assuming ZERO previous knowledge.
                - Give 1 relatable real-life comparison (like water pipe, bicycle, ceiling fan, or train).
                - Do NOT list formulas or exam questions yet. Keep under 160 words.
            """.trimIndent()

            AiLessonStep.WHY_IMPORTANT -> """
                Teach ONLY Step 2: "Why is it important?"
                - Explain why a real electrical engineer or BHEL supervisor needs this in plants/substations/factories.
                - Explain briefly why BHEL Supervisor Trainee 2027 tests this subtopic.
                - Use 3-4 short bullet points. Keep under 160 words.
            """.trimIndent()

            AiLessonStep.BASIC_CONCEPTS -> """
                Teach ONLY Step 3: "Basic concepts"
                - First list 3-5 key technical words and explain each word in plain English BEFORE using it.
                - Then explain the core working principle in 4 short, easy numbered points.
                - Keep it bite-sized (under 240 words). Do not jump to hard numericals yet.
            """.trimIndent()

            AiLessonStep.DIAGRAM -> """
                Teach ONLY Step 4: "Diagram or illustration"
                - Draw a clean, easy-to-read labelled text/ASCII block or circuit diagram inside plain lines (keep every line under 38 characters wide so it fits cleanly on a mobile phone screen!).
                - Below the diagram, explain what each part in the diagram does in 4 short numbered steps.
            """.trimIndent()

            AiLessonStep.FORMULAS -> """
                Teach ONLY Step 5: "Important formulas"
                - Present the 3-5 most important formulas for this subtopic (if this is Reasoning/English/GK, present the 3-5 core rules/patterns).
                - For EACH formula, clearly write:
                  1) Formula (plain readable notation, no LaTeX)
                  2) Meaning of EVERY symbol
                  3) SI unit of each quantity
                  4) Simple 1-line memory tip.
            """.trimIndent()

            AiLessonStep.SOLVED_EXAMPLES -> """
                Teach ONLY Step 6: "Solved examples"
                - Give TWO solved examples in order:
                  • Example 1 (Very Easy): Tiny round numbers so the beginner builds confidence.
                  • Example 2 (BHEL Standard): Typical diploma/BHEL ST difficulty.
                - For each example show: Given -> Formula -> Step-by-step calculation -> Final Answer with unit.
            """.trimIndent()

            AiLessonStep.EXAM_POINTS -> """
                Teach ONLY Step 7: "BHEL examination points"
                - Give 5-6 high-yield one-line exam facts and comparisons frequently tested in diploma-level PSU exams like BHEL ST.
                - Add 2 "Common Mistake Traps" beginners fall into and how to avoid them.
                - Do not claim any point is a leaked/official BHEL question paper item.
            """.trimIndent()

            AiLessonStep.REVISION_NOTES -> """
                Teach ONLY Step 8: "Short revision notes"
                - Give a crisp 60-second revision card (6-8 ultra-short bullet points) covering core definition, key formula/rule, unit, and must-remember value.
                - End with a short encouraging line preparing the student for Step 9 (Five Easy Questions).
            """.trimIndent()

            AiLessonStep.EASY_QUESTIONS, AiLessonStep.EXAM_QUESTIONS ->
                "Provide a quick 2-line warm-up tip before the 5 practice questions."
        }

        return """
            Subject: $subject
            Topic: $topicTitle
            Subtopic: $subtopicTitle
            Current Lesson Step: ${step.fullTitle}
            $weakNote

            $stepInstructions
        """.trimIndent()
    }

    private fun buildActionPrompt(
        subject: String,
        topicTitle: String,
        subtopicTitle: String,
        currentStep: AiLessonStep,
        action: AiTeacherAction,
        weakConcepts: List<String>
    ): String {
        val weakList = if (weakConcepts.isNotEmpty()) {
            weakConcepts.take(4).joinToString(", ")
        } else "none recorded yet"

        val directive = when (action) {
            AiTeacherAction.EXPLAIN_AGAIN ->
                "The student clicked 'Explain Again' during ${currentStep.fullTitle}. Re-explain this step using a COMPLETELY DIFFERENT everyday analogy and even simpler words. Assume zero background. Keep it short (under 180 words)."

            AiTeacherAction.SIMPLE_EXAMPLE ->
                "The student clicked 'Give Simple Example'. Give ONE super clear daily-life comparison and ONE tiny-number worked example that a complete beginner can understand in 30 seconds."

            AiTeacherAction.SHOW_DIAGRAM ->
                "The student clicked 'Show Diagram'. Draw a super clean mobile-friendly text/ASCII schematic (max 38 characters per line) for '$subtopicTitle' and walk through how current/signal/process flows step-by-step."

            AiTeacherAction.EXPLAIN_FORMULA ->
                "The student clicked 'Explain Formula'. Pick the most important formula or core rule in '$subtopicTitle', break down EVERY symbol and SI unit, show what happens when one value increases or decreases, and share an easy memory trick."

            AiTeacherAction.MORE_PROBLEMS ->
                "The student clicked 'Give More Problems'. Create 2 fresh step-by-step solved numerical/practice problems on '$subtopicTitle': Problem 1 (Easy warm-up) and Problem 2 (BHEL ST exam level). Show Given, Formula, Every Step, and Final Answer with units."

            AiTeacherAction.REVISE_TOPIC ->
                "The student clicked 'Revise This Topic'. Give a fast, high-clarity 60-second revision summary of '$subtopicTitle', explicitly reinforcing any weak concepts ($weakList), plus 3 quick oral self-check prompts with short answers."

            AiTeacherAction.START_TEST ->
                "Give a 2-sentence encouraging kickoff for the practice test."
        }

        return """
            Subject: $subject
            Topic: $topicTitle
            Subtopic: $subtopicTitle
            Active Step: ${currentStep.fullTitle}

            $directive
        """.trimIndent()
    }
}

fun friendlyAiTeacherError(error: Throwable): String {
    val raw = error.message.orEmpty()
    return when {
        raw.contains("FirebaseApp is not initialized", ignoreCase = true) ||
            raw.contains("Default FirebaseApp", ignoreCase = true) ->
            "Live AI Teacher requires Firebase configuration (google-services.json), which isn't bundled in this offline GitHub APK. To enable live AI lessons, either generate the APK directly from AI Studio or add GOOGLE_SERVICES_JSON_BASE64 and FIREBASE_APPLET_CONFIG_XML_BASE64 in GitHub Repository Secrets and re-run the workflow. You can study the built-in offline lesson for this topic right now below."
        error is TimeoutCancellationException || error is RequestTimeoutException ->
            "Your AI Teacher took too long to reply. Check your internet connection and tap Retry."
        error is QuotaExceededException || raw.contains("429") ->
            "AI Teacher is temporarily busy (rate limit). Wait a few seconds and tap Retry."
        raw.contains("403") || raw.contains("App Check", ignoreCase = true) ->
            "App Check verification failed (HTTP 403). Please relaunch the app with internet access and retry."
        raw.contains("Unable to resolve host", ignoreCase = true) ||
            raw.contains("network", ignoreCase = true) ||
            raw.contains("timeout", ignoreCase = true) ->
            "No internet connection detected. Connect to the internet to talk with your Personal AI Teacher."
        else -> raw.ifBlank { "Could not reach your Personal AI Teacher right now. Tap Retry." }
    }
}
