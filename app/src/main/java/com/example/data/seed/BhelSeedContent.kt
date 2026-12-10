package com.example.data.seed

import com.example.data.model.MockTestBlueprint
import com.example.data.model.PracticeQuestion
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudyBlockType
import com.example.data.model.SyllabusTopicEntity

object BhelSeedContent {

    val defaultStudyBlocks: List<StudyBlockEntity> = listOf(
        StudyBlockEntity(
            timeSlot = "06:00 – 07:30",
            title = "3-Phase Induction Motor: Slip, Torque & Speed Control",
            subject = "Electrical Machines",
            topicId = "em_induction",
            durationMinutes = 90,
            blockType = StudyBlockType.CONCEPT.name,
            isCompleted = false,
            sortOrder = 1
        ),
        StudyBlockEntity(
            timeSlot = "08:00 – 09:30",
            title = "Transmission Line ABCD Parameters & Ferranti Effect",
            subject = "Power Systems",
            topicId = "ps_transmission",
            durationMinutes = 90,
            blockType = StudyBlockType.CONCEPT.name,
            isCompleted = false,
            sortOrder = 2
        ),
        StudyBlockEntity(
            timeSlot = "10:00 – 11:00",
            title = "Thevenin, Norton & RLC Transient Problem Set",
            subject = "Circuit Theory",
            topicId = "ct_theorems",
            durationMinutes = 60,
            blockType = StudyBlockType.PRACTICE.name,
            isCompleted = false,
            sortOrder = 3
        ),
        StudyBlockEntity(
            timeSlot = "11:30 – 13:00",
            title = "Single & 3-Phase Controlled Rectifiers (R, RL Loads)",
            subject = "Power Electronics",
            topicId = "pe_rectifiers",
            durationMinutes = 90,
            blockType = StudyBlockType.CONCEPT.name,
            isCompleted = false,
            sortOrder = 4
        ),
        StudyBlockEntity(
            timeSlot = "15:00 – 16:00",
            title = "Two-Wattmeter Method, Bridges & CT/PT Ratio Errors",
            subject = "Measurements",
            topicId = "meas_wattmeter",
            durationMinutes = 60,
            blockType = StudyBlockType.REVISION.name,
            isCompleted = false,
            sortOrder = 5
        ),
        StudyBlockEntity(
            timeSlot = "16:30 – 17:30",
            title = "Daily Technical Timed Sprint & Mistake Audit",
            subject = "Mixed Technical",
            topicId = "ps_faults",
            durationMinutes = 60,
            blockType = StudyBlockType.TEST.name,
            isCompleted = false,
            sortOrder = 6
        ),
        StudyBlockEntity(
            timeSlot = "20:00 – 20:30",
            title = "Rapid Formula Recall: Symmetrical Faults & Transformers",
            subject = "Revision Sprint",
            topicId = "em_transformers",
            durationMinutes = 30,
            blockType = StudyBlockType.REVISION.name,
            isCompleted = false,
            sortOrder = 7
        )
    )

