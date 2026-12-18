package com.example.data.planner

data class SprintScheduleRow(
    val id: String,
    val orderNumber: Int,
    val dateRange: String,
    val phase: String,
    val topicTitle: String,
    val dailyTargets: String,
    val daysCount: Int,
    val daysLabel: String,
    val linkedTopicId: String,
    val linkedSubtopicId: String? = null,
    val linkedTestGroupId: String? = null
)

data class TopicWeightageRow(
    val subjectArea: String,
    val approxQuestions: String,
    val highYieldFocusAreas: String
)

object SprintScheduleRepository {

    const val PLAN_TITLE = "40-Day Anti-Panic Sprint Plan"
    const val PLAN_TIMELINE = "Dec 18, 2026 – Jan 27, 2027"
    const val BASELINE_STATUS_TITLE = "DC Machines Complete"
    const val BASELINE_SCORE_SUMMARY = "Paper 1: 24.25/30 · 89% Accuracy"
    const val GOLDEN_RULE_TEXT =
        "The 80/20 Golden Rule: Do not spend 4–5 days chasing textbook perfection on any single chapter. Use the 3-Step Fast-Pass Method: (1) 30% time on a 1-page formula & trap cheat sheet → (2) 70% time on 15–30 ST-level MCQs → (3) Log missed questions in your Mistake Notebook and move on immediately."

    val weightageSnapshot: List<TopicWeightageRow> = listOf(
        TopicWeightageRow(
            subjectArea = "Analog & Digital Electronics",
            approxQuestions = "18 – 20 Qs",
            highYieldFocusAreas = "Op-amps, BJTs, diodes, logic gates, Boolean algebra, K-maps, flip-flops, counters"
        ),
        TopicWeightageRow(
            subjectArea = "Power Systems (Gen, T&D, Switchgear)",
            approxQuestions = "12 – 15 Qs",
            highYieldFocusAreas = "Tariffs, line parameters, insulators, sag, faults, circuit breakers, relays, protection"
        ),
        TopicWeightageRow(
            subjectArea = "Electrical Circuits & Networks",
            approxQuestions = "12 – 14 Qs",
            highYieldFocusAreas = "KCL/KVL, Thevenin/Norton, max power transfer, AC RLC resonance, 3-phase power"
        ),
        TopicWeightageRow(
            subjectArea = "Power Electronics & Drives",
            approxQuestions = "10 – 12 Qs",
            highYieldFocusAreas = "SCR, TRIAC, MOSFET/IGBT, rectifiers, choppers, inverters, speed control drives"
        ),
        TopicWeightageRow(
            subjectArea = "Remaining Electrical Machines",
            approxQuestions = "10 – 15 Qs",
            highYieldFocusAreas = "Transformers (OC/SC, efficiency, cooling), IM (slip, starters), Sync (V-curves, hunting)"
        ),
        TopicWeightageRow(
            subjectArea = "Measurements & Utilisation / Materials",
            approxQuestions = "16 – 20 Qs",
            highYieldFocusAreas = "Bridges, CT/PT, wattmeters, CRO, traction, welding, heating, illumination, materials"
        )
    )

    val dailyExecutionRules: List<String> = listOf(
        "No deep dives on low-yield edge cases: Stick to core formulas, proportionality rules, and \"NOT true\" traps.",
        "Respect negative marking (-0.25): Just like your DC Machines Paper 1 result, skip blind guesses and aim for 85%+ accuracy.",
        "Keep your Mistake Notebook active: Every time you miss a question, write a 1-line rule for it and review those lines every Sunday.",
        "Trust your pace: You already completed the heaviest foundational chapter (DC Machines). Everything else moves faster from here."
    )

