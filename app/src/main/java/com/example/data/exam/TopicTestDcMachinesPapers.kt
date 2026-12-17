package com.example.data.exam

import com.example.data.model.BhelSubjects
import com.example.data.model.PracticeQuestion

internal object TopicTestDcMachinesPapers {

    val paper1Questions: List<PracticeQuestion> = listOf(
        PracticeQuestion(
            id = "dcm_p1_q01",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "In a 6-pole lap-wound DC generator, how many parallel paths (A) are present in the armature winding?",
            options = listOf("2", "4", "6", "12"),
            correctIndex = 2,
            explanation = "For lap winding, A = P = 6."
        ),
        PracticeQuestion(
            id = "dcm_p1_q02",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Dummy coils are used in wave-wound DC armatures primarily to:",
            options = listOf(
                "Increase generated EMF",
                "Provide mechanical balance to the rotor",
                "Reduce armature reaction",
                "Double the current capacity"
            ),
            correctIndex = 1,
            explanation = "Dummy coils do not carry current; they only balance the rotor mechanically."
        ),
        PracticeQuestion(
            id = "dcm_p1_q03",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which of the following is NOT a valid reason for a DC shunt generator failing to build up voltage?",
            options = listOf(
                "Loss of residual magnetism",
                "Shunt field resistance greater than critical resistance",
                "Reversed field winding connection",
                "High external load resistance while running above critical speed"
            ),
            correctIndex = 3,
            explanation = "High external load resistance means lighter load, not a build-up failure."
        ),
        PracticeQuestion(
            id = "dcm_p1_q04",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "A DC shunt generator has a critical resistance of 40 Ω at 1000 rpm. What will be its critical resistance if the speed is increased to 1250 rpm?",
            options = listOf("32 Ω", "40 Ω", "50 Ω", "62.5 Ω"),
            correctIndex = 2,
            explanation = "Rc ∝ N → 40 × (1250/1000) = 50 Ω."
        ),
        PracticeQuestion(
            id = "dcm_p1_q05",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Equalizer bars are required when operating which type of DC generators in parallel?",
            options = listOf(
                "Shunt generators",
                "Series and over-compound generators",
                "Separately excited generators",
                "Permanent magnet generators"
            ),
            correctIndex = 1,
            explanation = "Equalizer bars balance parallel series and over-compound generators."
        ),
        PracticeQuestion(
            id = "dcm_p1_q06",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "In a DC machine, the Magnetic Neutral Axis (MNA) shifts:",
            options = listOf(
                "In the direction of rotation for a generator and against rotation for a motor",
                "Against rotation for a generator and in the direction of rotation for a motor",
                "In the direction of rotation for both generators and motors",
                "Against rotation for both generators and motors"
            ),
            correctIndex = 0,
            explanation = "MNA shifts with rotation in generators, against rotation in motors."
        ),
        PracticeQuestion(
            id = "dcm_p1_q07",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "The polarity of an interpole (compole) in a DC generator must be the same as that of the:",
            options = listOf(
                "Main pole immediately behind it in the direction of rotation",
                "Main pole immediately ahead of it in the direction of rotation",
                "Opposite main pole at 180 degrees",
                "Brushes on the commutator"
            ),
            correctIndex = 1,
            explanation = "Generator interpoles match the polarity of the main pole ahead."
        ),
        PracticeQuestion(
            id = "dcm_p1_q08",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "If the speed of a DC generator is doubled while keeping conductor current constant, the reactance voltage (er) in the coil undergoing commutation will:",
            options = listOf(
                "Become half",
                "Remain unchanged",
                "Become double",
                "Become four times"
            ),
            correctIndex = 2,
            explanation = "er = L × (2Ic / Tc); doubling speed halves Tc, doubling er."
        ),
        PracticeQuestion(
            id = "dcm_p1_q09",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Under-commutation (delayed commutation) in a DC machine results in sparking at the:",
            options = listOf(
                "Leading edge of the brush",
                "Trailing edge of the brush",
                "Center of the brush",
                "Shaft bearings"
            ),
            correctIndex = 1,
            explanation = "Delayed current reversal sparks at the trailing brush edge."
        ),
        PracticeQuestion(
            id = "dcm_p1_q10",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "High-resistance carbon brushes are preferred over copper brushes in DC machines mainly because they:",
            options = listOf(
                "Reduce core hysteresis loss",
                "Improve commutation by helping faster current reversal",
                "Eliminate the need for residual magnetism",
                "Increase no-load terminal voltage"
            ),
            correctIndex = 1,
            explanation = "High contact resistance forces faster current reversal (resistance commutation)."
        ),
        PracticeQuestion(
            id = "dcm_p1_q11",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which DC generator is best suited for electric arc welding applications?",
            options = listOf(
                "Shunt generator",
                "Over-compound generator",
                "Differential-compound generator",
                "Flat-compound generator"
            ),
            correctIndex = 2,
            explanation = "Differential compound drops voltage sharply under short-circuit/heavy welding current."
        ),
        PracticeQuestion(
            id = "dcm_p1_q12",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "A 220 V DC shunt motor has an armature resistance of 0.5 Ω and draws an armature current of 30 A at full load. What is its back EMF (Eb)?",
            options = listOf("205 V", "215 V", "220 V", "235 V"),
            correctIndex = 0,
            explanation = "Eb = V − Ia Ra = 220 − (30 × 0.5) = 205 V."
        ),
        PracticeQuestion(
            id = "dcm_p1_q13",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "The condition for maximum gross mechanical power developed by a DC motor is:",
            options = listOf("Eb = V", "Eb = V/2", "Eb = 0", "Ia Ra = V"),
            correctIndex = 1,
            explanation = "Maximum mechanical power occurs at Eb = V/2."
        ),
        PracticeQuestion(
            id = "dcm_p1_q14",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Before magnetic saturation, the armature torque (Ta) of a DC series motor is proportional to:",
            options = listOf("Ia", "1 / Ia", "Ia²", "√Ia"),
            correctIndex = 2,
            explanation = "Before saturation, Φ ∝ Ia and Ta ∝ Φ Ia → Ta ∝ Ia²."
        ),
        PracticeQuestion(
            id = "dcm_p1_q15",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which DC motor should NEVER be started on no-load because it can attain a dangerously high speed?",
            options = listOf(
                "DC shunt motor",
                "DC series motor",
                "Cumulative compound motor",
                "Separately excited motor"
            ),
            correctIndex = 1,
            explanation = "At no-load, tiny Ia and Φ drive a series motor to dangerous overspeed."
        ),
        PracticeQuestion(
            id = "dcm_p1_q16",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "If the shunt field circuit of a running DC shunt motor accidentally opens on light load, what happens?",
            options = listOf(
                "Motor stops immediately",
                "Motor speed rises dangerously high",
                "Back EMF becomes greater than supply voltage",
                "Torque drops while speed halves"
            ),
            correctIndex = 1,
            explanation = "Φ → 0 causes speed (N ∝ Eb/Φ) to shoot dangerously high."
        ),
        PracticeQuestion(
            id = "dcm_p1_q17",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "How can the direction of rotation of a DC shunt motor be reversed?",
            options = listOf(
                "Reverse both armature and field terminals simultaneously",
                "Reverse either armature terminals OR shunt field terminals (not both)",
                "Swap the two main DC supply wires",
                "Increase the armature series resistance"
            ),
            correctIndex = 1,
            explanation = "Reversing both cancels out; reverse either armature OR field only."
        ),
        PracticeQuestion(
            id = "dcm_p1_q18",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which DC motor is best suited for electric traction, cranes, and hoists?",
            options = listOf(
                "DC shunt motor",
                "DC series motor",
                "Differential compound motor",
                "Permanent magnet motor"
            ),
            correctIndex = 1,
            explanation = "Series motors give high starting torque ideal for traction, cranes, and hoists."
        ),
        PracticeQuestion(
            id = "dcm_p1_q19",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "To obtain speeds ABOVE the rated (base) speed of a DC shunt motor, which method is used?",
            options = listOf(
                "Armature resistance control",
                "Field flux control",
                "Reducing supply voltage",
                "Adding series resistance in armature"
            ),
            correctIndex = 1,
            explanation = "Field flux control weakens Φ to raise speed above rated speed."
        ),
        PracticeQuestion(
            id = "dcm_p1_q20",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which speed control system provides smooth speed control both above and below rated speed in either direction of rotation?",
            options = listOf(
                "Rheostatic control",
                "Field diverter control",
                "Ward-Leonard system",
                "Series-parallel control"
            ),
            correctIndex = 2,
            explanation = "Ward-Leonard gives smooth wide-range speed control in both directions."
        ),
        PracticeQuestion(
            id = "dcm_p1_q21",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Why is a starter necessary when starting a DC motor?",
            options = listOf(
                "At standstill, back EMF is zero so starting current would be excessively high",
                "To increase residual magnetism in the poles",
                "To prevent the motor from running in reverse",
                "To reduce iron losses during starting"
            ),
            correctIndex = 0,
            explanation = "Without Eb at starting, Ist = V/Ra would be 15–20 times full-load current."
        ),
        PracticeQuestion(
            id = "dcm_p1_q22",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which of the following is NOT true about a 3-point starter?",
            options = listOf(
                "It limits starting current when Eb = 0",
                "The No-Volt Coil (NVC) is in series with the shunt field winding",
                "It protects against an open circuit in the shunt field",
                "It is ideal when wide speed control by field weakening is required"
            ),
            correctIndex = 3,
            explanation = "Field weakening drops NVC current in a 3-point starter, tripping it."
        ),
        PracticeQuestion(
            id = "dcm_p1_q23",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Why is a 4-point starter preferred over a 3-point starter during wide field-weakening speed control?",
            options = listOf(
                "It eliminates the overload release",
                "Its NVC is connected in an independent parallel branch so reducing field current does not trip the starter",
                "It is meant only for DC series motors",
                "It doubles the starting torque"
            ),
            correctIndex = 1,
            explanation = "Independent parallel NVC branch prevents accidental tripping during field control."
        ),
        PracticeQuestion(
            id = "dcm_p1_q24",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which of the following is a VARIABLE loss in a DC machine as load changes?",
            options = listOf(
                "Hysteresis loss",
                "Eddy current loss",
                "Armature copper loss (Ia² Ra)",
                "Bearing friction loss"
            ),
            correctIndex = 2,
            explanation = "Armature copper loss varies as the square of load current."
        ),
        PracticeQuestion(
            id = "dcm_p1_q25",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "In a DC machine, \"stray losses\" are equal to the sum of:",
            options = listOf(
                "Armature and shunt field copper losses",
                "Iron (core) losses and mechanical losses",
                "Brush contact and series field losses",
                "Eddy current and copper losses only"
            ),
            correctIndex = 1,
            explanation = "Stray losses = Iron (core) losses + Mechanical (friction & windage) losses."
        ),
        PracticeQuestion(
            id = "dcm_p1_q26",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "A DC shunt machine has constant losses of 900 W and an armature resistance of 0.25 Ω. At what armature current does maximum efficiency occur?",
            options = listOf("30 A", "45 A", "60 A", "90 A"),
            correctIndex = 2,
            explanation = "Ia² × 0.25 = 900 → Ia² = 3600 → Ia = 60 A."
        ),
        PracticeQuestion(
            id = "dcm_p1_q27",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "If both supply frequency (f) and maximum flux density (Bmax) in a DC armature core are doubled, the eddy current loss (Pe ∝ f² Bmax² t²) becomes:",
            options = listOf("4 times", "8 times", "16 times", "Unchanged"),
            correctIndex = 2,
            explanation = "2² × 2² = 4 × 4 = 16 times."
        ),
        PracticeQuestion(
            id = "dcm_p1_q28",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which of the following statements is NOT true regarding Swinburne's test?",
            options = listOf(
                "It is a no-load test at rated voltage and speed",
                "It can be used to predict efficiency at any desired load",
                "It is suitable for testing a DC series motor",
                "It does not account for changes in armature reaction under heavy load"
            ),
            correctIndex = 2,
            explanation = "Swinburne's test is no-load and cannot be performed on a DC series motor."
        ),
        PracticeQuestion(
            id = "dcm_p1_q29",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which test requires two identical mechanically coupled DC machines to perform full-load temperature rise testing with minimal power drawn from the supply?",
            options = listOf(
                "Brake test",
                "Swinburne's test",
                "Hopkinson's (regenerative) test",
                "Open-circuit test"
            ),
            correctIndex = 2,
            explanation = "Hopkinson's back-to-back test needs two identical coupled machines."
        ),
        PracticeQuestion(
            id = "dcm_p1_q30",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "At the point of maximum gross mechanical power in a DC motor, the electrical efficiency is:",
            options = listOf("100%", "75%", "50%", "25%"),
            correctIndex = 2,
            explanation = "At Eb = V/2, motor electrical efficiency is 50%."
        )
    )

