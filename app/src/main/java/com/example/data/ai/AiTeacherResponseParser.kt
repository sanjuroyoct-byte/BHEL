package com.example.data.ai

data class AiTeacherQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val conceptTag: String,
    val explanation: String,
    val badgeLabel: String
)

data class AiRemedialLesson(
    val weakConceptTitle: String,
    val differentExplanation: String,
    val newSimpleExample: String,
    val remedialTip: String,
    val similarQuestion: AiTeacherQuestion
)

/**
 * Pure Kotlin structured-JSON parser for Gemini AI Teacher quiz & remedial responses.
 * Kept dependency-free from Android org.json so all parsing edge cases can be verified
 * directly in fast JVM unit tests.
 */
object AiTeacherResponseParser {

    fun parseQuestionSet(
        rawJson: String,
        isExamLevel: Boolean,
        subtopicId: String
    ): List<AiTeacherQuestion> {
        val root = MiniJsonReader(rawJson.trim()).parseValue() as? Map<*, *>
            ?: throw IllegalStateException("AI Teacher returned an unexpected response format.")
        val rawList = root["questions"] as? List<*>
            ?: throw IllegalStateException("AI Teacher response is missing the questions list.")

        val badge = if (isExamLevel) {
            "Exam-Style Practice Question"
        } else {
            "Beginner Practice Question"
        }

        val parsed = rawList.mapIndexedNotNull { idx, item ->
            val obj = item as? Map<*, *> ?: return@mapIndexedNotNull null
            val qText = (obj["question"] as? String)?.trim().orEmpty()
            val opts = (obj["options"] as? List<*>)
                ?.mapNotNull { (it as? String)?.trim()?.takeIf(String::isNotEmpty) }
                .orEmpty()
            if (qText.isBlank() || opts.size < 4) return@mapIndexedNotNull null
            val fourOpts = opts.take(4)
            val correctIdx = ((obj["correctIndex"] as? Number)?.toInt() ?: 0).coerceIn(0, 3)
            val concept = (obj["conceptTag"] as? String)?.trim().orEmpty().ifBlank { "Core Concept" }
            val explanation = (obj["explanation"] as? String)?.trim().orEmpty()
                .ifBlank { "Review the fundamental rule for this concept." }

            AiTeacherQuestion(
                id = "${subtopicId}_${if (isExamLevel) "exam" else "easy"}_${idx + 1}",
                question = qText,
                options = fourOpts,
                correctIndex = correctIdx,
                conceptTag = concept,
                explanation = explanation,
                badgeLabel = badge
            )
        }

        if (parsed.isEmpty()) {
            throw IllegalStateException("AI Teacher could not generate valid practice questions. Please retry.")
        }
        return parsed.take(5)
    }

    fun parseRemedialLesson(
        rawJson: String,
        subtopicId: String
    ): AiRemedialLesson {
        val root = MiniJsonReader(rawJson.trim()).parseValue() as? Map<*, *>
            ?: throw IllegalStateException("AI Teacher returned an invalid remedial format.")

        val weakConcept = (root["weakConceptTitle"] as? String)?.trim().orEmpty()
            .ifBlank { "Core Concept" }
        val diffExplanation = (root["differentExplanation"] as? String)?.trim().orEmpty()
        val simpleExample = (root["newSimpleExample"] as? String)?.trim().orEmpty()
        val tip = (root["remedialTip"] as? String)?.trim().orEmpty()
            .ifBlank { "Remember the basic rule before applying any shortcut." }

        val qObj = root["similarQuestion"] as? Map<*, *>
            ?: throw IllegalStateException("AI Teacher remedial response is missing the follow-up question.")
        val qText = (qObj["question"] as? String)?.trim().orEmpty()
        val opts = (qObj["options"] as? List<*>)
            ?.mapNotNull { (it as? String)?.trim()?.takeIf(String::isNotEmpty) }
            .orEmpty()
        if (diffExplanation.isBlank() || simpleExample.isBlank() || qText.isBlank() || opts.size < 4) {
            throw IllegalStateException("AI Teacher remedial explanation was incomplete. Please tap Retry.")
        }
        val correctIdx = ((qObj["correctIndex"] as? Number)?.toInt() ?: 0).coerceIn(0, 3)
        val explanation = (qObj["explanation"] as? String)?.trim().orEmpty()
            .ifBlank { tip }

        return AiRemedialLesson(
            weakConceptTitle = weakConcept,
            differentExplanation = diffExplanation,
            newSimpleExample = simpleExample,
            remedialTip = tip,
            similarQuestion = AiTeacherQuestion(
                id = "${subtopicId}_remedial_${System.currentTimeMillis()}",
                question = qText,
                options = opts.take(4),
                correctIndex = correctIdx,
                conceptTag = weakConcept,
                explanation = explanation,
                badgeLabel = "Similar Practice Check"
            )
        )
    }
}

