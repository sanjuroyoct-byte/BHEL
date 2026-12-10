package com.example.data.seed

import com.example.data.model.BhelSubjects
import com.example.data.model.MockTestBlueprint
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

    val questionBank: List<PracticeQuestion> = listOf(
        // Topic 1: Basic Electrical Engineering
        PracticeQuestion(
            id = "q01",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Basic EE",
            question = "A series RLC circuit has R = 10 Ω, L = 100 mH, and C = 10 μF. What is the resonant angular frequency ω0?",
            options = listOf("100 rad/s", "500 rad/s", "1000 rad/s", "2000 rad/s"),
            correctIndex = 2,
            explanation = "ω0 = 1 / √(LC) = 1 / √(0.1 × 10×10⁻⁶) = 1 / √(10⁻⁶) = 1000 rad/s."
        ),
        PracticeQuestion(
            id = "q02",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Basic EE",
            question = "For a DC network with Thevenin voltage Vth = 24 V and Rth = 6 Ω, what is the maximum power transferred to a variable load RL?",
            options = listOf("12 W", "24 W", "48 W", "96 W"),
            correctIndex = 1,
            explanation = "Maximum power occurs at RL = Rth = 6 Ω. Pmax = Vth² / (4 Rth) = 576 / 24 = 24 W."
        ),
        PracticeQuestion(
            id = "q03",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Basic EE",
            question = "In a series RC circuit with R = 20 kΩ and C = 50 μF connected to a DC step source, what is the circuit time constant τ?",
            options = listOf("0.1 s", "0.5 s", "1.0 s", "2.0 s"),
            correctIndex = 2,
            explanation = "Time constant τ = R × C = (20 × 10³) × (50 × 10⁻⁶) = 1.0 second."
        ),
        // Topic 2: Engineering Materials
        PracticeQuestion(
            id = "q04",
            topicId = "ee_02_materials",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Materials",
            question = "According to IEC/IS insulation classification, what is the maximum permissible operating temperature for Class F insulating material?",
            options = listOf("120°C", "130°C", "155°C", "180°C"),
            correctIndex = 2,
            explanation = "Standard insulation temperature classes: Y(90°C), A(105°C), E(120°C), B(130°C), F(155°C), H(180°C), C(>180°C)."
        ),
        PracticeQuestion(
            id = "q05",
            topicId = "ee_02_materials",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Materials",
            question = "Why is Cold Rolled Grain Oriented (CRGO) silicon steel used for transformer cores?",
            options = listOf(
                "To maximize eddy current losses",
                "High permeability and low hysteresis/core loss along the rolling direction",
                "Zero resistivity",
                "Non-magnetic behaviour"
            ),
            correctIndex = 1,
            explanation = "Silicon increases electrical resistivity (reducing eddy current loss) and grain orientation aligns easy magnetization domains to minimize hysteresis loss."
        ),
        // Topic 3: Electronics
        PracticeQuestion(
            id = "q06",
            topicId = "ee_03_electronics",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Electronics",
            question = "An ideal inverting Op-Amp has input resistor R1 = 10 kΩ and feedback resistor Rf = 100 kΩ. For a 0.5 V DC input, the output voltage is:",
            options = listOf("+5.0 V", "-5.0 V", "+5.5 V", "-5.5 V"),
            correctIndex = 1,
            explanation = "Inverting gain Av = -Rf / R1 = -100 kΩ / 10 kΩ = -10. Hence Vout = -10 × 0.5 V = -5.0 V."
        ),
        PracticeQuestion(
            id = "q07",
            topicId = "ee_03_electronics",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Electronics",
            question = "Which logic gates are called Universal Gates because any Boolean function can be realized using only one type?",
            options = listOf("AND and OR", "XOR and XNOR", "NAND and NOR", "NOT and BUFFER"),
            correctIndex = 2,
            explanation = "Both NAND and NOR gates are functionally complete universal gates capable of constructing NOT, AND, OR, XOR, and any combinational or sequential circuit."
        ),
        // Topic 4: Electrical Instruments and Measurements
        PracticeQuestion(
            id = "q08",
            topicId = "ee_04_instruments",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Instruments",
            question = "In the two-wattmeter method of measuring balanced 3-phase power, W1 = 1200 W and W2 = 0 W. What is the load power factor?",
            options = listOf("0.0", "0.5", "0.866", "1.0"),
            correctIndex = 1,
            explanation = "tanφ = √3(W1 - W2)/(W1 + W2) = √3 ⇒ φ = 60° ⇒ cosφ = 0.5."
        ),
        PracticeQuestion(
            id = "q09",
            topicId = "ee_04_instruments",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Instruments",
            question = "Why must the secondary winding of a Current Transformer (CT) never be left open while primary current flows?",
            options = listOf(
                "Primary current drops to zero",
                "Severe core saturation induces dangerously high voltage across secondary",
                "Power factor becomes unity",
                "Burden impedance drops to zero"
            ),
            correctIndex = 1,
            explanation = "Without secondary demagnetizing MMF, the entire primary current magnetizes the core into deep saturation, inducing hazardous peak voltages across the open secondary."
        ),
        PracticeQuestion(
            id = "q10",
            topicId = "ee_04_instruments",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Instruments",
            question = "Which AC bridge is specifically designed to measure unknown capacitance and dielectric dissipation factor (tanδ)?",
            options = listOf("Maxwell Bridge", "Hay Bridge", "Schering Bridge", "Kelvin Double Bridge"),
            correctIndex = 2,
            explanation = "The Schering bridge measures high-voltage capacitance, permittivity, and insulation dissipation factor."
        ),
        // Topic 5: Electrical Machines
        PracticeQuestion(
            id = "q11",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Machines",
            question = "A 4-pole, 50 Hz 3-phase induction motor runs at 1440 rpm under full load. What is the frequency of the rotor induced EMF?",
            options = listOf("1.5 Hz", "2.0 Hz", "2.5 Hz", "4.0 Hz"),
            correctIndex = 1,
            explanation = "Ns = 120×50/4 = 1500 rpm. Slip s = (1500 - 1440)/1500 = 0.04. Rotor frequency fr = s·f = 0.04 × 50 = 2.0 Hz."
        ),
        PracticeQuestion(
            id = "q12",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Machines",
            question = "A 100 kVA transformer has core loss of 900 W and full-load copper loss of 1600 W. At what kVA load does maximum efficiency occur?",
            options = listOf("56.25 kVA", "75.0 kVA", "80.0 kVA", "85.0 kVA"),
            correctIndex = 1,
            explanation = "Load at max efficiency = Rated kVA × √(Pi / Pcu_fl) = 100 × √(900 / 1600) = 75.0 kVA."
        ),
        PracticeQuestion(
            id = "q13",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Machines",
            question = "A star-delta starter for a 3-phase squirrel-cage induction motor reduces starting torque to what fraction of DOL starting torque?",
            options = listOf("1/√3", "1/2", "1/3", "1/9"),
            correctIndex = 2,
            explanation = "In Star connection, Vph = VL/√3. Since Tst ∝ Vph², Tst_star / Tst_delta = (1/√3)² = 1/3."
        ),
        PracticeQuestion(
            id = "q14",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Machines",
            question = "An over-excited synchronous motor running at no load behaves electrically as a:",
            options = listOf(
                "Lagging inductor",
                "Pure resistor",
                "Synchronous condenser supplying leading VARs",
                "Variable frequency drive"
            ),
            correctIndex = 2,
            explanation = "When Ef > Vt (over-excited), a synchronous motor draws leading current, functioning as a synchronous condenser for power factor improvement."
        ),
        // Topic 6: Electrical Design
        PracticeQuestion(
            id = "q15",
            topicId = "ee_06_design",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Design",
            question = "As per Indian Electricity Rules / standard domestic internal wiring design, what is the maximum permissible load for a single light and fan sub-circuit?",
            options = listOf("500 W or 5 points", "800 W or 10 points", "1500 W or 12 points", "3000 W or 15 points"),
            correctIndex = 1,
            explanation = "Standard BIS wiring code restricts each lighting/fan sub-circuit to a maximum of 800 W or 10 points, whichever is lower."
        ),
        PracticeQuestion(
            id = "q16",
            topicId = "ee_06_design",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Design",
            question = "For a 6-pole DC machine armature wound with simplex wave winding, how many parallel paths (A) are formed?",
            options = listOf("2", "3", "6", "12"),
            correctIndex = 0,
            explanation = "In simplex wave winding, the number of parallel paths is always A = 2 regardless of the number of poles (whereas lap winding has A = P)."
        ),
        // Topic 7: Power Plant Engineering
        PracticeQuestion(
            id = "q17",
            topicId = "ee_07_power_plant",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Power Plant",
            question = "In a thermal power station, the primary function of an economizer is to:",
            options = listOf(
                "Superheat dry steam",
                "Preheat feedwater using waste heat from flue gases",
                "Condense exhaust steam from the turbine",
                "Remove fly ash from chimney exhaust"
            ),
            correctIndex = 1,
            explanation = "An economizer recovers heat from boiler flue gases to raise feedwater temperature before entering the boiler drum, improving thermal efficiency."
        ),
        PracticeQuestion(
            id = "q18",
            topicId = "ee_07_power_plant",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Power Plant",
            question = "Which hydraulic turbine is best suited for a high-head, low-discharge hydroelectric power plant?",
            options = listOf("Kaplan turbine", "Pelton wheel impulse turbine", "Propeller turbine", "Bulb turbine"),
            correctIndex = 1,
            explanation = "Pelton wheel is a tangential-flow impulse turbine designed for very high heads (> 300 m) and relatively low water flow."
        ),
        // Topic 8: Transmission and Distribution
        PracticeQuestion(
            id = "q19",
            topicId = "ee_08_trans_dist",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "T & D",
            question = "The Ferranti effect in a long lightly loaded transmission line is primarily caused by:",
            options = listOf(
                "Series resistance drop",
                "Charging current flowing through line series inductance",
                "Corona discharge losses",
                "Skin effect at power frequency"
            ),
            correctIndex = 1,
            explanation = "Leading capacitive charging current flows through the line's series inductance, causing receiving-end voltage Vr to exceed sending-end voltage Vs."
        ),
        PracticeQuestion(
            id = "q20",
            topicId = "ee_08_trans_dist",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "T & D",
            question = "During a single line-to-ground (LG) fault on a power system, how are the positive, negative, and zero-sequence networks connected?",
            options = listOf(
                "All three in parallel",
                "All three in series",
                "Positive and negative in parallel, zero open",
                "Positive and zero in parallel"
            ),
            correctIndex = 1,
            explanation = "For an LG fault, Ia1 = Ia2 = Ia0 and Va1 + Va2 + Va0 = 0, meaning all three sequence networks are connected in series."
        ),
        PracticeQuestion(
            id = "q21",
            topicId = "ee_08_trans_dist",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "T & D",
            question = "A Buchholz relay is installed on an oil-immersed power transformer between:",
            options = listOf(
                "HV bushing and neutral grounding",
                "Main tank and conservator tank",
                "Radiator fins and breather",
                "Tap changer and LV busbar"
            ),
            correctIndex = 1,
            explanation = "Buchholz relay sits in the pipe connecting the main tank and conservator to detect gas generation and oil surges during internal faults."
        ),
        // Topic 9: Power Electronics
        PracticeQuestion(
            id = "q22",
            topicId = "ee_09_power_elec",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Power Elec",
            question = "A single-phase fully controlled bridge converter feeds a highly inductive load from 230 V, 50 Hz at firing angle α = 60°. What is the average DC output voltage?",
            options = listOf("103.5 V", "155.3 V", "207.1 V", "310.6 V"),
            correctIndex = 0,
            explanation = "Vm = 230√2 = 325.27 V. Vo = (2Vm / π) cos(60°) = 207.07 × 0.5 ≈ 103.5 V."
        ),
        PracticeQuestion(
            id = "q23",
            topicId = "ee_09_power_elec",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Power Elec",
            question = "A step-up (Boost) DC-DC chopper operates from a 48 V DC source at duty ratio D = 0.6 in continuous conduction mode. What is the ideal output voltage?",
            options = listOf("28.8 V", "80 V", "120 V", "144 V"),
            correctIndex = 2,
            explanation = "For an ideal Boost chopper, Vo = Vs / (1 - D) = 48 / (1 - 0.6) = 120 V."
        ),
        PracticeQuestion(
            id = "q24",
            topicId = "ee_09_power_elec",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Power Elec",
            question = "An RC snubber circuit connected in parallel across an SCR protects the thyristor against:",
            options = listOf(
                "High di/dt during turn-on",
                "False triggering due to high dv/dt",
                "Steady-state thermal overload",
                "Gate reverse breakdown"
            ),
            correctIndex = 1,
            explanation = "A parallel RC snubber limits the rate of rise of anode-to-cathode voltage (dv/dt) across the SCR."
        ),
        // Topic 10: Electric Traction
        PracticeQuestion(
            id = "q25",
            topicId = "ee_10_traction",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Traction",
            question = "What is the standard overhead traction power supply system adopted across Indian Railways mainlines?",
            options = listOf("750 V DC third rail", "1500 V DC overhead", "25 kV single-phase 50 Hz AC", "11 kV three-phase 25 Hz AC"),
            correctIndex = 2,
            explanation = "Indian Railways mainline electrification uses 25 kV, single-phase, 50 Hz AC overhead equipment (OHE) for lower line current and longer substation spacing."
        ),
        PracticeQuestion(
            id = "q26",
            topicId = "ee_10_traction",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "Traction",
            question = "Why has the DC series motor historically been favored for heavy electric traction drives?",
            options = listOf(
                "Constant speed at all loads",
                "Very high starting torque (T ∝ Ia²) and self-relieving speed-torque profile",
                "No commutator maintenance",
                "Operates directly on 25 kV AC"
            ),
            correctIndex = 1,
            explanation = "Before magnetic saturation, a DC series motor produces torque proportional to Ia², providing exceptional starting torque for heavy trains."
        ),
        // Topic 11: Microprocessors Development System
        PracticeQuestion(
            id = "q27",
            topicId = "ee_11_microprocessors",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "8085 μP",
            question = "How much total memory can an Intel 8085 microprocessor directly address with its 16-bit address bus?",
            options = listOf("16 KB", "32 KB", "64 KB", "1 MB"),
            correctIndex = 2,
            explanation = "With 16 address lines (A0–A15), the 8085 addresses 2¹⁶ = 65,536 memory locations = 64 KB."
        ),
        PracticeQuestion(
            id = "q28",
            topicId = "ee_11_microprocessors",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "8085 μP",
            question = "Which hardware interrupt in the 8085 microprocessor has the highest priority and is non-maskable?",
            options = listOf("INTR", "RST 5.5", "RST 7.5", "TRAP"),
            correctIndex = 3,
            explanation = "TRAP (vector address 0024H) is both edge- and level-triggered, non-maskable, and holds the highest priority among all 8085 interrupts."
        ),

        // ---- Subject 2: Reasoning – 20 questions ----
        PracticeQuestion(
            id = "q29",
            topicId = "reas_02_analogies",
            subject = BhelSubjects.REASONING,
            difficulty = "Analogies",
            question = "Ammeter : Current :: Wattmeter : ?",
            options = listOf("Resistance", "Power", "Frequency", "Charge"),
            correctIndex = 1,
            explanation = "An Ammeter measures electrical Current; similarly, a Wattmeter measures electrical Power."
        ),
        PracticeQuestion(
            id = "q30",
            topicId = "reas_06_basic_maths",
            subject = BhelSubjects.REASONING,
            difficulty = "Aptitude",
            question = "Two engineers A and B can complete a switchgear commissioning checklist in 12 hours and 18 hours respectively. Working together, how long will they take?",
            options = listOf("6.5 hours", "7.2 hours", "7.5 hours", "8.0 hours"),
            correctIndex = 1,
            explanation = "Combined rate = 1/12 + 1/18 = 5/36 work/hour. Total time = 36 / 5 = 7.2 hours."
        ),
        PracticeQuestion(
            id = "q31",
            topicId = "reas_07_numbers",
            subject = BhelSubjects.REASONING,
            difficulty = "Numbers",
            question = "Find the next term in the numerical sequence: 7, 15, 31, 63, 127, ?",
            options = listOf("245", "253", "255", "259"),
            correctIndex = 2,
            explanation = "Each term equals (2 × previous + 1): 127 × 2 + 1 = 255."
        ),
        PracticeQuestion(
            id = "q32",
            topicId = "reas_01_venn",
            subject = BhelSubjects.REASONING,
            difficulty = "Venn",
            question = "In a batch of 60 trainees, 35 study Machines, 30 study Power Systems, and 15 study both. How many trainees study at least one of these two subjects?",
            options = listOf("45", "50", "55", "60"),
            correctIndex = 1,
            explanation = "n(A ∪ B) = n(A) + n(B) - n(A ∩ B) = 35 + 30 - 15 = 50."
        ),

        // ---- Subject 3: English – 20 questions ----
        PracticeQuestion(
            id = "q33",
            topicId = "eng_01_vocab",
            subject = BhelSubjects.ENGLISH,
            difficulty = "Synonyms",
            question = "Choose the word closest in meaning to 'MITIGATE':",
            options = listOf("Aggravate", "Alleviate", "Provoke", "Accelerate"),
            correctIndex = 1,
            explanation = "'Mitigate' means to make less severe or painful, which is closest in meaning to 'Alleviate'."
        ),
        PracticeQuestion(
            id = "q34",
            topicId = "eng_04_completion",
            subject = BhelSubjects.ENGLISH,
            difficulty = "Preposition",
            question = "All substation personnel must strictly comply ____ the high-voltage safety protocol.",
            options = listOf("to", "with", "for", "at"),
            correctIndex = 1,
            explanation = "The standard fixed prepositional phrase is 'comply with' (a rule, order, or protocol)."
        ),
        PracticeQuestion(
            id = "q35",
            topicId = "eng_05_spelling",
            subject = BhelSubjects.ENGLISH,
            difficulty = "Spelling",
            question = "Identify the correctly spelled English word:",
            options = listOf("Maintanance", "Maintainance", "Maintenance", "Maintenence"),
            correctIndex = 2,
            explanation = "'Maintenance' is the correct spelling (note 'ten', not 'tain', in the middle syllable)."
        ),

        // ---- Subject 4: General Knowledge – 10 questions ----
        PracticeQuestion(
            id = "q36",
            topicId = "gk_01_current",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            difficulty = "Current Trends",
            question = "In which year was Bharat Heavy Electricals Limited (BHEL) incorporated as a Public Sector Undertaking?",
            options = listOf("1956", "1964", "1972", "1981"),
            correctIndex = 1,
            explanation = "As noted in BHEL Advt. 03/2026, BHEL was incorporated in 1964 and operates 15 manufacturing units across India."
        ),
        PracticeQuestion(
            id = "q37",
            topicId = "gk_03_geography",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            difficulty = "Geography",
            question = "The Tehri Dam, India's tallest hydroelectric dam, is built across which river?",
            options = listOf("Mahanadi", "Bhagirathi", "Sutlej", "Narmada"),
            correctIndex = 1,
            explanation = "Tehri Dam in Uttarakhand is constructed across the Bhagirathi River."
        ),
        PracticeQuestion(
            id = "q38",
            topicId = "gk_04_political",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            difficulty = "Political",
            question = "Which Article of the Indian Constitution establishes the Election Commission of India?",
            options = listOf("Article 148", "Article 280", "Article 324", "Article 356"),
            correctIndex = 2,
            explanation = "Article 324 vests the superintendence, direction, and control of elections in the Election Commission of India."
        )
    )

    val mockTestBlueprints: List<MockTestBlueprint> = listOf(
        MockTestBlueprint(
            id = "daily_sprint",
            title = "Daily Technical Sprint",
            subtitle = "Core Electrical Engineering topics (+1 / -0.25)",
            questionCount = 14,
            durationMinutes = 14,
            positiveMark = 1.0f,
            negativeMark = 0.25f,
            subjectsFilter = setOf(BhelSubjects.ELECTRICAL_ENGINEERING)
        ),
        MockTestBlueprint(
            id = "general_section_mock",
            title = "General Section Simulator (Reasoning, English & GK)",
            subtitle = "Official BHEL Common Section pattern (+1 / -0.25)",
            questionCount = 10,
            durationMinutes = 10,
            positiveMark = 1.0f,
            negativeMark = 0.25f,
            subjectsFilter = setOf(
                BhelSubjects.REASONING,
                BhelSubjects.ENGLISH,
                BhelSubjects.GENERAL_KNOWLEDGE
            )
        ),
        MockTestBlueprint(
            id = "full_bhel_pattern",
            title = "BHEL ST 2027 Full 4-Subject Simulator",
            subtitle = "All 11 Electrical Engineering Topics + Reasoning, English & GK",
            questionCount = 38,
            durationMinutes = 40,
            positiveMark = 1.0f,
            negativeMark = 0.25f,
            subjectsFilter = null
        )
    )
}
