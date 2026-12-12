package com.example.data.previouspaper

import com.example.data.learning.DiagramType
import com.example.data.learning.QuestionDifficultyLevel
import com.example.data.learning.QuestionFormat
import com.example.data.model.BhelSubjects
import com.example.data.model.PracticeQuestion
import java.util.Locale

enum class OfficialPaperSection(
    val title: String,
    val shortLabel: String,
    val subjectName: String,
    val expectedCount: Int
) {
    TECHNICAL("Section I: Electrical Engineering", "Technical (100)", BhelSubjects.ELECTRICAL_ENGINEERING, 100),
    REASONING("Section II: Test on Reasoning", "Reasoning (20)", BhelSubjects.REASONING, 20),
    GENERAL_KNOWLEDGE("Section III: General Knowledge", "GK (10)", BhelSubjects.GENERAL_KNOWLEDGE, 10),
    GENERAL_ENGLISH("Section IV: General English", "English (20)", BhelSubjects.ENGLISH, 20)
}

data class OfficialPaperQuestion(
    val id: String,
    val officialQuestionId: String,
    val section: OfficialPaperSection,
    val sectionQuestionNumber: Int,
    val topicId: String,
    val subtopicLabel: String,
    val questionText: String,
    val options: List<String>,
    val officialCorrectIndex: Int,
    val conceptTested: String,
    val difficultyLevel: QuestionDifficultyLevel,
    val isNumerical: Boolean,
    val formulaRequired: String,
    val questionFormat: QuestionFormat,
    val commonTrap: String,
    val prerequisiteConcept: String,
    val detailedSolution: String,
    val conceptExplanation: String,
    val diagramType: DiagramType = DiagramType.NONE,
    val needsVerification: Boolean = false,
    val verificationNote: String = ""
) {
    fun toPracticeQuestion(): PracticeQuestion = PracticeQuestion(
        id = id,
        topicId = topicId,
        subject = section.subjectName,
        difficulty = difficultyLevel.shortLabel,
        question = "[11 Apr 2025 Shift 1 · ${section.shortLabel} Q.$sectionQuestionNumber] $questionText",
        options = options,
        correctIndex = officialCorrectIndex,
        explanation = buildString {
            append(detailedSolution)
            if (formulaRequired.isNotBlank() && formulaRequired != "Conceptual / Direct") {
                append("\nFormula: $formulaRequired")
            }
            if (commonTrap.isNotBlank()) {
                append("\nCommon Trap: $commonTrap")
            }
            if (needsVerification && verificationNote.isNotBlank()) {
                append("\nVerification Note: $verificationNote")
            }
        }
    )
}

data class TopicWeightageStat(
    val topicId: String,
    val topicTitle: String,
    val questionCount: Int,
    val numericalCount: Int
)

data class OfficialPaperAnalysisSummary(
    val paperTitle: String,
    val examDate: String,
    val examShiftAndTime: String,
    val durationMinutes: Int,
    val totalQuestions: Int,
    val technicalCount: Int,
    val reasoningCount: Int,
    val gkCount: Int,
    val englishCount: Int,
    val technicalNumericalCount: Int,
    val technicalTheoreticalCount: Int,
    val formatCounts: Map<QuestionFormat, Int>,
    val difficultyCounts: Map<QuestionDifficultyLevel, Int>,
    val technicalTopicDistribution: List<TopicWeightageStat>,
    val flaggedForVerificationCount: Int
)

object OfficialPaper2025Repository {

    const val PAPER_ID = "bhel_st_ee_2025_04_11_s1"
    const val PAPER_TITLE = "BHEL Supervisor Trainee (Electrical) — Official Paper"
    const val EXAM_DATE = "11 April 2025"
    const val EXAM_SHIFT_TIME = "Shift 1 · 9:00 AM – 11:30 AM (150 Min)"
    const val DURATION_MINUTES = 150

