package com.example.data.seed

import com.example.data.exam.ExamScoringEngine
import com.example.data.exam.GeneralQuestionBank
import com.example.data.model.BhelSubjects
import com.example.data.model.MockTestBlueprint
import com.example.data.model.MockTestCategory
import com.example.data.model.PracticeQuestion
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudyBlockType
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity

object BhelSeedContent {

    val defaultStudyBlocks: List<StudyBlockEntity> = listOf(
        StudyBlockEntity(
            timeSlot = "06:00 – 07:30",
            title = "Electrical Machines: Three Phase Induction Motor & Transformers",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicId = "ee_05_machines",
            durationMinutes = 90,
            blockType = StudyBlockType.CONCEPT.name,
            isCompleted = false,
            sortOrder = 1
        ),
        StudyBlockEntity(
            timeSlot = "08:00 – 09:30",
            title = "Transmission and Distribution: Faults, Switch gear & Protection",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicId = "ee_08_trans_dist",
            durationMinutes = 90,
            blockType = StudyBlockType.CONCEPT.name,
            isCompleted = false,
            sortOrder = 2
        ),
        StudyBlockEntity(
            timeSlot = "10:00 – 11:00",
            title = "Basic Electrical Engineering: A.C. Circuits, Transients & Polyphase",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicId = "ee_01_basic_ee",
            durationMinutes = 60,
            blockType = StudyBlockType.PRACTICE.name,
            isCompleted = false,
            sortOrder = 3
        ),
        StudyBlockEntity(
            timeSlot = "11:30 – 13:00",
            title = "Power Electronics: Thyristors, Controlled Rectifiers & Choppers",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicId = "ee_09_power_elec",
            durationMinutes = 90,
            blockType = StudyBlockType.CONCEPT.name,
            isCompleted = false,
            sortOrder = 4
        ),
        StudyBlockEntity(
            timeSlot = "15:00 – 16:00",
            title = "Electrical Instruments & Measurements + Microprocessors (8085)",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicId = "ee_04_instruments",
            durationMinutes = 60,
            blockType = StudyBlockType.REVISION.name,
            isCompleted = false,
            sortOrder = 5
        ),
        StudyBlockEntity(
            timeSlot = "16:30 – 17:30",
            title = "Reasoning (20 Qs), English (20 Qs) & GK (10 Qs) Timed Sprint",
            subject = BhelSubjects.REASONING,
            topicId = "reas_01_venn",
            durationMinutes = 60,
            blockType = StudyBlockType.TEST.name,
            isCompleted = false,
            sortOrder = 6
        ),
        StudyBlockEntity(
            timeSlot = "20:00 – 20:30",
            title = "Rapid Revision: Power Plant, Electrical Design & Electric Traction",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicId = "ee_07_power_plant",
            durationMinutes = 30,
            blockType = StudyBlockType.REVISION.name,
            isCompleted = false,
            sortOrder = 7
        )
    )

    val defaultSyllabusTopics: List<SyllabusTopicEntity> = OfficialSyllabusSeed.officialTopics
    val defaultSyllabusSubtopics: List<SyllabusSubtopicEntity> = OfficialSyllabusSeed.officialSubtopics

    /**
     * Full 150-question exam-style bank:
     * 100 Electrical Technical + 20 Reasoning + 10 General Knowledge + 20 English
     */
    val questionBank: List<PracticeQuestion> = GeneralQuestionBank.allQuestions