private class MiniJsonReader(private val s: String) {
    private var pos = 0

    fun parseValue(): Any? {
        skipWs()
        if (pos >= s.length) throw IllegalArgumentException("Unexpected end of JSON.")
        return when (val c = s[pos]) {
            '{' -> parseObject()
            '[' -> parseArray()
            '"' -> parseString()
            't' -> consume("true", true)
            'f' -> consume("false", false)
            'n' -> consume("null", null)
            '-', in '0'..'9' -> parseNumber()
            else -> throw IllegalArgumentException("Unexpected character '$c' at $pos")
        }
    }

    private fun skipWs() {
        while (pos < s.length && s[pos].isWhitespace()) pos++
    }

    private fun parseObject(): Map<String, Any?> {
        pos++
        skipWs()
        val map = linkedMapOf<String, Any?>()
        if (pos < s.length && s[pos] == '}') {
            pos++
            return map
        }
        while (true) {
            skipWs()
            if (pos >= s.length || s[pos] != '"') throw IllegalArgumentException("Expected key string at $pos")
            val key = parseString()
            skipWs()
            if (pos >= s.length || s[pos] != ':') throw IllegalArgumentException("Expected ':' at $pos")
            pos++
            map[key] = parseValue()
            skipWs()
            if (pos >= s.length) throw IllegalArgumentException("Unterminated object")
            when (s[pos]) {
                ',' -> pos++
                '}' -> {
                    pos++
                    return map
                }
                else -> throw IllegalArgumentException("Expected ',' or '}' at $pos")
            }
        }
    }

    private fun parseArray(): List<Any?> {
        pos++
        skipWs()
        val list = mutableListOf<Any?>()
        if (pos < s.length && s[pos] == ']') {
            pos++
            return list
        }
        while (true) {
            list.add(parseValue())
            skipWs()
            if (pos >= s.length) throw IllegalArgumentException("Unterminated array")
            when (s[pos]) {
                ',' -> pos++
                ']' -> {
                    pos++
                    return list
                }
                else -> throw IllegalArgumentException("Expected ',' or ']' at $pos")
            }
        }
    }

    private fun parseString(): String {
        pos++
        val sb = StringBuilder()
        while (pos < s.length) {
            val c = s[pos++]
            when (c) {
                '"' -> return sb.toString()
                '\\' -> {
                    if (pos >= s.length) throw IllegalArgumentException("Unterminated escape")
                    when (val esc = s[pos++]) {
                        '"' -> sb.append('"')
                        '\\' -> sb.append('\\')
                        '/' -> sb.append('/')
                        'b' -> sb.append('\b')
                        'f' -> sb.append('\u000C')
                        'n' -> sb.append('\n')
                        'r' -> sb.append('\r')
                        't' -> sb.append('\t')
                        'u' -> {
                            val hex = s.substring(pos, (pos + 4).coerceAtMost(s.length))
                            sb.append(hex.toInt(16).toChar())
                            pos += 4
                        }
                        else -> sb.append(esc)
                    }
                }
                else -> sb.append(c)
            }
        }
        throw IllegalArgumentException("Unterminated string")
    }

    private fun consume(literal: String, value: Any?): Any? {
        if (!s.startsWith(literal, pos)) throw IllegalArgumentException("Expected $literal at $pos")
        pos += literal.length
        return value
    }

    private fun parseNumber(): Number {
        val start = pos
        if (s[pos] == '-') pos++
        while (pos < s.length && s[pos].isDigit()) pos++
        var isFloat = false
        if (pos < s.length && s[pos] == '.') {
            isFloat = true
            pos++
            while (pos < s.length && s[pos].isDigit()) pos++
        }
        if (pos < s.length && (s[pos] == 'e' || s[pos] == 'E')) {
            isFloat = true
            pos++
            if (pos < s.length && (s[pos] == '+' || s[pos] == '-')) pos++
            while (pos < s.length && s[pos].isDigit()) pos++
        }
        val token = s.substring(start, pos)
        return if (isFloat) token.toDouble() else token.toLong()
    }
}
