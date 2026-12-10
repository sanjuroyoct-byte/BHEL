package com.example.data.seed

import com.example.data.model.BhelSubjects
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity

object OfficialSyllabusSeed {

    private fun buildSubtopics(
        topicId: String,
        subject: String,
        titles: List<String>,
        revisionDueIndices: Set<Int> = emptySet(),
        weakIndices: Set<Int> = emptySet()
    ): List<SyllabusSubtopicEntity> = titles.mapIndexed { idx, title ->
        SyllabusSubtopicEntity(
            id = "${topicId}_sub_${idx + 1}",
            topicId = topicId,
            subject = subject,
            sortOrder = idx + 1,
            title = title,
            isCompleted = false,
            needsRevision = idx in revisionDueIndices,
            isWeak = idx in weakIndices
        )
    }

    val officialTopics: List<SyllabusTopicEntity> = listOf(
        // ==================== 1. ELECTRICAL ENGINEERING (11 Exact Topics) ====================
        SyllabusTopicEntity(
            id = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 1,
            title = "Basic Electrical Engineering",
            questionWeightLabel = "Core Tech · Topic 1",
            weightagePercent = 10,
            isTechnical = true,
            summary = "Basic terminology and their concept, D.C. circuits, Batteries, Capacitors, Electromagnetism, Electromagnetic induction, A.C. circuits, Transients and Harmonic & Polyphase circuits.",
            keyConceptsSerialized = listOf(
                "Ohm's Law, KCL/KVL, Thevenin/Norton/Superposition & Maximum Power Transfer in D.C. circuits.",
                "Lead-acid and alkaline batteries: charging, Ampere-hour efficiency, and grouping of cells.",
                "Faraday's laws of electromagnetic induction, Lenz's law, self & mutual inductance, and magnetic hysteresis.",
                "Single-phase A.C. phasors, RLC resonance, RL/RC transients, harmonics, and balanced 3-phase Star/Delta systems."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Energy in Capacitor: E = ½ C V²  |  Inductor: E = ½ L I²",
                "Series Resonance: fr = 1 / (2π√(LC)),  Q = (1/R)√(L/C)",
                "3-Phase Power: P = √3 · VL · IL · cosφ",
                "RC Time Constant: τ = R·C  |  RL Time Constant: τ = L/R"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ee_02_materials",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 2,
            title = "Engineering Materials",
            questionWeightLabel = "Core Tech · Topic 2",
            weightagePercent = 7,
            isTechnical = true,
            summary = "Classification of materials into conducting, semiconducting and insulating materials, Conducting Materials, Insulating materials, Magnetic materials, Semiconductor materials & Special purpose materials.",
            keyConceptsSerialized = listOf(
                "Conducting materials: Copper, Aluminium, ACSR, Tungsten, Manganin, Constantan, Nichrome and temperature coefficient of resistance.",
                "Insulating classes (Y, A, E, B, F, H, C), dielectric strength, permittivity, breakdown and transformer oil properties.",
                "Magnetic materials: Diamagnetic, Paramagnetic, Ferromagnetic, CRGO silicon steel, Ferrites, B-H curve and Curie temperature.",
                "Semiconductors (Si, Ge, GaAs) and special purpose materials: Fuse elements, thermocouples, superconductors and bimetallic strips."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Resistance vs Temp: Rt = R0 (1 + α0 · ΔT)",
                "Insulation Class Temps: Y(90°C), A(105°C), E(120°C), B(130°C), F(155°C), H(180°C), C(>180°C)",
                "Hysteresis Loss: Wh = η · Bmax^1.6 · f · V"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ee_03_electronics",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 3,
            title = "Electronics",
            questionWeightLabel = "Core Tech · Topic 3",
            weightagePercent = 9,
            isTechnical = true,
            summary = "Semiconductor diode, Bipolar Junction transistor, Single stage transistor amplifier, FET MOSFET & CMOS, Multi Stage & Power amplifier, Feedback amplifiers, Regulated power supply & Oscillator, Digital electronics, Operational amplifiers, Microprocessors, Communication engg. & Integrated Circuits.",
            keyConceptsSerialized = listOf(
                "PN junction diode, Zener voltage regulation, BJT configurations (CE, CB, CC) and Q-point thermal stability.",
                "JFET, MOSFET & CMOS logic characteristics; multistage coupling and Class A/B/AB/C power amplifiers.",
                "Negative feedback effects on gain/bandwidth/impedance and Barkhausen criterion (|Aβ| = 1, ∠0°) for oscillators.",
                "Boolean algebra, universal NAND/NOR gates, flip-flops, ideal Op-Amp circuits, AM/FM modulation and linear/digital ICs."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "BJT Current Gain: β = α / (1 - α),  IC = β·IB + (1+β)·ICBO",
                "Feedback Gain: Af = A / (1 + Aβ)",
                "Inverting Op-Amp: Av = -Rf/R1  |  Non-Inverting: Av = 1 + Rf/R1",
                "AM Total Power: Pt = Pc (1 + ma² / 2)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ee_04_instruments",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 4,
            title = "Electrical Instruments and Measurements",
            questionWeightLabel = "Core Tech · Topic 4",
            weightagePercent = 10,
            isTechnical = true,
            summary = "Instruments used to read general electrical quantities, Measurements & errors, Ammeters and voltmeters, Wattmeter and maximum demand indicator, Energy meter, Miscellaneous measuring instruments, Electronic instruments, Measurement of inductance and capacitance, Elements of process instrumentation, Control system components, Instrument transformer, Transducer.",
            keyConceptsSerialized = listOf(
                "PMMC (DC average, linear scale), Moving Iron (AC/DC RMS, square-law scale), Electrodynamometer wattmeters & Two-Wattmeter method.",
                "Single-phase induction energy meter creeping/braking adjustments, maximum demand indicators, Megger, Earth tester and CRO.",
                "AC/DC Bridges: Wheatstone, Kelvin Double (low R), Maxwell & Hay (L), Schering (C & tanδ), Wien (frequency).",
                "CT (never open-circuit secondary) & PT ratio/phase angle errors, LVDT, strain gauges, RTDs, thermocouples and control components."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Two-Wattmeter PF: tanφ = √3 (W1 - W2) / (W1 + W2)",
                "Ammeter Shunt: Rsh = Rm / (m - 1)  |  Voltmeter Mult: Rse = Rm(m - 1)",
                "Wien Bridge Freq: f = 1 / (2π√(R1 R2 C1 C2))",
                "Gauge Factor: Gf = (ΔR/R) / (ΔL/L)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ee_05_machines",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 5,
            title = "Electrical Machines",
            questionWeightLabel = "Core Tech · Topic 5",
            weightagePercent = 14,
            isTechnical = true,
            isWeak = true,
            needsRevision = true,
            summary = "Classification of electrical machines, motor & generator, D.C. machines, Transformer & A.C. Generator, Synchronous Machines, Three Phase Induction Motor, F.H.P. Motor, Electric Drive, Converting Apparatus, Control components & industrial control circuits, Troubleshooting, PLC, Electromagnetic Controllers, Refrigeration & Air Conditioning.",
            keyConceptsSerialized = listOf(
                "Transformers: EMF equation, OC/SC tests, max efficiency (Pi = x²Pcu), voltage regulation, parallel operation & vector groups.",
                "3-Phase Induction Motor: Rotating field, slip-torque curve, Star-Delta/DOL starting, crawling/cogging and FHP single-phase motors.",
                "DC Machines (Lap A=P, Wave A=2, armature reaction, speed control) and Synchronous Machines (V-curves, power angle, damper winding).",
                "Industrial AC/DC control circuits, electromagnetic contactors/relays, PLC ladder basics, electric drives and RAC electrical circuits."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Transformer EMF: E = 4.44 · f · N · Φm",
                "Sync Speed: Ns = 120f / P  |  Slip: s = (Ns - Nr) / Ns,  fr = s·f",
                "Induction Power Ratio: Pg : Pcu : Pm = 1 : s : (1 - s)",
                "DC Armature EMF: Eg = (Φ · Z · N / 60) · (P / A)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ee_06_design",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 6,
            title = "Electrical Design",
            questionWeightLabel = "Core Tech · Topic 6",
            weightagePercent = 7,
            isTechnical = true,
            summary = "Electrical symbols and diagrams, Wiring materials and accessories, Light and fan circuits, Alarm circuits, Internal wiring, Assembly drawings, Electrical design, Armature winding of D.C. m/cs.",
            keyConceptsSerialized = listOf(
                "Standard BIS/IEC electrical symbols, single-line diagrams, schematic vs wiring diagrams and assembly drawings.",
                "Wiring systems (cleat, casing-capping, batten, conduit), MCB/MCCB/ELCB selection, earthing and IE Rules clearances.",
                "Lighting/fan sub-circuit load limits (max 800 W or 10 points per sub-circuit), staircase two-way switching and alarm bell circuits.",
                "DC armature winding design: pole pitch, back pitch (Yb), front pitch (Yf), commutator pitch (Yc), simplex/duplex lap & wave windings."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Lighting Sub-Circuit Limit: ≤ 800 W or ≤ 10 Points",
                "Power Sub-Circuit Limit: ≤ 3000 W or ≤ 2 Outlets",
                "Wave Winding Commutator Pitch: Yc = (2C ± 2) / P"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ee_07_power_plant",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 7,
            title = "Power Plant Engineering",
            questionWeightLabel = "Core Tech · Topic 7",
            weightagePercent = 9,
            isTechnical = true,
            summary = "Thermal stations, Hydroelectric plants, Nuclear power plants, Diesel power plants, Gas turbine plants, Combined working of power plants, Non-Conventional Source of Energy.",
            keyConceptsSerialized = listOf(
                "Thermal stations (Rankine cycle): boiler, economizer, superheater, air preheater, condenser, ESP and cooling towers.",
                "Hydroelectric plants: Pelton (high head), Francis (medium head), Kaplan (low head) turbines, penstock & surge tank.",
                "Nuclear plants (PWR, BWR, FBR): uranium fuel, moderator (D2O/graphite), control rods (cadmium/boron) and biological shield.",
                "Base-load vs peak-load combined operation, load factor, diversity factor, plant capacity factor and solar/wind/biomass renewables."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Hydro Power: P = 9.81 · η · Q · H  (kW)",
                "Load Factor = Average Load / Maximum Demand",
                "Diversity Factor = Sum of Individual Max Demands / Simultaneous Max Demand (> 1)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ee_08_trans_dist",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 8,
            title = "Transmission and Distribution",
            questionWeightLabel = "Core Tech · Topic 8",
            weightagePercent = 12,
            isTechnical = true,
            isWeak = true,
            needsRevision = true,
            summary = "Electrical design of lines, Constructional features, Economic principle of transmission, Mechanical design, Distribution systems, Power factor improvement, Underground cables, Carrier communication, Faults, Switch gear, Protective schemes, Protection against over voltages, Different types of substations.",
            keyConceptsSerialized = listOf(
                "Line ABCD constants, Ferranti effect, Skin & Proximity effects, Kelvin's law for economic conductor size, Sag & String efficiency.",
                "Radial vs Ring-main distribution, power factor improvement using capacitor banks/synchronous condensers, and XLPE/armoured cables.",
                "Symmetrical & unsymmetrical faults (LG, LL, LLG, 3-phase), SF6/Vacuum/Air-blast CBs, Buchholz, Differential & Mho relays.",
                "PLCC (Power Line Carrier Communication), lightning arresters, surge absorbers, and Indoor/Outdoor/GIS substation busbar schemes."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Reciprocal & Symmetrical Line: AD - BC = 1,  A = D",
                "SIL = V_LL² / Zc  |  Sag: S = wL² / (8T)",
                "LG Fault Current: If = 3Ea / (Z1 + Z2 + Z0 + 3Zf)",
                "CB Making Capacity = 2.55 × Symmetrical Breaking Current"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ee_09_power_elec",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 9,
            title = "Power Electronics",
            questionWeightLabel = "Core Tech · Topic 9",
            weightagePercent = 10,
            isTechnical = true,
            isWeak = true,
            needsRevision = true,
            summary = "Introduction to Power Electronics, Power Semiconductor Diodes, Thyristors, Power Transistors, Controlled Rectifiers, A.C. Voltage Controllers, Choppers, Inverter, Power Supplies, High power switching devices, Thyristor operation & applications, Thyristor control of electric machines, PLC, Servo mechanism.",
            keyConceptsSerialized = listOf(
                "Power diodes, SCR/TRIAC/DIAC/GTO, Power BJT/MOSFET/IGBT switching characteristics, latching vs holding current and snubber protection.",
                "Single-phase and 3-phase controlled rectifiers, freewheeling diode role, AC voltage controllers and cycloconverters.",
                "DC-DC Buck/Boost choppers, Voltage/Current source inverters, PWM harmonics control and SMPS/UPS power supplies.",
                "Thyristor Ward-Leonard / VFD motor speed control, industrial PLC interfacing and closed-loop AC/DC servomechanisms."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "1-Φ Full Converter (Continuous): Vo = (2Vm / π) cosα",
                "3-Φ Full Converter (Continuous): Vo = (3Vml / π) cosα",
                "Buck Chopper: Vo = D · Vs  |  Boost Chopper: Vo = Vs / (1 - D)",
                "SCR Protection: RC Snubber (dv/dt)  |  Series L (di/dt)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ee_10_traction",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 10,
            title = "Electric Traction",
            questionWeightLabel = "Core Tech · Topic 10",
            weightagePercent = 6,
            isTechnical = true,
            summary = "Electric traction drives, Power supply for traction, Mechanics of traction, Rectification equipment, Overhead equipment, Track circuit, Supervisory remote control, Rail and return path.",
            keyConceptsSerialized = listOf(
                "25 kV single-phase 50 Hz AC Indian Railways traction system vs 1500 V/750 V DC metro traction systems.",
                "Traction motors: DC series motor (high starting torque) and modern 3-phase VVVF induction motor drives; regenerative & rheostatic braking.",
                "Speed-time curves (urban, suburban, main line), tractive effort, specific energy consumption and adhesive weight.",
                "OHE catenary & pantograph, traction substations, DC/AC track circuits for signalling, SCADA supervisory remote control and return rail bonding."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Tractive Effort: Ft = 277.8·Me·α + 98.1·M·G + M·r  (Newtons)",
                "Indian Railway Standard OHE: 25 kV, 1-Φ, 50 Hz AC",
                "DC Series Motor Starting Torque: T ∝ Ia²"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "ee_11_microprocessors",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            topicNumber = 11,
            title = "Microprocessors Development System",
            questionWeightLabel = "Core Tech · Topic 11",
            weightagePercent = 6,
            isTechnical = true,
            needsRevision = true,
            summary = "Introduction to Microprocessor based system, Structure of 8085 Microprocessor, I/O Operating (8085 Microcomputer), I/O Devices (8085 Microprocessor), Microprocessor Application, Other Microprocessor & Micro controller, Microprocessor Systems, Testing & Debugging the Microprocessor based system.",
            keyConceptsSerialized = listOf(
                "8085 architecture: 8-bit data bus, 16-bit address bus (64 KB memory), ALU, Accumulator, 5 Flags (S, Z, AC, P, CY), PC & SP.",
                "8085 interrupts priority: TRAP (non-maskable, 0024H) > RST 7.5 > RST 6.5 > RST 5.5 > INTR.",
                "Memory-mapped I/O vs I/O-mapped I/O, interfacing chips (8255 PPI, 8253/8254 Timer, 8251 USART, 8259 PIC, 8257 DMA).",
                "8086 microprocessor & 8051 microcontroller overview, industrial automation applications and logic analyzer/ICE debugging."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "8085 Addressable Memory: 2¹⁶ = 65,536 Bytes (64 KB)",
                "8085 Interrupt Vector: RST n = n × 8 (in Hex)",
                "Flag Register Bits: [S | Z | X | AC | X | P | X | CY]"
            ).joinToString("||")
        ),

        // ==================== 2. REASONING – 20 QUESTIONS (7 Exact Topics from PDF) ====================
        SyllabusTopicEntity(
            id = "reas_01_venn",
            subject = BhelSubjects.REASONING,
            topicNumber = 1,
            title = "Venn Diagrams",
            questionWeightLabel = "04 Questions",
            weightagePercent = 20,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 04 Questions on Venn Diagrams — logical set relationships, overlapping regions, and visual classification.",
            keyConceptsSerialized = listOf(
                "Identify universal inclusion (All A are B), partial overlap (Some A are B), and disjoint sets (No A is B).",
                "Solve multi-shape geometric Venn puzzles asking for counts satisfying 'only X and Y but not Z'."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "n(A ∪ B) = n(A) + n(B) - n(A ∩ B)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "reas_02_analogies",
            subject = BhelSubjects.REASONING,
            topicNumber = 2,
            title = "Similar Pairs / Analogies",
            questionWeightLabel = "04 Questions",
            weightagePercent = 20,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 04 Questions on Similar Pairs / Analogies — word relationships, letter shifts, and number pair patterns.",
            keyConceptsSerialized = listOf(
                "Common relationships: Instrument–Quantity, Cause–Effect, Worker–Tool, Country–Capital, Synonym/Antonym.",
                "For letter/number analogies, check alphabet position shifts (EJOTY: 5-10-15-20-25), squares, cubes, and prime gaps."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Alphabet Anchor: E(5) · J(10) · O(15) · T(20) · Y(25)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "reas_03_di",
            subject = BhelSubjects.REASONING,
            topicNumber = 3,
            title = "Data Interpretation",
            questionWeightLabel = "04 Questions",
            weightagePercent = 20,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 04 Questions on Data Interpretation — tables, bar charts, pie charts, and line graphs.",
            keyConceptsSerialized = listOf(
                "Read axis units and legend scales first before computing percentages or ratios.",
                "Use percentage approximation and fraction equivalents (1/8 = 12.5%, 1/6 = 16.67%) to save exam time."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "% Change = [(New - Old) / Old] × 100",
                "Pie Chart Central Angle: θ = (% Share / 100) × 360°"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "reas_04_passage_tf",
            subject = BhelSubjects.REASONING,
            topicNumber = 4,
            title = "Passage – True/False statements / analogies",
            questionWeightLabel = "02 Questions",
            weightagePercent = 10,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 02 Questions on Passage – True/False statements / analogies.",
            keyConceptsSerialized = listOf(
                "Base True/False judgements strictly on facts stated in the passage—never import outside assumptions.",
                "Watch extreme qualifiers like 'always', 'never', 'only', and 'all'."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Rule: Must follow directly from given text without external assumptions"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "reas_05_logical",
            subject = BhelSubjects.REASONING,
            topicNumber = 5,
            title = "Logical Reasoning",
            questionWeightLabel = "02 Questions",
            weightagePercent = 10,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 02 Questions on Logical Reasoning — syllogisms, statements & conclusions, blood relations, and seating.",
            keyConceptsSerialized = listOf(
                "Draw clean family trees for blood relations and compass grids for direction sense.",
                "Verify conclusions against all possible minimal Venn diagrams."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Pythagoras for Shortest Distance: d = √(Δx² + Δy²)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "reas_06_basic_maths",
            subject = BhelSubjects.REASONING,
            topicNumber = 6,
            title = "Basic Maths / Aptitude",
            questionWeightLabel = "02 Questions",
            weightagePercent = 10,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 02 Questions on Basic Maths / Aptitude — Time & Work, Ratio, Speed-Distance, Averages, and Profit & Loss.",
            keyConceptsSerialized = listOf(
                "Use LCM method for Time & Work and Pipe-Cistern problems.",
                "Convert km/h to m/s by multiplying by 5/18."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Work Together: 1/T = 1/A + 1/B",
                "Speed Conversion: 1 km/h = 5/18 m/s"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "reas_07_numbers",
            subject = BhelSubjects.REASONING,
            topicNumber = 7,
            title = "Integers / Percentages / Prime Numbers etc.",
            questionWeightLabel = "02 Questions",
            weightagePercent = 10,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 02 Questions on Integers / Percentages / Prime Numbers etc.",
            keyConceptsSerialized = listOf(
                "Memorize primes up to 100 (25 primes total; 2 is the only even prime) and divisibility rules (3, 4, 8, 9, 11).",
                "Master successive percentage change and LCM × HCF = Product of two numbers."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Successive % Change: a + b + (ab / 100)",
                "LCM(a,b) × HCF(a,b) = a × b"
            ).joinToString("||")
        ),

        // ==================== 3. ENGLISH – 20 QUESTIONS (5 Exact Topics from PDF) ====================
        SyllabusTopicEntity(
            id = "eng_01_vocab",
            subject = BhelSubjects.ENGLISH,
            topicNumber = 1,
            title = "Closest Meaning Words / Synonyms / Antonyms",
            questionWeightLabel = "04 Questions",
            weightagePercent = 20,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 04 Questions on closest meaning words / Synonyms / Antonyms.",
            keyConceptsSerialized = listOf(
                "Use root words, prefixes (un-, dis-, mal-, bene-) and contextual polarity to eliminate distractors.",
                "Check carefully whether the question asks for Synonym (closest meaning) or Antonym (opposite)."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Strategy: Identify Part of Speech + Positive/Negative Connotation first"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "eng_02_rc",
            subject = BhelSubjects.ENGLISH,
            topicNumber = 2,
            title = "Reading Comprehension / Small Passages",
            questionWeightLabel = "04 Questions",
            weightagePercent = 20,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 04 Questions on Reading Comprehension / Small Passages.",
            keyConceptsSerialized = listOf(
                "Skim the questions first to locate anchor keywords in the passage.",
                "Verify title/main idea choices cover the entire passage rather than one minor detail."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Approach: Questions Preview → Anchor Scan → Direct Evidence Check"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "eng_03_rearrangement",
            subject = BhelSubjects.ENGLISH,
            topicNumber = 3,
            title = "Sentence Re-arrangement",
            questionWeightLabel = "04 Questions",
            weightagePercent = 20,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 04 Questions on sentence re-arrangement (para-jumbles & sentence ordering).",
            keyConceptsSerialized = listOf(
                "Locate the independent opening sentence (usually introduces a noun without referring pronouns like 'this', 'however', 'they').",
                "Form mandatory pairs using cause-effect connectors and chronological markers."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Flow: Noun Intro → Pronoun Reference → Transition → Conclusion"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "eng_04_completion",
            subject = BhelSubjects.ENGLISH,
            topicNumber = 4,
            title = "Sentence Completion / Preposition Use",
            questionWeightLabel = "04 Questions",
            weightagePercent = 20,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 04 Questions on sentence completion / preposition use.",
            keyConceptsSerialized = listOf(
                "Master fixed prepositions: abide by, comply with, proficient in, superior to, abstain from, consist of.",
                "Match verb tense and singular/plural agreement with the true subject."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Fixed Pair Examples: Prefer A to B | Accused of | Insist on | Rely on"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "eng_05_spelling",
            subject = BhelSubjects.ENGLISH,
            topicNumber = 5,
            title = "Misspelling / Wrong Usage of Word",
            questionWeightLabel = "04 Questions",
            weightagePercent = 20,
            isTechnical = false,
            summary = "Official BHEL General Section weight: 04 Questions on misspelling / wrong usage of word.",
            keyConceptsSerialized = listOf(
                "Review commonly tested double-consonant spellings (accommodation, committee, maintenance, occurrence, superintendent).",
                "Distinguish confusable pairs: affect/effect, principal/principle, stationary/stationery, complement/compliment."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "High-Frequency Traps: Maintenance · Superintendent · Separate · Receive"
            ).joinToString("||")
        ),

        // ==================== 4. GENERAL KNOWLEDGE – 10 QUESTIONS ====================
        SyllabusTopicEntity(
            id = "gk_01_current",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            topicNumber = 1,
            title = "Current Trends",
            questionWeightLabel = "Part of 10 Qs",
            weightagePercent = 30,
            isTechnical = false,
            needsRevision = true,
            summary = "Current national & international trends, BHEL & Maharatna PSU updates, power sector missions, economy, and science & technology.",
            keyConceptsSerialized = listOf(
                "BHEL incorporated in 1964, Maharatna PSU under Ministry of Heavy Industries, 15 manufacturing units & power/defence/rail presence.",
                "National renewable energy targets, grid modernization, major Union government schemes and recent summits."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "BHEL Key Facts: Est. 1964 · Maharatna PSU · 15 Manufacturing Units"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "gk_02_history",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            topicNumber = 2,
            title = "History",
            questionWeightLabel = "Part of 10 Qs",
            weightagePercent = 18,
            isTechnical = false,
            summary = "Ancient, Medieval, and Modern Indian History, freedom struggle milestones, and cultural heritage.",
            keyConceptsSerialized = listOf(
                "Indus Valley, Mauryan & Gupta eras, Mughal architecture, and major social reform movements.",
                "Modern India: 1857 Revolt, INC sessions, Non-Cooperation, Civil Disobedience, Quit India (1942) & Independence (1947)."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Key Timeline: 1857 → 1885 (INC) → 1920 → 1930 → 1942 → 1947"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "gk_03_geography",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            topicNumber = 3,
            title = "Geography",
            questionWeightLabel = "Part of 10 Qs",
            weightagePercent = 18,
            isTechnical = false,
            summary = "Indian & World Geography, major rivers, dams, hydroelectric & thermal power projects, minerals, and biosphere reserves.",
            keyConceptsSerialized = listOf(
                "Major river systems (Ganga, Brahmaputra, Indus, Godavari, Krishna, Narmada) and multipurpose dams (Bhakra, Tehri, Hirakud).",
                "Coal/mineral belts, Indian mountain passes, monsoon patterns and national parks."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Highest Dam: Tehri (Bhagirathi) · Longest Dam: Hirakud (Mahanadi)"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "gk_04_political",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            topicNumber = 4,
            title = "Political",
            questionWeightLabel = "Part of 10 Qs",
            weightagePercent = 17,
            isTechnical = false,
            summary = "Indian Constitution, Fundamental Rights & Duties, Directive Principles, Parliament, Judiciary, and Constitutional Bodies.",
            keyConceptsSerialized = listOf(
                "Fundamental Rights (Articles 12–35), DPSP (Articles 36–51), Fundamental Duties (Article 51A).",
                "President, Prime Minister, Lok Sabha/Rajya Sabha, Supreme Court, Election Commission (Art. 324) and CAG (Art. 148)."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Constitution Adopted: 26 Nov 1949 · Enforced: 26 Jan 1950"
            ).joinToString("||")
        ),
        SyllabusTopicEntity(
            id = "gk_05_sports",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            topicNumber = 5,
            title = "Sports & Etc.",
            questionWeightLabel = "Part of 10 Qs",
            weightagePercent = 17,
            isTechnical = false,
            summary = "National and international sports events, trophies, Olympic/Asian Games, awards, books, and international organizations.",
            keyConceptsSerialized = listOf(
                "Major sports trophies (Ranji, Santosh, Thomas/Uber Cup, Davis Cup), Olympic venues and Indian medalists.",
                "National awards (Bharat Ratna, Padma, Arjuna, Major Dhyan Chand Khel Ratna) and UN headquarters."
            ).joinToString("||"),
            formulasSerialized = listOf(
                "Highest Indian Sports Honour: Major Dhyan Chand Khel Ratna Award"
            ).joinToString("||")
        )
    )

    val officialSubtopics: List<SyllabusSubtopicEntity> = buildList {
        // ---- Electrical Engineering Topic 1: Basic Electrical Engineering (9 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_01_basic_ee",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Basic terminology and their concept",
                    "D.C. circuits",
                    "Batteries",
                    "Capacitors",
                    "Electromagnetism",
                    "Electromagnetic induction",
                    "A.C. circuits",
                    "Transients",
                    "Harmonic & Polyphase circuits"
                ),
                revisionDueIndices = setOf(7, 8)
            )
        )

        // ---- Electrical Engineering Topic 2: Engineering Materials (6 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_02_materials",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Classification of materials into conducting, semiconducting and insulating materials",
                    "Conducting Materials",
                    "Insulating materials",
                    "Magnetic materials",
                    "Semiconductor materials",
                    "Special purpose materials"
                )
            )
        )

        // ---- Electrical Engineering Topic 3: Electronics (12 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_03_electronics",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Semiconductor diode",
                    "Bipolar Junction transistor",
                    "Single stage transistor amplifier",
                    "FET, MOSFET & CMOS",
                    "Multi Stage & Power amplifier",
                    "Feedback amplifiers",
                    "Regulated power supply & Oscillator",
                    "Digital electronics",
                    "Operational amplifiers",
                    "Microprocessors",
                    "Communication engg.",
                    "Integrated Circuits"
                ),
                revisionDueIndices = setOf(5, 8)
            )
        )

        // ---- Electrical Engineering Topic 4: Electrical Instruments and Measurements (12 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_04_instruments",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Instruments used to read the general electrical quantities like current, voltage, power, energy, frequency, and resistance etc.",
                    "Measurements & errors",
                    "Ammeters and voltmeters",
                    "Wattmeter and maximum demand indicator",
                    "Energy meter",
                    "Miscellaneous measuring instruments",
                    "Electronic instruments",
                    "Measurement of inductance and capacitance",
                    "Elements of process instrumentation",
                    "Control system components",
                    "Instrument transformer",
                    "Transducer"
                ),
                revisionDueIndices = setOf(3, 7, 10)
            )
        )

        // ---- Electrical Engineering Topic 5: Electrical Machines (23 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_05_machines",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Classification of main types of electrical machines and their generalised treatments",
                    "Motor and generator",
                    "D.C. machines",
                    "Transformer & A. C. Generator",
                    "Transformer",
                    "D. C. Machines (Characteristics & Operation)",
                    "Synchronous Machines",
                    "Three Phase Induction Motor",
                    "F. H. P. Motor",
                    "Induction motor",
                    "Synchronous motor",
                    "Electric Drive",
                    "Converting Apparatus",
                    "Control components",
                    "A.C. control circuits",
                    "Control of synchronous motors",
                    "Control of single phase motors",
                    "Industrial control circuits",
                    "Trouble shooting in control circuits",
                    "Basic Concept of PLC",
                    "Electromagnetic Controllers",
                    "Electric Drives",
                    "Refrigeration & Air Conditioning"
                ),
                revisionDueIndices = setOf(4, 6, 7),
                weakIndices = setOf(7, 18)
            )
        )

        // ---- Electrical Engineering Topic 6: Electrical Design (8 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_06_design",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Electrical symbols and diagrams",
                    "Wiring materials and accessories",
                    "Light and fan circuits",
                    "Alarm circuits",
                    "Internal wiring",
                    "Assembly drawings",
                    "Electrical design",
                    "Armature winding of D.C. m/cs"
                ),
                revisionDueIndices = setOf(7)
            )
        )

        // ---- Electrical Engineering Topic 7: Power Plant Engineering (7 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_07_power_plant",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Thermal stations",
                    "Hydroelectric plants",
                    "Nuclear power plants",
                    "Diesel power plants",
                    "Gas turbine plants",
                    "Combined working of power plants",
                    "Non-Conventional Source of Energy"
                )
            )
        )

        // ---- Electrical Engineering Topic 8: Transmission and Distribution (14 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_08_trans_dist",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Electrical design of lines",
                    "Constructional features of transmission lines",
                    "Economic principle of transmission",
                    "Mechanical design of lines",
                    "Distribution systems",
                    "Construction of distribution lines",
                    "Power factor improvement",
                    "Underground cables",
                    "Carrier communication",
                    "Faults",
                    "Switch gear",
                    "Protective schemes",
                    "Protection against over voltages",
                    "Different types of substations"
                ),
                revisionDueIndices = setOf(0, 9, 11),
                weakIndices = setOf(9, 11)
            )
        )

