package com.example.data.pathway

/**
 * The 3 progressive difficulty stages across every one of the 11 Electrical Engineering topics.
 */
enum class PathwayStage(
    val order: Int,
    val label: String,
    val shortLabel: String,
    val description: String
) {
    BEGINNER(
        order = 1,
        label = "Stage 1 · Beginner Foundation",
        shortLabel = "Beginner",
        description = "Zero-prior-knowledge concepts, physical intuition, definitions & basic laws"
    ),
    INTERMEDIATE(
        order = 2,
        label = "Stage 2 · Intermediate Core",
        shortLabel = "Intermediate",
        description = "Working principles, characteristics, circuit analysis & standard numericals"
    ),
    EXAM_LEVEL(
        order = 3,
        label = "Stage 3 · BHEL Exam-Level",
        shortLabel = "Exam-Level",
        description = "Industrial systems, protection, multi-step numericals & BHEL ST 2027 traps"
    )
}

/**
 * Static pedagogical definition for a single small lesson mapped 1-to-1 to an official syllabus subtopic.
 */
data class PathwayLessonSpec(
    val subtopicId: String,
    val topicId: String,
    val lessonOrderInTopic: Int,
    val stage: PathwayStage,
    val estimatedMinutes: Int,
    val prerequisiteSubtopicIds: List<String>,
    val mustUnderstandFirst: List<String>,
    val formulaRevisionFocus: String,
    val numericalPracticeFocus: String
)

/**
 * Static pedagogical definition for each of the 11 official BHEL Electrical Engineering topics,
 * arranged in true Beginner-to-BHEL prerequisite sequence.
 */
data class PathwayTopicSpec(
    val topicId: String,
    val pathwayOrder: Int,
    val prerequisiteTopicIds: List<String>,
    val mustUnderstandFirstConcepts: List<String>,
    val formulaRevisionHighlight: String,
    val numericalPracticeHighlight: String,
    val lessons: List<PathwayLessonSpec>
)

/**
 * Complete Beginner-to-BHEL curriculum catalog covering ALL 11 Electrical Engineering topics
 * and ALL 122 official syllabus subtopics in strict prerequisite order with Beginner,
 * Intermediate, and Exam-Level stages.
 */
object BeginnerToBhelPathwayCatalog {

    private fun lesson(
        topicId: String,
        subNum: Int,
        order: Int,
        stage: PathwayStage,
        mins: Int,
        prereqIds: List<String>,
        understandFirst: List<String>,
        formulaFocus: String,
        numericalFocus: String
    ) = PathwayLessonSpec(
        subtopicId = "${topicId}_sub_$subNum",
        topicId = topicId,
        lessonOrderInTopic = order,
        stage = stage,
        estimatedMinutes = mins,
        prerequisiteSubtopicIds = prereqIds,
        mustUnderstandFirst = understandFirst,
        formulaRevisionFocus = formulaFocus,
        numericalPracticeFocus = numericalFocus
    )

    val orderedElectricalTopics: List<PathwayTopicSpec> = listOf(
        // =========================================================================
        // PATHWAY TOPIC 01: Basic Electrical Engineering (9 official subtopics)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_01_basic_ee",
            pathwayOrder = 1,
            prerequisiteTopicIds = emptyList(),
            mustUnderstandFirstConcepts = listOf(
                "Basic school algebra, fractions, and SI units (Volt, Ampere, Ohm, Watt)",
                "Physical idea of charge flow (current) pushed by electrical pressure (voltage)",
                "Simple trigonometry (sin, cos, right-triangle Pythagoras) for AC phasors"
            ),
            formulaRevisionHighlight = "V = IR, P = VI = I²R, E = ½CV² = ½LI², fr = 1/(2π√LC), P3Φ = √3·VL·IL·cosφ",
            numericalPracticeHighlight = "Series-parallel equivalent R, KVL/KCL loops, RLC impedance & 3-phase power",
            lessons = listOf(
                lesson("ee_01_basic_ee", 1, 1, PathwayStage.BEGINNER, 35, emptyList(),
                    listOf("Charge, potential difference & current direction", "SI units & metric prefixes (m, µ, k, M)"),
                    "V = W/Q, I = Q/t, R = ρL/A, P = V·I",
                    "Basic Ohm's law, resistance scaling with length/area & energy in kWh"),
                lesson("ee_01_basic_ee", 2, 2, PathwayStage.BEGINNER, 45, listOf("ee_01_basic_ee_sub_1"),
                    listOf("Ohm's law & resistor color/series-parallel rules", "Node vs closed loop identification"),
                    "Req(series) = ΣR, 1/Req(parallel) = Σ(1/R), Vth & Rth",
                    "Voltage/current divider, KCL/KVL, Thevenin & Maximum Power Transfer"),
                lesson("ee_01_basic_ee", 3, 3, PathwayStage.BEGINNER, 30, listOf("ee_01_basic_ee_sub_2"),
                    listOf("Internal resistance & EMF vs terminal voltage", "Series vs parallel cell grouping"),
                    "V = E - I·r, η_Ah = (Id·td)/(Ic·tc), η_Wh = η_Ah × (Vd/Vc)",
                    "Battery Ah/Wh efficiency & cell series-parallel current numericals"),
                lesson("ee_01_basic_ee", 4, 4, PathwayStage.INTERMEDIATE, 35, listOf("ee_01_basic_ee_sub_2"),
                    listOf("Electric field between parallel plates", "Series vs parallel capacitor combination (opposite to R)"),
                    "C = ε0·εr·A/d, Q = C·V, E = ½·C·V²",
                    "Equivalent capacitance, stored electrostatic energy & voltage sharing"),
                lesson("ee_01_basic_ee", 5, 5, PathwayStage.INTERMEDIATE, 40, listOf("ee_01_basic_ee_sub_1"),
                    listOf("Magnetic flux lines around a current-carrying wire", "Magnetic circuit analogy to Ohm's law"),
                    "MMF = N·I, Φ = MMF / S, S = l/(µ0·µr·A), F = B·I·L·sinθ",
                    "Reluctance, flux density B, ampere-turns & force on conductor numericals"),
                lesson("ee_01_basic_ee", 6, 6, PathwayStage.INTERMEDIATE, 40, listOf("ee_01_basic_ee_sub_5"),
                    listOf("Magnetic flux linkage & right-hand rules", "Difference between static and dynamic EMF"),
                    "e = -N(dΦ/dt), e = B·l·v·sinθ, E = ½·L·I², M = k√(L1·L2)",
                    "Induced EMF, self/mutual inductance & series aiding/opposing coils"),
                lesson("ee_01_basic_ee", 7, 7, PathwayStage.INTERMEDIATE, 45, listOf("ee_01_basic_ee_sub_4", "ee_01_basic_ee_sub_6"),
                    listOf("Sine wave RMS/average values & form factor", "Phasor lag/lead in R, L, and C"),
                    "XL = 2πfL, XC = 1/(2πfC), Z = √(R²+(XL-XC)²), fr = 1/(2π√LC)",
                    "RLC series impedance, power factor, Q-factor & resonant frequency"),
                lesson("ee_01_basic_ee", 8, 8, PathwayStage.EXAM_LEVEL, 40, listOf("ee_01_basic_ee_sub_4", "ee_01_basic_ee_sub_6"),
                    listOf("Inductor resists sudden current change; capacitor resists sudden voltage change", "Exponential decay e^(-t/τ)"),
                    "τ(RL) = L/R, τ(RC) = R·C, i(t) = I0(1 - e^(-t/τ))",
                    "Time constant τ, initial/final switching conditions & 63.2% charging"),
                lesson("ee_01_basic_ee", 9, 9, PathwayStage.EXAM_LEVEL, 45, listOf("ee_01_basic_ee_sub_7"),
                    listOf("Single-phase phasors & 120° phase displacement", "Line vs phase quantities in Star & Delta"),
                    "Star: VL=√3·Vp, IL=Ip | Delta: VL=Vp, IL=√3·Ip | P=√3·VL·IL·cosφ",
                    "Balanced 3-phase Star/Delta power, neutral current & harmonic RMS")
            )
        ),

