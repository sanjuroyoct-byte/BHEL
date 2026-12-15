package com.example.data.learning

/**
 * Simple English, Diploma-level, MCQ-focused exam notes modeled directly on the user's
 * BHEL ST Easy Exam Notes reference (formula + unit + one small trick + exam traps + quick check).
 */
data class EasyBullet(
    val lead: String = "",
    val text: String
)

data class EasyNoteSection(
    val heading: String,
    val bullets: List<EasyBullet>,
    val isFormulaSection: Boolean = false
)

data class EasyNoteTable(
    val title: String,
    val headers: List<String>,
    val rows: List<List<String>>
)

data class EasyQuickCheck(
    val question: String,
    val answer: String
)

data class EasyExamNoteSheet(
    val chapterLabel: String,
    val title: String,
    val easyMeaning: String = "",
    val sections: List<EasyNoteSection> = emptyList(),
    val tables: List<EasyNoteTable> = emptyList(),
    val memoryTrick: String = "",
    val examTraps: List<String> = emptyList(),
    val quickChecks: List<EasyQuickCheck> = emptyList(),
    val practiceMcqs: List<LessonMcq> = emptyList()
)

data class MasterFormulaRow(
    val topic: String,
    val formula: String
)