        // ---- Electrical Engineering Topic 9: Power Electronics (15 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_09_power_elec",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Introduction to Power Electronics",
                    "Power Semiconductor Diodes",
                    "Thyristors",
                    "Power Transistors",
                    "Controlled Rectifiers",
                    "A. C. Voltage Controllers",
                    "Choppers",
                    "Inverter",
                    "Power Supplies",
                    "High power switching devices",
                    "Thyristor and their operation",
                    "Thyristor application",
                    "Thyristor control of electric machines",
                    "PLC",
                    "Servo mechanism"
                ),
                revisionDueIndices = setOf(4, 6, 7),
                weakIndices = setOf(4, 12)
            )
        )

        // ---- Electrical Engineering Topic 10: Electric Traction (8 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_10_traction",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Electric traction drives",
                    "Power supply for traction",
                    "Mechanics of traction",
                    "Rectification equipment",
                    "Overhead equipment",
                    "Track circuit",
                    "Supervisory remote control",
                    "Rail and return path"
                )
            )
        )

        // ---- Electrical Engineering Topic 11: Microprocessors Development System (8 verbatim subtopics) ----
        addAll(
            buildSubtopics(
                topicId = "ee_11_microprocessors",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                titles = listOf(
                    "Introduction to Microprocessor based system",
                    "Structure of 8085 Microprocessor",
                    "I/O Operating (8085 Microcomputer)",
                    "I/O Devices (8085 Microprocessor)",
                    "Microprocessor Application",
                    "Other Microprocessor & Micro controller",
                    "Microprocessor Systems",
                    "Testing & Debugging the Microprocessor based system"
                ),
                revisionDueIndices = setOf(1, 3)
            )
        )

        // ---- Reasoning – 20 questions Subtopics ----
        addAll(
            buildSubtopics(
                topicId = "reas_01_venn",
                subject = BhelSubjects.REASONING,
                titles = listOf(
                    "04 Venn Diagrams — Logical Set Identification",
                    "Multi-Region Diagram Deduction",
                    "Syllogism Verification via Venn Diagrams"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "reas_02_analogies",
                subject = BhelSubjects.REASONING,
                titles = listOf(
                    "04 Similar Pairs / Analogies — Word Relationships",
                    "Letter & Alphabet Shift Analogies",
                    "Number Pair Analogies"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "reas_03_di",
                subject = BhelSubjects.REASONING,
                titles = listOf(
                    "04 Data Interpretation — Tabular Data Analysis",
                    "Bar Graphs & Line Charts",
                    "Pie Charts & Ratio Comparison"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "reas_04_passage_tf",
                subject = BhelSubjects.REASONING,
                titles = listOf(
                    "02 Passage – True/False statements",
                    "Passage-Based Analogies & Inference"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "reas_05_logical",
                subject = BhelSubjects.REASONING,
                titles = listOf(
                    "02 Logical Reasoning — Statements & Conclusions",
                    "Coding-Decoding, Directions & Blood Relations",
                    "Seating Arrangement & Order Ranking"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "reas_06_basic_maths",
                subject = BhelSubjects.REASONING,
                titles = listOf(
                    "02 Basic Maths / Aptitude — Ratio, Averages & Profit/Loss",
                    "Time, Work, Speed & Distance"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "reas_07_numbers",
                subject = BhelSubjects.REASONING,
                titles = listOf(
                    "02 Integers & Divisibility Rules",
                    "Percentages & Fraction Conversions",
                    "Prime Numbers, LCM, HCF & Number Series"
                )
            )
        )

        // ---- English – 20 questions Subtopics ----
        addAll(
            buildSubtopics(
                topicId = "eng_01_vocab",
                subject = BhelSubjects.ENGLISH,
                titles = listOf(
                    "04 Closest Meaning Words",
                    "Synonyms in Context",
                    "Antonyms & Word Polarity"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "eng_02_rc",
                subject = BhelSubjects.ENGLISH,
                titles = listOf(
                    "04 Reading Comprehension / Small Passages",
                    "Fact Extraction & Inference Questions",
                    "Title & Tone Identification"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "eng_03_rearrangement",
                subject = BhelSubjects.ENGLISH,
                titles = listOf(
                    "04 Sentence Re-arrangement (Para-jumbles)",
                    "Logical Connectors & Pronoun Linking"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "eng_04_completion",
                subject = BhelSubjects.ENGLISH,
                titles = listOf(
                    "04 Sentence Completion",
                    "Preposition Use & Fixed Prepositional Phrases",
                    "Tense & Subject-Verb Agreement"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "eng_05_spelling",
                subject = BhelSubjects.ENGLISH,
                titles = listOf(
                    "04 Misspelling Identification",
                    "Wrong Usage of Word & Confusable Homophones"
                )
            )
        )

        // ---- General Knowledge – 10 questions Subtopics ----
        addAll(
            buildSubtopics(
                topicId = "gk_01_current",
                subject = BhelSubjects.GENERAL_KNOWLEDGE,
                titles = listOf(
                    "Current National & International Trends",
                    "BHEL, Power Sector & PSU Developments",
                    "Science, Defence & Economy Updates"
                ),
                revisionDueIndices = setOf(0)
            )
        )
        addAll(
            buildSubtopics(
                topicId = "gk_02_history",
                subject = BhelSubjects.GENERAL_KNOWLEDGE,
                titles = listOf(
                    "Ancient & Medieval Indian History",
                    "Modern History & Freedom Movement"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "gk_03_geography",
                subject = BhelSubjects.GENERAL_KNOWLEDGE,
                titles = listOf(
                    "Physical & Indian Geography",
                    "Rivers, Dams, Power Plants & Minerals"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "gk_04_political",
                subject = BhelSubjects.GENERAL_KNOWLEDGE,
                titles = listOf(
                    "Indian Constitution, Fundamental Rights & Duties",
                    "Parliament, Executive, Judiciary & Constitutional Bodies"
                )
            )
        )
        addAll(
            buildSubtopics(
                topicId = "gk_05_sports",
                subject = BhelSubjects.GENERAL_KNOWLEDGE,
                titles = listOf(
                    "National & International Sports Events & Trophies",
                    "Awards, Honours & General Awareness"
                )
            )
        )
    }
}