    private val coreExamBlueprints: List<MockTestBlueprint> = listOf(
        // 1. Official Full-Length 150-Question / 120-Minute BHEL ST Exam
        MockTestBlueprint(
            id = "full_bhel_150",
            title = "BHEL ST 2027 Full-Length Mock Test (150 Qs)",
            subtitle = "Official pattern: 100 Electrical Technical · 20 Reasoning · 10 GK · 20 English (+1 / -0.25)",
            questionCount = ExamScoringEngine.FULL_EXAM_TOTAL_QUESTIONS,
            durationMinutes = ExamScoringEngine.FULL_EXAM_DURATION_MINUTES,
            positiveMark = ExamScoringEngine.DEFAULT_POSITIVE_MARK,
            negativeMark = ExamScoringEngine.DEFAULT_NEGATIVE_MARK,
            sectionQuotas = linkedMapOf(
                BhelSubjects.ELECTRICAL_ENGINEERING to ExamScoringEngine.FULL_EXAM_ELECTRICAL_COUNT,
                BhelSubjects.REASONING to ExamScoringEngine.FULL_EXAM_REASONING_COUNT,
                BhelSubjects.GENERAL_KNOWLEDGE to ExamScoringEngine.FULL_EXAM_GK_COUNT,
                BhelSubjects.ENGLISH to ExamScoringEngine.FULL_EXAM_ENGLISH_COUNT
            ),
            category = MockTestCategory.FULL_MOCK
        ),
        // 2. Mixed Subject Tests
        MockTestBlueprint(
            id = "mixed_4_subject_mini",
            title = "Mixed 4-Subject Mini CBT (30 Qs)",
            subtitle = "20 Electrical Technical · 4 Reasoning · 2 GK · 4 English (+1 / -0.25)",
            questionCount = 30,
            durationMinutes = 25,
            positiveMark = 1.0f,
            negativeMark = 0.25f,
            sectionQuotas = linkedMapOf(
                BhelSubjects.ELECTRICAL_ENGINEERING to 20,
                BhelSubjects.REASONING to 4,
                BhelSubjects.GENERAL_KNOWLEDGE to 2,
                BhelSubjects.ENGLISH to 4
            ),
            category = MockTestCategory.MIXED_TEST
        ),
        MockTestBlueprint(
            id = "mixed_general_section_50",
            title = "General Section Mixed Test (50 Qs)",
            subtitle = "Complete Common Section: 20 Reasoning · 10 GK · 20 English (+1 / -0.25)",
            questionCount = 50,
            durationMinutes = 40,
            positiveMark = 1.0f,
            negativeMark = 0.25f,
            sectionQuotas = linkedMapOf(
                BhelSubjects.REASONING to 20,
                BhelSubjects.GENERAL_KNOWLEDGE to 10,
                BhelSubjects.ENGLISH to 20
            ),
            category = MockTestCategory.MIXED_TEST
        ),
        MockTestBlueprint(
            id = "mixed_electrical_100",
            title = "Full Electrical Technical Test (100 Qs)",
            subtitle = "All 11 Electrical Engineering syllabus topics combined (+1 / -0.25)",
            questionCount = 100,
            durationMinutes = 80,
            positiveMark = 1.0f,
            negativeMark = 0.25f,
            sectionQuotas = linkedMapOf(
                BhelSubjects.ELECTRICAL_ENGINEERING to 100
            ),
            category = MockTestCategory.MIXED_TEST
        )
    )

    private val topicWiseBlueprints: List<MockTestBlueprint> by lazy {
        val eeTopicTests = OfficialSyllabusSeed.officialTopics
            .filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
            .sortedBy { it.topicNumber }
            .map { topic ->
                val count = questionBank.count { it.topicId == topic.id }
                MockTestBlueprint(
                    id = "topic_${topic.id}",
                    title = "Topic ${topic.topicNumber}: ${topic.title}",
                    subtitle = "Electrical Engineering Topic-Wise Timed Test (+1 / -0.25)",
                    questionCount = count,
                    durationMinutes = count.coerceAtLeast(8),
                    positiveMark = 1.0f,
                    negativeMark = 0.25f,
                    topicIdFilter = topic.id,
                    category = MockTestCategory.TOPIC_TEST
                )
            }

        val commonSectionTopicTests = listOf(
            MockTestBlueprint(
                id = "topic_subject_reasoning",
                title = "Reasoning – 20 Questions Sectional Test",
                subtitle = "Venn, Analogies, DI, Passage, Logical, Basic Maths & Numbers",
                questionCount = 20,
                durationMinutes = 18,
                positiveMark = 1.0f,
                negativeMark = 0.25f,
                subjectsFilter = setOf(BhelSubjects.REASONING),
                category = MockTestCategory.TOPIC_TEST
            ),
            MockTestBlueprint(
                id = "topic_subject_english",
                title = "English – 20 Questions Sectional Test",
                subtitle = "Synonyms/Antonyms, Reading Comp., Rearrangement, Prepositions & Spelling",
                questionCount = 20,
                durationMinutes = 16,
                positiveMark = 1.0f,
                negativeMark = 0.25f,
                subjectsFilter = setOf(BhelSubjects.ENGLISH),
                category = MockTestCategory.TOPIC_TEST
            ),
            MockTestBlueprint(
                id = "topic_subject_gk",
                title = "General Knowledge – 10 Questions Sectional Test",
                subtitle = "Current Trends, History, Geography, Polity & Sports",
                questionCount = 10,
                durationMinutes = 8,
                positiveMark = 1.0f,
                negativeMark = 0.25f,
                subjectsFilter = setOf(BhelSubjects.GENERAL_KNOWLEDGE),
                category = MockTestCategory.TOPIC_TEST
            )
        )

        eeTopicTests + commonSectionTopicTests
    }

    val mockTestBlueprints: List<MockTestBlueprint>
        get() = coreExamBlueprints + topicWiseBlueprints
}
