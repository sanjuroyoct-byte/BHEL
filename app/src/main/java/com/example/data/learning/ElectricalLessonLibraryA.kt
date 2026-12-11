package com.example.data.learning

internal data class TopicLessonPack(
    val topicId: String,
    val subject: String,
    val topicTitle: String,
    val defaultDiagram: DiagramType,
    val baseExplanation: List<String>,
    val definitions: List<DefinitionItem>,
    val formulas: List<FormulaItem>,
    val solvedNumericals: List<SolvedNumerical>,
    val examPoints: List<String>,
    val commonMistakes: List<String>,
    val practiceMcqs: List<LessonMcq>,
    val shortRevisionNotes: List<String>,
    val subtopicIntros: Map<String, Pair<String, DiagramType>> = emptyMap()
)

internal object ElectricalLessonLibraryA {

    val packs: Map<String, TopicLessonPack> = mapOf(
        "ee_01_basic_ee" to TopicLessonPack(
            topicId = "ee_01_basic_ee",
            subject = "Electrical Engineering",
            topicTitle = "Basic Electrical Engineering",
            defaultDiagram = DiagramType.OHM_DC_CIRCUIT,
            baseExplanation = listOf(
                "Think of electricity like water flowing through pipes: Voltage (V) is the water pressure pushing electrons, Current (I) is the flow rate of electrons per second, and Resistance (R) is the narrowness of the pipe resisting that flow.",
                "In D.C. (Direct Current) circuits, current flows in one steady direction. In A.C. (Alternating Current) circuits, current reverses direction smoothly in a sine wave 50 times per second (50 Hz in India).",
                "Capacitors store energy in an electric field (and oppose sudden voltage changes), while Inductors store energy in a magnetic field (and oppose sudden current changes). When R, L, and C are combined in A.C., inductive reactance XL and capacitive reactance XC fight each other—when they become equal, the circuit reaches Resonance."
            ),
            definitions = listOf(
                DefinitionItem("Ohm's Law", "At constant temperature, current through a conductor is directly proportional to applied voltage: V = I · R."),
                DefinitionItem("Kirchhoff's Current Law (KCL)", "Total current entering any circuit junction equals total current leaving it (conservation of charge)."),
                DefinitionItem("Kirchhoff's Voltage Law (KVL)", "Algebraic sum of all voltages around any closed circuit loop is zero (conservation of energy)."),
                DefinitionItem("Power Factor (cos φ)", "Ratio of true power (W) to apparent power (VA), representing how effectively supplied power is converted into useful work."),
                DefinitionItem("Resonance", "Condition in an A.C. RLC circuit where XL = XC, total impedance is purely resistive (Z = R), and power factor becomes unity (1.0).")
            ),
            formulas = listOf(
                FormulaItem("Ohm's Law & Electrical Power", "V = I · R   |   P = V · I = I² · R = V² / R", "V = Voltage (Volts, V), I = Current (Amperes, A), R = Resistance (Ohms, Ω), P = Power (Watts, W)"),
                FormulaItem("Energy Stored in C and L", "Ec = ½ · C · V²   |   EL = ½ · L · I²", "Ec, EL = Energy (Joules, J), C = Capacitance (Farads, F), L = Inductance (Henries, H)"),
                FormulaItem("Series RLC Impedance & Resonance", "Z = √[R² + (XL − XC)²]   |   fr = 1 / (2π√(LC))", "Z = Impedance (Ω), XL = 2πfL (Ω), XC = 1/(2πfC) (Ω), fr = Resonant frequency (Hz)"),
                FormulaItem("RL & RC Transient Time Constants", "τ_RC = R · C   |   τ_RL = L / R", "τ = Time constant (seconds, s), R = Resistance (Ω), C = Capacitance (F), L = Inductance (H)"),
                FormulaItem("3-Phase Balanced Power", "P = √3 · VL · IL · cos φ", "VL = Line voltage (V), IL = Line current (A), cos φ = Power factor (dimensionless), P = Active power (W)")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "A series RLC circuit has R = 10 Ω, L = 100 mH, and C = 10 μF. Find its resonant angular frequency ω0 and resonant frequency fr.",
                    given = "R = 10 Ω, L = 100 mH = 0.1 H, C = 10 μF = 10 × 10⁻⁶ F",
                    formulaUsed = "ω0 = 1 / √(L · C)   and   fr = ω0 / (2π)",
                    steps = listOf(
                        "Step 1: Multiply L and C in base SI units → L × C = 0.1 × 10 × 10⁻⁶ = 10⁻⁶.",
                        "Step 2: Take square root → √(10⁻⁶) = 10⁻³.",
                        "Step 3: Compute ω0 = 1 / 10⁻³ = 1000 rad/s.",
                        "Step 4: Convert to Hertz → fr = 1000 / (2 × 3.1416) ≈ 159.15 Hz."
                    ),
                    finalAnswer = "ω0 = 1000 rad/s  (fr ≈ 159.15 Hz)"
                ),
                SolvedNumerical(
                    problem = "A 12 V DC battery with internal resistance 1 Ω is connected to a 5 Ω load resistor. Calculate the circuit current and power delivered to the load.",
                    given = "E = 12 V, r = 1 Ω, RL = 5 Ω",
                    formulaUsed = "I = E / (r + RL)   and   PL = I² · RL",
                    steps = listOf(
                        "Step 1: Total series resistance R_total = 1 Ω + 5 Ω = 6 Ω.",
                        "Step 2: Current I = 12 V / 6 Ω = 2 A.",
                        "Step 3: Load power PL = (2 A)² × 5 Ω = 4 × 5 = 20 W."
                    ),
                    finalAnswer = "Current I = 2 A, Load Power = 20 W"
                )
            ),
            examPoints = listOf(
                "At series resonance, impedance Z is MINIMUM (= R), current is MAXIMUM, and voltage across L or C equals Q × Supply Voltage.",
                "In a Star connection: VL = √3 · Vph and IL = Iph. In a Delta connection: VL = Vph and IL = √3 · Iph.",
                "Maximum power transfer in DC occurs when RL = Rth, giving 50% efficiency.",
                "Lead-acid battery fully charged specific gravity is ~1.25–1.28; discharged is ~1.15; nominal cell voltage is 2.0 V."
            ),
            commonMistakes = listOf(
                "Forgetting to convert mH (×10⁻³) and μF (×10⁻⁶) into Henries and Farads before plugging into formulas.",
                "Confusing RL time constant (L/R) with RC time constant (R·C).",
                "Using √3 with phase voltage instead of line voltage in P = √3·VL·IL·cosφ."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee01_1",
                    question = "In a balanced 3-phase Star-connected system, the relation between line voltage (VL) and phase voltage (Vph) is:",
                    options = listOf("VL = Vph", "VL = √3 · Vph", "VL = Vph / √3", "VL = 3 · Vph"),
                    correctIndex = 1,
                    explanation = "In a balanced 3-phase Star (Y) connection, line current equals phase current (IL = Iph) and line voltage is √3 times phase voltage (VL = √3·Vph)."
                ),
                LessonMcq(
                    id = "lm_ee01_2",
                    question = "An inductor opposes any instantaneous change in:",
                    options = listOf("Voltage across it", "Current flowing through it", "Resistance of the coil", "Frequency of supply"),
                    correctIndex = 1,
                    explanation = "Since v = L(di/dt), changing current instantaneously would require infinite voltage; hence an inductor opposes sudden changes in current."
                )
            ),
            shortRevisionNotes = listOf(
                "V = IR | P = VI = I²R = V²/R | 1 kWh = 3.6 × 10⁶ J.",
                "Series R adds (R1+R2); Parallel C adds (C1+C2); Series C uses reciprocal rule.",
                "At series resonance: XL = XC, Z = R (min), PF = 1, Q = (1/R)√(L/C).",
                "Star: VL = √3 Vph, IL = Iph | Delta: VL = Vph, IL = √3 Iph."
            ),
            subtopicIntros = mapOf(
                "A.C. circuits" to ("Alternating current changes magnitude and direction sinusoidally. Remember RMS value = Peak / √2 (≈ 0.707 Vm) and Form Factor of a pure sine wave is 1.11." to DiagramType.RLC_AC_PHASOR),
                "Transients" to ("Transients happen during the brief switching moment right after closing or opening a switch. Remember: capacitor voltage v(0+) = v(0−) and inductor current i(0+) = i(0−)." to DiagramType.RLC_AC_PHASOR),
                "Harmonic & Polyphase circuits" to ("Harmonics are integer multiples of the 50 Hz fundamental wave (3rd = 150 Hz, 5th = 250 Hz). Polyphase 3-phase systems carry 3 sine waves displaced by 120°." to DiagramType.RLC_AC_PHASOR),
                "Electromagnetism" to ("Every current-carrying wire creates a magnetic field around it (Right-Hand Thumb Rule). Magnetic flux Φ (Weber) is driven by MMF (N·I Ampere-turns) against Reluctance S." to DiagramType.TRANSFORMER_CORE),
                "Electromagnetic induction" to ("Faraday's Law states that a changing magnetic flux linking a coil induces an EMF (e = −N dΦ/dt). Lenz's Law gives the minus sign: induced current always opposes the change that created it." to DiagramType.TRANSFORMER_CORE)
            )
        ),

        "ee_02_materials" to TopicLessonPack(
            topicId = "ee_02_materials",
            subject = "Electrical Engineering",
            topicTitle = "Engineering Materials",
            defaultDiagram = DiagramType.MATERIALS_BANDS,
            baseExplanation = listOf(
                "Every electrical component depends on choosing the right material. Inside any solid, electrons live in energy bands: the Valence Band (bound electrons) and the Conduction Band (free electrons that carry current).",
                "Conductors (like Copper and Aluminium) have overlapping bands—electrons flow freely with tiny resistance. Insulators (like Porcelain, Mica, XLPE) have a huge energy gap (> 5 eV) so almost no current leaks. Semiconductors (Silicon, Germanium) sit right in between (~1.1 eV for Si), letting us control current electronically.",
                "Magnetic materials (like CRGO Silicon Steel for transformers and Hard Steel for permanent magnets) guide and multiply magnetic flux."
            ),
            definitions = listOf(
                DefinitionItem("Resistivity (ρ)", "Intrinsic resistance of a 1 m cube of material (Ω·m). Lower ρ means a better conductor (Silver < Copper < Gold < Aluminium)."),
                DefinitionItem("Dielectric Strength", "Maximum electric field (kV/mm) an insulating material can withstand before electrical breakdown occurs."),
                DefinitionItem("Curie Temperature", "Temperature above which a ferromagnetic material loses its strong magnetism and becomes paramagnetic."),
                DefinitionItem("Hysteresis Loop", "B-H curve showing magnetic lag. Soft magnetic materials (transformer core) need a NARROW loop; permanent magnets need a WIDE loop.")
            ),
            formulas = listOf(
                FormulaItem("Resistance of a Conductor", "R = ρ · (L / A)", "R = Resistance (Ω), ρ = Resistivity (Ω·m), L = Length (m), A = Cross-sectional area (m²)"),
                FormulaItem("Temperature Dependence of Resistance", "Rt = R0 · (1 + α0 · ΔT)", "Rt = Resistance at temp T (Ω), α0 = Temp coefficient (/°C; positive for metals, negative for semiconductors)"),
                FormulaItem("Steinmetz Hysteresis Loss", "Wh = η · Bmax^1.6 · f · V", "Wh = Hysteresis loss (W), Bmax = Peak flux density (T), f = Frequency (Hz), V = Core volume (m³)")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "A copper coil has a resistance of 20 Ω at 20°C. If its temperature coefficient at 20°C is α = 0.004 /°C, find its resistance when heated to 70°C.",
                    given = "R1 = 20 Ω, T1 = 20°C, T2 = 70°C, α = 0.004 /°C",
                    formulaUsed = "R2 = R1 · [1 + α · (T2 − T1)]",
                    steps = listOf(
                        "Step 1: Find temperature rise ΔT = 70 − 20 = 50°C.",
                        "Step 2: Multiply α × ΔT = 0.004 × 50 = 0.20.",
                        "Step 3: Compute R2 = 20 × (1 + 0.20) = 20 × 1.20 = 24 Ω."
                    ),
                    finalAnswer = "Resistance at 70°C = 24 Ω"
                )
            ),
            examPoints = listOf(
                "Memorize IEC Insulation Classes: Y(90°C), A(105°C), E(120°C), B(130°C), F(155°C), H(180°C), C(>180°C).",
                "Manganin and Constantan have nearly ZERO temperature coefficient of resistance—used for precision standard resistors and shunts.",
                "Adding 3–4% silicon to steel raises resistivity (cuts eddy current loss) and shrinks hysteresis loss in transformer cores.",
                "Conductors have a POSITIVE temperature coefficient (+α); Semiconductors and Insulators have a NEGATIVE temperature coefficient (−α)."
            ),
            commonMistakes = listOf(
                "Mixing up Class B (130°C), Class F (155°C), and Class H (180°C) temperature limits.",
                "Thinking soft iron is used for permanent magnets—soft iron/CRGO is for electromagnets & transformer cores (low retentivity/coercivity); Alnico/hard steel is for permanent magnets."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee02_1",
                    question = "Which alloy is preferred for manufacturing standard precision resistors due to its near-zero temperature coefficient of resistance?",
                    options = listOf("Nichrome", "Manganin", "Tungsten", "Aluminium"),
                    correctIndex = 1,
                    explanation = "Manganin (Cu-Mn-Ni alloy) has an almost zero temperature coefficient of resistance and high stability, making it ideal for standard resistors and ammeter shunts."
                ),
                LessonMcq(
                    id = "lm_ee02_2",
                    question = "What is the maximum permissible temperature for Class H insulating material?",
                    options = listOf("120°C", "130°C", "155°C", "180°C"),
                    correctIndex = 3,
                    explanation = "Class H insulation (silicone elastomer, mica/glass with silicone resin) is rated up to 180°C."
                )
            ),
            shortRevisionNotes = listOf(
                "Band gaps: Conductor = 0 eV | Ge ≈ 0.7 eV | Si ≈ 1.1 eV | Insulator > 5 eV.",
                "Insulation order: Y-90, A-105, E-120, B-130, F-155, H-180, C->180°C.",
                "Heating elements: Nichrome (high resistivity + oxidation resistant). Lamp filaments: Tungsten (high melting point ~3400°C).",
                "Soft magnetic (CRGO, ferrites) = narrow B-H loop. Hard magnetic (Alnico) = wide B-H loop."
            )
        ),

        "ee_03_electronics" to TopicLessonPack(
            topicId = "ee_03_electronics",
            subject = "Electrical Engineering",
            topicTitle = "Electronics",
            defaultDiagram = DiagramType.DIODE_BJT_OPAMP,
            baseExplanation = listOf(
                "Electronics is the art of steering small voltages and currents using semiconductor valves. A PN-junction Diode acts like a one-way check valve: it conducts when forward biased (> 0.7 V for Silicon, > 0.3 V for Germanium) and blocks when reverse biased.",
                "A Bipolar Junction Transistor (BJT) uses a tiny base current IB to control a much larger collector current IC (IC = β·IB). Field-Effect Transistors (FET / MOSFET / CMOS) use electric-field voltage on an insulated gate instead—drawing almost zero input current.",
                "Operational Amplifiers (Op-Amps) are versatile high-gain IC building blocks, while Digital Electronics represents everything using binary 0s and 1s processed by logic gates and flip-flops."
            ),
            definitions = listOf(
                DefinitionItem("Zener Diode", "Heavily doped PN diode operated in reverse breakdown region to hold output voltage constant (voltage regulator)."),
                DefinitionItem("Negative Feedback", "Feeding part of the output back out-of-phase with input; reduces voltage gain slightly but vastly improves bandwidth, stability, and reduces distortion."),
                DefinitionItem("Barkhausen Criterion", "Condition for sustained oscillations in an oscillator: loop gain |A·β| = 1 and total loop phase shift = 0° or 360°."),
                DefinitionItem("CMRR (Op-Amp)", "Common-Mode Rejection Ratio = |Ad / Ac|; measures how well an Op-Amp amplifies desired difference signals while rejecting unwanted noise.")
            ),
            formulas = listOf(
                FormulaItem("BJT Current Relations", "IE = IB + IC   |   IC = β · IB   |   β = α / (1 − α)", "IE, IB, IC = Emitter, Base, Collector currents (A); α (<1) & β (20–300) are current gains"),
                FormulaItem("Negative Feedback Gain", "Af = A / (1 + A · β)", "Af = Closed-loop gain, A = Open-loop gain, β = Feedback fraction"),
                FormulaItem("Ideal Op-Amp Closed-Loop Gain", "Inverting: Av = −Rf / R1   |   Non-Inverting: Av = 1 + (Rf / R1)", "Rf = Feedback resistor (Ω), R1 = Input resistor (Ω)"),
                FormulaItem("AM Modulation Total Power", "Pt = Pc · (1 + ma² / 2)", "Pt = Total transmitted power (W), Pc = Carrier power (W), ma = Modulation index (0 to 1)")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "An amplifier has open-loop voltage gain A = 100. If 9% of its output is fed back negatively (β = 0.09), calculate the closed-loop gain Af.",
                    given = "A = 100, β = 0.09",
                    formulaUsed = "Af = A / (1 + A · β)",
                    steps = listOf(
                        "Step 1: Compute loop gain A · β = 100 × 0.09 = 9.",
                        "Step 2: Add 1 → 1 + A · β = 1 + 9 = 10.",
                        "Step 3: Divide → Af = 100 / 10 = 10."
                    ),
                    finalAnswer = "Closed-loop gain Af = 10"
                )
            ),
            examPoints = listOf(
                "Common Emitter (CE) BJT amplifier provides BOTH high voltage gain and current gain with 180° phase inversion.",
                "MOSFET and JFET are voltage-controlled, unipolar devices with very high input impedance (MΩ to GΩ).",
                "Ideal Op-Amp has: Infinite open-loop gain, Infinite input impedance, Zero output impedance, Infinite bandwidth, Infinite CMRR.",
                "NAND and NOR are Universal Gates. A JK flip-flop toggles when J = 1, K = 1 (solving the invalid S=1, R=1 state)."
            ),
            commonMistakes = listOf(
                "Forgetting the negative sign (−Rf/R1) in an inverting Op-Amp vs the '+1' in a non-inverting Op-Amp (1 + Rf/R1).",
                "Confusing positive feedback (used in oscillators) with negative feedback (used in stable amplifiers)."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee03_1",
                    question = "A BJT has a common-base current gain α = 0.98. What is its common-emitter current gain β?",
                    options = listOf("25", "49", "50", "98"),
                    correctIndex = 1,
                    explanation = "β = α / (1 − α) = 0.98 / (1 − 0.98) = 0.98 / 0.02 = 49."
                ),
                LessonMcq(
                    id = "lm_ee03_2",
                    question = "Which feedback type is required in an electronic oscillator to produce self-sustained sinusoidal waves?",
                    options = listOf("Negative feedback", "Positive feedback satisfying Barkhausen criterion", "Zero feedback", "Thermal feedback"),
                    correctIndex = 1,
                    explanation = "Oscillators require positive feedback with |Aβ| = 1 and 0°/360° phase shift (Barkhausen criterion)."
                )
            ),
            shortRevisionNotes = listOf(
                "Si knee voltage ≈ 0.7 V; Ge ≈ 0.3 V. Zener regulates in reverse breakdown.",
                "CE BJT: 180° phase shift, high power gain. CC (Emitter Follower): high Zin, gain ≈ 1.",
                "CMOS combines PMOS + NMOS for ultra-low static power dissipation.",
                "Digital: De Morgan's Laws: (A·B)' = A' + B' and (A+B)' = A' · B'."
            )
        ),

        "ee_04_instruments" to TopicLessonPack(
            topicId = "ee_04_instruments",
            subject = "Electrical Engineering",
            topicTitle = "Electrical Instruments and Measurements",
            defaultDiagram = DiagramType.MEASUREMENT_BRIDGE,
            baseExplanation = listOf(
                "Measuring instruments convert invisible electrical quantities (current, voltage, power, energy) into a readable pointer deflection or digital readout. Every analog meter needs three torques: Deflecting torque (moves pointer), Controlling torque (spring/gravity brings pointer to rest), and Damping torque (stops oscillation).",
                "PMMC meters use a permanent magnet and moving coil—they give a linear scale but read ONLY DC average values. Moving Iron (MI) meters read both AC and DC RMS values (cramped non-linear scale). Electrodynamometer wattmeters multiply current and voltage to measure true power.",
                "To measure very high substation currents/voltages safely, we step them down using Instrument Transformers (CT and PT). Bridges (Wheatstone, Maxwell, Schering, Wien) measure R, L, C, and frequency with high accuracy."
            ),
            definitions = listOf(
                DefinitionItem("Accuracy vs Precision", "Accuracy is how close a reading is to the true value; Precision is how consistently repeated readings agree with each other."),
                DefinitionItem("Shunt & Multiplier", "A low-resistance Shunt connected in PARALLEL extends an ammeter's range; a high-resistance Multiplier in SERIES extends a voltmeter's range."),
                DefinitionItem("Creeping (Energy Meter)", "Slow continuous rotation of the aluminium disc at no load when only the pressure coil is energized; prevented by drilling two opposite holes in the disc."),
                DefinitionItem("Transducer", "Device that converts a non-electrical physical quantity (displacement, strain, temperature, pressure) into a proportional electrical signal (e.g., LVDT, RTD, Thermocouple).")
            ),
            formulas = listOf(
                FormulaItem("Ammeter Shunt & Voltmeter Multiplier", "Rsh = Rm / (m − 1)   |   Rse = Rm · (m − 1)", "Rm = Meter resistance (Ω), m = Multiplying factor = Required range / Full-scale meter range"),
                FormulaItem("Two-Wattmeter 3-Phase Power & PF", "P = W1 + W2   |   tan φ = √3 · (W1 − W2) / (W1 + W2)", "W1, W2 = Wattmeter readings (W), φ = Phase angle (degrees)"),
                FormulaItem("AC Bridge Balance Condition", "Z1 · Z4 = Z2 · Z3   (Magnitude & Phase Angle)", "Z1, Z2, Z3, Z4 = Opposite arm impedances (Ω)"),
                FormulaItem("Strain Gauge Factor", "Gf = (ΔR / R) / (ΔL / L)", "ΔR/R = Fractional resistance change, ΔL/L = Mechanical strain (dimensionless)")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "A PMMC meter has coil resistance Rm = 50 Ω and full-scale current Im = 1 mA. Find the shunt resistor needed to measure up to 101 mA.",
                    given = "Rm = 50 Ω, Im = 1 mA, I = 101 mA",
                    formulaUsed = "m = I / Im   and   Rsh = Rm / (m − 1)",
                    steps = listOf(
                        "Step 1: Multiplying factor m = 101 mA / 1 mA = 101.",
                        "Step 2: Calculate m − 1 = 101 − 1 = 100.",
                        "Step 3: Shunt resistance Rsh = 50 Ω / 100 = 0.5 Ω (connected in parallel)."
                    ),
                    finalAnswer = "Shunt Resistance Rsh = 0.5 Ω"
                )
            ),
            examPoints = listOf(
                "PMMC: DC only, linear scale, eddy-current damping. Moving Iron: AC & DC (RMS), θ ∝ I², air-friction damping.",
                "Two-Wattmeter method: W1 = W2 at cosφ = 1; one reads ZERO at cosφ = 0.5 (60°); one reads NEGATIVE below cosφ = 0.5.",
                "Bridges quick table: Kelvin Double → Low R (<1 Ω); Megger → Insulation R (MΩ); Maxwell → Medium-Q L; Hay → High-Q L (Q>10); Schering → Capacitance & tanδ; Wien → Frequency.",
                "NEVER open-circuit the secondary of an energized Current Transformer (CT)—keep it shorted or connected to a low-impedance ammeter."
            ),
            commonMistakes = listOf(
                "Connecting an ammeter shunt in series instead of parallel, or dividing instead of multiplying for a voltmeter multiplier.",
                "Assuming a PMMC meter reads RMS on AC—it reads ZERO on symmetric AC!"
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee04_1",
                    question = "Which bridge is best suited for measuring very low resistance (less than 1 Ω) accurately by eliminating lead and contact resistance errors?",
                    options = listOf("Wheatstone Bridge", "Kelvin Double Bridge", "Schering Bridge", "Wien Bridge"),
                    correctIndex = 1,
                    explanation = "Kelvin Double Bridge uses a second set of ratio arms to cancel lead and contact resistance errors when measuring low resistances (< 1 Ω)."
                ),
                LessonMcq(
                    id = "lm_ee04_2",
                    question = "An LVDT (Linear Variable Differential Transformer) is an inductive transducer primarily used to measure:",
                    options = listOf("High AC voltage", "Linear displacement", "Insulation resistance", "Liquid pH"),
                    correctIndex = 1,
                    explanation = "An LVDT converts tiny linear movement of its movable ferromagnetic core into a proportional differential AC output voltage."
                )
            ),
            shortRevisionNotes = listOf(
                "PMMC = DC average (linear) | MI = AC/DC RMS (non-linear) | Dynamometer = AC/DC Power.",
                "Shunt (parallel) = Rm/(m−1) | Multiplier (series) = Rm(m−1).",
                "CT secondary rated 5 A or 1 A (never open!) | PT secondary rated 110 V.",
                "Two-wattmeter: PF=1 → W1=W2 | PF=0.5 → W2=0 | PF<0.5 → W2 negative."
            )
        ),

        "ee_05_machines" to TopicLessonPack(
            topicId = "ee_05_machines",
            subject = "Electrical Engineering",
            topicTitle = "Electrical Machines",
            defaultDiagram = DiagramType.INDUCTION_MOTOR_SLIP,
            baseExplanation = listOf(
                "Electrical machines convert energy between mechanical motion and electrical power (Motors: Electrical → Mechanical; Generators: Mechanical → Electrical), while Transformers transfer AC electrical power between voltage levels using mutual magnetic flux with no moving parts.",
                "In a 3-Phase Induction Motor (the workhorse of industry), 3-phase stator currents create a smoothly rotating magnetic field spinning at synchronous speed Ns = 120f/P. The rotor always runs slightly slower than Ns—that speed difference is called Slip (s), and without slip no rotor current or torque can be induced!",
                "Synchronous machines lock strictly to Ns (used as power plant alternators and power-factor-correcting synchronous condensers). Industrial panels coordinate these motors using electromagnetic contactors, interlocks, PLC logic, and Variable Frequency Electric Drives."
            ),
            definitions = listOf(
                DefinitionItem("Slip (s)", "Fractional speed lag of an induction motor rotor behind the synchronous rotating field: s = (Ns − Nr) / Ns. Typically 2%–5% at full load."),
                DefinitionItem("Voltage Regulation (Transformer)", "Percentage drop in secondary terminal voltage from no-load to full-load at constant primary voltage."),
                DefinitionItem("Armature Reaction (DC Machine)", "Distortion and weakening of main field flux caused by the magnetic field of armature current; mitigated by interpoles and compensating windings."),
                DefinitionItem("PLC (Programmable Logic Controller)", "Rugged industrial digital computer using Ladder Logic to automate motor starters, interlocks, and process control circuits.")
            ),
            formulas = listOf(
                FormulaItem("Transformer EMF & Max Efficiency Load", "E = 4.44 · f · N · Φm   |   kVA_maxη = kVA_rated · √(Pi / Pcu_fl)", "f = Frequency (Hz), N = Turns, Φm = Peak flux (Wb), Pi = Core loss (W), Pcu_fl = Full-load Cu loss (W)"),
                FormulaItem("Induction Motor Speed, Slip & Rotor Freq", "Ns = 120 · f / P   |   s = (Ns − Nr) / Ns   |   fr = s · f", "Ns, Nr = Sync & rotor speeds (rpm), P = Poles, fr = Rotor EMF frequency (Hz)"),
                FormulaItem("Induction Motor Power Stage Ratio", "Pg : Pcu : Pm = 1 : s : (1 − s)", "Pg = Air-gap power (W), Pcu = Rotor copper loss (W), Pm = Gross mechanical power (W)"),
                FormulaItem("DC Machine Generated / Back EMF", "Eg = (Φ · Z · N / 60) · (P / A)   |   Eb = V − Ia · Ra", "Φ = Flux/pole (Wb), Z = Conductors, N = rpm, A = Parallel paths (Lap: A=P, Wave: A=2)")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "A 4-pole, 50 Hz 3-phase induction motor runs at 1440 rpm delivering 19.2 kW gross mechanical power. Find the slip, rotor frequency, and rotor copper loss.",
                    given = "P = 4, f = 50 Hz, Nr = 1440 rpm, Pm = 19.2 kW",
                    formulaUsed = "Ns = 120f/P,  s = (Ns − Nr)/Ns,  Pcu / Pm = s / (1 − s)",
                    steps = listOf(
                        "Step 1: Synchronous speed Ns = (120 × 50) / 4 = 1500 rpm.",
                        "Step 2: Slip s = (1500 − 1440) / 1500 = 60 / 1500 = 0.04 (4%).",
                        "Step 3: Rotor EMF frequency fr = s × f = 0.04 × 50 = 2.0 Hz.",
                        "Step 4: Rotor Cu loss Pcu = Pm × [s / (1 − s)] = 19.2 × (0.04 / 0.96) = 0.8 kW = 800 W."
                    ),
                    finalAnswer = "Slip = 4%, Rotor freq = 2 Hz, Rotor Cu loss = 800 W"
                )
            ),
            examPoints = listOf(
                "Maximum torque of an induction motor is INDEPENDENT of rotor resistance R2, but slip at max torque (Sm = R2/X2) is directly proportional to R2.",
                "Transformer OC test is done on LV side (finds iron loss Pi); SC test is done on HV side (finds full-load copper loss Pcu).",
                "DC Series motor has highest starting torque (never start at no-load!); DC Shunt motor runs at nearly constant speed.",
                "Single-phase induction motors are NOT self-starting—auxiliary starting winding + capacitor creates phase split (FHP motors: ceiling fans, compressors, RAC units)."
            ),
            commonMistakes = listOf(
                "Thinking increasing rotor resistance increases maximum torque—it only shifts maximum torque to a higher slip (useful for starting torque, not higher Tmax).",
                "Forgetting that Star-Delta starter cuts BOTH starting line current AND starting torque to 1/3 of DOL."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee05_1",
                    question = "Which DC motor must NEVER be started without a mechanical load connected to its shaft because it can accelerate to a dangerously high speed?",
                    options = listOf("DC Shunt Motor", "DC Series Motor", "Cumulative Compound Motor", "Permanent Magnet DC Motor"),
                    correctIndex = 1,
                    explanation = "In a DC series motor, field flux Φ ∝ Ia. At no-load, Ia is tiny so Φ becomes very small; since speed N ∝ Eb/Φ, the motor races to destructive speeds."
                ),
                LessonMcq(
                    id = "lm_ee05_2",
                    question = "In a power transformer, maximum efficiency occurs when:",
                    options = listOf(
                        "Core loss is zero",
                        "Copper loss is zero",
                        "Variable copper loss equals constant core (iron) loss",
                        "Load power factor is zero"
                    ),
                    correctIndex = 2,
                    explanation = "Differentiating transformer efficiency with respect to load current shows maximum efficiency occurs when x²·Pcu_fl = Pi."
                )
            ),
            shortRevisionNotes = listOf(
                "Transformer: E = 4.44 f N Φm | Max η when x²Pcu = Pi | Zero reg only at leading PF.",
                "3-Φ IM: Ns = 120f/P | Pg:Pcu:Pm = 1:s:(1−s) | Star-Delta cuts Ist & Tst to 1/3.",
                "DC: Lap (A=P, high I), Wave (A=2, high V) | Over-excited Sync Motor = Leading PF.",
                "Single-phase FHP motors need phase-splitting (capacitor/shaded pole) to self-start."
            ),
            subtopicIntros = mapOf(
                "Transformer" to ("A transformer transfers AC electrical energy between two electrically isolated windings via a common laminated CRGO magnetic core without changing frequency." to DiagramType.TRANSFORMER_CORE),
                "Transformer & A. C. Generator" to ("Transformers step voltages up/down efficiently (>98%), while A.C. Generators (Alternators) generate 3-phase 50 Hz power at synchronous speed Ns = 120f/P." to DiagramType.TRANSFORMER_CORE),
                "D.C. machines" to ("DC machines use a mechanical rectifier called a Commutator + Carbon Brushes to convert alternating rotor EMF into steady DC (generator) or maintain unidirectional torque (motor)." to DiagramType.SYNC_DC_MACHINE),
                "Synchronous Machines" to ("Synchronous machines run at strictly constant speed Ns = 120f/P. Changing DC field excitation adjusts power factor (V-curves) without changing speed." to DiagramType.SYNC_DC_MACHINE),
                "Basic Concept of PLC" to ("A PLC reads field sensors (push-buttons, limit switches, overload relays), runs a cyclic Ladder Logic scan, and switches contactors/solenoids reliably in harsh factories." to DiagramType.PROTECTION_RELAY)
            )
        )
    )
}
