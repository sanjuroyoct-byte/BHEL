package com.example.data.exam

import com.example.data.model.BhelSubjects
import com.example.data.model.PracticeQuestion

/**
 * 100 original exam-style Electrical Engineering practice MCQs distributed across all
 * 11 official BHEL ST Electrical Engineering syllabus topics (not official BHEL PYQs).
 */
object ElectricalQuestionBank {

    private const val EE = BhelSubjects.ELECTRICAL_ENGINEERING

    val questions: List<PracticeQuestion> = listOf(
        // ==================== TOPIC 1: BASIC ELECTRICAL ENGINEERING (10 Qs) ====================
        PracticeQuestion(
            id = "ee_q001", topicId = "ee_01_basic_ee", subject = EE, difficulty = "Basic EE",
            question = "A series RLC circuit has R = 10 Ω, L = 100 mH, and C = 10 μF. What is the resonant angular frequency ω0?",
            options = listOf("100 rad/s", "500 rad/s", "1000 rad/s", "2000 rad/s"),
            correctIndex = 2,
            explanation = "ω0 = 1 / √(LC) = 1 / √(0.1 × 10×10⁻⁶) = 1 / √(10⁻⁶) = 1000 rad/s."
        ),
        PracticeQuestion(
            id = "ee_q002", topicId = "ee_01_basic_ee", subject = EE, difficulty = "Basic EE",
            question = "In a balanced 3-phase delta-connected load, the line current IL is related to the phase current Iph by:",
            options = listOf("IL = Iph", "IL = √3 · Iph", "IL = Iph / √3", "IL = 3 · Iph"),
            correctIndex = 1,
            explanation = "In a balanced delta connection, VL = Vph and IL = √3 · Iph (lagging Iph by 30°)."
        ),
        PracticeQuestion(
            id = "ee_q003", topicId = "ee_01_basic_ee", subject = EE, difficulty = "Basic EE",
            question = "Three equal resistors of 12 Ω each are connected in parallel. What is their equivalent resistance?",
            options = listOf("36 Ω", "12 Ω", "4 Ω", "3 Ω"),
            correctIndex = 2,
            explanation = "For n equal resistors in parallel, Req = R / n = 12 / 3 = 4 Ω."
        ),
        PracticeQuestion(
            id = "ee_q004", topicId = "ee_01_basic_ee", subject = EE, difficulty = "Basic EE",
            question = "What is the time constant τ of a series R-L DC circuit with R = 20 Ω and L = 0.4 H?",
            options = listOf("0.02 s", "0.05 s", "8.0 s", "50 s"),
            correctIndex = 0,
            explanation = "For a series R-L circuit, τ = L / R = 0.4 / 20 = 0.02 seconds (20 ms)."
        ),
        PracticeQuestion(
            id = "ee_q005", topicId = "ee_01_basic_ee", subject = EE, difficulty = "Basic EE",
            question = "Two capacitors of 6 μF and 3 μF are connected in series across a 90 V DC supply. What is the equivalent capacitance?",
            options = listOf("9 μF", "4.5 μF", "2 μF", "1.5 μF"),
            correctIndex = 2,
            explanation = "In series, Ceq = (C1 × C2) / (C1 + C2) = (6 × 3) / (6 + 3) = 18 / 9 = 2 μF."
        ),
        PracticeQuestion(
            id = "ee_q006", topicId = "ee_01_basic_ee", subject = EE, difficulty = "Basic EE",
            question = "What is the form factor of a pure sinusoidal alternating waveform?",
            options = listOf("1.0", "1.11", "1.414", "0.707"),
            correctIndex = 1,
            explanation = "Form factor = RMS / Average = (Vm/√2) / (2Vm/π) = π / (2√2) ≈ 1.11."
        ),
        PracticeQuestion(
            id = "ee_q007", topicId = "ee_01_basic_ee", subject = EE, difficulty = "Basic EE",
            question = "According to the Maximum Power Transfer Theorem in a DC network, maximum power is delivered to the load when:",
            options = listOf("RL = 0", "RL = Rth / 2", "RL = Rth", "RL = 2 Rth"),
            correctIndex = 2,
            explanation = "Maximum power transfers to the load when load resistance RL equals Thevenin resistance Rth, giving 50% efficiency."
        ),
        PracticeQuestion(
            id = "ee_q008", topicId = "ee_01_basic_ee", subject = EE, difficulty = "Basic EE",
            question = "What is the approximate nominal EMF per cell of a fully charged lead-acid battery?",
            options = listOf("1.2 V", "1.5 V", "2.1 V", "3.7 V"),
            correctIndex = 2,
            explanation = "A fully charged lead-acid cell has an open-circuit EMF of about 2.1–2.2 V (nominal 2 V)."
        ),
        PracticeQuestion(
            id = "ee_q009", topicId = "ee_01_basic_ee", subject = EE, difficulty = "Basic EE",
            question = "A coil of 200 turns experiences a flux change of 0.04 Wb in 0.2 seconds. What is the magnitude of induced EMF?",
            options = listOf("10 V", "20 V", "40 V", "80 V"),
            correctIndex = 2,
            explanation = "By Faraday's law, e = N · (ΔΦ / Δt) = 200 × (0.04 / 0.2) = 200 × 0.2 = 40 V."
        ),
        PracticeQuestion(
            id = "ee_q010", topicId = "ee_01_basic_ee", subject = EE, difficulty = "Basic EE",
            question = "The energy stored in an inductor of 2 H carrying a steady current of 5 A is:",
            options = listOf("5 J", "10 J", "25 J", "50 J"),
            correctIndex = 2,
            explanation = "Magnetic energy stored E = 1/2 · L · I² = 0.5 × 2 × 5² = 25 Joules."
        ),

        // ==================== TOPIC 2: ENGINEERING MATERIALS (9 Qs) ====================
        PracticeQuestion(
            id = "ee_q011", topicId = "ee_02_materials", subject = EE, difficulty = "Materials",
            question = "Why is Cold Rolled Grain Oriented (CRGO) silicon steel used for transformer cores?",
            options = listOf("To increase eddy current loss", "To reduce hysteresis and eddy current losses", "To raise melting point", "To increase core air gap"),
            correctIndex = 1,
            explanation = "Silicon increases core resistivity (cutting eddy losses) and grain orientation reduces hysteresis loss along the rolling direction."
        ),
        PracticeQuestion(
            id = "ee_q012", topicId = "ee_02_materials", subject = EE, difficulty = "Materials",
            question = "Which insulation class has a maximum permissible continuous operating temperature of 155 °C?",
            options = listOf("Class A", "Class B", "Class F", "Class H"),
            correctIndex = 2,
            explanation = "Standard IEC thermal classes: Y=90°C, A=105°C, E=120°C, B=130°C, F=155°C, H=180°C."
        ),
        PracticeQuestion(
            id = "ee_q013", topicId = "ee_02_materials", subject = EE, difficulty = "Materials",
            question = "Which alloy is commonly used to construct precision standard resistors because of its near-zero temperature coefficient of resistance?",
            options = listOf("Nichrome", "Manganin", "Hard-drawn Copper", "Aluminium"),
            correctIndex = 1,
            explanation = "Manganin (Cu-Mn-Ni alloy) has an extremely low temperature coefficient of resistance and high long-term stability."
        ),
        PracticeQuestion(
            id = "ee_q014", topicId = "ee_02_materials", subject = EE, difficulty = "Materials",
            question = "At temperatures above the Curie temperature, a ferromagnetic material behaves as a:",
            options = listOf("Superconductor", "Diamagnetic material", "Paramagnetic material", "Perfect insulator"),
            correctIndex = 2,
            explanation = "Above the Curie point, thermal agitation destroys ferromagnetic domain alignment and the material becomes paramagnetic."
        ),
        PracticeQuestion(
            id = "ee_q015", topicId = "ee_02_materials", subject = EE, difficulty = "Materials",
            question = "What is the approximate forbidden energy band gap of silicon at room temperature (300 K)?",
            options = listOf("0.1 eV", "0.72 eV", "1.12 eV", "5.5 eV"),
            correctIndex = 2,
            explanation = "Silicon has Eg ≈ 1.12 eV at 300 K, whereas germanium has Eg ≈ 0.67–0.72 eV."
        ),
        PracticeQuestion(
            id = "ee_q016", topicId = "ee_02_materials", subject = EE, difficulty = "Materials",
            question = "Which gas is widely used as an arc-quenching and insulating medium in high-voltage circuit breakers and GIS?",
            options = listOf("Nitrogen (N2)", "Sulphur Hexafluoride (SF6)", "Carbon Monoxide (CO)", "Helium (He)"),
            correctIndex = 1,
            explanation = "SF6 is an electronegative gas with very high dielectric strength and rapid thermal arc recovery."
        ),
        PracticeQuestion(
            id = "ee_q017", topicId = "ee_02_materials", subject = EE, difficulty = "Materials",
            question = "When temperature increases, the electrical resistance of an intrinsic semiconductor:",
            options = listOf("Increases linearly", "Decreases", "Remains constant", "Becomes infinite"),
            correctIndex = 1,
            explanation = "Semiconductors have a negative temperature coefficient (NTC) because heating creates more free electron-hole pairs."
        ),
        PracticeQuestion(
            id = "ee_q018", topicId = "ee_02_materials", subject = EE, difficulty = "Materials",
            question = "Permanent magnets require a magnetic material having:",
            options = listOf("Low retentivity and low coercivity", "High retentivity and high coercivity", "Zero hysteresis loop area", "High electrical conductivity"),
            correctIndex = 1,
            explanation = "Permanent magnets (such as Alnico or NdFeB) need high retentivity to stay magnetized and high coercivity to resist demagnetization."
        ),
        PracticeQuestion(
            id = "ee_q019", topicId = "ee_02_materials", subject = EE, difficulty = "Materials",
            question = "Which conducting material is used for heating elements in electric ovens and irons due to high resistivity and oxidation resistance?",
            options = listOf("Silver", "Nichrome", "Annealed Copper", "Tin"),
            correctIndex = 1,
            explanation = "Nichrome (Nickel-Chromium alloy) has high resistivity, high melting point, and does not oxidize easily when red-hot."
        ),

        // ==================== TOPIC 3: ELECTRONICS (9 Qs) ====================
        PracticeQuestion(
            id = "ee_q020", topicId = "ee_03_electronics", subject = EE, difficulty = "Electronics",
            question = "An ideal inverting operational amplifier has R1 = 10 kΩ and feedback resistor Rf = 100 kΩ. Its closed-loop voltage gain is:",
            options = listOf("+10", "-10", "+11", "-11"),
            correctIndex = 1,
            explanation = "For an inverting op-amp, Av = -Rf / R1 = -100 kΩ / 10 kΩ = -10."
        ),
        PracticeQuestion(
            id = "ee_q021", topicId = "ee_03_electronics", subject = EE, difficulty = "Electronics",
            question = "Which logic gates are called universal gates because any Boolean function can be implemented using only them?",
            options = listOf("AND and OR", "XOR and XNOR", "NAND and NOR", "NOT and AND"),
            correctIndex = 2,
            explanation = "Both NAND and NOR are functionally complete universal gates."
        ),
        PracticeQuestion(
            id = "ee_q022", topicId = "ee_03_electronics", subject = EE, difficulty = "Electronics",
            question = "In a BJT operating in the active region, if the base current IB = 40 μA and β = 100, what is the collector current IC?",
            options = listOf("0.4 mA", "4.0 mA", "40 mA", "2.5 mA"),
            correctIndex = 1,
            explanation = "IC = β · IB = 100 × 40 μA = 4000 μA = 4.0 mA."
        ),
        PracticeQuestion(
            id = "ee_q023", topicId = "ee_03_electronics", subject = EE, difficulty = "Electronics",
            question = "A Zener diode is primarily used as a voltage regulator while operating in which region?",
            options = listOf("Forward conduction region", "Reverse breakdown region", "Cut-off region", "Saturation region"),
            correctIndex = 1,
            explanation = "In reverse breakdown, a Zener diode maintains a nearly constant voltage across its terminals despite load current changes."
        ),
        PracticeQuestion(
            id = "ee_q024", topicId = "ee_03_electronics", subject = EE, difficulty = "Electronics",
            question = "What is the primary advantage of negative feedback in an amplifier?",
            options = listOf("Increases voltage gain", "Reduces bandwidth", "Stabilizes gain, increases bandwidth, and reduces distortion", "Converts amplifier into an oscillator"),
            correctIndex = 2,
            explanation = "Negative feedback trades excess open-loop gain for gain stability, wider bandwidth, and lower distortion."
        ),
        PracticeQuestion(
            id = "ee_q025", topicId = "ee_03_electronics", subject = EE, difficulty = "Electronics",
            question = "According to the Barkhausen criterion for sustained sinusoidal oscillations, the loop gain Aβ must have:",
            options = listOf("Magnitude < 1 and 90° phase shift", "Magnitude = 1 and 0° (or 360°) total phase shift", "Magnitude = 0 and 180° phase shift", "Magnitude = ∞ and 45° phase shift"),
            correctIndex = 1,
            explanation = "Sustained oscillations require |Aβ| = 1 and net phase shift around the loop equal to 0° or 360°."
        ),
        PracticeQuestion(
            id = "ee_q026", topicId = "ee_03_electronics", subject = EE, difficulty = "Electronics",
            question = "Compared to a BJT, a MOSFET has:",
            options = listOf("Very low input impedance", "Very high input impedance and voltage-controlled operation", "Higher base drive current", "Zero gate oxide capacitance"),
            correctIndex = 1,
            explanation = "The insulated SiO2 gate gives a MOSFET extremely high input impedance (~10¹² Ω) and voltage-controlled drain current."
        ),
        PracticeQuestion(
            id = "ee_q027", topicId = "ee_03_electronics", subject = EE, difficulty = "Electronics",
            question = "What is the ripple factor of a full-wave bridge rectifier without any filter?",
            options = listOf("1.21", "0.482", "0.707", "0.10"),
            correctIndex = 1,
            explanation = "A full-wave rectifier has a ripple factor of 0.482 (vs 1.21 for a half-wave rectifier)."
        ),
        PracticeQuestion(
            id = "ee_q028", topicId = "ee_03_electronics", subject = EE, difficulty = "Electronics",
            question = "What is the decimal equivalent of the binary number (10110)₂?",
            options = listOf("18", "20", "22", "26"),
            correctIndex = 2,
            explanation = "1×16 + 0×8 + 1×4 + 1×2 + 0×1 = 16 + 4 + 2 = 22."
        ),

        // ==================== TOPIC 4: ELECTRICAL INSTRUMENTS AND MEASUREMENTS (9 Qs) ====================
        PracticeQuestion(
            id = "ee_q029", topicId = "ee_04_instruments", subject = EE, difficulty = "Measurements",
            question = "A PMMC (Permanent Magnet Moving Coil) instrument measures:",
            options = listOf("RMS value of AC only", "Average value of DC only", "Both AC and DC RMS values", "Peak-to-peak AC voltage"),
            correctIndex = 1,
            explanation = "PMMC torque is proportional to average current, so it deflects only for DC (on AC it vibrates around zero)."
        ),
        PracticeQuestion(
            id = "ee_q030", topicId = "ee_04_instruments", subject = EE, difficulty = "Measurements",
            question = "In the two-wattmeter method of 3-phase power measurement, if W1 = W2 and both are positive, the load power factor is:",
            options = listOf("0.5 lagging", "0.866 lagging", "Unity (1.0)", "Zero"),
            correctIndex = 2,
            explanation = "tan φ = √3 (W1 − W2) / (W1 + W2) = 0 when W1 = W2, giving φ = 0° and cos φ = 1.0."
        ),
        PracticeQuestion(
            id = "ee_q031", topicId = "ee_04_instruments", subject = EE, difficulty = "Measurements",
            question = "Why should the secondary winding of a Current Transformer (CT) NEVER be left open-circuited while primary current flows?",
            options = listOf("Primary fuse blows immediately", "Dangerous high secondary voltage and severe core saturation occur", "Meter reading drops to zero safely", "Secondary current becomes infinite"),
            correctIndex = 1,
            explanation = "Without secondary demagnetizing MMF, the entire primary current magnetizes the core, inducing dangerously high peak secondary voltage."
        ),
        PracticeQuestion(
            id = "ee_q032", topicId = "ee_04_instruments", subject = EE, difficulty = "Measurements",
            question = "Which AC bridge is most suitable for measuring unknown capacitance and its dissipation factor?",
            options = listOf("Kelvin double bridge", "Schering bridge", "Hay's bridge", "Wheatstone bridge"),
            correctIndex = 1,
            explanation = "The Schering bridge accurately measures capacitance, dielectric loss angle, and dissipation factor."
        ),
        PracticeQuestion(
            id = "ee_q033", topicId = "ee_04_instruments", subject = EE, difficulty = "Measurements",
            question = "How is the creeping error in a single-phase induction-type energy meter prevented?",
            options = listOf("Using a larger brake magnet", "Drilling two diametrically opposite holes in the aluminium disc", "Connecting a shunt capacitor", "Removing the shading band"),
            correctIndex = 1,
            explanation = "Two opposite holes in the rotating disc distort eddy currents so the disc locks in place at no load, stopping creeping."
        ),
        PracticeQuestion(
            id = "ee_q034", topicId = "ee_04_instruments", subject = EE, difficulty = "Measurements",
            question = "To extend the current range of a DC ammeter, a low resistance (shunt) is connected:",
            options = listOf("In series with the meter coil", "In parallel with the meter coil", "Across the voltage source", "In series with a capacitor"),
            correctIndex = 1,
            explanation = "A low-value shunt in parallel bypasses excess current around the sensitive meter movement."
        ),
        PracticeQuestion(
            id = "ee_q035", topicId = "ee_04_instruments", subject = EE, difficulty = "Measurements",
            question = "Which instrument is specifically used to measure very high insulation resistance (in Megaohms)?",
            options = listOf("Kelvin double bridge", "Megger", "Tachometer", "Synchroscope"),
            correctIndex = 1,
            explanation = "A Megger generates high DC test voltage (500 V–5 kV) to measure insulation resistance of cables and windings in MΩ."
        ),
        PracticeQuestion(
            id = "ee_q036", topicId = "ee_04_instruments", subject = EE, difficulty = "Measurements",
            question = "Which transducer works on the principle of mutual inductance to measure linear displacement accurately?",
            options = listOf("Thermocouple", "LVDT", "Strain gauge", "LDR"),
            correctIndex = 1,
            explanation = "A Linear Variable Differential Transformer (LVDT) converts linear core displacement into a proportional differential AC voltage."
        ),
        PracticeQuestion(
            id = "ee_q037", topicId = "ee_04_instruments", subject = EE, difficulty = "Measurements",
            question = "A Moving Iron (MI) instrument has a non-uniform (cramped at lower end) scale because its deflecting torque is proportional to:",
            options = listOf("I", "I²", "√I", "1 / I"),
            correctIndex = 1,
            explanation = "In MI instruments, Td ∝ I² (making it usable for both AC and DC RMS, with a squared non-uniform scale)."
        ),

        // ==================== TOPIC 5: ELECTRICAL MACHINES (10 Qs) ====================
        PracticeQuestion(
            id = "ee_q038", topicId = "ee_05_machines", subject = EE, difficulty = "Machines",
            question = "A 4-pole, 50 Hz, 3-phase induction motor runs at 1440 RPM. What is its percentage slip?",
            options = listOf("2%", "4%", "5%", "6%"),
            correctIndex = 1,
            explanation = "Ns = 120f / P = 120×50 / 4 = 1500 RPM. Slip s = (1500 − 1440) / 1500 = 60 / 1500 = 0.04 = 4%."
        ),
        PracticeQuestion(
            id = "ee_q039", topicId = "ee_05_machines", subject = EE, difficulty = "Machines",
            question = "At maximum efficiency of a single-phase transformer, which condition is satisfied?",
            options = listOf("Core loss = 2 × Copper loss", "Copper loss = Core (Iron) loss", "Copper loss = 0", "Core loss = 0"),
            correctIndex = 1,
            explanation = "Transformer efficiency peaks when variable copper loss (I²R) equals constant iron/core loss (Pi)."
        ),
        PracticeQuestion(
            id = "ee_q040", topicId = "ee_05_machines", subject = EE, difficulty = "Machines",
            question = "Why should a DC series motor NEVER be started without a mechanical load connected?",
            options = listOf("It will not develop starting torque", "Field flux becomes very small, causing dangerously high speed", "Commutator polarity reverses", "Armature resistance becomes zero"),
            correctIndex = 1,
            explanation = "At no load, Ia = If is very small, so flux Φ is tiny; since N ∝ Eb / Φ, speed shoots to a mechanically dangerous level."
        ),
        PracticeQuestion(
            id = "ee_q041", topicId = "ee_05_machines", subject = EE, difficulty = "Machines",
            question = "When a synchronous motor is over-excited at constant mechanical load, it operates at:",
            options = listOf("Lagging power factor", "Leading power factor", "Zero power factor lagging", "Slip of 5%"),
            correctIndex = 1,
            explanation = "An over-excited synchronous motor supplies reactive power and draws leading current (used as a synchronous condenser)."
        ),
        PracticeQuestion(
            id = "ee_q042", topicId = "ee_05_machines", subject = EE, difficulty = "Machines",
            question = "In a transformer, the Open-Circuit (OC) test is performed to determine:",
            options = listOf("Full-load copper loss and equivalent impedance", "Core (iron) loss and magnetizing branch parameters", "Winding temperature rise", "Dielectric strength of oil"),
            correctIndex = 1,
            explanation = "The OC test is conducted at rated voltage on the LV side with HV open, measuring constant core loss and Ro, Xm."
        ),
        PracticeQuestion(
            id = "ee_q043", topicId = "ee_05_machines", subject = EE, difficulty = "Machines",
            question = "For a 3-phase squirrel-cage induction motor, starting torque Tst is proportional to:",
            options = listOf("V", "V²", "1 / V", "√V"),
            correctIndex = 1,
            explanation = "Induction motor torque is proportional to the square of supply voltage (T ∝ V²)."
        ),
        PracticeQuestion(
            id = "ee_q044", topicId = "ee_05_machines", subject = EE, difficulty = "Machines",
            question = "What is the purpose of a breather filled with silica gel in a power transformer?",
            options = listOf("Cool the transformer oil", "Absorb moisture from incoming air", "Detect internal winding faults", "Increase oil pressure"),
            correctIndex = 1,
            explanation = "Silica gel absorbs humidity from air drawn into the conservator during thermal breathing, keeping insulating oil dry."
        ),
        PracticeQuestion(
            id = "ee_q045", topicId = "ee_05_machines", subject = EE, difficulty = "Machines",
            question = "What is the function of damper windings provided on the pole faces of a synchronous motor?",
            options = listOf("Reduce copper loss", "Provide starting torque and damp out hunting oscillations", "Increase armature reaction", "Replace the DC field winding"),
            correctIndex = 1,
            explanation = "Damper bars act like a squirrel cage during starting and damp rotor oscillations (hunting) during load changes."
        ),
        PracticeQuestion(
            id = "ee_q046", topicId = "ee_05_machines", subject = EE, difficulty = "Machines",
            question = "In a single-phase induction motor, a capacitor-start winding is used primarily to:",
            options = listOf("Eliminate iron losses", "Create phase split between main and auxiliary currents for starting torque", "Double synchronous speed", "Convert AC to DC"),
            correctIndex = 1,
            explanation = "A single-phase field is pulsating (zero starting torque); the capacitor phase-splits the auxiliary current to produce a revolving field."
        ),
        PracticeQuestion(
            id = "ee_q047", topicId = "ee_05_machines", subject = EE, difficulty = "Machines",
            question = "If the rotor frequency of a 50 Hz induction motor is 2 Hz, what is the slip?",
            options = listOf("0.02 (2%)", "0.04 (4%)", "0.05 (5%)", "0.10 (10%)"),
            correctIndex = 1,
            explanation = "Rotor frequency fr = s · f → s = fr / f = 2 / 50 = 0.04 (4%)."
        ),

        // ==================== TOPIC 6: ELECTRICAL DESIGN (9 Qs) ====================
        PracticeQuestion(
            id = "ee_q048", topicId = "ee_06_design", subject = EE, difficulty = "Design",
            question = "In a DC machine with P = 6 poles, how many parallel armature paths (A) exist in a simplex lap winding vs simplex wave winding?",
            options = listOf("Lap: 2, Wave: 6", "Lap: 6, Wave: 2", "Lap: 6, Wave: 6", "Lap: 2, Wave: 2"),
            correctIndex = 1,
            explanation = "Simplex Lap winding has A = P (= 6, suited for high current/low voltage); Simplex Wave winding always has A = 2 (high voltage/low current)."
        ),
        PracticeQuestion(
            id = "ee_q049", topicId = "ee_06_design", subject = EE, difficulty = "Design",
            question = "According to Indian Electricity (IE) rules, a standard domestic lighting & fan sub-circuit should not exceed:",
            options = listOf("5 points or 500 W", "10 points or 800 W", "15 points or 3000 W", "20 points or 5000 W"),
            correctIndex = 1,
            explanation = "IE wiring guidelines limit a lighting/fan sub-circuit to 10 points or 800 W (and power sub-circuit to 2 points or 3000 W)."
        ),
        PracticeQuestion(
            id = "ee_q050", topicId = "ee_06_design", subject = EE, difficulty = "Design",
            question = "Staircase wiring allows one lamp to be controlled independently from two locations using:",
            options = listOf("Two one-way switches", "Two two-way switches", "One intermediate switch only", "One MCB and one push button"),
            correctIndex = 1,
            explanation = "Two SPDT (two-way) switches wired via strappers let either switch toggle the staircase lamp."
        ),
        PracticeQuestion(
            id = "ee_q051", topicId = "ee_06_design", subject = EE, difficulty = "Design",
            question = "What is the standard color code for the protective Earth (PE) conductor in Indian electrical wiring?",
            options = listOf("Red", "Black", "Green (or Green/Yellow)", "Blue"),
            correctIndex = 2,
            explanation = "Green (or Green with Yellow stripe) is universally reserved for protective Earthing."
        ),
        PracticeQuestion(
            id = "ee_q052", topicId = "ee_06_design", subject = EE, difficulty = "Design",
            question = "An ELCB / RCCB (Residual Current Circuit Breaker) protects humans primarily against:",
            options = listOf("Over-voltage surges", "Earth leakage current and electric shock", "High frequency harmonics", "Low power factor"),
            correctIndex = 1,
            explanation = "An RCCB senses the imbalance between phase and neutral current (typically 30 mA) and trips rapidly to prevent electrocution."
        ),
        PracticeQuestion(
            id = "ee_q053", topicId = "ee_06_design", subject = EE, difficulty = "Design",
            question = "Which wiring system offers the highest mechanical and fire protection in industrial workshops?",
            options = listOf("Cleat wiring", "PVC batten wiring", "Heavy-gauge metal conduit wiring", "Lead-sheathed surface wiring"),
            correctIndex = 2,
            explanation = "Steel/metal conduit wiring protects conductors against mechanical impact, moisture, and fire hazards."
        ),
        PracticeQuestion(
            id = "ee_q054", topicId = "ee_06_design", subject = EE, difficulty = "Design",
            question = "In a single-phase domestic circuit, a single-pole control switch must ALWAYS be connected in:",
            options = listOf("The neutral wire", "The live (phase) wire", "The earth wire", "Parallel with the lamp"),
            correctIndex = 1,
            explanation = "Switching the live wire ensures the appliance/holder is de-energized and safe to touch when the switch is OFF."
        ),
        PracticeQuestion(
            id = "ee_q055", topicId = "ee_06_design", subject = EE, difficulty = "Design",
            question = "Why is charcoal and common salt poured around the earthing plate/pipe in an earth pit?",
            options = listOf("To increase soil resistivity", "To retain moisture and lower earth resistance", "To insulate the electrode", "To prevent corrosion only"),
            correctIndex = 1,
            explanation = "Charcoal retains moisture and salt provides ions, keeping earth pit resistance low (< 1–5 Ω)."
        ),
        PracticeQuestion(
            id = "ee_q056", topicId = "ee_06_design", subject = EE, difficulty = "Design",
            question = "What is the main purpose of an equalizer ring in a lap-wound DC armature?",
            options = listOf("Increase terminal voltage", "Equalize circulating currents between parallel paths due to flux asymmetry", "Hold the commutator segments", "Cool the field coils"),
            correctIndex = 1,
            explanation = "Equalizer connections tie equipotential commutator points so circulating currents bypass the brushes, preventing sparking."
        ),

        // ==================== TOPIC 7: POWER PLANT ENGINEERING (9 Qs) ====================
        PracticeQuestion(
            id = "ee_q057", topicId = "ee_07_power_plant", subject = EE, difficulty = "Power Plant",
            question = "In a coal-fired thermal power station, what is the primary function of an economizer?",
            options = listOf("Superheat dry steam", "Preheat boiler feed water using waste flue gases", "Condense exhaust steam", "Pulverize raw coal"),
            correctIndex = 1,
            explanation = "An economizer recovers heat from flue gases to preheat boiler feed water, boosting thermal efficiency."
        ),
        PracticeQuestion(
            id = "ee_q058", topicId = "ee_07_power_plant", subject = EE, difficulty = "Power Plant",
            question = "Which hydraulic turbine is best suited for a very high head (above 300 m) and low discharge?",
            options = listOf("Kaplan turbine", "Francis turbine", "Pelton wheel (impulse turbine)", "Propeller turbine"),
            correctIndex = 2,
            explanation = "Pelton wheel is a tangential-flow impulse turbine ideal for high heads (>300 m) and low water flow."
        ),
        PracticeQuestion(
            id = "ee_q059", topicId = "ee_07_power_plant", subject = EE, difficulty = "Power Plant",
            question = "In a nuclear power plant, what is the role of the moderator (such as heavy water or graphite)?",
            options = listOf("Absorb all neutrons to shut down the reactor", "Slow down fast fission neutrons to thermal speeds", "Generate steam directly", "Shield operators from gamma rays"),
            correctIndex = 1,
            explanation = "Moderators slow fast neutrons so they can sustain controlled fission in U-235; control rods (boron/cadmium) absorb excess neutrons."
        ),
        PracticeQuestion(
            id = "ee_q060", topicId = "ee_07_power_plant", subject = EE, difficulty = "Power Plant",
            question = "A power station has a maximum demand of 50 MW and an average load of 30 MW. What is its Load Factor?",
            options = listOf("40%", "60%", "75%", "80%"),
            correctIndex = 1,
            explanation = "Load Factor = Average Load / Maximum Demand = 30 / 50 = 0.60 = 60%."
        ),
        PracticeQuestion(
            id = "ee_q061", topicId = "ee_07_power_plant", subject = EE, difficulty = "Power Plant",
            question = "Why is a surge tank provided between the reservoir and penstock in a hydroelectric plant?",
            options = listOf("Filter river silt", "Relieve water hammer pressure surges during sudden load rejection", "Increase turbine head", "Store drinking water"),
            correctIndex = 1,
            explanation = "A surge tank absorbs sudden pressure rises (water hammer) when turbine gates close rapidly and supplies water when gates open."
        ),
        PracticeQuestion(
            id = "ee_q062", topicId = "ee_07_power_plant", subject = EE, difficulty = "Power Plant",
            question = "Which power plant is generally preferred for meeting sudden short-duration PEAK loads due to fast start-up?",
            options = listOf("Nuclear power plant", "Coal-fired steam plant", "Gas turbine or Diesel / Pumped-storage hydro plant", "Geothermal plant"),
            correctIndex = 2,
            explanation = "Nuclear and coal thermal plants serve base load, whereas gas turbine, diesel, and hydro plants start rapidly for peak loads."
        ),
        PracticeQuestion(
            id = "ee_q063", topicId = "ee_07_power_plant", subject = EE, difficulty = "Power Plant",
            question = "What is the Diversity Factor of a power distribution system always equal to?",
            options = listOf("Always less than 1", "Always equal to 0.5", "Always greater than or equal to 1", "Always negative"),
            correctIndex = 2,
            explanation = "Diversity Factor = (Sum of individual maximum demands) / (Simultaneous maximum demand of the station) ≥ 1."
        ),
        PracticeQuestion(
            id = "ee_q064", topicId = "ee_07_power_plant", subject = EE, difficulty = "Power Plant",
            question = "In a thermal power plant, an Electrostatic Precipitator (ESP) is installed to:",
            options = listOf("Preheat combustion air", "Remove fly ash and dust particles from flue gases", "Purify boiler feed water", "Step up generator voltage"),
            correctIndex = 1,
            explanation = "ESP charges fly-ash particles electrostatically and collects them on plates before exhaust exits the chimney."
        ),
        PracticeQuestion(
            id = "ee_q065", topicId = "ee_07_power_plant", subject = EE, difficulty = "Power Plant",
            question = "A solar photovoltaic (PV) cell directly converts sunlight into:",
            options = listOf("3-phase AC power", "Direct Current (DC) electrical energy", "High-pressure steam", "Mechanical torque"),
            correctIndex = 1,
            explanation = "Solar PV cells generate DC electricity via the photovoltaic effect; an inverter converts it to grid-compatible AC."
        ),

        // ==================== TOPIC 8: TRANSMISSION AND DISTRIBUTION (10 Qs) ====================
        PracticeQuestion(
            id = "ee_q066", topicId = "ee_08_trans_dist", subject = EE, difficulty = "T&D",
            question = "In a long unloaded or lightly loaded AC transmission line, the receiving-end voltage exceeds the sending-end voltage. This is called:",
            options = listOf("Skin effect", "Proximity effect", "Ferranti effect", "Corona effect"),
            correctIndex = 2,
            explanation = "Charging current flowing through line series inductance causes the receiving-end voltage to rise above Vs (Ferranti effect)."
        ),
        PracticeQuestion(
            id = "ee_q067", topicId = "ee_08_trans_dist", subject = EE, difficulty = "T&D",
            question = "What is the primary purpose of a Buchholz relay in an oil-immersed power transformer?",
            options = listOf("Earth fault protection of transmission lines", "Gas-actuated protection against incipient internal transformer faults", "Lightning surge diversion", "Power factor correction"),
            correctIndex = 1,
            explanation = "Mounted between the main tank and conservator, a Buchholz relay detects gas bubbles and oil surges from internal faults."
        ),
        PracticeQuestion(
            id = "ee_q068", topicId = "ee_08_trans_dist", subject = EE, difficulty = "T&D",
            question = "What is the most common type of fault on overhead transmission lines?",
            options = listOf("Three-phase symmetrical fault (LLL)", "Single Line-to-Ground fault (L-G)", "Double Line-to-Ground fault (L-L-G)", "Line-to-Line fault (L-L)"),
            correctIndex = 1,
            explanation = "Single Line-to-Ground (L-G) faults account for roughly 70–80% of all overhead transmission faults."
        ),
        PracticeQuestion(
            id = "ee_q069", topicId = "ee_08_trans_dist", subject = EE, difficulty = "T&D",
            question = "If the span length L of an overhead transmission line is doubled (keeping conductor weight and tension constant), the sag becomes:",
            options = listOf("Half", "Double", "Four times", "Unchanged"),
            correctIndex = 2,
            explanation = "Sag S = wL² / (8T). Since S ∝ L², doubling span L multiplies sag by 2² = 4."
        ),
        PracticeQuestion(
            id = "ee_q070", topicId = "ee_08_trans_dist", subject = EE, difficulty = "T&D",
            question = "According to Kelvin's Law, the most economical cross-sectional area of a transmission conductor occurs when:",
            options = listOf("Conductor weight is zero", "Annual fixed charge on conductor capital equals annual cost of energy lost", "Line resistance equals reactance", "Power factor is 0.5"),
            correctIndex = 1,
            explanation = "Kelvin's Law minimizes total annual cost where variable capital interest/depreciation equals annual I²R energy loss cost."
        ),
        PracticeQuestion(
            id = "ee_q071", topicId = "ee_08_trans_dist", subject = EE, difficulty = "T&D",
            question = "What is the purpose of transposition of conductors in a 3-phase overhead transmission line?",
            options = listOf("Increase corona loss", "Equalize line inductance and capacitance across all three phases", "Reduce tower height", "Eliminate skin effect"),
            correctIndex = 1,
            explanation = "Transposing phase positions at regular intervals balances per-phase reactance and minimizes interference with nearby communication lines."
        ),
        PracticeQuestion(
            id = "ee_q072", topicId = "ee_08_trans_dist", subject = EE, difficulty = "T&D",
            question = "Why is a guard ring installed on a high-voltage suspension insulator string?",
            options = listOf("Increase mechanical weight", "Improve string efficiency by equalizing voltage distribution across insulator discs", "Protect against birds only", "Increase shunt capacitance to ground"),
            correctIndex = 1,
            explanation = "A grading/guard ring introduces line-to-pin capacitance that cancels earth-capacitance currents, equalizing disc voltages."
        ),
        PracticeQuestion(
            id = "ee_q073", topicId = "ee_08_trans_dist", subject = EE, difficulty = "T&D",
            question = "A 3-phase 100 kVA load operates at 0.6 lagging power factor. To improve the power factor towards unity, which device is connected in parallel?",
            options = listOf("Series inductor", "Shunt capacitor bank", "Series resistor", "Shunt reactor"),
            correctIndex = 1,
            explanation = "Shunt capacitor banks supply leading reactive power (kVAR), canceling lagging inductive kVAR and raising power factor."
        ),
        PracticeQuestion(
            id = "ee_q074", topicId = "ee_08_trans_dist", subject = EE, difficulty = "T&D",
            question = "In a long transmission line, why is AC power transmitted at very high voltages (e.g., 220 kV or 400 kV)?",
            options = listOf("To increase current and I²R losses", "To reduce line current, copper volume, and I²R transmission losses", "To eliminate transformers", "To increase corona"),
            correctIndex = 1,
            explanation = "For a given power P, higher V lowers current I = P/(√3 V cosφ), sharply cutting I²R losses and conductor size."
        ),
        PracticeQuestion(
            id = "ee_q075", topicId = "ee_08_trans_dist", subject = EE, difficulty = "T&D",
            question = "Which protective device is installed at substation entries to divert lightning and switching over-voltage surges safely to earth?",
            options = listOf("Thermal overload relay", "Lightning (Surge) arrester", "Current transformer", "Isolator"),
            correctIndex = 1,
            explanation = "A ZnO surge arrester stays insulating at normal voltage but conducts high-voltage surges straight to ground."
        ),

        // ==================== TOPIC 9: POWER ELECTRONICS (9 Qs) ====================
        PracticeQuestion(
            id = "ee_q076", topicId = "ee_09_power_elec", subject = EE, difficulty = "Power Elec",
            question = "Once an SCR (Thyristor) is latched ON, how can it be turned OFF in a DC circuit?",
            options = listOf("Remove the gate pulse", "Apply a negative gate voltage", "Reduce anode current below holding current IH via commutation", "Increase anode voltage"),
            correctIndex = 2,
            explanation = "An SCR is semi-controlled; once latched, the gate loses control and anode current must be forced below IH."
        ),
        PracticeQuestion(
            id = "ee_q077", topicId = "ee_09_power_elec", subject = EE, difficulty = "Power Elec",
            question = "A step-down DC-DC chopper (Buck converter) has input voltage Vs = 200 V and duty cycle D = 0.4. What is the average output voltage Vo?",
            options = listOf("40 V", "80 V", "120 V", "500 V"),
            correctIndex = 1,
            explanation = "For a Buck chopper, Vo = D · Vs = 0.4 × 200 V = 80 V."
        ),
        PracticeQuestion(
            id = "ee_q078", topicId = "ee_09_power_elec", subject = EE, difficulty = "Power Elec",
            question = "What is the primary role of a Freewheeling Diode (FWD) connected across an inductive load in a controlled rectifier?",
            options = listOf("Double the output voltage", "Provide a circulating path for inductive current and improve input power factor", "Trigger the SCR gate", "Block DC current"),
            correctIndex = 1,
            explanation = "The FWD prevents negative output voltage excursions on inductive loads, smoothing load current and improving power factor."
        ),
        PracticeQuestion(
            id = "ee_q079", topicId = "ee_09_power_elec", subject = EE, difficulty = "Power Elec",
            question = "Which power semiconductor device is bidirectional and widely used in AC fan regulators and light dimmers?",
            options = listOf("SCR", "Power Diode", "TRIAC", "GTO"),
            correctIndex = 2,
            explanation = "A TRIAC conducts in both positive and negative half-cycles of AC, acting like two anti-parallel SCRs with a single gate."
        ),
        PracticeQuestion(
            id = "ee_q080", topicId = "ee_09_power_elec", subject = EE, difficulty = "Power Elec",
            question = "A power converter that converts fixed DC power into variable-voltage, variable-frequency AC power is called a(n):",
            options = listOf("Rectifier", "Chopper", "Inverter", "Cycloconverter"),
            correctIndex = 2,
            explanation = "An Inverter performs DC → AC conversion (e.g., UPS, solar grid-tie inverters, VFD motor drives)."
        ),
        PracticeQuestion(
            id = "ee_q081", topicId = "ee_09_power_elec", subject = EE, difficulty = "Power Elec",
            question = "What is the function of an RC snubber circuit connected in parallel across an SCR?",
            options = listOf("Increase latching current", "Protect the SCR against false triggering from high dv/dt", "Reduce gate power", "Boost output frequency"),
            correctIndex = 1,
            explanation = "The RC snubber limits the rate of rise of forward voltage (dv/dt) across the SCR, preventing false turn-on."
        ),
        PracticeQuestion(
            id = "ee_q082", topicId = "ee_09_power_elec", subject = EE, difficulty = "Power Elec",
            question = "For a single-phase full-wave fully controlled bridge rectifier with continuous inductive load current, average output voltage Vo is:",
            options = listOf("(Vm / π) cos α", "(2Vm / π) cos α", "(Vm / 2π)(1 + cos α)", "Vm sin α"),
            correctIndex = 1,
            explanation = "For a 1-phase fully controlled bridge in continuous conduction, Vo = (2Vm / π) cos α (rectifier for α < 90°, inverter for α > 90°)."
        ),
        PracticeQuestion(
            id = "ee_q083", topicId = "ee_09_power_elec", subject = EE, difficulty = "Power Elec",
            question = "An IGBT (Insulated Gate Bipolar Transistor) combines the advantages of:",
            options = listOf("SCR latching and diode blocking", "MOSFET high input impedance (easy gate drive) and BJT low on-state conduction loss", "Vacuum tube and BJT", "DIAC and TRIAC"),
            correctIndex = 1,
            explanation = "IGBTs offer MOSFET-like voltage-controlled gate drive with BJT-like high current density and low Vce(sat)."
        ),
        PracticeQuestion(
            id = "ee_q084", topicId = "ee_09_power_elec", subject = EE, difficulty = "Power Elec",
            question = "In a PLC (Programmable Logic Controller), which programming language resembles traditional relay control circuits?",
            options = listOf("HTML", "Ladder Logic Diagram (LD)", "SQL", "Assembly 8085"),
            correctIndex = 1,
            explanation = "Ladder Logic uses contacts (NO/NC) and coils across two power rails, mirroring hardwired industrial relay diagrams."
        ),

        // ==================== TOPIC 10: ELECTRIC TRACTION (8 Qs) ====================
        PracticeQuestion(
            id = "ee_q085", topicId = "ee_10_traction", subject = EE, difficulty = "Traction",
            question = "What is the standard overhead catenary electrification system used on Indian Railways mainlines?",
            options = listOf("1.5 kV DC", "11 kV 3-phase AC", "25 kV single-phase 50 Hz AC", "66 kV DC"),
            correctIndex = 2,
            explanation = "Indian Railways standardized on 25 kV single-phase 50 Hz AC overhead traction for lower currents and wider substation spacing."
        ),
        PracticeQuestion(
            id = "ee_q086", topicId = "ee_10_traction", subject = EE, difficulty = "Traction",
            question = "Which DC motor is traditionally preferred for electric traction because of its high starting torque and falling speed–load curve?",
            options = listOf("DC shunt motor", "DC series motor", "Differential compound motor", "Separately excited motor at constant flux"),
            correctIndex = 1,
            explanation = "A DC series motor produces torque T ∝ Ia² at start and automatically lowers speed on steep gradients, preventing overload."
        ),
        PracticeQuestion(
            id = "ee_q087", topicId = "ee_10_traction", subject = EE, difficulty = "Traction",
            question = "In electric traction, what is the purpose of a neutral section in the Overhead Equipment (OHE)?",
            options = listOf("Ground the pantograph", "Electrically separate two adjacent traction substations fed from different phases", "Boost contact wire voltage", "Measure train speed"),
            correctIndex = 1,
            explanation = "Neutral sections prevent phase-to-phase short circuits when a locomotive's pantograph crosses between adjacent 25 kV traction feeders."
        ),
        PracticeQuestion(
            id = "ee_q088", topicId = "ee_10_traction", subject = EE, difficulty = "Traction",
            question = "During which period of a trapezoidal speed–time curve is power cut off and the train rolls forward using its own momentum?",
            options = listOf("Notching period", "Free running period", "Coasting period", "Braking period"),
            correctIndex = 2,
            explanation = "During coasting, traction power is switched OFF so the train glides with slight deceleration due to train resistance, saving energy."
        ),
        PracticeQuestion(
            id = "ee_q089", topicId = "ee_10_traction", subject = EE, difficulty = "Traction",
            question = "In regenerative braking of an electric locomotive, the traction motor operates as a:",
            options = listOf("Transformer", "Generator feeding kinetic energy back to the supply line", "Shorted resistor only", "Synchronous condenser"),
            correctIndex = 1,
            explanation = "Regenerative braking converts the train's kinetic/potential energy back into electrical energy returned to the OHE."
        ),
        PracticeQuestion(
            id = "ee_q090", topicId = "ee_10_traction", subject = EE, difficulty = "Traction",
            question = "What serves as the electrical return path for traction current in a 25 kV AC railway system?",
            options = listOf("A second overhead wire", "The running steel rails bonded together and connected to earth", "Insulated rubber sleepers", "Communication cables"),
            correctIndex = 1,
            explanation = "Traction current returns from the locomotive wheels through bonded running rails back to the traction substation."
        ),
        PracticeQuestion(
            id = "ee_q091", topicId = "ee_10_traction", subject = EE, difficulty = "Traction",
            question = "What is the function of a railway track circuit?",
            options = listOf("Power the locomotive headlights", "Detect presence or absence of a train on a track block for safe signalling", "Measure rail temperature", "Supply 25 kV to the OHE"),
            correctIndex = 1,
            explanation = "When train axles shunt the two insulated rails, the track relay de-energizes (fail-safe) and turns the signal Red."
        ),
        PracticeQuestion(
            id = "ee_q092", topicId = "ee_10_traction", subject = EE, difficulty = "Traction",
            question = "Why is the overhead contact wire staggered (zig-zagged) horizontally across the track center?",
            options = listOf("Increase wire length", "Ensure uniform wear across the pantograph carbon collector strip", "Reduce wind resistance", "Increase capacitance"),
            correctIndex = 1,
            explanation = "Staggering prevents the contact wire from cutting a single deep groove in the pantograph collector strip."
        ),

        // ==================== TOPIC 11: MICROPROCESSORS DEVELOPMENT SYSTEM (8 Qs) ====================
        PracticeQuestion(
            id = "ee_q093", topicId = "ee_11_microprocessors", subject = EE, difficulty = "8085 μP",
            question = "How many address lines and data lines does the Intel 8085 microprocessor have, and what is its maximum directly addressable memory?",
            options = listOf("8 address, 8 data, 256 B", "16 address, 8 data, 64 KB", "16 address, 16 data, 64 KB", "20 address, 8 data, 1 MB"),
            correctIndex = 1,
            explanation = "The 8085 has an 8-bit data bus and 16-bit address bus, directly addressing 2¹⁶ = 65,536 bytes = 64 KB."
        ),
        PracticeQuestion(
            id = "ee_q094", topicId = "ee_11_microprocessors", subject = EE, difficulty = "8085 μP",
            question = "Which hardware interrupt in the 8085 microprocessor has the highest priority and is non-maskable?",
            options = listOf("INTR", "RST 5.5", "RST 7.5", "TRAP"),
            correctIndex = 3,
            explanation = "TRAP (vector address 0024H) is non-maskable, both edge- and level-triggered, and has the highest priority."
        ),
        PracticeQuestion(
            id = "ee_q095", topicId = "ee_11_microprocessors", subject = EE, difficulty = "8085 μP",
            question = "What is the role of the ALE (Address Latch Enable) pin in the 8085 microprocessor?",
            options = listOf("Reset the CPU", "Demultiplex lower address bus A0–A7 from data bus D0–D7", "Enable serial data output", "Select I/O port"),
            correctIndex = 1,
            explanation = "ALE goes HIGH during T1 of a machine cycle so an external latch (74LS373) captures A0–A7 from multiplexed pins AD0–AD7."
        ),
        PracticeQuestion(
            id = "ee_q096", topicId = "ee_11_microprocessors", subject = EE, difficulty = "8085 μP",
            question = "Which 16-bit register in the 8085 always holds the memory address of the NEXT instruction to be fetched?",
            options = listOf("Accumulator (A)", "Stack Pointer (SP)", "Program Counter (PC)", "Flag Register"),
            correctIndex = 2,
            explanation = "The 16-bit Program Counter (PC) sequences execution by pointing to the next instruction byte in memory."
        ),
        PracticeQuestion(
            id = "ee_q097", topicId = "ee_11_microprocessors", subject = EE, difficulty = "8085 μP",
            question = "How many flags are defined in the 8-bit Flag Register of the 8085 microprocessor?",
            options = listOf("3 flags", "5 flags (S, Z, AC, P, CY)", "7 flags", "8 flags"),
            correctIndex = 1,
            explanation = "The 8085 defines 5 status flags: Sign (S), Zero (Z), Auxiliary Carry (AC), Parity (P), and Carry (CY)."
        ),
        PracticeQuestion(
            id = "ee_q098", topicId = "ee_11_microprocessors", subject = EE, difficulty = "8085 μP",
            question = "Which programmable peripheral IC is commonly interfaced with the 8085 to provide 24 parallel I/O lines (Ports A, B, and C)?",
            options = listOf("8251 USART", "8255 PPI", "8253 Timer", "8259 PIC"),
            correctIndex = 1,
            explanation = "Intel 8255 Programmable Peripheral Interface (PPI) offers three 8-bit parallel ports (Port A, Port B, Port C)."
        ),
        PracticeQuestion(
            id = "ee_q099", topicId = "ee_11_microprocessors", subject = EE, difficulty = "8085 μP",
            question = "What is the key difference between a Microprocessor (like 8085) and a Microcontroller (like 8051)?",
            options = listOf("Microprocessor has built-in RAM, ROM, and timers", "Microcontroller integrates CPU, RAM, ROM, Timers, and I/O ports on a single chip", "Microcontroller has no ALU", "Microprocessor cannot run arithmetic instructions"),
            correctIndex = 1,
            explanation = "A microcontroller is a single-chip embedded system containing CPU + on-chip memory + peripherals, whereas a microprocessor needs external memory/I/O."
        ),
        PracticeQuestion(
            id = "ee_q100", topicId = "ee_11_microprocessors", subject = EE, difficulty = "8085 μP",
            question = "In the 8085 instruction 'MVI A, 35H', what addressing mode is used?",
            options = listOf("Register addressing", "Direct addressing", "Immediate addressing", "Implicit addressing"),
            correctIndex = 2,
            explanation = "In Immediate addressing (indicated by 'I' in MVI), the 8-bit data operand (35H) is specified directly inside the instruction."
        )
    )
}