        // =========================================================================
        // PATHWAY TOPIC 02: Engineering Materials (6 official subtopics)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_02_materials",
            pathwayOrder = 2,
            prerequisiteTopicIds = listOf("ee_01_basic_ee"),
            mustUnderstandFirstConcepts = listOf(
                "Resistance R = ρL/A and resistivity ρ from Basic EE",
                "Basic atomic shells & free valence electrons",
                "Magnetic flux density B and field intensity H from Electromagnetism"
            ),
            formulaRevisionHighlight = "Rt = R0(1 + α0·ΔT), Insulation Classes Y(90°C)..C(>180°C), Wh = η·Bmax^1.6·f·V",
            numericalPracticeHighlight = "Temperature-resistance shifts, alloy selection & hysteresis/eddy loss scaling",
            lessons = listOf(
                lesson("ee_02_materials", 1, 1, PathwayStage.BEGINNER, 30, listOf("ee_01_basic_ee_sub_1"),
                    listOf("Energy band gap (valence, forbidden, conduction bands)", "Conductivity vs resistivity order of magnitude"),
                    "Eg(Insulator) > 5 eV, Eg(Si) = 1.1 eV, Eg(Ge) = 0.7 eV",
                    "Classifying materials by band gap & temperature coefficient sign"),
                lesson("ee_02_materials", 2, 2, PathwayStage.BEGINNER, 35, listOf("ee_02_materials_sub_1"),
                    listOf("Free-electron drift & resistivity ρ", "Why alloys have high resistivity & low α"),
                    "Rt = R0(1 + α0·ΔT), αt = α0 / (1 + α0·T)",
                    "Resistance change with temperature for Copper, Aluminium & Nichrome"),
                lesson("ee_02_materials", 3, 3, PathwayStage.INTERMEDIATE, 35, listOf("ee_02_materials_sub_1"),
                    listOf("Dielectric breakdown voltage (kV/mm) & permittivity", "Thermal aging of machine insulation"),
                    "Classes: Y(90), A(105), E(120), B(130), F(155), H(180), C(>180°C)",
                    "Dielectric strength, tanδ dielectric loss & transformer oil BDV questions"),
                lesson("ee_02_materials", 4, 4, PathwayStage.INTERMEDIATE, 40, listOf("ee_01_basic_ee_sub_5", "ee_02_materials_sub_1"),
                    listOf("B-H magnetization curve & hysteresis loop area", "Soft vs hard ferromagnetic materials"),
                    "Wh = η·Bmax^1.6·f·V, We = Ke·Bmax²·f²·t²·V",
                    "Core loss comparison (CRGO silicon steel vs ferrites) & Curie temperature"),
                lesson("ee_02_materials", 5, 5, PathwayStage.INTERMEDIATE, 35, listOf("ee_02_materials_sub_1"),
                    listOf("Intrinsic vs extrinsic (P-type & N-type) doping", "Negative temperature coefficient of semiconductors"),
                    "n·p = ni² (Mass Action Law), σ = q(n·µn + p·µp)",
                    "Carrier concentration, donor/acceptor valency & conductivity numericals"),
                lesson("ee_02_materials", 6, 6, PathwayStage.EXAM_LEVEL, 35, listOf("ee_02_materials_sub_2", "ee_02_materials_sub_4"),
                    listOf("Fuse melting point vs conductivity trade-off", "Seebeck effect & zero-resistance superconductivity"),
                    "Fuse Law: I = k·d^(3/2), Fusing Factor = Min Fusing I / Rated I (>1)",
                    "Fuse sizing, thermocouple materials, bimetallic strips & BHEL material traps")
            )
        ),

        // =========================================================================
        // PATHWAY TOPIC 04: Electrical Instruments & Measurements (12 official subtopics)
        // (Placed before Machines & T&D because instruments & CT/PT are used everywhere!)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_04_instruments",
            pathwayOrder = 3,
            prerequisiteTopicIds = listOf("ee_01_basic_ee"),
            mustUnderstandFirstConcepts = listOf(
                "Series & parallel resistor rules (voltage divider & current divider)",
                "AC RMS vs average value and 3-phase power factor (cos φ)",
                "Magnetic force on a coil (F = BIL) & transformer turns ratio"
            ),
            formulaRevisionHighlight = "Rsh = Rm/(m-1), Rse = Rm(m-1), tanφ = √3(W1-W2)/(W1+W2), Gf = (ΔR/R)/(ΔL/L)",
            numericalPracticeHighlight = "Shunt/multiplier range extension, Two-Wattmeter PF, energy meter kWh & AC bridges",
            lessons = listOf(
                lesson("ee_04_instruments", 2, 1, PathwayStage.BEGINNER, 35, listOf("ee_01_basic_ee_sub_1"),
                    listOf("Accuracy vs precision & resolution", "Gross, systematic & random measurement errors"),
                    "%Error = ((Am - At)/At)×100, Limiting Error combines linearly",
                    "Guaranteed accuracy error (GAE) at partial full-scale deflection"),
                lesson("ee_04_instruments", 1, 2, PathwayStage.BEGINNER, 35, listOf("ee_04_instruments_sub_2", "ee_01_basic_ee_sub_5"),
                    listOf("Deflecting, controlling (spring/gravity) & damping torques", "Indicating, recording & integrating meters"),
                    "Td = Tc at steady deflection; Eddy current vs air-friction damping",
                    "Matching electrical quantities to meter types & damping mechanisms"),
                lesson("ee_04_instruments", 3, 3, PathwayStage.BEGINNER, 45, listOf("ee_04_instruments_sub_1", "ee_01_basic_ee_sub_2"),
                    listOf("PMMC (DC average, linear scale) vs Moving Iron (AC/DC RMS, square scale)", "Ammeter in series (low R), Voltmeter in parallel (high R)"),
                    "Rsh = Rm/(m-1), Rse = Rm(m-1), Swamping resistor (Manganin)",
                    "Ammeter shunt & voltmeter multiplier extension numericals"),
                lesson("ee_04_instruments", 4, 4, PathwayStage.INTERMEDIATE, 45, listOf("ee_04_instruments_sub_3", "ee_01_basic_ee_sub_9"),
                    listOf("Current coil (series, thick) vs pressure coil (parallel, thin)", "3-phase power measurement with Two-Wattmeter method"),
                    "P = W1 + W2, tanφ = √3(W1 - W2)/(W1 + W2)",
                    "Two-Wattmeter power factor cases (0.5, 0.866, unity, zero PF) & MDI"),
                lesson("ee_04_instruments", 5, 5, PathwayStage.INTERMEDIATE, 40, listOf("ee_04_instruments_sub_4"),
                    listOf("Integrating kWh energy over time", "Shunt & series electromagnets producing eddy torque on Al disc"),
                    "Meter Constant K = Revs / kWh, %Error = (Registered - True)/True × 100",
                    "Energy meter disc revolution speed, creeping holes & braking magnet error"),
                lesson("ee_04_instruments", 6, 6, PathwayStage.INTERMEDIATE, 35, listOf("ee_04_instruments_sub_3"),
                    listOf("High insulation resistance vs low earth resistance measurement", "Frequency, phase sequence & power factor indicators"),
                    "Megger (hand-driven DC 500V/1000V), Fall-of-potential Earth Tester",
                    "Selecting Megger, Kelvin bridge, Weston synchroscope & reed freq meter"),
                lesson("ee_04_instruments", 7, 7, PathwayStage.INTERMEDIATE, 40, listOf("ee_01_basic_ee_sub_7", "ee_04_instruments_sub_3"),
                    listOf("Cathode Ray Oscilloscope (CRO) horizontal timebase & vertical deflection", "Lissajous patterns for frequency & phase"),
                    "fy/fx = (Horizontal tangencies)/(Vertical tangencies), sinφ = y1/y2",
                    "CRO Vpp/Vrms reading, Lissajous frequency ratio & digital multimeter specs"),
                lesson("ee_04_instruments", 8, 8, PathwayStage.INTERMEDIATE, 45, listOf("ee_01_basic_ee_sub_7", "ee_04_instruments_sub_2"),
                    listOf("AC bridge balance condition Z1·Z4 = Z2·Z3 (both magnitude & phase)", "High-Q vs Medium-Q inductance bridges"),
                    "Maxwell (Medium Q: 1-10), Hay (High Q >10), Schering (C & tanδ), Wien (f)",
                    "Bridge balance L/C/f calculations & matching bridge to Q-factor"),
                lesson("ee_04_instruments", 12, 9, PathwayStage.EXAM_LEVEL, 40, listOf("ee_04_instruments_sub_2"),
                    listOf("Active (self-generating) vs passive transducers", "Strain gauge piezoresistive effect & LVDT differential voltage"),
                    "Gf = (ΔR/R)/(ΔL/L) = 1 + 2ν + (Δρ/ρ)/ε, RTD: Rt = R0(1 + αΔT)",
                    "Strain gauge ΔR, LVDT sensitivity, thermistor NTC & thermocouple ranges"),
                lesson("ee_04_instruments", 11, 10, PathwayStage.EXAM_LEVEL, 45, listOf("ee_01_basic_ee_sub_6", "ee_04_instruments_sub_3"),
                    listOf("Why CT secondary must NEVER be open-circuited under load", "Ratio error & phase angle error from magnetizing current"),
                    "Actual Ratio R = n + (Im·sinδ + Ic·cosδ)/Is, CT rated 5A/1A, PT 110V",
                    "CT burden VA, turns compensation & ratio/phase-angle error numericals"),
                lesson("ee_04_instruments", 9, 11, PathwayStage.EXAM_LEVEL, 35, listOf("ee_04_instruments_sub_12"),
                    listOf("Primary sensor → signal conditioning → telemetry → indicator/recorder", "4–20 mA industrial current loop standard"),
                    "Zero/span calibration & 4–20 mA linear scaling: % = (I - 4)/16 × 100",
                    "Process pressure/flow/level sensor scaling & dead-zone calculations"),
                lesson("ee_04_instruments", 10, 12, PathwayStage.EXAM_LEVEL, 40, listOf("ee_04_instruments_sub_9", "ee_04_instruments_sub_12"),
                    listOf("Open-loop vs closed-loop negative feedback control", "Synchros, tachogenerators, stepper & servo actuators"),
                    "Closed-loop TF: T(s) = G(s) / (1 + G(s)H(s))",
                    "Block diagram reduction, steady-state feedback gain & error detector roles")
            )
        ),

        // =========================================================================
        // PATHWAY TOPIC 03: Electronics (12 official subtopics)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_03_electronics",
            pathwayOrder = 4,
            prerequisiteTopicIds = listOf("ee_01_basic_ee", "ee_02_materials"),
            mustUnderstandFirstConcepts = listOf(
                "Intrinsic vs P-type and N-type semiconductors from Engineering Materials",
                "Ohm's Law, KVL loops & voltage divider from Basic EE",
                "AC sine wave peak vs RMS values & capacitor filtering"
            ),
            formulaRevisionHighlight = "β = α/(1-α), Af = A/(1+Aβ), Av(inv) = -Rf/R1, f(RC) = 1/(2πRC√6), Pt = Pc(1+ma²/2)",
            numericalPracticeHighlight = "Zener regulation, BJT DC biasing & β gain, Op-Amp gain, Boolean simplification & AM power",
            lessons = listOf(
                lesson("ee_03_electronics", 1, 1, PathwayStage.BEGINNER, 40, listOf("ee_02_materials_sub_5", "ee_01_basic_ee_sub_2"),
                    listOf("P-N junction depletion layer & barrier potential (0.7V Si, 0.3V Ge)", "Forward vs reverse bias & Zener breakdown"),
                    "Vdc(HWR) = Vm/π, Vdc(FWR) = 2Vm/π, Ripple γ(HWR)=1.21, γ(FWR)=0.482",
                    "Rectifier DC output, PIV rating & Zener series resistor sizing"),
                lesson("ee_03_electronics", 2, 2, PathwayStage.BEGINNER, 45, listOf("ee_03_electronics_sub_1"),
                    listOf("NPN/PNP current directions (IE = IB + IC)", "CB, CE, CC configuration gain & impedance comparison"),
                    "IE = IB + IC, β = α/(1-α), IC = β·IB + (1+β)ICBO",
                    "BJT α-to-β conversion, collector current & active/saturation checks"),
                lesson("ee_03_electronics", 3, 3, PathwayStage.BEGINNER, 40, listOf("ee_03_electronics_sub_2"),
                    listOf("Why DC Q-point biasing is needed before AC signal amplification", "Voltage divider bias & thermal runaway stability factor S"),
                    "Av = -gm·RL (CE 180° phase shift), S = ∂IC/∂ICO",
                    "CE amplifier voltage gain, Q-point VCE & coupling/bypass capacitor roles"),
                lesson("ee_03_electronics", 4, 4, PathwayStage.INTERMEDIATE, 40, listOf("ee_03_electronics_sub_2"),
                    listOf("Voltage-controlled unipolar FET vs current-controlled BJT", "High input impedance of JFET/MOSFET & low-power CMOS"),
                    "ID = IDSS(1 - VGS/VP)², gm = gm0(1 - VGS/VP)",
                    "JFET drain current (Shockley eq), transconductance & CMOS power benefits"),
                lesson("ee_03_electronics", 5, 5, PathwayStage.INTERMEDIATE, 40, listOf("ee_03_electronics_sub_3"),
                    listOf("RC, Transformer & Direct coupling frequency response", "Class A, B, AB, C power amplifier conduction angle & max efficiency"),
                    "dB Gain = 20·log10(Av), ηmax: Class A(25%/50%), Class B(78.5%)",
                    "Cascade dB gain addition, bandwidth shrinkage & Class B push-pull efficiency"),
                lesson("ee_03_electronics", 6, 6, PathwayStage.INTERMEDIATE, 40, listOf("ee_03_electronics_sub_5"),
                    listOf("Positive vs negative feedback & 4 feedback topologies", "Negative feedback trades gain for bandwidth, stability & lower distortion"),
                    "Af = A/(1+Aβ), BWf = BW(1+Aβ), Df = D/(1+Aβ)",
                    "Feedback gain, bandwidth expansion & input/output impedance changes"),
                lesson("ee_03_electronics", 7, 7, PathwayStage.INTERMEDIATE, 45, listOf("ee_03_electronics_sub_1", "ee_03_electronics_sub_6"),
                    listOf("Zener/series-pass/78xx voltage regulation", "Barkhausen criterion |Aβ| = 1 & 0°/360° phase shift for sustained oscillation"),
                    "Hartley/Colpitts: f = 1/(2π√LC), RC Phase Shift: f = 1/(2πRC√6), Wien: 1/(2πRC)",
                    "Oscillator frequency numericals, crystal piezo stability & % line/load regulation"),
                lesson("ee_03_electronics", 8, 8, PathwayStage.INTERMEDIATE, 45, listOf("ee_03_electronics_sub_4"),
                    listOf("Binary, Octal, Hexadecimal conversions & 2's complement", "Logic gates, Universal NAND/NOR, K-Maps & Flip-Flops (SR, JK, D, T)"),
                    "De Morgan: (A·B)' = A'+B', (A+B)' = A'·B'; N-bit counter MOD = 2^N",
                    "Number conversions, K-map minimization, universal gate count & ripple counter freq"),
                lesson("ee_03_electronics", 9, 9, PathwayStage.EXAM_LEVEL, 45, listOf("ee_03_electronics_sub_6"),
                    listOf("Ideal Op-Amp golden rules: virtual short (V+ = V-) & zero input current", "CMRR, slew rate & open-loop vs closed-loop gain"),
                    "Inv: Av = -Rf/R1 | Non-Inv: Av = 1 + Rf/R1 | CMRR(dB) = 20log(Ad/Ac)",
                    "Op-Amp inverting, summing, differentiator/integrator & slew-rate fmax"),
                lesson("ee_03_electronics", 10, 10, PathwayStage.EXAM_LEVEL, 35, listOf("ee_03_electronics_sub_8"),
                    listOf("ALU, registers, address/data/control buses & clock cycle", "Opcode fetch-decode-execute cycle bridging to Topic 11 (8085)"),
                    "Memory Capacity = 2^(Address lines) × Data width",
                    "Address bus memory size calculations & bus width comparisons"),
                lesson("ee_03_electronics", 11, 11, PathwayStage.EXAM_LEVEL, 40, listOf("ee_03_electronics_sub_7", "ee_01_basic_ee_sub_7"),
                    listOf("Why high-frequency carrier modulation is required for antennas", "AM vs FM bandwidth, noise immunity & superheterodyne IF (455 kHz)"),
                    "AM: Pt = Pc(1 + ma²/2), BW = 2fm | FM: Carson BW = 2(Δf + fm)",
                    "AM modulation index, sideband power & superheterodyne image frequency"),
                lesson("ee_03_electronics", 12, 12, PathwayStage.EXAM_LEVEL, 35, listOf("ee_03_electronics_sub_8", "ee_03_electronics_sub_9"),
                    listOf("Monolithic IC fabrication, SSI/MSI/LSI/VLSI scales", "555 Timer astable/monostable & TTL vs CMOS noise margin/fan-out"),
                    "555 Astable: f = 1.44 / ((RA + 2RB)·C), Monostable: T = 1.1·R·C",
                    "555 timer frequency/duty cycle numericals & logic family comparisons")
            )
        ),

        // =========================================================================
        // PATHWAY TOPIC 05: Electrical Machines (23 official subtopics — HIGHEST WEIGHT 14%)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_05_machines",
            pathwayOrder = 5,
            prerequisiteTopicIds = listOf("ee_01_basic_ee", "ee_02_materials"),
            mustUnderstandFirstConcepts = listOf(
                "Faraday's laws of electromagnetic induction & Lenz's law (Basic EE)",
                "Force on a current-carrying conductor F = BIL & Fleming's Left/Right Hand Rules",
                "3-Phase Star/Delta phasors (Basic EE) & CRGO magnetic core losses (Materials)"
            ),
            formulaRevisionHighlight = "E = 4.44·f·N·Φm, Eg = (ΦZN/60)(P/A), Ns = 120f/P, s = (Ns-Nr)/Ns, Pg:Pcu:Pm = 1:s:(1-s)",
            numericalPracticeHighlight = "Transformer efficiency & regulation, DC motor back EMF/speed, 3-Φ induction slip/torque & synchronous speed",
            lessons = listOf(
                // --- Stage 1: Beginner Foundation (6 lessons) ---
                lesson("ee_05_machines", 1, 1, PathwayStage.BEGINNER, 35, listOf("ee_01_basic_ee_sub_6", "ee_02_materials_sub_4"),
                    listOf("Electromechanical energy conversion via air-gap magnetic field", "Static (Transformer) vs Rotating (DC, Induction, Synchronous) families"),
                    "Input Power = Output Power + Copper Loss + Core Loss + Mechanical Loss",
                    "Classifying machines by excitation type, speed nature & power balance"),
                lesson("ee_05_machines", 2, 2, PathwayStage.BEGINNER, 35, listOf("ee_05_machines_sub_1"),
                    listOf("Fleming's Right-Hand Rule (Generator) vs Left-Hand Rule (Motor)", "Why every rotating motor simultaneously generates Back EMF"),
                    "Generator: V = Eg - IaRa | Motor: V = Eb + IaRa",
                    "Direction rules, armature current & back EMF power conversion (Eb·Ia)"),
                lesson("ee_05_machines", 3, 3, PathwayStage.BEGINNER, 45, listOf("ee_05_machines_sub_2"),
                    listOf("DC yoke, poles, commutator (mechanical rectifier) & carbon brushes", "Lap winding (A = P, high I) vs Wave winding (A = 2, high V)"),
                    "Eg = (Φ·Z·N/60)·(P/A), Ta = 0.159·Φ·Z·Ia·(P/A)",
                    "DC generated EMF, Lap vs Wave parallel paths & torque numericals"),
                lesson("ee_05_machines", 5, 4, PathwayStage.BEGINNER, 45, listOf("ee_01_basic_ee_sub_6", "ee_05_machines_sub_1"),
                    listOf("Mutual induction between primary & secondary coils on laminated core", "Why transformer works on AC only and keeps frequency constant"),
                    "E = 4.44·f·N·Φm, V2/V1 = N2/N1 = I1/I2 = K",
                    "Transformer EMF equation, turns ratio, ideal current & core flux Φm"),
                lesson("ee_05_machines", 4, 5, PathwayStage.BEGINNER, 45, listOf("ee_05_machines_sub_5", "ee_01_basic_ee_sub_9"),
                    listOf("Transformer OC/SC tests & alternator rotating-field construction", "Why alternators have stationary armature & rotating DC field"),
                    "ηmax when Pi = x²·Pcu, Alternator: E = 4.44·Kc·Kd·f·Φ·Tph",
                    "Transformer max-efficiency kVA load & alternator synchronous frequency Ns = 120f/P"),
                lesson("ee_05_machines", 8, 6, PathwayStage.BEGINNER, 45, listOf("ee_01_basic_ee_sub_9", "ee_05_machines_sub_2"),
                    listOf("3-Phase Rotating Magnetic Field (RMF) speed Ns = 120f/P", "Why rotor can never catch up to Ns (slip s > 0 produces rotor EMF)"),
                    "Ns = 120f/P, s = (Ns - Nr)/Ns, fr = s·f",
                    "Synchronous speed, rotor speed, slip % & rotor frequency numericals"),
                // --- Stage 2: Intermediate Core (9 lessons) ---
                lesson("ee_05_machines", 6, 7, PathwayStage.INTERMEDIATE, 45, listOf("ee_05_machines_sub_3"),
                    listOf("Shunt, Series & Compound excitation circuits", "Armature reaction cross-magnetization, commutation & speed control methods"),
                    "N ∝ (V - IaRa)/Φ, Series Torque T ∝ Ia², Shunt Torque T ∝ Ia",
                    "DC motor speed change with flux/voltage, starting resistance & critical Rc"),
                lesson("ee_05_machines", 10, 8, PathwayStage.INTERMEDIATE, 45, listOf("ee_05_machines_sub_8"),
                    listOf("Rotor power flow: Air-gap Pg → Rotor Copper Loss → Mechanical Pm", "Condition for maximum torque (R2 = s·X2) & starting methods (DOL, Star-Delta)"),
                    "Pg : Pcu : Pm = 1 : s : (1 - s), sm = R2/X20, Tst(Y) = ⅓ Tst(Δ)",
                    "Induction motor slip-power ratio, starting torque reduction & crawling/cogging"),
                lesson("ee_05_machines", 7, 9, PathwayStage.INTERMEDIATE, 45, listOf("ee_05_machines_sub_4"),
                    listOf("Cylindrical (high-speed turbo) vs Salient-pole (low-speed hydro) alternators", "Armature reaction at UPF, zero-lag & zero-lead PF + voltage regulation"),
                    "Kd = sin(mβ/2)/(m·sin(β/2)), Kp = cos(α/2), P = (EV/Xs)·sinδ",
                    "Pitch/distribution factors, synchronous impedance & parallel synchronization"),
                lesson("ee_05_machines", 11, 10, PathwayStage.INTERMEDIATE, 45, listOf("ee_05_machines_sub_7"),
                    listOf("Why synchronous motor is NOT self-starting (damper/pony motor starting)", "V-curves & inverted V-curves: over-excited = leading PF (synchronous condenser)"),
                    "Nr = Ns = 120f/P (constant load speed), Power angle δ rises with load",
                    "Synchronous condenser PF correction, hunting damping & excitation effect"),
                lesson("ee_05_machines", 9, 11, PathwayStage.INTERMEDIATE, 40, listOf("ee_05_machines_sub_8"),
                    listOf("Double Revolving Field Theory explaining zero starting torque on 1-Φ AC", "Split-phase, capacitor-start, shaded-pole, universal & stepper FHP motors"),
                    "Forward slip sf = s, Backward slip sb = 2 - s",
                    "Matching FHP motors to fans, mixers, clocks, compressors & direction reversal"),
                lesson("ee_05_machines", 12, 12, PathwayStage.INTERMEDIATE, 40, listOf("ee_05_machines_sub_6", "ee_05_machines_sub_10"),
                    listOf("Motor + load torque-speed equilibrium & 4-quadrant operation", "Group vs individual vs multi-motor drives & duty classes (S1–S8)"),
                    "T_motor - T_load = J·(dω/dt), Plugging vs Dynamic vs Regenerative braking",
                    "Drive stability criterion (dTL/dω > dTm/dω) & braking energy concepts"),
                lesson("ee_05_machines", 13, 13, PathwayStage.INTERMEDIATE, 35, listOf("ee_05_machines_sub_5", "ee_05_machines_sub_6"),
                    listOf("AC-to-DC rotary converters, motor-generator sets & static mercury/solid-state rectifiers", "Voltage ratio in 1-Φ, 3-Φ & 6-Φ synchronous converters"),
                    "Rotary Converter: Vac / Vdc = 0.707 (1-Φ), 0.612 (3-Φ)",
                    "Comparing M-G sets, rotary converters & modern SCR/diode rectifiers"),
                lesson("ee_05_machines", 14, 14, PathwayStage.INTERMEDIATE, 35, listOf("ee_05_machines_sub_10"),
                    listOf("NO/NC pushbuttons, electromagnetic contactors, overload relays & timers", "Hold-in (seal-in) auxiliary contact & electrical interlocking"),
                    "Control circuit voltage (24V/110V/230V) isolated from 415V power circuit",
                    "Reading contactor latching logic, thermal OLR tripping & fuse protection"),
                lesson("ee_05_machines", 15, 15, PathwayStage.INTERMEDIATE, 40, listOf("ee_05_machines_sub_14"),
                    listOf("DOL starter schematic, Forward-Reverse interlocking & Star-Delta timer transition", "Jogging/inching vs continuous run control wiring"),
                    "Star-Delta line starting current = ⅓ × DOL starting current",
                    "Tracing DOL & automatic Star-Delta contactor sequences & interlocks"),
                // --- Stage 3: BHEL Exam-Level (8 lessons) ---
                lesson("ee_05_machines", 16, 16, PathwayStage.EXAM_LEVEL, 35, listOf("ee_05_machines_sub_11", "ee_05_machines_sub_15"),
                    listOf("Field-discharge resistor during synchronous motor starting", "Auto-synchronizing & pull-out protection relays"),
                    "Field applied near 95% Ns; damper bars short-circuit during run-up",
                    "Synchronous starter sequence & loss-of-excitation protection MCQs"),
                lesson("ee_05_machines", 17, 17, PathwayStage.EXAM_LEVEL, 35, listOf("ee_05_machines_sub_9", "ee_05_machines_sub_15"),
                    listOf("Centrifugal switch cut-out at ~75–80% rated speed", "Reversing 1-Φ motor by interchanging start OR main winding leads (not both)"),
                    "Aux winding cut-out speed ≈ 0.75–0.80 × Ns",
                    "Single-phase capacitor-start/run control & thermal overload scenarios"),
                lesson("ee_05_machines", 18, 18, PathwayStage.EXAM_LEVEL, 40, listOf("ee_05_machines_sub_15"),
                    listOf("Sequential conveyor starting, crane hoist control & limit-switch interlocks", "Emergency stop (E-stop) NC series wiring safety principle"),
                    "All safety/E-stop/OLR contacts wired in SERIES (fail-safe NC)",
                    "Industrial multi-motor sequence interlocking & fault-safe circuit analysis"),
                lesson("ee_05_machines", 19, 19, PathwayStage.EXAM_LEVEL, 35, listOf("ee_05_machines_sub_18"),
                    listOf("Systematic voltage-split fault finding (contactor chatter, single-phasing, burnt coil)", "Using continuity & clamp-meter checks safely on isolated panels"),
                    "Single-phasing causes ~1.73× line current in remaining healthy phases",
                    "Diagnosing chattering coil, tripped OLR, open control fuse & phase failure"),
                lesson("ee_05_machines", 20, 20, PathwayStage.EXAM_LEVEL, 40, listOf("ee_05_machines_sub_18"),
                    listOf("PLC scan cycle: Input Scan → Program Execute → Output Update", "Ladder logic XIC (NO), XIO (NC), latching coils, timers (TON/TOF) & counters"),
                    "Scan Time = Input Read + Logic Eval + Output Write + Housekeeping",
                    "Converting hardwired DOL/interlock schematics into PLC Ladder rungs"),
                lesson("ee_05_machines", 21, 21, PathwayStage.EXAM_LEVEL, 35, listOf("ee_05_machines_sub_14", "ee_05_machines_sub_18"),
                    listOf("AC vs DC contactor shading ring (prevents 100 Hz chattering)", "Arc chutes, magnetic blowouts & silver-cadmium oxide contacts"),
                    "AC coil current drops after closing due to higher inductance (smaller air gap)",
                    "Shading coil purpose, pick-up vs drop-out voltage & contact utilization AC-3"),
                lesson("ee_05_machines", 22, 22, PathwayStage.EXAM_LEVEL, 40, listOf("ee_05_machines_sub_12", "ee_05_machines_sub_15"),
                    listOf("V/f constant-flux speed control for 3-Φ induction motors (VFD)", "Ward-Leonard & solid-state DC/AC industrial drive selection"),
                    "Constant Torque Region: V/f = constant (Φ = const); Above base speed: V = const",
                    "VFD frequency-voltage scaling & selecting drives for mills, cranes & traction"),
                lesson("ee_05_machines", 23, 23, PathwayStage.EXAM_LEVEL, 35, listOf("ee_05_machines_sub_9", "ee_05_machines_sub_17"),
                    listOf("Vapour-compression cycle electrical components (compressor, thermostat, OLP, relay)", "CSIR/CSR single-phase compressor starting & defrost heater timers"),
                    "COP = Cooling Effect / Electrical Work Input (COP > 1)",
                    "Refrigeration compressor relay types (current/potential/PTC) & COP calculations")
            )
        ),

        // =========================================================================
        // PATHWAY TOPIC 06: Electrical Design (8 official subtopics)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_06_design",
            pathwayOrder = 6,
            prerequisiteTopicIds = listOf("ee_01_basic_ee", "ee_05_machines"),
            mustUnderstandFirstConcepts = listOf(
                "Basic current calculation I = P/(V·cosφ) & voltage drop Vd = I·R (Basic EE)",
                "Earthing & MCB/fuse protection purpose",
                "DC machine commutator, pole pitch & lap/wave winding structure (Machines)"
            ),
            formulaRevisionHighlight = "Light sub-circuit ≤800W or ≤10 pts, Power ≤3000W or ≤2 pts, Yc(wave) = (2C±2)/P",
            numericalPracticeHighlight = "Sub-circuit count & wire gauge sizing, load estimation & DC armature winding pitch tables",
            lessons = listOf(
                lesson("ee_06_design", 1, 1, PathwayStage.BEGINNER, 30, listOf("ee_01_basic_ee_sub_2"),
                    listOf("Standard BIS/IEC graphical symbols for switches, sockets, lamps, MCBs & machines", "Single-line vs schematic vs wiring diagrams"),
                    "Single-line uses slash marks (///) to denote number of conductors",
                    "Identifying BIS symbols & counting wires in conduit single-line diagrams"),
                lesson("ee_06_design", 2, 2, PathwayStage.BEGINNER, 35, listOf("ee_06_design_sub_1", "ee_02_materials_sub_2"),
                    listOf("PVC/VIR/XLPE cable grades, switches, ceiling roses, DBs & MCB/RCCB/ELCB", "Wire colour codes (R-Y-B phases, Black neutral, Green earth)"),
                    "RCCB sensitivity: 30 mA (human shock protection), 300 mA (fire)",
                    "Selecting cable current rating, conduit size & MCB tripping curve (B/C/D)"),
                lesson("ee_06_design", 3, 3, PathwayStage.BEGINNER, 35, listOf("ee_06_design_sub_2"),
                    listOf("One-way, staircase two-way & corridor/godown switching circuits", "Standard domestic point ratings (Lamp 60W, Fan 60W, 5A socket 100W)"),
                    "Lighting/Fan Sub-Circuit Limit: max 800 W OR max 10 points",
                    "Calculating number of lighting sub-circuits & staircase 2-way wiring logic"),
                lesson("ee_06_design", 4, 4, PathwayStage.INTERMEDIATE, 30, listOf("ee_06_design_sub_3"),
                    listOf("Electric bell/buzzer, indicator lamp & fire/burglar alarm circuits", "Closed-circuit (fail-safe) vs open-circuit alarm wiring"),
                    "Low-voltage bell transformer (6–12V AC) for safe push-button loops",
                    "Tracing bell-indicator circuits & industrial annunciator alarm logic"),
                lesson("ee_06_design", 5, 5, PathwayStage.INTERMEDIATE, 40, listOf("ee_06_design_sub_3"),
                    listOf("Cleat, wood casing-capping, TRS batten, surface & concealed conduit systems", "IE Rules mounting heights (switchboard 1.3m, horizontal run 2.5–3m)"),
                    "Power Sub-Circuit Limit: max 3000 W OR max 2 outlets (15A/16A)",
                    "Internal wiring material estimation, diversity factor & permissible voltage drop (≤3%)"),
                lesson("ee_06_design", 6, 6, PathwayStage.INTERMEDIATE, 35, listOf("ee_06_design_sub_1", "ee_05_machines_sub_5"),
                    listOf("Orthographic & sectional views of transformer cores, bushings & motor stators", "Reading standard clearances, bolt circles & terminal box layouts"),
                    "Transformer core stepping (cruciform/3-step) improves iron space factor",
                    "Interpreting machine assembly features, cooling tubes & insulator fittings"),
                lesson("ee_06_design", 7, 7, PathwayStage.EXAM_LEVEL, 45, listOf("ee_06_design_sub_5", "ee_05_machines_sub_5"),
                    listOf("Output equation of rotating machines & transformers (specific magnetic/electric loadings)", "Complete installation design: cable sizing, main switch, earthing & costing"),
                    "Transformer Et = K√(kVA), Output Q = C0·D²·L·ns, Earth R < 1Ω (substation)",
                    "Motor wiring cable/MCB sizing (1.5× FLC), transformer EMF/turn & earthing design"),
                lesson("ee_06_design", 8, 8, PathwayStage.EXAM_LEVEL, 45, listOf("ee_05_machines_sub_3"),
                    listOf("Pole pitch (Z/P), back pitch (Yb), front pitch (Yf), resultant & commutator pitch (Yc)", "Progressive vs retrogressive simplex Lap & Wave windings + equalizer rings"),
                    "Lap: Yc = ±1, A = P | Wave: Yc = (2C ± 2)/P, A = 2 (must be integer!)",
                    "Computing Yb, Yf, Yc, dummy coils & equalizer ring placement in DC armatures")
            )
        ),

        // =========================================================================
        // PATHWAY TOPIC 07: Power Plant Engineering (7 official subtopics)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_07_power_plant",
            pathwayOrder = 7,
            prerequisiteTopicIds = listOf("ee_05_machines"),
            mustUnderstandFirstConcepts = listOf(
                "3-Phase Synchronous Generator (Alternator) & Ns = 120f/P (Machines)",
                "Basic mechanical work, power (Watts/kW/MW) & energy (kWh/MWh)",
                "Step-up power transformers for feeding grid transmission"
            ),
            formulaRevisionHighlight = "P(hydro) = 9.81·η·Q·H kW, Load Factor = Avg/Max, Diversity Factor > 1, PCF = Avg/Rated",
            numericalPracticeHighlight = "Hydro power kW, load/diversity/plant capacity factors, coal consumption & base-peak economics",
            lessons = listOf(
                lesson("ee_07_power_plant", 1, 1, PathwayStage.BEGINNER, 45, listOf("ee_05_machines_sub_7"),
                    listOf("Rankine steam cycle: coal → boiler → superheater → turbine → condenser", "Purpose of economizer (preheats water), air preheater & ESP (fly ash)"),
                    "Overall η(thermal) = η(boiler) × η(turbine) × η(alternator) ≈ 30–38%",
                    "Thermal plant overall efficiency, coal kg/kWh & BHEL boiler auxiliary questions"),
                lesson("ee_07_power_plant", 2, 2, PathwayStage.BEGINNER, 45, listOf("ee_05_machines_sub_7"),
                    listOf("Potential energy of stored water → penstock → hydraulic turbine → alternator", "Turbine selection by head: Pelton (high), Francis (medium), Kaplan (low)"),
                    "P = 9.81 · η · Q · H (kW), Surge tank protects penstock from water hammer",
                    "Hydroelectric power output kW, catchment discharge Q & turbine matching"),
                lesson("ee_07_power_plant", 4, 3, PathwayStage.BEGINNER, 30, listOf("ee_07_power_plant_sub_1"),
                    listOf("Diesel engine prime mover for quick-start standby/peak power", "High running fuel cost but low capital cost & compact footprint"),
                    "Thermal efficiency ~35–42%, start-up time < 2 minutes",
                    "Fuel consumption per kWh & ideal role of diesel plants (peak/emergency)"),
                lesson("ee_07_power_plant", 3, 4, PathwayStage.INTERMEDIATE, 45, listOf("ee_07_power_plant_sub_1"),
                    listOf("Controlled U-235 nuclear fission chain reaction", "Moderator (D2O/graphite slows neutrons) vs Control Rods (Cadmium/Boron absorb)"),
                    "E = Δm·c² (1 kg U-235 ≈ 2,700–3,000 tonnes of coal equivalent)",
                    "PWR/BWR/CANDU/FBR reactor materials, coolant roles & base-load economics"),
                lesson("ee_07_power_plant", 5, 5, PathwayStage.INTERMEDIATE, 35, listOf("ee_07_power_plant_sub_1"),
                    listOf("Brayton cycle: Compressor → Combustion Chamber → Gas Turbine", "Regeneration, reheating, intercooling & Combined Cycle (CCGT η ~55–60%)"),
                    "Net Work = W_turbine - W_compressor; fast peak start (~10–15 min)",
                    "Gas turbine vs steam turbine efficiency, compression ratio & CCGT advantages"),
                lesson("ee_07_power_plant", 7, 6, PathwayStage.INTERMEDIATE, 40, listOf("ee_01_basic_ee_sub_3", "ee_03_electronics_sub_1"),
                    listOf("Solar PV cell (PN junction), Wind turbine (Betz limit 59.3%), Biomass, Tidal & Geothermal", "Grid-tied inverter & MPPT basics for renewable integration"),
                    "Wind Power: P = ½·ρ·A·v³·Cp (varies with cube of wind speed!)",
                    "Wind speed-power cube law, solar irradiance/fill factor & clean energy trivia"),
                lesson("ee_07_power_plant", 6, 7, PathwayStage.EXAM_LEVEL, 45, listOf("ee_07_power_plant_sub_1", "ee_07_power_plant_sub_2", "ee_07_power_plant_sub_3"),
                    listOf("Load curve & load duration curve: Base Load (Nuclear, Run-of-river, Thermal) vs Peak Load (Pumped Hydro, Gas, Diesel)", "Tariff structure & economic load dispatch"),
                    "LF = Avg/Max (<1), DF = ΣMax/Simultaneous Max (>1), PUF = Max/Capacity",
                    "Load factor, diversity factor, reserve capacity & multi-plant generation cost")
            )
        ),

        // =========================================================================
        // PATHWAY TOPIC 08: Transmission and Distribution (14 official subtopics — 12% WEIGHT)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_08_trans_dist",
            pathwayOrder = 8,
            prerequisiteTopicIds = listOf("ee_01_basic_ee", "ee_04_instruments", "ee_05_machines"),
            mustUnderstandFirstConcepts = listOf(
                "3-Phase AC power P = √3·VL·IL·cosφ & per-phase RLC impedance (Basic EE)",
                "Power transformers & per-unit impedance basics (Machines)",
                "CT & PT instrument transformers feeding protective relays (Instruments)"
            ),
            formulaRevisionHighlight = "AD-BC=1, SIL=V²/Zc, Sag=wL²/(8T), η_str=V/(n·Vn), If(LG)=3Ea/(Z1+Z2+Z0), Imaking=2.55·Ib",
            numericalPracticeHighlight = "String efficiency, sag, PF capacitor kVAR, Kelvin's law, symmetrical/LG faults & CB MVA rating",
            lessons = listOf(
                // --- Stage 1: Beginner Foundation (4 lessons) ---
                lesson("ee_08_trans_dist", 2, 1, PathwayStage.BEGINNER, 35, listOf("ee_02_materials_sub_2", "ee_02_materials_sub_3"),
                    listOf("ACSR conductors, steel towers, pin/suspension/strain insulators & cross-arms", "Why high voltage reduces line current (I ∝ 1/V) and I²R loss (∝ 1/V²)"),
                    "Conductor Volume ∝ 1 / (V² · cos²φ)",
                    "Insulator type vs voltage level (Pin ≤33kV, Suspension >33kV) & ACSR steel core role"),
                lesson("ee_08_trans_dist", 1, 2, PathwayStage.BEGINNER, 45, listOf("ee_08_trans_dist_sub_2", "ee_01_basic_ee_sub_9"),
                    listOf("Line R, L, C parameters; Short (<80km), Medium (80–200km) & Long (>200km) lines", "Skin effect, Proximity effect, Corona & Ferranti effect (Vr > Vs at light load)"),
                    "AD - BC = 1, A = D; SIL = V_LL² / Zc, Zc = √(L/C) ≈ 400Ω (overhead)",
                    "ABCD parameter identities, Ferranti voltage rise & corona critical voltage"),
                lesson("ee_08_trans_dist", 5, 3, PathwayStage.BEGINNER, 40, listOf("ee_08_trans_dist_sub_2"),
                    listOf("Feeder (sized for current), Distributor (sized for voltage drop) & Service Mains", "Radial vs Ring-Main vs Interconnected distribution reliability"),
                    "Permissible consumer voltage variation: ±6% (LV/MV)",
                    "DC/AC distributor voltage drop at tapped loads (fed one end & both ends)"),
                lesson("ee_08_trans_dist", 6, 4, PathwayStage.BEGINNER, 35, listOf("ee_08_trans_dist_sub_5"),
                    listOf("RCC/steel tubular poles, stay/guy wires, pole-mounted 11kV/415V substations", "Guard wires, anti-climbing devices & phase-to-earth clearances"),
                    "Standard Indian distribution: 11 kV primary, 415V/240V 3-Φ 4-wire secondary",
                    "Distribution pole hardware, neutral earthing & transformer mounting rules"),
                // --- Stage 2: Intermediate Core (5 lessons) ---
                lesson("ee_08_trans_dist", 3, 5, PathwayStage.INTERMEDIATE, 35, listOf("ee_08_trans_dist_sub_1"),
                    listOf("Kelvin's Law: optimal conductor area balances capital depreciation & annual I²R loss", "Why EHV/HVDC is economic over long distances"),
                    "Kelvin's Law: Annual variable capital cost = Annual energy loss cost (P2 = P3)",
                    "Economic transmission voltage formula (V ≈ 5.5√(L/1.6 + P/150)) & Kelvin's law"),
                lesson("ee_08_trans_dist", 4, 6, PathwayStage.INTERMEDIATE, 45, listOf("ee_08_trans_dist_sub_2"),
                    listOf("Sag vs conductor tension, wind & ice loading", "Suspension insulator disc voltage distribution & grading/guard ring methods"),
                    "Sag S = w·L²/(8T), String Efficiency η = V / (n · V_nearest)",
                    "Sag with wind/ice, unequal tower supports & 3-disc string efficiency numericals"),
                lesson("ee_08_trans_dist", 7, 7, PathwayStage.INTERMEDIATE, 45, listOf("ee_01_basic_ee_sub_9", "ee_05_machines_sub_11"),
                    listOf("Lagging reactive power kVAR raises line current & lowers transformer kW capacity", "Shunt capacitor banks & over-excited synchronous condensers"),
                    "Qc (kVAR) = P · (tanφ1 - tanφ2), C = Qc / (ω·V²)",
                    "Required capacitor bank kVAR & µF per phase to raise PF from 0.7 to 0.95"),
                lesson("ee_08_trans_dist", 8, 8, PathwayStage.INTERMEDIATE, 40, listOf("ee_02_materials_sub_3", "ee_08_trans_dist_sub_1"),
                    listOf("Cable layers: Core → Paper/XLPE Insulation → Lead Sheath → Bedding → Armouring → Serving", "Dielectric stress peaks at conductor surface (gmax); capacitance grading & intersheaths"),
                    "gmax = V / (r·ln(R/r)), Optimal R/r = e = 2.718, Charging Ic = ω·C·Vph",
                    "Cable dielectric stress, insulation resistance R_ins ∝ 1/L & 3-core capacitance"),
                lesson("ee_08_trans_dist", 9, 9, PathwayStage.INTERMEDIATE, 30, listOf("ee_03_electronics_sub_11", "ee_08_trans_dist_sub_1"),
                    listOf("Power Line Carrier Communication (PLCC) sending 50–500 kHz signals over HV lines", "Wave trap (blocks HF from substation), coupling capacitor & line matching unit"),
                    "PLCC Band: 50–500 kHz; Wave trap = parallel LC tuned to carrier frequency",
                    "Role of wave trap, coupling capacitor & carrier-aided distance protection"),
                // --- Stage 3: BHEL Exam-Level (5 lessons) ---
                lesson("ee_08_trans_dist", 10, 10, PathwayStage.EXAM_LEVEL, 50, listOf("ee_08_trans_dist_sub_1", "ee_05_machines_sub_7"),
                    listOf("Per-unit system & Symmetrical components (Positive, Negative, Zero sequence)", "Most common fault (LG ~70%) vs most severe (3-Φ / solid LG near generator)"),
                    "3-Φ Fault MVA = Base MVA / %Xpu | LG Fault: If = 3Ea / (Z1 + Z2 + Z0)",
                    "Per-unit reactance base conversion, short-circuit MVA & LG/LL fault current"),
                lesson("ee_08_trans_dist", 11, 11, PathwayStage.EXAM_LEVEL, 45, listOf("ee_08_trans_dist_sub_10"),
                    listOf("Arc extinction at current zero, restriking voltage (RRRV) & current chopping", "Oil, Air-Blast, Vacuum (11–33kV) & SF6 (EHV 132–765kV) circuit breakers"),
                    "Making Current = 2.55 × Symm. Breaking Current; Breaking MVA = √3·VL·Ib",
                    "Circuit breaker making/breaking capacity, isolator vs CB & SF6 properties"),
                lesson("ee_08_trans_dist", 12, 12, PathwayStage.EXAM_LEVEL, 45, listOf("ee_08_trans_dist_sub_11", "ee_04_instruments_sub_11"),
                    listOf("Primary vs backup protection; Plug Setting Multiplier (PSM) & Time Multiplier (TMS)", "Merz-Price Differential (transformer/alternator), Buchholz (gas) & Mho Distance relays"),
                    "PSM = Fault Current / (CT Ratio × Relay Plug Setting)",
                    "Relay PSM/operating time, Buchholz angle (3–9°), Mho (long) vs Reactance (short line)"),
                lesson("ee_08_trans_dist", 13, 13, PathwayStage.EXAM_LEVEL, 40, listOf("ee_08_trans_dist_sub_1", "ee_08_trans_dist_sub_12"),
                    listOf("Travelling waves & lightning/switching surges; insulation coordination (BIL)", "Overhead ground wire, rod gap, horn gap, ZnO gapless surge arrester & Petersen coil"),
                    "Reflected wave Γ = (ZL - Z0)/(ZL + Z0); Transmission τ = 2ZL/(ZL + Z0)",
                    "Travelling wave reflection at open/short/cable junction & arrester placement"),
                lesson("ee_08_trans_dist", 14, 14, PathwayStage.EXAM_LEVEL, 35, listOf("ee_08_trans_dist_sub_11", "ee_08_trans_dist_sub_13"),
                    listOf("Indoor, Outdoor, Pole-mounted & SF6 Gas Insulated Substations (GIS)", "Single bus, Double bus, Main-and-Transfer & Breaker-and-a-Half schemes"),
                    "GIS occupies ~10–20% area of conventional AIS substation",
                    "Substation equipment sequence (LA → Wave Trap → CVT → Isolator → CT → CB) & busbar selection")
            )
        ),

        // =========================================================================
        // PATHWAY TOPIC 09: Power Electronics (15 official subtopics — 10% WEIGHT)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_09_power_elec",
            pathwayOrder = 9,
            prerequisiteTopicIds = listOf("ee_01_basic_ee", "ee_03_electronics", "ee_05_machines"),
            mustUnderstandFirstConcepts = listOf(
                "PN junction diode, BJT & MOSFET switching regions (Electronics)",
                "AC sine wave phase angle & inductive load energy ½LI² (Basic EE)",
                "DC motor speed N ∝ Va and 3-Φ Induction Motor V/f control (Machines)"
            ),
            formulaRevisionHighlight = "1-Φ Full: Vo=(2Vm/π)cosα, 3-Φ Full: Vo=(3Vml/π)cosα, Buck: Vo=D·Vs, Boost: Vo=Vs/(1-D)",
            numericalPracticeHighlight = "Controlled rectifier average DC Vo(α), Buck/Boost duty ratio D, snubber dv/dt & inverter harmonics",
            lessons = listOf(
                // --- Stage 1: Beginner Foundation (4 lessons) ---
                lesson("ee_09_power_elec", 1, 1, PathwayStage.BEGINNER, 30, listOf("ee_03_electronics_sub_1", "ee_01_basic_ee_sub_7"),
                    listOf("Why switching (ON/OFF) gives ~95% efficiency vs linear resistive drop", "4 conversion families: AC→DC (Rectifier), DC→DC (Chopper), DC→AC (Inverter), AC→AC"),
                    "Power Switch Ideal Loss = V_on · I_on ≈ 0 (ON) and V_off · I_off ≈ 0 (OFF)",
                    "Matching industrial converters (SMPS, UPS, VFD, HVDC) to converter categories"),
                lesson("ee_09_power_elec", 2, 2, PathwayStage.BEGINNER, 35, listOf("ee_09_power_elec_sub_1"),
                    listOf("Power diode PIN drift layer for high reverse blocking voltage", "Reverse recovery time trr, Schottky (fast, low V) vs Fast-recovery diodes"),
                    "Softness Factor S = tb / ta, Peak Reverse Recovery Irr",
                    "Freewheeling diode action with RL loads & reverse recovery loss calculations"),
                lesson("ee_09_power_elec", 3, 3, PathwayStage.BEGINNER, 45, listOf("ee_09_power_elec_sub_2", "ee_03_electronics_sub_2"),
                    listOf("SCR 4-layer PNPN two-transistor analogy & 3 terminals (Anode, Cathode, Gate)", "Latching current IL (turn-on) > Holding current IH (turn-off) — Gate loses control once ON!"),
                    "IL > IH (typically IL ≈ 2–3 × IH); dv/dt → RC Snubber, di/dt → Series L",
                    "SCR V-I quadrants, latching/holding current & gate firing trigger numericals"),
                lesson("ee_09_power_elec", 11, 4, PathwayStage.BEGINNER, 40, listOf("ee_09_power_elec_sub_3"),
                    listOf("Turn-on methods (Gate, Forward breakover, dv/dt, Temp, Light) & Turn-off commutation", "Natural (line) commutation vs Forced commutation (Classes A–F)"),
                    "Circuit turn-off time tc must be > SCR turn-off time tq (tc > tq)",
                    "Commutation class identification, UJT relaxation trigger & string efficiency"),
                // --- Stage 2: Intermediate Core (6 lessons) ---
                lesson("ee_09_power_elec", 4, 5, PathwayStage.INTERMEDIATE, 40, listOf("ee_03_electronics_sub_4", "ee_09_power_elec_sub_1"),
                    listOf("Power BJT (second breakdown), Power MOSFET (positive TC, fast MHz) & IGBT (MOSFET gate + BJT power)", "Safe Operating Area (SOA) & heat-sink thermal resistance"),
                    "Tj - Ta = Pd · (Rθjc + Rθcs + Rθsa)",
                    "Comparing MOSFET vs IGBT vs SCR frequency/power ratings & heat sink ΔT"),
                lesson("ee_09_power_elec", 10, 6, PathwayStage.INTERMEDIATE, 35, listOf("ee_09_power_elec_sub_3", "ee_09_power_elec_sub_4"),
                    listOf("TRIAC (bidirectional AC switch), DIAC (trigger), GTO (gate turn-off) & IGCT", "Series/parallel SCR string voltage-sharing resistors & derating factor"),
                    "String Efficiency = Actual Rating / (n × Single Device Rating), DRF = 1 - η",
                    "Series SCR static/dynamic equalizing R-C & matching TRIAC/GTO/IGBT"),
                lesson("ee_09_power_elec", 5, 7, PathwayStage.INTERMEDIATE, 50, listOf("ee_09_power_elec_sub_3", "ee_09_power_elec_sub_2"),
                    listOf("Phase-angle control (firing angle α) on 1-Φ Half/Semi/Full & 3-Φ Full converters", "Effect of freewheeling diode (prevents negative Vo & improves input PF)"),
                    "1-Φ Full: Vo = (2Vm/π)cosα | 1-Φ Semi: Vo = (Vm/π)(1+cosα) | 3-Φ Full: (3Vml/π)cosα",
                    "Average DC output voltage at α = 30°/60°/90°, inverter mode (α > 90°) & TUF"),
                lesson("ee_09_power_elec", 6, 8, PathwayStage.INTERMEDIATE, 40, listOf("ee_09_power_elec_sub_5", "ee_09_power_elec_sub_10"),
                    listOf("Back-to-back anti-parallel SCRs or TRIAC controlling RMS AC output", "Integral-cycle (ON-OFF) vs Phase-angle control + Cycloconverter (f_out < f_in)"),
                    "1-Φ AC Controller RMS: Vo = Vs·√((1/π)[(π-α) + sin(2α)/2])",
                    "AC voltage controller RMS output, lamp dimmer/heater control & cycloconverters"),
                lesson("ee_09_power_elec", 7, 9, PathwayStage.INTERMEDIATE, 45, listOf("ee_09_power_elec_sub_4", "ee_01_basic_ee_sub_8"),
                    listOf("High-frequency DC-to-DC switching with duty cycle D = Ton / T", "Step-Down (Buck), Step-Up (Boost), Buck-Boost & 4-quadrant Class E choppers"),
                    "Buck: Vo = D·Vs | Boost: Vo = Vs/(1-D) | Buck-Boost: Vo = -D·Vs/(1-D)",
                    "Buck/Boost output voltage, duty cycle D, ripple current & regenerative braking"),
                lesson("ee_09_power_elec", 8, 10, PathwayStage.INTERMEDIATE, 45, listOf("ee_09_power_elec_sub_4", "ee_01_basic_ee_sub_9"),
                    listOf("DC-to-AC Half-Bridge, Full-Bridge & 3-Φ (180° vs 120° conduction) VSI inverters", "PWM (Single, Multiple, Sinusoidal SPWM) for voltage control & harmonic elimination"),
                    "1-Φ Full Bridge Fundamental V1rms = (4Vs)/(π√2) = 0.9·Vs; 180° mode: 3 switches ON",
                    "Inverter fundamental RMS voltage, conduction modes & pulse-width elimination"),
                // --- Stage 3: BHEL Exam-Level (5 lessons) ---
                lesson("ee_09_power_elec", 9, 11, PathwayStage.EXAM_LEVEL, 35, listOf("ee_09_power_elec_sub_7", "ee_09_power_elec_sub_8"),
                    listOf("SMPS (Flyback, Forward, Push-Pull) high-frequency transformer isolation", "Online vs Offline UPS topologies, battery backup & power quality"),
                    "Online UPS transfer time = 0 ms (double conversion AC→DC→AC)",
                    "SMPS vs linear PSU efficiency, UPS battery Ah sizing & surge protection"),
                lesson("ee_09_power_elec", 12, 12, PathwayStage.EXAM_LEVEL, 35, listOf("ee_09_power_elec_sub_5", "ee_09_power_elec_sub_6"),
                    listOf("Static tap-changer, solid-state relays, battery chargers, HVDC & SVC/STATCOM", "Zero-voltage switching (ZVS) reducing EMI"),
                    "HVDC uses 12-pulse thyristor bridges (eliminates 5th & 7th harmonics)",
                    "Industrial thyristor applications, static VAR compensation & harmonic order"),
                lesson("ee_09_power_elec", 13, 13, PathwayStage.EXAM_LEVEL, 45, listOf("ee_09_power_elec_sub_5", "ee_09_power_elec_sub_7", "ee_05_machines_sub_22"),
                    listOf("Separately-excited DC motor dual-converter/chopper 4-quadrant drive", "3-Φ Induction Motor VSI-VFD, stator voltage control & Slip Power Recovery (Kramer/Scherbius)"),
                    "DC Drive: N = (Vo - IaRa)/(k·Φ) with Vo = (2Vm/π)cosα or D·Vs",
                    "Firing angle α for target DC motor speed & Scherbius sub/super-synchronous control"),
                lesson("ee_09_power_elec", 14, 14, PathwayStage.EXAM_LEVEL, 35, listOf("ee_05_machines_sub_20", "ee_09_power_elec_sub_13"),
                    listOf("Interfacing PLC digital/analog (0–10V / 4–20mA) I/O with VFDs & thyristor drives", "Optocoupler isolation & industrial Modbus/Profibus drive control"),
                    "Analog 4–20 mA maps linearly to 0–50 Hz VFD frequency command",
                    "PLC-to-VFD speed reference scaling & opto-isolated fault interlocks"),
                lesson("ee_09_power_elec", 15, 15, PathwayStage.EXAM_LEVEL, 40, listOf("ee_04_instruments_sub_10", "ee_09_power_elec_sub_13"),
                    listOf("Closed-loop position/velocity servomechanism: error detector → amplifier → servomotor", "High R/X drag-cup AC servomotor (prevents single-phasing) & DC servomotor"),
                    "AC Servomotor X/R ratio kept LOW for negative-slope linear torque-speed curve",
                    "Servomechanism feedback stability, damping & AC vs DC servomotor exam questions")
            )
        ),

        // =========================================================================
        // PATHWAY TOPIC 10: Electric Traction (8 official subtopics — 6% WEIGHT)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_10_traction",
            pathwayOrder = 10,
            prerequisiteTopicIds = listOf("ee_05_machines", "ee_08_trans_dist", "ee_09_power_elec"),
            mustUnderstandFirstConcepts = listOf(
                "DC Series motor (T ∝ Ia²) & 3-Φ VVVF Induction Motor characteristics (Machines)",
                "Step-down substations & circuit breaker protection (Transmission & Distribution)",
                "Controlled rectifiers & inverters for onboard locomotive conversion (Power Electronics)"
            ),
            formulaRevisionHighlight = "Indian OHE: 25 kV 1-Φ 50 Hz AC, Ft = 277.8·Me·α + 98.1·M·G + M·r (N), Specific Energy Wh/tonne-km",
            numericalPracticeHighlight = "Trapezoidal/quadrilateral speed-time curves, tractive effort Ft, adhesive weight & specific energy consumption",
            lessons = listOf(
                lesson("ee_10_traction", 2, 1, PathwayStage.BEGINNER, 35, listOf("ee_08_trans_dist_sub_14"),
                    listOf("Track electrification systems: 25 kV 1-Φ 50 Hz AC (Indian Railways) vs 750V/1500V DC (Metro)", "Traction substation (132/220 kV → 25 kV) with neutral section phase separation"),
                    "Indian Railways Standard: 25 kV, 1-Φ, 50 Hz AC (40–50 km substation spacing)",
                    "Comparing DC vs 1-Φ AC vs 3-Φ AC vs composite Kando traction systems"),
                lesson("ee_10_traction", 1, 2, PathwayStage.BEGINNER, 40, listOf("ee_05_machines_sub_6", "ee_05_machines_sub_22", "ee_10_traction_sub_2"),
                    listOf("Ideal traction motor traits: high starting torque, simple speed control, overload capability", "DC Series motor (T ∝ Ia²) vs modern 3-Φ VVVF Induction motor locomotives (WAP-7/WAG-9)"),
                    "Series-Parallel control saves energy during starting; Regenerative braking returns power",
                    "Traction motor selection, rheostatic vs regenerative braking & series-parallel transition"),
                lesson("ee_10_traction", 3, 3, PathwayStage.INTERMEDIATE, 45, listOf("ee_10_traction_sub_1"),
                    listOf("Speed-time curve phases: Notching → Speed curve → Free running → Coasting → Braking", "Tractive effort components: acceleration + gradient + train resistance"),
                    "Ft = 277.8·Me·α + 98.1·M·G + M·r (N), Max Ft ≤ µ·Wa·g (Adhesion limit)",
                    "Trapezoidal speed-time distance/crest speed, tractive effort & specific energy numericals"),
                lesson("ee_10_traction", 4, 4, PathwayStage.INTERMEDIATE, 35, listOf("ee_09_power_elec_sub_5", "ee_10_traction_sub_2"),
                    listOf("Locomotive step-down tap-changer transformer + silicon bridge/thyristor rectifier", "DC smoothing reactor & modern 4-quadrant PWM IGBT traction converter"),
                    "Onboard 25 kV AC → Tap-changer → Rectifier → Traction Motors / VVVF Inverter",
                    "Locomotive power conversion chain, power factor & harmonic filtering questions"),
                lesson("ee_10_traction", 5, 5, PathwayStage.INTERMEDIATE, 35, listOf("ee_08_trans_dist_sub_4", "ee_10_traction_sub_2"),
                    listOf("Catenary wire + droppers + grooved copper contact wire (staggered to avoid pantograph groove)", "Single/compound catenary, auto-tensioning weights & pantograph collector"),
                    "Contact wire height ≈ 5.5 m; stagger ±200 mm for uniform pantograph wear",
                    "OHE components, neutral section purpose, feeder/sectioning posts (SSP/SP)"),
                lesson("ee_10_traction", 8, 6, PathwayStage.INTERMEDIATE, 30, listOf("ee_10_traction_sub_5"),
                    listOf("Running rails act as return current path to traction substation", "Rail impedance bonds, booster transformers & return conductor (reducing telecom interference)"),
                    "Booster Transformer (1:1 ratio) forces return current into return feeder",
                    "Rail bonding, stray current electrolysis & telecom inductive interference remedies"),
                lesson("ee_10_traction", 6, 7, PathwayStage.EXAM_LEVEL, 35, listOf("ee_10_traction_sub_8"),
                    listOf("Fail-safe train detection: train axles short-circuit the track relay to drop it (Red signal)", "DC track circuit vs AC immune track circuit (83.3 Hz / audio frequency) in 25 kV AC areas"),
                    "Track occupied → Relay de-energized (dropped) → Red aspect (fail-safe)",
                    "Insulated rail joints, impedance bond function & AC-immunized signalling"),
                lesson("ee_10_traction", 7, 8, PathwayStage.EXAM_LEVEL, 30, listOf("ee_10_traction_sub_2", "ee_08_trans_dist_sub_9"),
                    listOf("Traction Power Controller (TPC) SCADA remote control of TSS, SP & SSP interrupters", "RTU telemetry, remote breaker trip/close & rapid fault isolation"),
                    "SCADA monitors 25 kV feeders, BM/CB status & emergency neutral-section bridging",
                    "Remote control mimic board functions, RTU links & substation fault isolation")
            )
        ),

        // =========================================================================
        // PATHWAY TOPIC 11: Microprocessors Development System (8 official subtopics — 6% WEIGHT)
        // =========================================================================
        PathwayTopicSpec(
            topicId = "ee_11_microprocessors",
            pathwayOrder = 11,
            prerequisiteTopicIds = listOf("ee_03_electronics"),
            mustUnderstandFirstConcepts = listOf(
                "Binary & Hexadecimal numbering and 2's complement arithmetic (Electronics: Digital)",
                "Logic gates, decoders, latches & flip-flops (Electronics: Digital)",
                "Address/Data/Control bus concept (Electronics: Microprocessors intro)"
            ),
            formulaRevisionHighlight = "8085: 8-bit data, 16-bit addr (64 KB), Flags [S|Z|X|AC|X|P|X|CY], Vector = RST n × 8 (Hex)",
            numericalPracticeHighlight = "Memory address range decoding, flag status after ADD/SUB, RST vector hex addresses & 8255 control word",
            lessons = listOf(
                lesson("ee_11_microprocessors", 1, 1, PathwayStage.BEGINNER, 30, listOf("ee_03_electronics_sub_8", "ee_03_electronics_sub_10"),
                    listOf("CPU + Memory (ROM/RAM) + I/O connected via Address, Data & Control buses", "Instruction cycle, machine cycle & T-state clock timing"),
                    "Max Memory = 2^N locations (N = address lines); 8085 clock ≈ 3 MHz (crystal 6 MHz)",
                    "Calculating memory size, address lines needed for 4KB/8KB chips & T-state duration"),
                lesson("ee_11_microprocessors", 2, 2, PathwayStage.BEGINNER, 45, listOf("ee_11_microprocessors_sub_1"),
                    listOf("8085 internal registers: Accumulator (A), B-C-D-E-H-L, 16-bit PC & SP", "5 Flag bits (S, Z, AC, P, CY), multiplexed AD0–AD7 + ALE latch & 5 hardware interrupts"),
                    "Priority: TRAP(0024H) > RST7.5(003CH) > RST6.5(0034H) > RST5.5(002CH) > INTR",
                    "8085 pin functions (ALE, HOLD/HLDA, READY), flag bits after arithmetic & interrupt vectors"),
                lesson("ee_11_microprocessors", 3, 3, PathwayStage.INTERMEDIATE, 40, listOf("ee_11_microprocessors_sub_2"),
                    listOf("Memory-Mapped I/O (16-bit addr, MEMR/MEMW) vs I/O-Mapped I/O (8-bit addr, IN/OUT, 256 ports)", "Programmed I/O (polling), Interrupt-driven I/O & DMA data transfer"),
                    "I/O-Mapped uses IO/M' = 1 & 256 ports; Memory-Mapped uses IO/M' = 0 & full 64 KB space",
                    "Comparing Memory-Mapped vs I/O-Mapped instructions & DMA HOLD/HLDA handshake"),
                lesson("ee_11_microprocessors", 4, 4, PathwayStage.INTERMEDIATE, 45, listOf("ee_11_microprocessors_sub_3"),
                    listOf("Programmable peripheral chips extending 8085 capabilities", "8255 PPI (24 I/O lines, Modes 0/1/2 + BSR), 8253/8254 Timer, 8251 USART, 8259 PIC & 8257 DMA"),
                    "8255 Ports: PA(8), PB(8), PC-upper(4), PC-lower(4); Control bit D7=1 (I/O), D7=0 (BSR)",
                    "Matching Intel 82xx support IC numbers to functions & 8255 mode control word"),
                lesson("ee_11_microprocessors", 5, 5, PathwayStage.INTERMEDIATE, 35, listOf("ee_11_microprocessors_sub_4"),
                    listOf("Interfacing ADC (0808/0809), DAC (0808), stepper motors, temperature & speed control", "Real-time industrial monitoring & digital protective relays"),
                    "8-bit ADC/DAC resolution = Vref / (2^8 - 1) = Vref / 255",
                    "ADC step size mV, stepper angle per pulse & microprocessor industrial control loops"),
                lesson("ee_11_microprocessors", 6, 6, PathwayStage.EXAM_LEVEL, 40, listOf("ee_11_microprocessors_sub_2"),
                    listOf("8086 16-bit microprocessor (20-bit address = 1 MB, BIU/EU pipelining, segmented memory)", "8051 8-bit microcontroller (on-chip 4KB ROM, 128B RAM, 4 I/O ports, 2 timers, UART)"),
                    "8086 Physical Address = (Segment Register × 10H) + Offset (20-bit = 1 MB)",
                    "8086 physical address calculation & Microprocessor vs Microcontroller comparison"),
                lesson("ee_11_microprocessors", 7, 7, PathwayStage.EXAM_LEVEL, 35, listOf("ee_11_microprocessors_sub_3", "ee_11_microprocessors_sub_4"),
                    listOf("Address decoding (3-to-8 decoder 74LS138), wait-state insertion & bus buffering", "Assembler, cross-assembler, linker, loader & EPROM programming in MDS"),
                    "Chip Select CS' active low maps exact start-to-end Hex address range",
                    "Determining start/end Hex addresses of RAM/EPROM chips from decoder logic"),
                lesson("ee_11_microprocessors", 8, 8, PathwayStage.EXAM_LEVEL, 35, listOf("ee_11_microprocessors_sub_7"),
                    listOf("Hardware vs software debugging: single-stepping, breakpoints & register inspection", "In-Circuit Emulator (ICE), Logic Analyzer, Signature Analyzer & Watchdog Timer"),
                    "Logic Analyzer captures multi-channel timing/state; ICE replaces target CPU",
                    "Selecting ICE, Logic Analyzer, Signature Analyzer or Simulator for fault scenarios")
            )
        )
    )
}
