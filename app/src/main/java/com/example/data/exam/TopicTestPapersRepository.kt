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
    private const val DEFAULT_NOTE = "25 min recommended (BHEL ST pace ~50s/MCQ · editable)"

    val papers: List<TopicTestPaper> = listOf(
        // 1. DC Machines
        TopicTestPaper(
            id = "topic_test_dc_machines_p1",
            topicGroupId = "dc_machines",
            topicGroupTitle = "DC Machines",
            title = "DC Machines — Practice Paper 1 (30 MCQs)",
            subtitle = "Construction & Windings, Voltage Build-Up, Critical Resistance, Armature Reaction & Commutation, Motors, Starters, Speed Control & Testing",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestDcMachinesPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_dc_machines_p2",
            topicGroupId = "dc_machines",
            topicGroupTitle = "DC Machines",
            title = "DC Machines — Practice Paper 2 (30 MCQs)",
            subtitle = "Fresh Set: Wave/Lap Paths, Compensating Windings, Interpole Polarity, Torque/Speed Equations, 2/3-Point Starters, Losses & Brake/Hopkinson Tests",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestDcMachinesPapers.paper2Questions
        ),

        // 2. Transformers
        TopicTestPaper(
            id = "topic_test_transformers_p1",
            topicGroupId = "transformers",
            topicGroupTitle = "Transformers",
            title = "Transformers — Practice Paper 1 (30 MCQs)",
            subtitle = "EMF Equation, Core/CRGO Steel, OC/SC Tests, Voltage Regulation, All-Day & Maximum Efficiency, Polarity & Sumpner's Test",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestTransformersPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_transformers_p2",
            topicGroupId = "transformers",
            topicGroupTitle = "Transformers",
            title = "Transformers — Practice Paper 2 (30 MCQs)",
            subtitle = "3-Phase Vector Groups (Dyn11/Yd1), Open-Delta (V-V), Scott Connection, Auto-Transformer Copper Saving, Buchholz Relay, Silica Gel & Cooling",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestTransformersPapers.paper2Questions
        ),

        // 3. Induction Motors
        TopicTestPaper(
            id = "topic_test_induction_motors_p1",
            topicGroupId = "induction_motors",
            topicGroupTitle = "Induction Motors",
            title = "Induction Motors — Practice Paper 1 (30 MCQs)",
            subtitle = "RMF & Slip, Rotor Frequency/EMF/Copper Loss, Torque-Slip Curve, Maximum Torque Condition, DOL & Star-Delta Starters, Blocked Rotor Test",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestInductionMotorsPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_induction_motors_p2",
            topicGroupId = "induction_motors",
            topicGroupTitle = "Induction Motors",
            title = "Induction Motors — Practice Paper 2 (30 MCQs)",
            subtitle = "Crawling & Cogging, Deep-Bar/Double-Cage Rotors, Speed Control & Braking, Single-Phase Motors (Capacitor, Shaded-Pole, Universal, Stepper)",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestInductionMotorsPapers.paper2Questions
        ),

        // 4. Synchronous Machines
        TopicTestPaper(
            id = "topic_test_synchronous_machines_p1",
            topicGroupId = "synchronous_machines",
            topicGroupTitle = "Synchronous Machines",
            title = "Synchronous Machines — Practice Paper 1 (30 MCQs)",
            subtitle = "Alternator EMF, Pitch & Distribution Factors, Armature Reaction at Lag/Lead/UPF, Voltage Regulation (EMF/MMF/ZPF), SCR & Salient-Pole Two-Reaction",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestSyncMachinesPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_synchronous_machines_p2",
            topicGroupId = "synchronous_machines",
            topicGroupTitle = "Synchronous Machines",
            title = "Synchronous Machines — Practice Paper 2 (30 MCQs)",
            subtitle = "Parallel Operation & Synchroscope, Load Sharing, V-Curves & Inverted V-Curves, Synchronous Condenser, Hunting, Damper Windings & Reluctance Motor",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestSyncMachinesPapers.paper2Questions
        ),

        // 5. Analog & Digital Electronics
        TopicTestPaper(
            id = "topic_test_electronics_p1",
            topicGroupId = "electronics",
            topicGroupTitle = "Analog & Digital Electronics",
            title = "Analog Electronics — Practice Paper 1 (30 MCQs)",
            subtitle = "PN & Zener Diodes, Rectifiers & Ripple Factor, Clippers/Clampers, BJT CE/CB/CC & Biasing, JFET/MOSFET, Ideal Op-Amp, Oscillators & 555 Timer",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestElectronicsPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_electronics_p2",
            topicGroupId = "electronics",
            topicGroupTitle = "Analog & Digital Electronics",
            title = "Digital Electronics — Practice Paper 2 (30 MCQs)",
            subtitle = "Number Systems & 2's Complement, Logic Gates & De Morgan's Laws, K-Maps, Adders/MUX/Decoders, SR/JK/D/T Flip-Flops, Counters & ADC/DAC",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestElectronicsPapers.paper2Questions
        ),

        // 6. Electrical Circuits & Networks
        TopicTestPaper(
            id = "topic_test_circuits_p1",
            topicGroupId = "circuits",
            topicGroupTitle = "Electrical Circuits & Networks",
            title = "DC Circuits & Theorems — Practice Paper 1 (30 MCQs)",
            subtitle = "KCL/KVL, Star-Delta Conversion, Nodal/Mesh Analysis, Superposition, Thevenin/Norton, Maximum Power Transfer, Reciprocity & RL/RC Transients",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestCircuitsPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_circuits_p2",
            topicGroupId = "circuits",
            topicGroupTitle = "Electrical Circuits & Networks",
            title = "AC Circuits & 3-Phase — Practice Paper 2 (30 MCQs)",
            subtitle = "RMS/Average/Form Factor, Phasors & Power Factor, Series/Parallel RLC Resonance, Bandwidth & Q-Factor, Coupled Coils & 3-Phase Star/Delta",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestCircuitsPapers.paper2Questions
        ),

        // 7. Power Systems (Gen, T&D, Switchgear)
        TopicTestPaper(
            id = "topic_test_power_systems_p1",
            topicGroupId = "power_systems",
            topicGroupTitle = "Power Systems",
            title = "Power Systems — Practice Paper 1 (30 MCQs)",
            subtitle = "Generation & Tariffs, Load/Diversity Factors, Line R/L/C, Ferranti Effect, Skin/Proximity, Sag, Insulator String Efficiency, Corona, SIL & Kelvin's Law",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestPowerSystemsPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_power_systems_p2",
            topicGroupId = "power_systems",
            topicGroupTitle = "Power Systems",
            title = "Power Systems — Practice Paper 2 (30 MCQs)",
            subtitle = "UG Cables, Per-Unit & Faults (L-G/L-L/3-Φ), SF6 & VCB Circuit Breakers, RRRV, Buchholz, Differential, Mho/Reactance/IDMT Relays & Arresters",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestPowerSystemsPapers.paper2Questions
        ),

        // 8. Power Electronics & Drives
        TopicTestPaper(
            id = "topic_test_power_electronics_p1",
            topicGroupId = "power_electronics",
            topicGroupTitle = "Power Electronics & Drives",
            title = "Power Electronics — Practice Paper 1 (30 MCQs)",
            subtitle = "SCR/TRIAC/MOSFET/IGBT/GTO, Latching & Holding Currents, Snubbers & di/dt, UJT/RC Triggering, Commutation Classes, Controlled Rectifiers & FWD",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestPowerElectronicsPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_power_electronics_p2",
            topicGroupId = "power_electronics",
            topicGroupTitle = "Power Electronics & Drives",
            title = "Power Electronics & Drives — Practice Paper 2 (30 MCQs)",
            subtitle = "Buck/Boost/Buck-Boost Choppers, 4-Quadrant Choppers, 1-Φ & 3-Φ 180°/120° VSI, SPWM, Cycloconverters, V/f Drives, Kramer/Scherbius & Online UPS",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestPowerElectronicsPapers.paper2Questions
        ),

        // 9. Measurements & Instrumentation
        TopicTestPaper(
            id = "topic_test_measurements_p1",
            topicGroupId = "measurements",
            topicGroupTitle = "Measurements & Instrumentation",
            title = "Measurements — Practice Paper 1 (30 MCQs)",
            subtitle = "Accuracy/Precision & Limiting Errors, PMMC/MI Torques, Shunts & Multipliers, Dynamometer Wattmeter, Two-Wattmeter PF, Energy Meter & Megger",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestMeasurementsPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_measurements_p2",
            topicGroupId = "measurements",
            topicGroupTitle = "Measurements & Instrumentation",
            title = "Measurements — Practice Paper 2 (30 MCQs)",
            subtitle = "Wheatstone/Kelvin/Maxwell/Hay/Anderson/Schering/Wien Bridges, CT/PT Errors, CRO Lissajous Phase & Frequency, DVM, LVDT, Thermocouple & Strain Gauge",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestMeasurementsPapers.paper2Questions
        ),

        // 10. Utilisation & Engineering Materials
        TopicTestPaper(
            id = "topic_test_utilisation_materials_p1",
            topicGroupId = "utilisation_materials",
            topicGroupTitle = "Utilisation & Materials",
            title = "Utilisation & Traction — Practice Paper 1 (30 MCQs)",
            subtitle = "Illumination Laws, Sodium/Fluorescent/LED Lamps, Resistance/Induction/Dielectric Heating, Arc & Spot Welding, 25 kV Traction & Regenerative Braking",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestUtilisationMaterialsPapers.paper1Questions
        ),
        TopicTestPaper(
            id = "topic_test_utilisation_materials_p2",
            topicGroupId = "utilisation_materials",
            topicGroupTitle = "Utilisation & Materials",
            title = "Engineering Materials — Practice Paper 2 (30 MCQs)",
            subtitle = "Conductors (Cu/Al/Nichrome/Tungsten/Solder), Insulators (Classes Y–C, Mica, XLPE, Oil), Dia/Para/Ferro, CRGO vs Amorphous Steel, Ferrites & Superconductors",
            defaultDurationMinutes = DEFAULT_30_MCQ_DURATION_MINUTES,
            recommendedTimeNote = DEFAULT_NOTE,
            questions = TopicTestUtilisationMaterialsPapers.paper2Questions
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
