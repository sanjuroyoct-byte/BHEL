package com.example.data.learning

enum class DiagramType(val caption: String) {
    OHM_DC_CIRCUIT("Simple DC Circuit Loop & Voltage Polarity"),
    RLC_AC_PHASOR("Series R-L-C Circuit & Impedance Triangle"),
    MATERIALS_BANDS("Energy Band Gap: Conductor vs Semiconductor vs Insulator"),
    DIODE_BJT_OPAMP("Semiconductor Device & Inverting Op-Amp Configuration"),
    MEASUREMENT_BRIDGE("4-Arm Bridge Network (Null Balance: Z1·Z4 = Z2·Z3)"),
    TRANSFORMER_CORE("Single-Phase Core Transformer & Mutual Flux (Φm)"),
    INDUCTION_MOTOR_SLIP("3-Phase Induction Motor Torque–Slip Characteristic"),
    SYNC_DC_MACHINE("Rotating Electrical Machine: Field Poles & Armature"),
    WIRING_DESIGN("Staircase Two-Way Switch & Lighting Sub-Circuit"),
    POWER_PLANT_FLOW("Power Plant Generation to Grid Energy Flow"),
    TRANSMISSION_LINE("Nominal-π Transmission Line Model & ABCD Constants"),
    PROTECTION_RELAY("CT–Relay–Trip Coil–Circuit Breaker Protection Loop"),
    POWER_ELECTRONICS_SCR("SCR Gate Triggering & Controlled Rectifier Waveform"),
    TRACTION_OHE("25 kV AC Electric Traction: OHE, Pantograph & Return Rail"),
    MICROPROCESSOR_8085("8085 Microprocessor Architecture & Bus Organization"),
    VENN_LOGIC("Logical Venn Diagram Set Regions"),
    NONE("")
}

data class DefinitionItem(
    val term: String,
    val meaning: String
)

data class FormulaItem(
    val title: String,
    val expression: String,
    val symbolsAndUnits: String
)

data class SolvedNumerical(
    val problem: String,
    val given: String,
    val formulaUsed: String,
    val steps: List<String>,
    val finalAnswer: String
)

data class LessonMcq(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val label: String = "Practice Question (Exam-Style)"
)

data class SubtopicLesson(
    val subtopicId: String,
    val topicId: String,
    val subject: String,
    val title: String,
    val beginnerExplanation: List<String>,
    val definitions: List<DefinitionItem>,
    val diagramType: DiagramType,
    val diagramCaption: String,
    val formulas: List<FormulaItem>,
    val solvedNumericals: List<SolvedNumerical>,
    val examPoints: List<String>,
    val commonMistakes: List<String>,
    val practiceMcqs: List<LessonMcq>,
    val shortRevisionNotes: List<String>
)

data class FormulaBookEntry(
    val id: String,
    val subject: String,
    val topicId: String,
    val topicTitle: String,
    val formula: FormulaItem
)