    val paper2Questions: List<PracticeQuestion> = listOf(
        PracticeQuestion(
            id = "dcm_p2_q01",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "In an 8-pole wave-wound DC armature, how many parallel paths (A) and brushes are normally required?",
            options = listOf(
                "A = 8, 8 brushes",
                "A = 2, 2 brushes",
                "A = 4, 4 brushes",
                "A = 2, 8 brushes"
            ),
            correctIndex = 1,
            explanation = "For wave winding, A = 2 regardless of poles, needing only 2 brushes."
        ),
        PracticeQuestion(
            id = "dcm_p2_q02",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which winding is preferred for a low-voltage, high-current DC generator (such as for electroplating)?",
            options = listOf(
                "Wave winding",
                "Lap winding",
                "Series field winding",
                "Compensating winding"
            ),
            correctIndex = 1,
            explanation = "Lap winding has A = P parallel paths, ideal for high current, low voltage."
        ),
        PracticeQuestion(
            id = "dcm_p2_q03",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "A DC shunt generator has a critical speed of 750 rpm when its shunt field resistance is 50 Ω. If the shunt field resistance is raised to 60 Ω, what is the new critical speed?",
            options = listOf("625 rpm", "750 rpm", "900 rpm", "1050 rpm"),
            correctIndex = 2,
            explanation = "Nc ∝ Rsh → 750 × (60/50) = 900 rpm."
        ),
        PracticeQuestion(
            id = "dcm_p2_q04",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "The critical resistance (Rc) of a DC shunt generator is determined directly from the slope of the:",
            options = listOf(
                "Load characteristic curve",
                "Air-gap (straight-line) portion of the Open Circuit Characteristic (O.C.C.)",
                "Saturation knee of the external characteristic",
                "Armature copper loss curve"
            ),
            correctIndex = 1,
            explanation = "Rc is the slope of the straight air-gap line of the O.C.C."
        ),
        PracticeQuestion(
            id = "dcm_p2_q05",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which of the following is NOT true about a DC shunt field winding compared to a series field winding?",
            options = listOf(
                "It has a large number of turns",
                "It uses thin copper wire",
                "It has low resistance",
                "It is connected in parallel across the armature"
            ),
            correctIndex = 2,
            explanation = "Shunt field winding has high resistance (many turns of thin wire), not low."
        ),
        PracticeQuestion(
            id = "dcm_p2_q06",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Compensating windings are placed in the pole faces of large DC machines mainly to neutralize:",
            options = listOf(
                "Core hysteresis loss",
                "Cross-magnetizing armature reaction under the pole faces",
                "Mechanical windage loss",
                "Shunt field resistance"
            ),
            correctIndex = 1,
            explanation = "Compensating windings cancel cross-magnetizing armature reaction under pole faces."
        ),
        PracticeQuestion(
            id = "dcm_p2_q07",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "In a DC motor, the polarity of an interpole (compole) must be the same as that of the:",
            options = listOf(
                "Main pole immediately ahead in the direction of rotation",
                "Main pole immediately behind in the direction of rotation",
                "Adjacent brush holder",
                "Opposite main pole at 180 degrees"
            ),
            correctIndex = 1,
            explanation = "Motor interpoles match the polarity of the main pole behind in rotation."
        ),
        PracticeQuestion(
            id = "dcm_p2_q08",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which of the following does NOT increase the reactance voltage (er) in a coil undergoing commutation?",
            options = listOf(
                "Increasing coil self-inductance (L)",
                "Increasing armature conductor current (Ic)",
                "Increasing the speed of rotation (N)",
                "Increasing the commutation period (Tc)"
            ),
            correctIndex = 3,
            explanation = "er = L × (2Ic / Tc); increasing Tc decreases er."
        ),
        PracticeQuestion(
            id = "dcm_p2_q09",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Over-commutation (too rapid current reversal) in a DC machine causes sparking at the:",
            options = listOf(
                "Trailing edge of the brush",
                "Leading edge of the brush",
                "Outer frame",
                "Slip rings"
            ),
            correctIndex = 1,
            explanation = "Over-commutation sparks at the leading edge of the brush."
        ),
        PracticeQuestion(
            id = "dcm_p2_q10",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which DC generator is best suited for supplying a constant voltage to long feeders by compensating for line voltage drop?",
            options = listOf(
                "Differential-compound generator",
                "Over-compound generator",
                "Series generator",
                "Separately excited generator"
            ),
            correctIndex = 1,
            explanation = "Over-compound generators raise voltage slightly with load to offset feeder drop."
        ),
        PracticeQuestion(
            id = "dcm_p2_q11",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "The demagnetizing effect of armature reaction in a DC generator causes the terminal voltage on load to:",
            options = listOf(
                "Increase sharply",
                "Decrease",
                "Remain exactly constant",
                "Reverse polarity"
            ),
            correctIndex = 1,
            explanation = "Demagnetizing armature reaction weakens main flux and lowers terminal voltage."
        ),
        PracticeQuestion(
            id = "dcm_p2_q12",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "A 250 V DC shunt motor has an armature resistance of 0.4 Ω and a back EMF of 238 V. What is the armature current (Ia)?",
            options = listOf("15 A", "25 A", "30 A", "40 A"),
            correctIndex = 2,
            explanation = "Ia = (V − Eb) / Ra = (250 − 238) / 0.4 = 12 / 0.4 = 30 A."
        ),
        PracticeQuestion(
            id = "dcm_p2_q13",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "In a DC shunt motor operating at constant flux, the armature torque (Ta) is directly proportional to:",
            options = listOf("Ia²", "Ia", "1 / Ia", "√Ia"),
            correctIndex = 1,
            explanation = "With constant Φ in a shunt motor, Ta ∝ Ia (linear)."
        ),
        PracticeQuestion(
            id = "dcm_p2_q14",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "If the magnetic flux (Φ) of a DC shunt motor is reduced to half while back EMF (Eb) remains roughly constant, the speed (N) will:",
            options = listOf(
                "Become half",
                "Remain unchanged",
                "Become double",
                "Become four times"
            ),
            correctIndex = 2,
            explanation = "N ∝ Eb / Φ; halving Φ doubles the speed N."
        ),
        PracticeQuestion(
            id = "dcm_p2_q15",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which DC motor has a slightly rising speed characteristic (speed increases as load increases), making it unstable under heavy load?",
            options = listOf(
                "Cumulative-compound motor",
                "Differential-compound motor",
                "DC shunt motor",
                "DC series motor"
            ),
            correctIndex = 1,
            explanation = "Differential series flux opposes shunt flux, causing speed to rise on load."
        ),
        PracticeQuestion(
            id = "dcm_p2_q16",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which DC motor combines high starting torque with a safe, limited no-load speed, making it ideal for punching, shearing, and rolling mills?",
            options = listOf(
                "DC series motor",
                "Differential-compound motor",
                "Cumulative-compound motor",
                "Separately excited motor"
            ),
            correctIndex = 2,
            explanation = "Cumulative compound gives high starting torque + safe no-load speed."
        ),
        PracticeQuestion(
            id = "dcm_p2_q17",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "If you reverse BOTH the armature terminals and the shunt field terminals of a DC shunt motor at the same time, the motor will:",
            options = listOf(
                "Reverse its direction of rotation",
                "Continue rotating in the same direction",
                "Stop and lock immediately",
                "Run at double speed"
            ),
            correctIndex = 1,
            explanation = "Reversing both armature and field cancels out; rotation stays the same."
        ),
        PracticeQuestion(
            id = "dcm_p2_q18",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which DC motor is best suited for lathes, centrifugal pumps, and machine tools requiring nearly constant speed?",
            options = listOf(
                "DC series motor",
                "DC shunt motor",
                "Differential-compound motor",
                "Universal motor"
            ),
            correctIndex = 1,
            explanation = "DC shunt motors give nearly constant speed for lathes, pumps, and machine tools."
        ),
        PracticeQuestion(
            id = "dcm_p2_q19",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Armature resistance (rheostatic) speed control in a DC shunt motor is used to obtain speeds:",
            options = listOf(
                "Only above rated speed",
                "Only below rated speed",
                "Both above and below rated speed",
                "At zero torque only"
            ),
            correctIndex = 1,
            explanation = "Armature resistance control only reduces voltage across armature (below rated speed)."
        ),
        PracticeQuestion(
            id = "dcm_p2_q20",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Field flux control of a DC shunt motor is known as a:",
            options = listOf(
                "Constant torque drive",
                "Constant power drive",
                "Zero efficiency drive",
                "Series-parallel drive"
            ),
            correctIndex = 1,
            explanation = "Field flux control weakens Φ above base speed and acts as a constant power drive."
        ),
        PracticeQuestion(
            id = "dcm_p2_q21",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which type of starter is specifically used for a DC series motor?",
            options = listOf(
                "2-point starter",
                "3-point starter",
                "4-point starter",
                "Star-delta starter"
            ),
            correctIndex = 0,
            explanation = "2-point starters are used for DC series motors."
        ),
        PracticeQuestion(
            id = "dcm_p2_q22",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "At the instant of starting a DC motor (N = 0), why would starting current be dangerously high without a starter?",
            options = listOf(
                "Field resistance is infinite",
                "Back EMF (Eb) is zero and armature resistance (Ra) is very small",
                "Flux is maximum",
                "Supply frequency is too high"
            ),
            correctIndex = 1,
            explanation = "At standstill Eb = 0, so Ist = V / Ra is 15–20 times full-load current."
        ),
        PracticeQuestion(
            id = "dcm_p2_q23",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "In a 3-point DC motor starter, the No-Volt Coil (NVC) is connected:",
            options = listOf(
                "In series with the armature winding",
                "In series with the shunt field winding",
                "Directly across the DC supply via a ballast resistor",
                "In parallel with the overload release coil"
            ),
            correctIndex = 1,
            explanation = "In a 3-point starter, NVC is in series with the shunt field winding."
        ),
        PracticeQuestion(
            id = "dcm_p2_q24",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which of the following is a CONSTANT loss in a DC shunt generator running at constant speed and terminal voltage?",
            options = listOf(
                "Armature copper loss (Ia² Ra)",
                "Brush contact variable drop",
                "Shunt field copper loss (Ish² Rsh)",
                "Series field copper loss"
            ),
            correctIndex = 2,
            explanation = "Shunt field copper loss stays constant at fixed terminal voltage."
        ),
        PracticeQuestion(
            id = "dcm_p2_q25",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "If the armature core lamination thickness (t) is doubled while frequency and flux density stay constant, the eddy current loss (Pe ∝ f² Bmax² t²) becomes:",
            options = listOf("Half", "Double", "Four times", "Eight times"),
            correctIndex = 2,
            explanation = "Pe ∝ t²; doubling thickness t makes eddy current loss 2² = 4 times."
        ),
        PracticeQuestion(
            id = "dcm_p2_q26",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "A DC shunt machine has constant losses of 640 W and an armature resistance of 0.1 Ω. At what armature current will efficiency be maximum?",
            options = listOf("40 A", "64 A", "80 A", "100 A"),
            correctIndex = 2,
            explanation = "Ia² × 0.1 = 640 → Ia² = 6400 → Ia = 80 A."
        ),
        PracticeQuestion(
            id = "dcm_p2_q27",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "The condition for maximum efficiency of a DC generator or motor is:",
            options = listOf(
                "Eb = V / 2",
                "Variable loss = Constant loss (Ia² Ra = Wc)",
                "Iron loss = Mechanical loss",
                "Armature resistance = Load resistance"
            ),
            correctIndex = 1,
            explanation = "Maximum efficiency occurs when variable loss equals constant loss."
        ),
        PracticeQuestion(
            id = "dcm_p2_q28",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which of the following tests on DC machines is a direct mechanical loading test normally restricted to small motors due to heat dissipation limits?",
            options = listOf(
                "Swinburne's test",
                "Hopkinson's test",
                "Brake test",
                "Field's test"
            ),
            correctIndex = 2,
            explanation = "Brake test dissipates all output power as heat on the drum/pulley."
        ),
        PracticeQuestion(
            id = "dcm_p2_q29",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "Which of the following is an advantage of Hopkinson's (regenerative) test over the brake test?",
            options = listOf(
                "It requires only one DC machine",
                "It can be used on a single DC series motor on no-load",
                "Full-load temperature rise can be tested with minimal power drawn from the supply",
                "It ignores iron and mechanical losses"
            ),
            correctIndex = 2,
            explanation = "Hopkinson's test circulates power between two coupled machines with low supply draw."
        ),
        PracticeQuestion(
            id = "dcm_p2_q30",
            topicId = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            difficulty = "BHEL ST",
            question = "If supply frequency (f) is doubled while maximum flux density (Bmax) is kept constant, the hysteresis loss (Ph ∝ f Bmax^1.6) becomes:",
            options = listOf("Half", "Double", "Four times", "Eight times"),
            correctIndex = 1,
            explanation = "Ph ∝ f; doubling frequency doubles hysteresis loss."
        )
    )
}
