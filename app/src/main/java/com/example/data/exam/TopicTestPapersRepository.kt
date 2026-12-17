package com.example.data.exam

import com.example.data.model.PracticeQuestion

data class TopicTestPaper(
    val id: String,
    val topicGroupId: String,
    val topicGroupTitle: String,
    val title: String,
    val subtitle: String,
    val defaultDurationMinutes: Int,
    val recommendedTimeNote: String,
    val questions: List<PracticeQuestion>
) {
    val questionCount: Int get() = questions.size
}

object TopicTestPapersRepository {

    const val DEFAULT_30_MCQ_DURATION_MINUTES = 25

    val papers: List<TopicTestPaper> = listOf(
        TopicTestPaper(
            id = "topic_test_dc_machines_p1",
            topicGroupId = "dc_machines",
            topicGroupTitle = "DC Machines",
            title = "DC Machines — Practice Paper 1 (30 MCQs)",
            subtitle = "Construction & Windings, Voltage Build-Up, Critical Resistance, Armature Reaction & Commutation, Motors, Starters, Speed Control & Testing",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = "25 min recommended (BHEL ST pace ~50s/MCQ · editable)",
            questions = TopicTestDcMachinesPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_dc_machines_p2",
            topicGroupId = "dc_machines",
            topicGroupTitle = "DC Machines",
            title = "DC Machines — Practice Paper 2 (30 MCQs)",
            subtitle = "Fresh Set: Wave/Lap Paths, Compensating Windings, Interpole Polarity, Torque/Speed Equations, 2/3-Point Starters, Losses & Brake/Hopkinson Tests",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = "25 min recommended (BHEL ST pace ~50s/MCQ · editable)",
            questions = TopicTestDcMachinesPapers.paper2Questions
        )
    )

    val allQuestions: List<PracticeQuestion> by lazy {
        papers.flatMap { it.questions }
    }

    val allPaperIds: Set<String> by lazy {
        papers.map { it.id }.toSet()
    }

    fun getPaperById(paperId: String): TopicTestPaper? =
        papers.firstOrNull { it.id == paperId }
}