    val scheduleRows: List<SprintScheduleRow> = listOf(
        SprintScheduleRow(
            id = "sprint_01_transformers",
            orderNumber = 1,
            dateRange = "Dec 18 – Dec 19",
            phase = "Machines Sprint",
            topicTitle = "Transformers",
            dailyTargets = "EMF eq, OC/SC tests, max efficiency, voltage regulation, auto-transformer, Buchholz relay & silica gel + 30 MCQs.",
            daysCount = 2,
            daysLabel = "2 Days",
            linkedTopicId = "ee_05_machines",
            linkedSubtopicId = "ee_05_machines_sub_5",
            linkedTestGroupId = "transformers"
        ),
        SprintScheduleRow(
            id = "sprint_02_induction_motors",
            orderNumber = 2,
            dateRange = "Dec 20",
            phase = "Machines Sprint",
            topicTitle = "Induction Motors (3-φ & 1-φ)",
            dailyTargets = "Slip, torque-slip curves, starters (star-delta), crawling/cogging, single-phase motor types + 25 MCQs.",
            daysCount = 1,
            daysLabel = "1 Day",
            linkedTopicId = "ee_05_machines",
            linkedSubtopicId = "ee_05_machines_sub_8",
            linkedTestGroupId = "induction_motors"
        ),
        SprintScheduleRow(
            id = "sprint_03_sync_machines",
            orderNumber = 3,
            dateRange = "Dec 21",
            phase = "Machines Sprint",
            topicTitle = "Synchronous Machines",
            dailyTargets = "Alternators, voltage regulation, V-curves, inverted V-curves, hunting, synchronization + 20 MCQs.",
            daysCount = 1,
            daysLabel = "1 Day",
            linkedTopicId = "ee_05_machines",
            linkedSubtopicId = "ee_05_machines_sub_7",
            linkedTestGroupId = "synchronous_machines"
        ),
        SprintScheduleRow(
            id = "sprint_04_electronics",
            orderNumber = 4,
            dateRange = "Dec 22 – Dec 26",
            phase = "Big-3 Chunk 1",
            topicTitle = "Analog & Digital Electronics",
            dailyTargets = "Diodes, rectifiers, BJT/FET, Op-amps (3 days) + Number systems, gates, flip-flops, counters (2 days).",
            daysCount = 5,
            daysLabel = "5 Days",
            linkedTopicId = "ee_03_electronics",
            linkedSubtopicId = "ee_03_electronics_sub_1",
            linkedTestGroupId = "electronics"
        ),
        SprintScheduleRow(
            id = "sprint_05_circuits",
            orderNumber = 5,
            dateRange = "Dec 27 – Dec 31",
            phase = "Big-3 Chunk 2",
            topicTitle = "Electrical Circuits & Networks",
            dailyTargets = "DC theorems, transients (2 days) + AC circuits, resonance, 3-phase star/delta, two-wattmeter (3 days).",
            daysCount = 5,
            daysLabel = "5 Days",
            linkedTopicId = "ee_01_basic_ee",
            linkedSubtopicId = "ee_01_basic_ee_sub_1",
            linkedTestGroupId = "circuits"
        ),
        SprintScheduleRow(
            id = "sprint_06_power_systems",
            orderNumber = 6,
            dateRange = "Jan 1 – Jan 5",
            phase = "Big-3 Chunk 3",
            topicTitle = "Power Systems",
            dailyTargets = "Generation, tariffs, T&D, insulators, cables (3 days) + Faults, circuit breakers, Buchholz/distance relays (2 days).",
            daysCount = 5,
            daysLabel = "5 Days",
            linkedTopicId = "ee_08_trans_dist",
            linkedSubtopicId = "ee_08_trans_dist_sub_1",
            linkedTestGroupId = "power_systems"
        ),
        SprintScheduleRow(
            id = "sprint_07_power_electronics",
            orderNumber = 7,
            dateRange = "Jan 6 – Jan 9",
            phase = "Fast-Pass 1",
            topicTitle = "Power Electronics & Drives",
            dailyTargets = "SCR, triggering/commutation, controlled rectifiers, choppers, inverters, AC/DC drives + 30 MCQs.",
            daysCount = 4,
            daysLabel = "4 Days",
            linkedTopicId = "ee_09_power_elec",
            linkedSubtopicId = "ee_09_power_elec_sub_3",
            linkedTestGroupId = "power_electronics"
        ),
        SprintScheduleRow(
            id = "sprint_08_measurements",
            orderNumber = 8,
            dateRange = "Jan 10 – Jan 11",
            phase = "Fast-Pass 2",
            topicTitle = "Measurements & Instrumentation",
            dailyTargets = "Errors, PMMC/MI, wattmeters, energy meters, AC/DC bridges, CT/PT, CRO + 25 MCQs.",
            daysCount = 2,
            daysLabel = "2 Days",
            linkedTopicId = "ee_04_instruments",
            linkedSubtopicId = "ee_04_instruments_sub_1",
            linkedTestGroupId = "measurements"
        ),
        SprintScheduleRow(
            id = "sprint_09_utilisation_materials",
            orderNumber = 9,
            dateRange = "Jan 12 – Jan 13",
            phase = "Fast-Pass 3",
            topicTitle = "Utilisation & Basic Materials",
            dailyTargets = "Illumination, heating, welding, traction, conducting/insulating/magnetic materials + 25 MCQs.",
            daysCount = 2,
            daysLabel = "2 Days",
            linkedTopicId = "ee_02_materials",
            linkedSubtopicId = "ee_02_materials_sub_1",
            linkedTestGroupId = "utilisation_materials"
        ),
        SprintScheduleRow(
            id = "sprint_10_buffer",
            orderNumber = 10,
            dateRange = "Jan 14 – Jan 15",
            phase = "Buffer / Catch-Up",
            topicTitle = "Buffer / Catch-Up",
            dailyTargets = "Clear any pending backlogs, revise DC Machines Paper 2, and re-read formula sheets for your weakest 2 subjects.",
            daysCount = 2,
            daysLabel = "2 Days",
            linkedTopicId = "ee_05_machines",
            linkedSubtopicId = "ee_05_machines_sub_3",
            linkedTestGroupId = "dc_machines"
        ),
        SprintScheduleRow(
            id = "sprint_11_final_mock_sprint",
            orderNumber = 11,
            dateRange = "Jan 16 – Jan 27",
            phase = "Final Mock Sprint",
            topicTitle = "Mixed Mock Tests & Mistake Notebook",
            dailyTargets = "1 full-length mock test every 1–2 days, analyze negative marks, revise only wrong/skipped items.",
            daysCount = 12,
            daysLabel = "12 Days",
            linkedTopicId = "ee_01_basic_ee",
            linkedSubtopicId = null,
            linkedTestGroupId = null
        )
    )
}