    val defaultSyllabusTopics: List<SyllabusTopicEntity> = listOf(
        SyllabusTopicEntity(
            id = "em_transformers",
            subject = "Electrical Machines",
            title = "Single & Three-Phase Transformers",
            weightagePercent = 12,
            isTechnical = true,
            progressPercent = 0,
            isWeak = false,
            needsRevision = true,
            summary = "Equivalent circuit, OC/SC tests, voltage regulation, all-day efficiency, parallel operation conditions, and 3-phase vector groups (Yd11, Dy1, Scott connection).",
            keyConceptsSerialized = listOf(
                "Maximum efficiency occurs when variable copper loss equals constant core loss (x²Pcu = Pi).",
                "OC test on LV side measures core loss & shunt branch (Ro, Xm); SC test on HV side measures full-load copper loss & Req, Xeq.",
                "Zero voltage regulation occurs only at leading power factor when tan(φ) = R/X.",
                "For parallel operation: identical phase sequence, voltage ratio, polarity, and preferably equal per-unit impedance."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "EMF: E = 4.44 · f · N · Φm",
                "Max Efficiency Load: x = √(Pi / Pcu_fl)",
                "% Regulation = (I·R·cosφ ± I·X·sinφ) / V × 100",
                "Auto-Transformer Copper Saving = K × (2-Winding Cu)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "em_induction",
            subject = "Electrical Machines",
            title = "3-Phase Induction Motors",
            weightagePercent = 11,
            isTechnical = true,
            progressPercent = 0,
            isWeak = true,
            needsRevision = true,
            summary = "Rotating magnetic field, slip-torque characteristics, starting methods (DOL, Star-Delta, Auto-transformer), power flow stages, and crawling/cogging mitigation.",
            keyConceptsSerialized = listOf(
                "Maximum torque is independent of rotor resistance R2, whereas slip at max torque (Sm = R2/X2) is directly proportional to R2.",
                "Air-gap power Pg : Rotor Cu loss Pcu : Gross mechanical power Pm = 1 : s : (1 - s).",
                "Star-Delta starter reduces starting line current and starting torque to 1/3rd of DOL values.",
                "Crawling is caused by 7th space harmonic running at Ns/7; cogging is magnetic locking when stator and rotor slots are equal or integral multiples."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Sync Speed: Ns = 120f / P",
                "Slip: s = (Ns - Nr) / Ns,  fr = s · f",
                "Rotor Cu Loss: Pcu = s · Pg",
                "Tst / Tfl = (Ist / Ifl)² · s_fl"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "em_dc_sync",
            subject = "Electrical Machines",
            title = "DC Machines & Synchronous Alternators",
            weightagePercent = 10,
            isTechnical = true,
            progressPercent = 0,
            isWeak = false,
            needsRevision = false,
            summary = "DC armature windings (Lap vs Wave), armature reaction, commutation, DC motor speed control, alternator pitch/distribution factors, V-curves & synchronization.",
            keyConceptsSerialized = listOf(
                "Lap winding has A = P parallel paths (high current, low voltage); Wave winding has A = 2 (high voltage, low current).",
                "Over-excited synchronous motor operates at leading power factor and supplies reactive VARs (synchronous condenser).",
                "Pitch factor Kp = cos(α/2) eliminates nth harmonic when chording angle α = 180°/n.",
                "Damper windings in synchronous motors provide starting torque and suppress hunting."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "DC EMF: Eg = (Φ · Z · N / 60) · (P / A)",
                "Back EMF: Eb = V - Ia · Ra",
                "Alternator EMF: Eph = 4.44 · f · Φ · Tph · Kp · Kd",
                "Power Angle: P = (Ef · Vt / Xs) · sinδ"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ps_transmission",
            subject = "Power Systems",
            title = "Transmission Lines & Cable Engineering",
            weightagePercent = 11,
            isTechnical = true,
            progressPercent = 0,
            isWeak = false,
            needsRevision = true,
            summary = "Line parameters (GMD/GMR), Skin & Proximity effects, Ferranti effect, Surge Impedance Loading (SIL), Corona loss, String efficiency, and Underground cables.",
            keyConceptsSerialized = listOf(
                "Ferranti effect: under no-load or light load, receiving-end voltage exceeds sending-end voltage due to charging current through line inductance.",
                "Surge Impedance Loading (SIL) delivers flat voltage profile when load equals V²/Zc (Zc ≈ 400 Ω for overhead lines, ~40 Ω for cables).",
                "Corona loss is proportional to (f + 25) and increases with smaller conductor radius and lower air density factor δ.",
                "Grading rings and static shields equalize potential across suspension insulator discs to boost string efficiency."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "AD - BC = 1 (Symmetrical: A = D)",
                "SIL = V_LL² / Zc,  Zc = √(L / C)",
                "String Efficiency = V_line / (n × V_bottom)",
                "Sag: S = wL² / (8T)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ps_faults",
            subject = "Power Systems",
            title = "Fault Analysis, Switchgear & Protection",
            weightagePercent = 11,
            isTechnical = true,
            progressPercent = 0,
            isWeak = true,
            needsRevision = true,
            summary = "Per-unit system, symmetrical components (LG, LL, LLG, 3-phase faults), Merz-Price differential protection, distance relays (Mho/Impedance), and SF6/Vacuum circuit breakers.",
            keyConceptsSerialized = listOf(
                "Single line-to-ground (LG) fault is the most frequent (~70–80%); sequence networks connect in series (Ia1 = Ia2 = Ia0).",
                "Mho (admittance) relay is inherently directional and preferred for long EHV transmission lines.",
                "Buchholz relay is a gas-actuated mechanical relay mounted between transformer main tank and conservator for incipient internal faults.",
                "Making capacity of a circuit breaker = 2.55 × Symmetrical Breaking Current."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Z_pu_new = Z_pu_old × (MVA_new/MVA_old) × (kV_old/kV_new)²",
                "LG Fault Current: If = 3Ea / (Z1 + Z2 + Z0 + 3Zf)",
                "Restriking Voltage: V_max = 2 Vm (1 - cos(t / √LC))",
                "Critical Resistance for no oscillation: R = 0.5 √(L / C)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ct_theorems",
            subject = "Circuit Theory",
            title = "Network Theorems, Resonance & Transients",
            weightagePercent = 10,
            isTechnical = true,
            progressPercent = 0,
            isWeak = false,
            needsRevision = false,
            summary = "KVL/KCL, Nodal & Mesh analysis, Thevenin/Norton/Maximum Power Transfer, Series & Parallel RLC resonance, Q-factor, Bandwidth, and 1st-order RL/RC transients.",
            keyConceptsSerialized = listOf(
                "Maximum power transfer for AC load occurs when ZL = Zth* (complex conjugate); efficiency at max power is 50%.",
                "At series resonance: XL = XC, Z = R (minimum), current is maximum, power factor is unity, and capacitor voltage = Q × V.",
                "Inductor opposes instantaneous change in current i(0+) = i(0-); Capacitor opposes instantaneous change in voltage v(0+) = v(0-).",
                "Tellegen's theorem holds for any lumped network (linear/nonlinear, time-varying) obeying KCL & KVL."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Resonant Freq: fr = 1 / (2π√(LC))",
                "Series Q-Factor: Q = (1/R) √(L/C) = fr / BW",
                "RC Time Constant: τ = R·C,  RL: τ = L / R",
                "Max Power: Pmax = Vth² / (4 · Rth)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "pe_rectifiers",
            subject = "Power Electronics",
            title = "SCRs, Controlled Rectifiers & Inverters",
            weightagePercent = 9,
            isTechnical = true,
            progressPercent = 0,
            isWeak = true,
            needsRevision = true,
            summary = "SCR latching/holding current, dv/dt & di/dt protection, single/3-phase phase-controlled converters, DC-DC choppers (Buck/Boost), and PWM inverters.",
            keyConceptsSerialized = listOf(
                "Latching current (turn-on) is always greater than holding current (turn-off), typically 2–3× Ih.",
                "Snubber circuit (RC across SCR) limits dv/dt; series inductor limits di/dt.",
                "Freewheeling diode improves input power factor and prevents negative output voltage in RL-load controlled rectifiers.",
                "In a 1-phase full converter with continuous current, firing angle α > 90° enables line-commutated inverter mode."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "1-Φ Full Converter (Continuous): Vo = (2Vm / π) cosα",
                "3-Φ Full Converter (Continuous): Vo = (3Vml / π) cosα",
                "Buck Chopper: Vo = D · Vs",
                "Boost Chopper: Vo = Vs / (1 - D)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "meas_wattmeter",
            subject = "Measurements",
            title = "Instruments, Wattmeters, Bridges & CT/PT",
            weightagePercent = 8,
            isTechnical = true,
            progressPercent = 0,
            isWeak = false,
            needsRevision = false,
            summary = "PMMC, Moving Iron, Electrodynamometer meters, Two-Wattmeter 3-phase power measurement, Maxwell/Hay/Schering/Wien bridges, CRO Lissajous patterns, and CT/PT errors.",
            keyConceptsSerialized = listOf(
                "PMMC reads average DC value only (linear scale); Moving Iron reads true RMS for both AC & DC (cramped scale, θ ∝ I²).",
                "In Two-Wattmeter method: at cosφ = 0.5 (φ = 60°), one wattmeter reads zero; for cosφ < 0.5, one reads negative.",
                "Schering bridge measures unknown capacitance and dissipation factor (tanδ); Hay bridge measures high-Q coils (Q > 10).",
                "Secondary of a Current Transformer (CT) must NEVER be left open-circuited while primary is energized to prevent dangerous HV saturation."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Two-Wattmeter: tanφ = √3 (W1 - W2) / (W1 + W2)",
                "Shunt Multiplier: Rsh = Rm / (m - 1)",
                "Series Multiplier: Rse = Rm · (m - 1)",
                "Wien Bridge Freq: f = 1 / (2π√(R1 R2 C1 C2))"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ctrl_analog",
            subject = "Control & Electronics",
            title = "Control Systems, Op-Amps & Digital Logic",
            weightagePercent = 8,
            isTechnical = true,
            progressPercent = 0,
            isWeak = false,
            needsRevision = false,
            summary = "Block diagrams, Routh-Hurwitz stability, Root Locus, Bode & Nyquist plots, steady-state error constants, Ideal Op-Amp circuits, K-maps, and Flip-Flops.",
            keyConceptsSerialized = listOf(
                "Adding a pole shifts Root Locus towards RHP (reduces stability); adding a zero pulls Root Locus towards LHP (improves stability).",
                "Type-1 system has zero steady-state error for step input and finite error 1/Kv for ramp input.",
                "Ideal Op-Amp has infinite open-loop gain, infinite input impedance, zero output impedance, and infinite CMRR.",
                "NAND and NOR are universal logic gates; a JK flip-flop eliminates the invalid state of an SR flip-flop."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "2nd Order Damping: T(s) = ωn² / (s² + 2ζωn·s + ωn²)",
                "Peak Overshoot: %Mp = exp(-πζ / √(1 - ζ²)) × 100",
                "Inverting Op-Amp Gain: Av = -Rf / R1",
                "Non-Inverting Op-Amp Gain: Av = 1 + (Rf / R1)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "nontech_aptitude",
            subject = "Aptitude & Reasoning",
            title = "Quantitative Aptitude, Reasoning & General Awareness",
            weightagePercent = 10,
            isTechnical = false,
            progressPercent = 0,
            isWeak = false,
            needsRevision = false,
            summary = "BHEL ST Non-Technical section: Percentages, Ratio & Proportion, Time & Work, Number Series, Syllogisms, Seating Arrangement, Technical English & PSU Current Affairs.",
            keyConceptsSerialized = listOf(
                "Non-technical questions in BHEL ST carry equal +1/-0.25 marking and offer fast accuracy gains.",
                "Master percentage-to-fraction conversions (1/6 = 16.67%, 1/7 = 14.28%, 1/8 = 12.5%) for rapid mental calculation.",
                "Focus on Venn diagram syllogisms, blood relations, coding-decoding, and error spotting in grammar."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Combined Work: 1/T = 1/A + 1/B",
                "Relative Speed (Opposite): v1 + v2",
                "Compound Amount: A = P (1 + r/100)^n"
            ).joinToString("||")
        )
    )

    val questionBank: List<PracticeQuestion> = listOf(
        PracticeQuestion(
            id = "q01",
            topicId = "em_induction",
            subject = "Electrical Machines",
            difficulty = "Core",
            question = "A 4-pole, 50 Hz 3-phase induction motor runs at 1440 rpm under full load. What is the frequency of the rotor induced EMF?",
            options = listOf("1.5 Hz", "2.0 Hz", "2.5 Hz", "4.0 Hz"),
            correctIndex = 1,
            explanation = "Synchronous speed Ns = 120 × 50 / 4 = 1500 rpm. Slip s = (1500 - 1440) / 1500 = 0.04 (4%). Rotor frequency fr = s × f = 0.04 × 50 = 2.0 Hz."
        ),
        PracticeQuestion(
            id = "q02",
            topicId = "em_induction",
            subject = "Electrical Machines",
            difficulty = "Core",
            question = "If the rotor resistance of a 3-phase slip-ring induction motor is doubled while supply voltage and frequency stay constant, how does the maximum torque change?",
            options = listOf(
                "Doubles",
                "Becomes half",
                "Remains unchanged, occurs at double slip",
                "Increases by √2 times"
            ),
            correctIndex = 2,
            explanation = "Maximum torque Tmax = (3 / 2ωs) · (V² / 2X2) is independent of rotor resistance R2. However, slip at maximum torque Sm = R2 / X2 doubles when R2 is doubled."
        ),
        PracticeQuestion(
            id = "q03",
            topicId = "em_induction",
            subject = "Electrical Machines",
            difficulty = "High Yield",
            question = "A star-delta starter used for a 3-phase squirrel-cage induction motor reduces the starting torque to what fraction of direct-on-line (DOL) starting torque?",
            options = listOf("1/√3", "1/2", "1/3", "1/9"),
            correctIndex = 2,
            explanation = "In Star connection, phase voltage is V_L / √3. Since starting torque Tst ∝ V_ph², Tst_star / Tst_delta = (1/√3)² = 1/3."
        ),
        PracticeQuestion(
            id = "q04",
            topicId = "em_transformers",
            subject = "Electrical Machines",
            difficulty = "Core",
            question = "A 100 kVA transformer has core loss of 900 W and full-load copper loss of 1600 W. At what kVA load does maximum efficiency occur?",
            options = listOf("56.25 kVA", "75.0 kVA", "80.0 kVA", "85.0 kVA"),
            correctIndex = 1,
            explanation = "Load at max efficiency = Rated kVA × √(Pi / Pcu_fl) = 100 × √(900 / 1600) = 100 × (3/4) = 75.0 kVA."
        ),
        PracticeQuestion(
            id = "q05",
            topicId = "em_transformers",
            subject = "Electrical Machines",
            difficulty = "High Yield",
            question = "Zero voltage regulation in a practical power transformer can be achieved only when the load power factor is:",
            options = listOf("Unity", "Lagging", "Leading", "Zero lagging"),
            correctIndex = 2,
            explanation = "For a leading power factor, voltage regulation = I(R cosφ - X sinφ)/V, which becomes zero when tanφ = R/X."
        ),
        PracticeQuestion(
            id = "q06",
            topicId = "em_transformers",
            subject = "Electrical Machines",
            difficulty = "Core",
            question = "During the Open-Circuit (OC) test on a transformer, the wattmeter reading primarily represents:",
            options = listOf(
                "Full-load copper loss",
                "Core (iron) loss",
                "Stray load loss",
                "Mechanical friction loss"
            ),
            correctIndex = 1,
            explanation = "At no load, primary current is only 2–5% of rated current, so I0²R1 copper loss is negligible and the wattmeter measures core (hysteresis + eddy current) loss."
        ),
        PracticeQuestion(
            id = "q07",
            topicId = "em_dc_sync",
            subject = "Electrical Machines",
            difficulty = "Core",
            question = "An over-excited synchronous motor running at no load behaves electrically as a:",
            options = listOf(
                "Lagging inductor",
                "Pure resistor",
                "Synchronous condenser supplying leading VARs",
                "Variable frequency drive"
            ),
            correctIndex = 2,
            explanation = "When Ef > Vt (over-excited), a synchronous motor draws leading current from the grid, acting like a capacitor bank (synchronous condenser) for power factor correction."
        ),
        PracticeQuestion(
            id = "q08",
            topicId = "em_dc_sync",
            subject = "Electrical Machines",
            difficulty = "Core",
            question = "For a 6-pole DC generator with simplex wave winding, how many parallel armature paths (A) exist?",
            options = listOf("2", "3", "6", "12"),
            correctIndex = 0,
            explanation = "In a simplex wave winding, the number of parallel paths is always A = 2 regardless of the number of poles."
        ),
        PracticeQuestion(
            id = "q09",
            topicId = "em_dc_sync",
            subject = "Electrical Machines",
            difficulty = "Moderate",
            question = "To completely eliminate the 5th harmonic from the generated EMF of a 3-phase alternator, the short-pitch chording angle should be:",
            options = listOf("18°", "30°", "36°", "60°"),
            correctIndex = 2,
            explanation = "For nth harmonic elimination, cos(nα/2) = 0 ⇒ nα/2 = 90° ⇒ α = 180° / n = 180° / 5 = 36°."
        ),
        PracticeQuestion(
            id = "q10",
            topicId = "ps_transmission",
            subject = "Power Systems",
            difficulty = "High Yield",
            question = "The Ferranti effect in a long lightly loaded transmission line is primarily caused by:",
            options = listOf(
                "Series resistance drop",
                "Charging current flowing through line series inductance",
                "Corona discharge losses",
                "Skin effect at power frequency"
            ),
            correctIndex = 1,
            explanation = "Leading capacitive charging current flows through the line's series inductance, producing a voltage rise along the line so Vr > Vs."
        ),
        PracticeQuestion(
            id = "q11",
            topicId = "ps_transmission",
            subject = "Power Systems",
            difficulty = "Core",
            question = "A 400 kV lossless transmission line has a surge impedance Zc = 400 Ω. What is its Surge Impedance Loading (SIL)?",
            options = listOf("100 MW", "200 MW", "400 MW", "800 MW"),
            correctIndex = 2,
            explanation = "SIL = V_LL² / Zc = (400 kV)² / 400 Ω = 160,000 / 400 = 400 MW."
        ),
        PracticeQuestion(
            id = "q12",
            topicId = "ps_transmission",
            subject = "Power Systems",
            difficulty = "Moderate",
            question = "For a symmetrical, reciprocal two-port transmission line network, which identity among ABCD constants always holds?",
            options = listOf(
                "AD + BC = 1 and A = B",
                "AD - BC = 1 and A = D",
                "AB - CD = 1 and B = C",
                "AD - BC = 0 and A = D"
            ),
            correctIndex = 1,
            explanation = "Reciprocity requires AD - BC = 1, and symmetry of a uniform transmission line yields A = D."
        ),
        PracticeQuestion(
            id = "q13",
            topicId = "ps_transmission",
            subject = "Power Systems",
            difficulty = "Core",
            question = "If the span length of an overhead transmission line is doubled while conductor weight and tension remain unchanged, the sag becomes:",
            options = listOf("Half", "Double", "Four times", "Eight times"),
            correctIndex = 2,
            explanation = "Sag S = wL² / (8T). Since sag is proportional to L², doubling span L increases sag by 2² = 4 times."
        ),
        PracticeQuestion(
            id = "q14",
            topicId = "ps_faults",
            subject = "Power Systems",
            difficulty = "High Yield",
            question = "During a single line-to-ground (LG) fault on a power system, how are the positive, negative, and zero-sequence networks connected?",
            options = listOf(
                "All three in parallel",
                "All three in series",
                "Positive and negative in parallel, zero open",
                "Positive and zero in parallel"
            ),
            correctIndex = 1,
            explanation = "For an LG fault on phase a, Ia1 = Ia2 = Ia0 = Ia/3 and Va1 + Va2 + Va0 = 0, meaning all three sequence networks are connected in series."
        ),
        PracticeQuestion(
            id = "q15",
            topicId = "ps_faults",
            subject = "Power Systems",
            difficulty = "Core",
            question = "Which distance relay is inherently directional and best suited for protecting long EHV transmission lines against power swings?",
            options = listOf(
                "Reactance relay",
                "Plain impedance relay",
                "Mho (admittance) relay",
                "Overcurrent IDMT relay"
            ),
            correctIndex = 2,
            explanation = "The Mho relay characteristic passes through the origin on the R-X plane, making it inherently directional with minimum area enclosed against power swings."
        ),
        PracticeQuestion(
            id = "q16",
            topicId = "ps_faults",
            subject = "Power Systems",
            difficulty = "Core",
            question = "A Buchholz relay is installed on an oil-immersed power transformer between:",
            options = listOf(
                "HV bushing and neutral grounding",
                "Main tank and conservator tank",
                "Radiator fins and breather",
                "Tap changer and LV busbar"
            ),
            correctIndex = 1,
            explanation = "Buchholz relay sits in the connecting pipe between the main tank and conservator to detect gas accumulation from incipient internal faults and oil surges."
        ),
        PracticeQuestion(
            id = "q17",
            topicId = "ps_faults",
            subject = "Power Systems",
            difficulty = "Moderate",
            question = "If the symmetrical breaking capacity of a circuit breaker is 40 kA (rms), its peak making current capacity is approximately:",
            options = listOf("40 kA", "56.6 kA", "80 kA", "102 kA"),
            correctIndex = 3,
            explanation = "Making capacity = 2.55 × Symmetrical breaking current = 2.55 × 40 kA = 102 kA peak."
        ),
        PracticeQuestion(
            id = "q18",
            topicId = "ct_theorems",
            subject = "Circuit Theory",
            difficulty = "Core",
            question = "A series RLC circuit has R = 10 Ω, L = 100 mH, and C = 10 μF. What is the resonant angular frequency ω0?",
            options = listOf("100 rad/s", "500 rad/s", "1000 rad/s", "2000 rad/s"),
            correctIndex = 2,
            explanation = "ω0 = 1 / √(LC) = 1 / √(0.1 × 10×10⁻⁶) = 1 / √(10⁻⁶) = 1000 rad/s."
        ),
        PracticeQuestion(
            id = "q19",
            topicId = "ct_theorems",
            subject = "Circuit Theory",
            difficulty = "Core",
            question = "For a DC network with Thevenin voltage Vth = 24 V and Rth = 6 Ω, what is the maximum power that can be transferred to a variable load RL?",
            options = listOf("12 W", "24 W", "48 W", "96 W"),
            correctIndex = 1,
            explanation = "Maximum power occurs when RL = Rth = 6 Ω. Pmax = Vth² / (4 Rth) = 24² / (4 × 6) = 576 / 24 = 24 W."
        ),
        PracticeQuestion(
            id = "q20",
            topicId = "ct_theorems",
            subject = "Circuit Theory",
            difficulty = "Moderate",
            question = "In a series RC circuit with R = 20 kΩ and C = 50 μF connected to a DC step source, what is the circuit time constant τ?",
            options = listOf("0.1 s", "0.5 s", "1.0 s", "2.0 s"),
            correctIndex = 2,
            explanation = "Time constant τ = R × C = (20 × 10³) × (50 × 10⁻⁶) = 1.0 second."
        ),
        PracticeQuestion(
            id = "q21",
            topicId = "ct_theorems",
            subject = "Circuit Theory",
            difficulty = "Core",
            question = "At series resonance in an RLC circuit, the overall impedance of the circuit is:",
            options = listOf(
                "Maximum and purely inductive",
                "Minimum and equal to R",
                "Infinite",
                "Zero"
            ),
            correctIndex = 1,
            explanation = "At resonance XL = XC, so the reactive components cancel out leaving Z = R, the minimum possible impedance."
        ),
        PracticeQuestion(
            id = "q22",
            topicId = "pe_rectifiers",
            subject = "Power Electronics",
            difficulty = "High Yield",
            question = "A single-phase fully controlled bridge converter feeds a highly inductive load (continuous current) from a 230 V, 50 Hz source at firing angle α = 60°. What is the average DC output voltage?",
            options = listOf("103.5 V", "155.3 V", "207.1 V", "310.6 V"),
            correctIndex = 0,
            explanation = "Vm = 230√2 = 325.27 V. Vo = (2Vm / π) cosα = (2 × 325.27 / π) × cos(60°) = 207.07 × 0.5 ≈ 103.5 V."
        ),
        PracticeQuestion(
            id = "q23",
            topicId = "pe_rectifiers",
            subject = "Power Electronics",
            difficulty = "Core",
            question = "An RC snubber network connected in parallel across a Silicon Controlled Rectifier (SCR) protects it against:",
            options = listOf(
                "High di/dt during turn-on",
                "False triggering due to high dv/dt",
                "Steady-state overcurrent",
                "Gate reverse breakdown"
            ),
            correctIndex = 1,
            explanation = "A parallel RC snubber limits the rate of rise of forward anode-to-cathode voltage (dv/dt), preventing false turn-on via junction capacitance."
        ),
        PracticeQuestion(
            id = "q24",
            topicId = "pe_rectifiers",
            subject = "Power Electronics",
            difficulty = "Core",
            question = "A step-up (Boost) DC-DC chopper operates from a 48 V DC source with a duty ratio D = 0.6 in continuous conduction mode. What is the ideal output voltage?",
            options = listOf("28.8 V", "80 V", "120 V", "144 V"),
            correctIndex = 2,
            explanation = "For an ideal Boost converter, Vo = Vs / (1 - D) = 48 / (1 - 0.6) = 48 / 0.4 = 120 V."
        ),
        PracticeQuestion(
            id = "q25",
            topicId = "pe_rectifiers",
            subject = "Power Electronics",
            difficulty = "Moderate",
            question = "In a Silicon Controlled Rectifier (SCR), how does Latching Current (IL) compare with Holding Current (IH)?",
            options = listOf(
                "IL is strictly greater than IH",
                "IH is strictly greater than IL",
                "IL is always equal to IH",
                "IL is associated with turn-off"
            ),
            correctIndex = 0,
            explanation = "Latching current (minimum anode current to maintain conduction right after gate removal) is always greater than holding current (typically 2 to 3 times IH)."
        ),
        PracticeQuestion(
            id = "q26",
            topicId = "meas_wattmeter",
            subject = "Measurements",
            difficulty = "High Yield",
            question = "In the two-wattmeter method of measuring balanced 3-phase power, W1 = 1200 W and W2 = 0 W. What is the load power factor?",
            options = listOf("0.0", "0.5", "0.866", "1.0"),
            correctIndex = 1,
            explanation = "tanφ = √3(W1 - W2)/(W1 + W2) = √3(1200)/(1200) = √3 ⇒ φ = 60° ⇒ cosφ = cos(60°) = 0.5."
        ),
        PracticeQuestion(
            id = "q27",
            topicId = "meas_wattmeter",
            subject = "Measurements",
            difficulty = "Core",
            question = "Why must the secondary winding of a Current Transformer (CT) never be left open while primary current flows?",
            options = listOf(
                "Primary current drops to zero",
                "Severe core saturation induces dangerously high voltage across secondary",
                "Power factor becomes unity",
                "Burden impedance drops to zero"
            ),
            correctIndex = 1,
            explanation = "Without secondary demagnetizing MMF, the entire primary current becomes magnetizing current, driving the core into deep saturation and producing hazardous peak voltages."
        ),
        PracticeQuestion(
            id = "q28",
            topicId = "meas_wattmeter",
            subject = "Measurements",
            difficulty = "Core",
            question = "Which AC bridge is specifically designed to measure unknown capacitance and dielectric dissipation factor (tanδ)?",
            options = listOf("Maxwell Bridge", "Hay Bridge", "Schering Bridge", "Kelvin Double Bridge"),
            correctIndex = 2,
            explanation = "The Schering bridge is the standard bridge for high-voltage capacitance, relative permittivity, and insulation power factor / dissipation factor measurements."
        ),
        PracticeQuestion(
            id = "q29",
            topicId = "meas_wattmeter",
            subject = "Measurements",
            difficulty = "Core",
            question = "A PMMC ammeter is connected in series with a pure 50 Hz sinusoidal AC source. What value will the meter indicate?",
            options = listOf("RMS value", "Peak value", "Average of positive half-cycle", "Zero"),
            correctIndex = 3,
            explanation = "A PMMC instrument responds to average torque; because the average of a symmetric AC waveform over a full cycle is zero, the pointer vibrates around zero."
        ),
        PracticeQuestion(
            id = "q30",
            topicId = "ctrl_analog",
            subject = "Control & Electronics",
            difficulty = "Core",
            question = "A unity feedback control system has open-loop transfer function G(s) = 20 / [s(s + 4)]. What is its velocity error constant Kv?",
            options = listOf("2", "4", "5", "20"),
            correctIndex = 2,
            explanation = "Kv = lim(s→0) s·G(s) = lim(s→0) 20 / (s + 4) = 20 / 4 = 5."
        ),
        PracticeQuestion(
            id = "q31",
            topicId = "ctrl_analog",
            subject = "Control & Electronics",
            difficulty = "Core",
            question = "An ideal inverting Op-Amp has input resistor R1 = 10 kΩ and feedback resistor Rf = 100 kΩ. For a 0.5 V DC input, the output voltage is:",
            options = listOf("+5.0 V", "-5.0 V", "+5.5 V", "-5.5 V"),
            correctIndex = 1,
            explanation = "Inverting gain Av = -Rf / R1 = -100 kΩ / 10 kΩ = -10. Thus Vout = -10 × 0.5 V = -5.0 V."
        ),
        PracticeQuestion(
            id = "q32",
            topicId = "ctrl_analog",
            subject = "Control & Electronics",
            difficulty = "Moderate",
            question = "For a standard 2nd-order underdamped control system with damping ratio ζ = 0, the poles lie on the:",
            options = listOf(
                "Negative real axis",
                "Positive real axis",
                "Imaginary (jω) axis",
                "Left half complex plane"
            ),
            correctIndex = 2,
            explanation = "When ζ = 0, s = ±jωn; the closed-loop poles lie purely on the imaginary axis, yielding sustained undamped oscillations."
        ),
        PracticeQuestion(
            id = "q33",
            topicId = "nontech_aptitude",
            subject = "Aptitude & Reasoning",
            difficulty = "Core",
            question = "Two engineers A and B can complete a switchgear commissioning checklist in 12 hours and 18 hours respectively. Working together, how long will they take?",
            options = listOf("6.5 hours", "7.2 hours", "7.5 hours", "8.0 hours"),
            correctIndex = 1,
            explanation = "Combined rate = 1/12 + 1/18 = (3 + 2)/36 = 5/36 work/hour. Total time = 36 / 5 = 7.2 hours."
        ),
        PracticeQuestion(
            id = "q34",
            topicId = "nontech_aptitude",
            subject = "Aptitude & Reasoning",
            difficulty = "Core",
            question = "Find the next term in the numerical sequence: 7, 15, 31, 63, 127, ?",
            options = listOf("245", "253", "255", "259"),
            correctIndex = 2,
            explanation = "Each term follows (2 × previous + 1): 7×2+1=15, 15×2+1=31, 31×2+1=63, 63×2+1=127, 127×2+1 = 255."
        ),
        PracticeQuestion(
            id = "q35",
            topicId = "nontech_aptitude",
            subject = "Aptitude & Reasoning",
            difficulty = "Core",
            question = "If the efficiency of a plant unit rises from 80% to 88%, what is the percentage increase in efficiency?",
            options = listOf("8%", "9.09%", "10%", "11.1%"),
            correctIndex = 2,
            explanation = "Percentage increase = ((88 - 80) / 80) × 100 = (8 / 80) × 100 = 10%."
        )
    )

    val mockTestBlueprints: List<MockTestBlueprint> = listOf(
        MockTestBlueprint(
            id = "daily_sprint",
            title = "Daily Technical Sprint",
            subtitle = "High-yield Electrical Machines, Power Systems & Measurements",
            questionCount = 12,
            durationMinutes = 12,
            positiveMark = 1.0f,
            negativeMark = 0.25f,
            subjectsFilter = setOf("Electrical Machines", "Power Systems", "Measurements")
        ),
        MockTestBlueprint(
            id = "sectional_core",
            title = "Core Electrical Sectional Mock",
            subtitle = "All 6 Technical Engineering Disciplines (+1 / -0.25)",
            questionCount = 24,
            durationMinutes = 25,
            positiveMark = 1.0f,
            negativeMark = 0.25f,
            subjectsFilter = setOf(
                "Electrical Machines",
                "Power Systems",
                "Circuit Theory",
                "Power Electronics",
                "Measurements",
                "Control & Electronics"
            )
        ),
        MockTestBlueprint(
            id = "full_bhel_pattern",
            title = "BHEL ST 2027 Full Pattern Simulator",
            subtitle = "Complete Technical + Aptitude CBT Simulation (+1 / -0.25)",
            questionCount = 35,
            durationMinutes = 35,
            positiveMark = 1.0f,
            negativeMark = 0.25f,
            subjectsFilter = null
        )
    )
}