    val allQuestions: List<OfficialPaperQuestion> by lazy {
        OfficialPaper2025TechnicalPartA.questions +
            OfficialPaper2025TechnicalPartB.questions +
            OfficialPaper2025NonTech.questions
    }

    val practiceQuestionsForMock: List<PracticeQuestion> by lazy {
        allQuestions.map { it.toPracticeQuestion() }
    }

    private val eeTopicTitles: Map<String, String> = mapOf(
        "ee_01_basic_ee" to "Basic Electrical Engineering",
        "ee_02_materials" to "Engineering Materials",
        "ee_03_electronics" to "Electronics",
        "ee_04_instruments" to "Electrical Instruments & Measurements",
        "ee_05_machines" to "Electrical Machines",
        "ee_06_design" to "Electrical Design",
        "ee_07_power_plant" to "Power Plant Engineering",
        "ee_08_trans_dist" to "Transmission & Distribution",
        "ee_09_power_elec" to "Power Electronics",
        "ee_10_traction" to "Electric Traction",
        "ee_11_microprocessors" to "Microprocessors Development System"
    )

    val analysisSummary: OfficialPaperAnalysisSummary by lazy {
        val tech = allQuestions.filter { it.section == OfficialPaperSection.TECHNICAL }
        val dist = eeTopicTitles.map { (id, title) ->
            val matched = tech.filter { it.topicId == id }
            TopicWeightageStat(
                topicId = id,
                topicTitle = title,
                questionCount = matched.size,
                numericalCount = matched.count { it.isNumerical }
            )
        }.sortedByDescending { it.questionCount }

        OfficialPaperAnalysisSummary(
            paperTitle = PAPER_TITLE,
            examDate = EXAM_DATE,
            examShiftAndTime = EXAM_SHIFT_TIME,
            durationMinutes = DURATION_MINUTES,
            totalQuestions = allQuestions.size,
            technicalCount = tech.size,
            reasoningCount = allQuestions.count { it.section == OfficialPaperSection.REASONING },
            gkCount = allQuestions.count { it.section == OfficialPaperSection.GENERAL_KNOWLEDGE },
            englishCount = allQuestions.count { it.section == OfficialPaperSection.GENERAL_ENGLISH },
            technicalNumericalCount = tech.count { it.isNumerical },
            technicalTheoreticalCount = tech.count { !it.isNumerical },
            formatCounts = allQuestions.groupingBy { it.questionFormat }.eachCount(),
            difficultyCounts = allQuestions.groupingBy { it.difficultyLevel }.eachCount(),
            technicalTopicDistribution = dist,
            flaggedForVerificationCount = allQuestions.count { it.needsVerification }
        )
    }

    fun searchAndFilter(
        query: String = "",
        section: OfficialPaperSection? = null,
        topicId: String? = null,
        numericalOnly: Boolean? = null,
        format: QuestionFormat? = null,
        difficulty: QuestionDifficultyLevel? = null
    ): List<OfficialPaperQuestion> {
        val q = query.trim().lowercase(Locale.US)
        return allQuestions.filter { item ->
            val matchSection = section == null || item.section == section
            val matchTopic = topicId == null || item.topicId == topicId
            val matchNum = numericalOnly == null || item.isNumerical == numericalOnly
            val matchFormat = format == null || item.questionFormat == format
            val matchDiff = difficulty == null || item.difficultyLevel == difficulty
            val matchQuery = q.isEmpty() ||
                item.questionText.lowercase(Locale.US).contains(q) ||
                item.conceptTested.lowercase(Locale.US).contains(q) ||
                item.subtopicLabel.lowercase(Locale.US).contains(q) ||
                item.formulaRequired.lowercase(Locale.US).contains(q) ||
                item.officialQuestionId.contains(q) ||
                item.options.any { it.lowercase(Locale.US).contains(q) }
            matchSection && matchTopic && matchNum && matchFormat && matchDiff && matchQuery
        }
    }
}
