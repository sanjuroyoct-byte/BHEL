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
    BATTERY_CHARGING("Lead-Acid Battery: Constant Voltage vs Constant Current & Trickle Charging"),
    CAPACITOR_TRANSIENT("RC Charging & RL Growth Exponential Transient Curves (τ = RC, L/R)"),
    ELECTROMAGNETIC_FLUX("Magnetic Circuit & Faraday's Law Flux Linkage (e = −N dΦ/dt)"),
    THREE_PHASE_STAR_DELTA("3-Phase Balanced Star (VL = √3 Vph) & Delta (IL = √3 Iph, 30° Lag)"),
    KELVIN_LAW_CURVE("Kelvin's Law Economic Cross-Section Curve (Annual Cost vs Area a)"),
    NONE("")
}

enum class NumericalTier(val label: String, val order: Int) {
    EASY("Easy · Foundation", 1),
    MODERATE("Moderate · Diploma", 2),
    DIFFICULT("Difficult · BHEL ST", 3)
}

enum class QuestionDifficultyLevel(val shortLabel: String, val fullLabel: String, val level: Int) {
    L1_FOUNDATION("L1 Foundation", "Level 1: Foundation", 1),
    L2_DIPLOMA("L2 Diploma", "Level 2: Diploma Examination", 2),
    L3_BHEL_STANDARD("L3 BHEL ST", "Level 3: BHEL Supervisor Trainee Standard", 3),
    L4_CHALLENGING("L4 Challenging", "Level 4: Challenging Application & Numerical", 4)
}

enum class QuestionFormat(val label: String) {
    DIRECT_CONCEPT("Direct Concept"),
    NUMERICAL("Numerical Calculation"),
    MULTIPLE_STATEMENT("Multiple-Statement"),
    MATCH_FOLLOWING("Match-the-Following"),
    CORRECT_INCORRECT("Correct / Incorrect Statement"),
    GRAPH_DIAGRAM("Graph / Diagram"),
    APPLICATION("Application-Based"),
    ASSERTION_REASON("Assertion & Reason")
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

data class EquationDerivationItem(
    val title: String,
    val equation: String,
    val derivationSteps: List<String>,
    val symbolsAndUnits: String
)

data class ComparisonRow(
    val parameter: String,
    val itemA: String,
    val itemB: String
)

data class ComparisonTable(
    val title: String,
    val headerA: String,
    val headerB: String,
    val rows: List<ComparisonRow>
)

data class SolvedNumerical(
    val problem: String,
    val given: String,
    val formulaUsed: String,
    val steps: List<String>,
    val finalAnswer: String,
    val difficultyTier: NumericalTier = NumericalTier.EASY,
    val methodHint: String = ""
)

data class LessonMcq(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val label: String = "Practice Question (Exam-Style)",
    val difficultyLevel: QuestionDifficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
    val format: QuestionFormat = QuestionFormat.DIRECT_CONCEPT,
    val conceptTested: String = "",
    val formulaRequired: String = "",
    val commonTrap: String = "",
    val prerequisiteConcept: String = "",
    val misunderstandingNote: String = "",
    val alternativeExplanation: String = "",
    val isNumerical: Boolean = false,
    val needsVerification: Boolean = false,
    val isConceptGate: Boolean = false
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
    val shortRevisionNotes: List<String>,
    // Strict 15-Part BHEL Engineering Upgrade Fields (full textbook depth for gold modules)
    val isGoldStandard: Boolean = false,
    val prerequisites: List<String> = emptyList(),
    val exactDefinition: String = "",
    val physicalMeaningAndPrinciple: String = "",
    val detailedExplanation: List<String> = emptyList(),
    val equationsAndDerivations: List<EquationDerivationItem> = emptyList(),
    val assumptionsAndLimitations: List<String> = emptyList(),
    val practicalApplications: List<String> = emptyList(),
    val comparisons: List<ComparisonTable> = emptyList(),
    val bhelFactsAndTraps: List<String> = emptyList(),
    val formulaRevisionSheet: List<String> = emptyList(),
    val conceptTestMcqs: List<LessonMcq> = emptyList(),
    val bhelLevelMcqs: List<LessonMcq> = emptyList(),
    val pyq2025References: List<String> = emptyList()
)

data class FormulaBookEntry(
    val id: String,
    val subject: String,
    val topicId: String,
    val topicTitle: String,
    val formula: FormulaItem
)
