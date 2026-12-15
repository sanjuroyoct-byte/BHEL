package com.example.data.learning

/**
 * Easy Exam Notes for Electrical Topics 2 to 6 (from Part 2 of the user's BHEL ST Easy Exam Notes PDF):
 * - Topic 2: Engineering Materials
 * - Topic 3: Electronics
 * - Topic 4: Electrical Instruments and Measurements
 * - Topic 5: Electrical Machines
 * - Topic 6: Electrical Design (wiring and drawings)
 */
object EasyExamNotesTopics2to6 {

    // ==================== TOPIC 2: ENGINEERING MATERIALS ====================
    private val matConducting = EasyNoteSection(
        heading = "Conducting materials",
        bullets = listOf(
            EasyBullet("Copper", "best common conductor, ductile, used in wires, motors, transformers."),
            EasyBullet("Aluminium", "light and cheap, about 61% conductivity of copper. Used in overhead lines (ACSR = aluminium conductor steel reinforced)."),
            EasyBullet("Silver", "best conductor of all, but costly. Used in contacts."),
            EasyBullet("Tungsten", "very high melting point (about 3400 °C). Used for bulb filament."),
            EasyBullet("Nichrome", "high resistivity. Used in heater elements."),
            EasyBullet("Manganin and constantan", "very low temperature coefficient. Used in standard resistors and meters."),
            EasyBullet("Lead-tin alloy", "low melting point. Used for fuse wire and solder."),
            EasyBullet("Carbon", "used for brushes in machines."),
            EasyBullet("Superconductor", "resistance becomes zero below a critical temperature.")
        )
    )
    private val matInsulating = EasyNoteSection(
        heading = "Insulating materials",
        bullets = listOf(
            EasyBullet("Good insulator needs", "high resistivity, high dielectric strength (kV/mm), low dielectric loss, good heat resistance."),
            EasyBullet("Examples", "mica, porcelain, glass, PVC, rubber, paper, bakelite, epoxy, transformer oil (insulates and cools), SF6 gas (circuit breakers)."),
            EasyBullet("Insulation classes (max temperature)", "Y = 90 °C, A = 105 °C, E = 120 °C, B = 130 °C, F = 155 °C, H = 180 °C."),
            EasyBullet("Effect of heat & moisture", "Insulation resistance goes down when temperature goes up or when moisture enters.")
        )
    )
    private val matMagnetic = EasyNoteSection(
        heading = "Magnetic materials",
        bullets = listOf(
            EasyBullet("Diamagnetic", "weakly repelled (copper, bismuth, water). Relative permeability slightly less than 1."),
            EasyBullet("Paramagnetic", "weakly attracted (aluminium, platinum). Slightly more than 1."),
            EasyBullet("Ferromagnetic", "strongly attracted (iron, nickel, cobalt). Very high permeability."),
            EasyBullet("Soft magnetic material", "narrow B-H loop, low hysteresis loss. Used in transformer and machine cores. Example: silicon steel (about 4% silicon)."),
            EasyBullet("Hard magnetic material", "wide B-H loop, keeps magnetism. Used for permanent magnets. Example: Alnico, steel."),
            EasyBullet("Ferrites", "very high resistivity, so very low eddy loss. Used at high frequency."),
            EasyBullet("Curie temperature", "above this, a ferromagnetic material becomes paramagnetic (iron about 770 °C).")
        )
    )
    private val matSemiconductor = EasyNoteSection(
        heading = "Semiconductor materials",
        bullets = listOf(
            EasyBullet("Silicon & Germanium", "Silicon (energy gap 1.1 eV) and germanium (0.67 eV)."),
            EasyBullet("Temperature effect", "Resistance goes down when temperature goes up (negative temperature coefficient)."),
            EasyBullet("N-type", "doped with pentavalent atoms (phosphorus, arsenic). Majority carriers = electrons."),
            EasyBullet("P-type", "doped with trivalent atoms (boron, aluminium, gallium). Majority carriers = holes.")
        )
    )
    private val matSpecial = EasyNoteSection(
        heading = "Special purpose materials",
        bullets = listOf(
            EasyBullet("Thermistor", "resistance changes with temperature (NTC type is common)."),
            EasyBullet("LDR", "resistance falls when light falls on it."),
            EasyBullet("Piezoelectric (quartz)", "gives voltage when pressed. Used in crystal oscillator."),
            EasyBullet("Thermocouple", "two different metals joined, gives voltage with temperature difference."),
            EasyBullet("Varistor", "resistance falls when voltage rises. Used for surge protection."),
            EasyBullet("Optical fibre", "carries light signals. Used in communication.")
        )
    )
    private val matTraps = listOf(
        "Copper is a better conductor than aluminium, but aluminium wins on weight and cost for overhead lines.",
        "Fuse wire must have LOW melting point. Heater wire must have HIGH melting point and high resistivity.",
        "Laminated core cuts eddy loss. Silicon steel cuts hysteresis loss."
    )

    // ==================== TOPIC 3: ELECTRONICS ====================
    private val elecDiodes = EasyNoteSection(
        heading = "Diodes and rectifiers",
        bullets = listOf(
            EasyBullet("Forward drop", "Silicon diode drops about 0.7 V when conducting. Germanium about 0.3 V."),
            EasyBullet("Conduction", "Diode conducts in forward bias only."),
            EasyBullet("Zener diode", "works in reverse breakdown. Used as voltage regulator."),
            EasyBullet("Special diodes", "LED: forward biased, gives light. Photodiode: reverse biased, detects light. Varactor: works as variable capacitor."),
            EasyBullet("Filter", "A capacitor filter makes the output smoother (less ripple).")
        )
    )
    private val rectifierTable = EasyNoteTable(
        title = "Rectifiers Comparison (Very Important)",
        headers = listOf("Property", "Half wave", "Full (CT)", "Bridge"),
        rows = listOf(
            listOf("Diodes", "1", "2", "4"),
            listOf("Average output", "Vm/π", "2Vm/π", "2Vm/π"),
            listOf("Ripple freq", "f", "2f", "2f"),
            listOf("Ripple factor", "1.21", "0.48", "0.48"),
            listOf("Efficiency", "40.6%", "81.2%", "81.2%"),
            listOf("Peak inverse V", "Vm", "2Vm", "Vm")
        )
    )
    private val elecBjt = EasyNoteSection(
        heading = "Transistor (BJT) & FET/MOSFET/CMOS",
        bullets = listOf(
            EasyBullet("Three parts", "emitter (heavily doped), base (thin, lightly doped), collector (largest)."),
            EasyBullet("Current relation", "IE = IB + IC."),
            EasyBullet("Alpha & Beta", "Alpha = IC/IE (always < 1, about 0.95 to 0.99). Beta = IC/IB (about 50 to 300)."),
            EasyBullet("Conversion", "Beta = alpha/(1 − alpha) and alpha = beta/(1 + beta)."),
            EasyBullet("Regions", "cut-off (switch OFF), active (amplifier), saturation (switch ON)."),
            EasyBullet("Common emitter (CE)", "most used, highest power gain, output is 180° out of phase."),
            EasyBullet("Common collector (CC)", "emitter follower: voltage gain about 1, high input and low output impedance, used for matching."),
            EasyBullet("Common base (CB)", "low input impedance, good at high frequency."),
            EasyBullet("Most stable biasing", "voltage divider bias."),
            EasyBullet("BJT vs FET", "BJT is current controlled and bipolar. FET is voltage controlled, unipolar, with very high input impedance."),
            EasyBullet("MOSFET & CMOS", "MOSFET types: enhancement and depletion. CMOS uses very little power.")
        )
    )
    private val elecAmplifiers = EasyNoteSection(
        heading = "Amplifiers (Class A, B, AB, C & Gain in dB)",
        bullets = listOf(
            EasyBullet("Class A", "conducts 360°, best quality, low efficiency (25% to 50%)."),
            EasyBullet("Class B", "conducts 180°, efficiency 78.5%. Used in push-pull."),
            EasyBullet("Class AB", "removes crossover distortion."),
            EasyBullet("Class C", "conducts less than 180°, tuned RF amplifier, high efficiency."),
            EasyBullet("Gain in dB", "Voltage gain in dB = 20 log(Vo/Vi). Power gain in dB = 10 log(Po/Pi)."),
            EasyBullet("Multi-stage", "gains multiply, dB values add.")
        )
    )
    private val elecFeedbackOsc = EasyNoteSection(
        heading = "Feedback, Oscillators & Regulated Power Supply",
        bullets = listOf(
            EasyBullet("Negative feedback", "Af = A/(1 + Aβ). Lowers gain but raises stability, bandwidth, and cuts distortion and noise."),
            EasyBullet("Positive feedback", "makes an oscillator. Barkhausen criterion: loop gain = 1 and phase shift = 0° or 360°."),
            EasyBullet("Oscillator types", "RC phase shift: audio. Wien bridge: audio, f = 1/(2πRC). Hartley: two inductors. Colpitts: two capacitors. Crystal: most stable frequency."),
            EasyBullet("555 timer", "used as astable and monostable multivibrator."),
            EasyBullet("Regulated supply order", "transformer → rectifier → filter → regulator."),
            EasyBullet("Regulator ICs", "IC 78xx = positive voltage (7805 gives +5 V). 79xx = negative (7905 gives −5 V). LM317 = adjustable.")
        )
    )
    private val elecDigital = EasyNoteSection(
        heading = "Digital electronics",
        bullets = listOf(
            EasyBullet("Universal gates", "NAND and NOR are universal gates. Any circuit can be made with only NAND or only NOR."),
            EasyBullet("De Morgan's laws", "(A + B)' = A'·B' and (A·B)' = A' + B'."),
            EasyBullet("XOR gate", "gives 1 when inputs are different."),
            EasyBullet("Adders", "Half adder: Sum = A XOR B, Carry = A AND B. Full adder: Sum = A XOR B XOR Cin."),
            EasyBullet("Flip-flops", "SR, JK (J = K = 1 means toggle), D, T. A flip-flop stores 1 bit."),
            EasyBullet("Counters", "n flip-flops make a MOD-2ⁿ counter (3 flip-flops = MOD-8)."),
            EasyBullet("Mux & Decoder", "Multiplexer: 2ⁿ inputs need n select lines. Decoder: n inputs give 2ⁿ outputs."),
            EasyBullet("Memory", "RAM is volatile (loses data when power off). ROM is non-volatile."),
            EasyBullet("Number systems", "Binary: 1010 = 10. Hex: A = 10, F = 15. 8 bits = 1 byte.")
        )
    )
    private val elecOpAmpComm = EasyNoteSection(
        heading = "Op-Amp (IC 741) & Communication basics",
        bullets = listOf(
            EasyBullet("Ideal op-amp", "infinite gain, infinite input impedance, zero output impedance, infinite bandwidth."),
            EasyBullet("Op-amp gains", "Inverting gain = −Rf/Rin. Non-inverting gain = 1 + Rf/Rin. Voltage follower gain = 1."),
            EasyBullet("Op-amp uses", "adder, subtractor, integrator, differentiator, comparator, filter."),
            EasyBullet("Amplitude modulation (AM)", "modulation index m = Vm/Vc (must be 1 or less). Bandwidth = 2 × fm. Total power = Pc(1 + m²/2)."),
            EasyBullet("FM vs AM", "FM is less affected by noise than AM but needs more bandwidth."),
            EasyBullet("Networks", "LAN is small area, MAN is city, WAN is wide area.")
        )
    )
    private val elecTraps = listOf(
        "Bridge rectifier has PIV = Vm, centre-tap has PIV = 2Vm.",
        "CE amplifier has 180° phase reversal. CC (emitter follower) does not.",
        "Ripple frequency of full-wave rectifier = 2 × input frequency."
    )
    private val elecQuickChecks = listOf(
        EasyQuickCheck("Quick check 1: Alpha = 0.98, find Beta.", "Beta = 0.98 / (1 − 0.98) = 0.98 / 0.02 = 49"),
        EasyQuickCheck("Quick check 2: Op-amp inverting amplifier, Rf = 10 kΩ, Rin = 2 kΩ. Gain?", "Gain = −Rf / Rin = −10 / 2 = −5"),
        EasyQuickCheck("Quick check 3: How many flip-flops are needed for a MOD-16 counter?", "2⁴ = 16 → 4 flip-flops")
    )

    // ==================== TOPIC 4: INSTRUMENTS & MEASUREMENTS ====================
    private val instErrorsTorques = EasyNoteSection(
        heading = "Errors, basic terms & three torques",
        bullets = listOf(
            EasyBullet("Accuracy vs Precision", "Accuracy: closeness to true value. Precision: closeness of repeated readings."),
            EasyBullet("Resolution & Sensitivity", "Resolution: smallest change that can be read. Sensitivity: deflection per unit input."),
            EasyBullet("Types of errors", "gross (human mistake), systematic (instrument or environment), random."),
            EasyBullet("Percentage error", "(measured − true) / true × 100."),
            EasyBullet("Deflecting torque", "moves the pointer."),
            EasyBullet("Controlling torque", "brings pointer to the right place (spring)."),
            EasyBullet("Damping torque", "stops pointer from swinging. Eddy current damping is best.")
        )
    )
    private val metersTable = EasyNoteTable(
        title = "Types of Analog Meters",
        headers = listOf("Type", "Works on", "Scale", "Key note"),
        rows = listOf(
            listOf("PMMC", "DC only", "Uniform", "Most accurate, low power"),
            listOf("Moving iron", "AC & DC", "Non-uniform", "Cheap, reads RMS"),
            listOf("Dynamometer", "AC & DC", "Square law", "Used as wattmeter"),
            listOf("Induction", "AC only", "—", "Used as energy meter"),
            listOf("Rectifier", "AC", "—", "PMMC plus diode"),
            listOf("Thermocouple", "AC, DC, HF", "—", "Reads RMS")
        )
    )
    private val instAmmeterVoltmeter = EasyNoteSection(
        heading = "Ammeter, Voltmeter, Wattmeter & Energy Meter",
        bullets = listOf(
            EasyBullet("Ammeter", "connected in series, very low resistance. Range extended by shunt (parallel): Rsh = Im·Rm / (I − Im)."),
            EasyBullet("Voltmeter", "connected in parallel, very high resistance. Range extended by multiplier (series): Rs = V/Im − Rm."),
            EasyBullet("Ideal meters", "Ideal ammeter resistance = 0. Ideal voltmeter resistance = infinity."),
            EasyBullet("Wattmeter", "dynamometer type. Current coil (fixed, in series, thick wire). Pressure coil (moving, in parallel, thin wire, high resistance)."),
            EasyBullet("Energy meter", "induction type. Has shunt magnet (pressure coil), series magnet (current coil), aluminium disc, braking magnet. Records in kWh."),
            EasyBullet("Meter constant & Creeping", "Meter constant = revolutions per kWh. Creeping = disc moves with no load (fixed by holes or slots in the disc)."),
            EasyBullet("Maximum demand indicator", "records highest load in a time period (used for tariff)."),
            EasyBullet("Two-wattmeter method", "total power = W1 + W2. At unity pf, W1 = W2. At pf 0.5, one reads zero.")
        )
    )
    private val instBridgesElectronic = EasyNoteSection(
        heading = "Bridges & Electronic instruments",
        bullets = listOf(
            EasyBullet("Wheatstone bridge", "medium resistance. Balance: P/Q = R/S."),
            EasyBullet("Kelvin double bridge", "low resistance."),
            EasyBullet("Megger & Earth tester", "Megger: insulation (very high) resistance. Earth tester: earth resistance."),
            EasyBullet("AC bridges", "Maxwell: inductance. Hay: inductance of high Q coil. Schering: capacitance and dielectric loss."),
            EasyBullet("Clamp meter (tong tester)", "measures current without breaking the circuit."),
            EasyBullet("CRO & DSO", "CRO shows voltage against time; measures voltage, frequency, phase (Lissajous patterns). DSO stores the signal digitally."),
            EasyBullet("Digital meters", "Digital voltmeter and multimeter show reading in numbers.")
        )
    )
    private val instCtPtTransducers = EasyNoteSection(
        heading = "Instrument transformers & Transducers",
        bullets = listOf(
            EasyBullet("CT (current transformer)", "primary in series with line, secondary usually 5 A or 1 A. Never open the secondary of a CT while the primary is live (very high voltage, danger)."),
            EasyBullet("PT (potential transformer)", "primary in parallel, secondary usually 110 V. Never short the secondary of a PT."),
            EasyBullet("Active vs Passive transducer", "Active makes its own voltage (thermocouple, piezoelectric, photovoltaic). Passive needs external supply (strain gauge, LVDT, thermistor, LDR)."),
            EasyBullet("Common transducers", "LVDT: displacement. Strain gauge: strain, gauge factor = (ΔR/R)/(ΔL/L). RTD (PT100): temperature. Tachogenerator: speed."),
            EasyBullet("Process instruments", "Pressure: Bourdon tube. Flow: orifice, venturi."),
            EasyBullet("Control system parts", "servomotor, synchro, potentiometer. Closed loop uses feedback, open loop does not.")
        )
    )
    private val instTraps = listOf(
        "Moving iron reads RMS on AC. PMMC cannot read AC directly.",
        "Never connect an ammeter in parallel to the supply — it will burn.",
        "CT secondary: NEVER open. PT secondary: NEVER short."
    )
    private val instQuickChecks = listOf(
        EasyQuickCheck("Quick check 1: Meter with Im = 1 mA, Rm = 100 Ω, to read 1 A. Find shunt Rsh.", "Rsh = (0.001 × 100) / (1 − 0.001) ≈ 0.1 Ω"),
        EasyQuickCheck("Quick check 2: Which bridge measures low resistance?", "Kelvin double bridge"),
        EasyQuickCheck("Quick check 3: Which meter is used for measuring energy?", "Induction type energy meter")
    )

    // ==================== TOPIC 5: ELECTRICAL MACHINES ====================
    private val machDc = EasyNoteSection(
        heading = "DC machines (Generator & Motor)",
        bullets = listOf(
            EasyBullet("Generator EMF", "E = PΦZN / (60A). Lap winding: A = P. Wave winding: A = 2."),
            EasyBullet("Voltage equations", "Generator: E = V + Ia·Ra. Motor: V = Eb + Ia·Ra (Eb = back EMF). Shunt gen: Ia = IL + Ish."),
            EasyBullet("Torque, Speed & Power", "T ∝ Φ × Ia. Speed N ∝ Eb / Φ. Armature power developed = Eb × Ia."),
            EasyBullet("Why starter is needed", "At start Eb = 0 and Ra is small, so starting current is very high."),
            EasyBullet("Shunt motor", "almost constant speed. T ∝ Ia. Used in lathes, fans."),
            EasyBullet("Series motor", "very high starting torque, T ∝ Ia² (before saturation), speed falls with load. Never start without load (it will run away). Used in traction, cranes."),
            EasyBullet("Compound motor", "high torque and fairly steady speed. Used in presses, rolling mills."),
            EasyBullet("Speed control", "flux control (above rated), armature resistance (below rated), armature voltage / Ward-Leonard (smooth, wide range)."),
            EasyBullet("Armature reaction & Commutation", "Armature flux distorts main flux; cured by interpoles and compensating winding. Interpoles help commutation."),
            EasyBullet("Residual magnetism & Efficiency", "Shunt generator builds voltage only if there is residual magnetism. Max efficiency when variable loss = constant loss.")
        )
    )
    private val machTransformer = EasyNoteSection(
        heading = "Transformer",
        bullets = listOf(
            EasyBullet("Principle", "Works on mutual induction. Needs AC. Does not work on DC. Frequency does not change."),
            EasyBullet("Turns ratio & EMF", "E1/E2 = N1/N2 = V1/V2 = I2/I1. EMF equation: E = 4.44 f N Φm."),
            EasyBullet("Rating & Core", "Rated in kVA (not kW), because loss depends on V and I, not pf. Core: laminated silicon steel (core type & shell type)."),
            EasyBullet("Losses & Tests", "Iron loss (constant) = hysteresis + eddy → Open Circuit (OC) test. Copper loss (variable) = I²R → Short Circuit (SC) test."),
            EasyBullet("Efficiency & Regulation", "Max efficiency when copper loss = iron loss. Voltage regulation = (E2 − V2)/E2 × 100."),
            EasyBullet("Auto-transformer", "one winding, saves copper, used for starting motors and variac."),
            EasyBullet("Protection & Parts", "Buchholz relay: gas operated, between main tank and conservator, protects against internal faults. Breather (silica gel) removes moisture. Conservator takes oil expansion. Cooling: ONAN common for small units.")
        )
    )
    private val machInduction = EasyNoteSection(
        heading = "Three-phase & Single-phase Induction Motors",
        bullets = listOf(
            EasyBullet("Speed & Slip", "Synchronous speed Ns = 120f/P. Slip s = (Ns − N)/Ns. Rotor speed N = Ns(1 − s). Rotor frequency = s × f."),
            EasyBullet("Slip values", "Slip at start = 1. Full-load slip ≈ 2% to 5%. It never runs at Ns."),
            EasyBullet("Power flow ratio", "rotor input : rotor copper loss : mechanical output = 1 : s : (1 − s)."),
            EasyBullet("Torque facts", "Starting torque ∝ V². Maximum torque happens at s = R2/X2; its value does NOT depend on rotor resistance (only slip does)."),
            EasyBullet("Cage vs Slip ring", "Squirrel cage: simple, rugged, cheap, low starting torque. Slip ring: external resistance gives high starting torque, lower starting current."),
            EasyBullet("Starters", "DOL (small motors), star-delta (starting current and torque become 1/3), auto-transformer, rotor resistance starter."),
            EasyBullet("Speed control", "change supply frequency (V/f drive), change poles, rotor resistance, supply voltage."),
            EasyBullet("Single-phase motors", "Not self-starting. Types: split-phase, capacitor start, capacitor run, shaded pole (small fans), universal motor (works on AC and DC, used in mixers and drills).")
        )
    )
    private val machSynchronous = EasyNoteSection(
        heading = "Synchronous machines (Alternator & Motor)",
        bullets = listOf(
            EasyBullet("Alternator speed & Rotors", "Ns = 120f/P. Salient pole: low speed, hydro. Cylindrical rotor: high speed, steam turbine."),
            EasyBullet("EMF equation", "E = 4.44 f Φ T Kp Kd (Kp = pitch factor, Kd = distribution factor)."),
            EasyBullet("Voltage regulation", "Positive for lagging load, can be negative for leading load. Methods: EMF (pessimistic), MMF, ZPF / Potier (most accurate)."),
            EasyBullet("Parallel running conditions", "same voltage, same frequency, same phase sequence, same phase. Checked with synchroscope or lamps."),
            EasyBullet("Synchronous motor", "Not self-starting (starts as induction motor using damper winding). Runs at constant speed."),
            EasyBullet("V-curve & Synchronous condenser", "Over-excited gives leading pf; under-excited gives lagging pf. Over-excited no-load motor = synchronous condenser (improves power factor)."),
            EasyBullet("Hunting", "speed oscillation. Damper winding reduces it.")
        )
    )
    private val machControlRac = EasyNoteSection(
        heading = "Special motors, Control, PLC & Refrigeration",
        bullets = listOf(
            EasyBullet("Special motors", "Stepper motor: moves in fixed steps (printers, robots). BLDC and servo motors: precise control."),
            EasyBullet("Control parts & Interlocking", "Contactor, relay, MCB, MCCB, thermal overload relay, timer. Interlocking stops forward and reverse contactors from closing together."),
            EasyBullet("PLC", "input module, CPU, output module, programmed using ladder logic. Replaces relay panels."),
            EasyBullet("Troubleshooting order", "check supply → fuse → continuity → insulation (megger) → loose connections."),
            EasyBullet("Refrigeration", "Vapour compression cycle = compressor, condenser, expansion valve, evaporator. Refrigerants: R-22, R-134a, ammonia. COP = refrigerating effect / work input. 1 ton of refrigeration ≈ 3.5 kW.")
        )
    )
    private val machTraps = listOf(
        "Transformer cannot change frequency and cannot work on DC.",
        "Induction motor speed is always below synchronous speed.",
        "Shunt generator needs residual magnetism. Series motor needs load.",
        "Star-delta starter only works for motors that run in delta normally."
    )
    private val machQuickChecks = listOf(
        EasyQuickCheck("Quick check 1: 4-pole, 50 Hz induction motor, slip 4%. Find rotor speed N.", "Ns = 120 × 50 / 4 = 1500 rpm; N = 1500 × (1 − 0.04) = 1440 rpm"),
        EasyQuickCheck("Quick check 2: Transformer 2000 V / 200 V, 10 A on high side. Current on low side?", "I2 = 10 × (2000 / 200) = 100 A"),
        EasyQuickCheck("Quick check 3: Rotor input 10 kW, slip 0.03. Find rotor copper loss.", "Rotor Cu loss = s × Rotor input = 0.03 × 10 kW = 0.3 kW")
    )

    // ==================== TOPIC 6: ELECTRICAL DESIGN ====================
    private val desWiring = EasyNoteSection(
        heading = "Symbols & Wiring systems",
        bullets = listOf(
            EasyBullet("Symbols & diagrams", "Know symbols for lamp, fan, switch, socket, bell, MCB, fuse, earth, transformer, motor, ammeter, voltmeter."),
            EasyBullet("Wiring systems", "Cleat wiring (temporary), casing-capping, batten, conduit wiring (surface or concealed, best and safest, most used in buildings)."),
            EasyBullet("Wire size", "given in SWG or mm². Aluminium and copper (copper preferred). PVC insulated."),
            EasyBullet("Colour code (India)", "Phase = red, yellow, blue (new: brown, black, grey). Neutral = black (new: blue). Earth = green."),
            EasyBullet("Switch rule", "Switch is ALWAYS in the phase (live) wire. Never in neutral.")
        )
    )
    private val desProtectionEarthing = EasyNoteSection(
        heading = "Protection, Earthing & Design points",
        bullets = listOf(
            EasyBullet("Fuse, MCB, ELCB/RCCB", "Fuse melts on overload. MCB trips on overload & short circuit and can be reset. ELCB or RCCB trips on earth leakage."),
            EasyBullet("Earthing", "protects people from shock and keeps metal body at zero potential. Types: plate earthing and pipe earthing. Earth resistance should be as low as possible."),
            EasyBullet("Socket & sub-circuit ratings", "5 A socket for light loads, 15 A socket for power loads (heater, AC, geyser). Lighting sub-circuit limited to about 800 W with up to 10 points."),
            EasyBullet("Cable selection", "Choose cable by current carrying capacity and voltage drop (usually ≤ 2% to 3%). Add safety margin for future load.")
        )
    )
    private val desLightFanAlarm = EasyNoteSection(
        heading = "Light, Fan & Alarm circuits",
        bullets = listOf(
            EasyBullet("One-way switch", "one switch controls one lamp."),
            EasyBullet("Two-way (staircase) circuit", "two 2-way switches control one lamp from two places."),
            EasyBullet("Intermediate switch", "with two 2-way switches, controls a lamp from three or more places."),
            EasyBullet("Fan with regulator", "regulator is in series with the fan."),
            EasyBullet("Fluorescent tube light", "choke, starter, tube. Choke limits current and gives high voltage kick to start tube. Needs a capacitor to correct power factor."),
            EasyBullet("Alarm circuits", "bell, buzzer and push button, fire alarm and burglar alarm circuits.")
        )
    )
    private val desArmatureWinding = EasyNoteSection(
        heading = "DC armature winding",
        bullets = listOf(
            EasyBullet("Total coil sides", "Z = 2 × number of coils."),
            EasyBullet("Lap winding", "A = P (parallel paths equal poles). Back pitch − front pitch = ± 2. Used for high current, low voltage."),
            EasyBullet("Wave winding", "A = 2. Average pitch = (Z ± 2)/P. Used for high voltage, low current."),
            EasyBullet("Simplex lap", "commutator pitch = 1.")
        )
    )
    private val desTraps = listOf(
        "Switch goes in PHASE wire, never in neutral.",
        "Lap winding = more paths = more current. Wave winding = more voltage.",
        "Intermediate switch needs two 2-way switches at the ends."
    )

    fun getNoteForSubtopic(subtopicId: String, topicId: String, subtopicTitle: String): EasyExamNoteSheet? {
        return when (topicId) {
            "ee_02_materials" -> when (subtopicId) {
                "ee_02_materials_sub_1" -> EasyExamNoteSheet(
                    chapterLabel = "Topic 2 • Engineering Materials",
                    title = subtopicTitle,
                    easyMeaning = "Three classes: conductors (low resistivity), semiconductors (in between), insulators (very high resistivity). Learn the bold materials and uses first.",
                    sections = listOf(matConducting, matInsulating, matSemiconductor),
                    examTraps = matTraps
                )
                "ee_02_materials_sub_2" -> EasyExamNoteSheet("Topic 2 • Engineering Materials", subtopicTitle, "Conductors carry current with very low resistivity.", listOf(matConducting), examTraps = matTraps)
                "ee_02_materials_sub_3" -> EasyExamNoteSheet("Topic 2 • Engineering Materials", subtopicTitle, "Insulators block current and need high dielectric strength (kV/mm).", listOf(matInsulating), examTraps = matTraps)
                "ee_02_materials_sub_4" -> EasyExamNoteSheet("Topic 2 • Engineering Materials", subtopicTitle, "Soft magnetic materials (silicon steel) are for cores; hard magnetic materials (Alnico) are for permanent magnets.", listOf(matMagnetic), examTraps = matTraps)
                "ee_02_materials_sub_5" -> EasyExamNoteSheet("Topic 2 • Engineering Materials", subtopicTitle, "Semiconductors have negative temperature coefficient: resistance goes down as temperature goes up.", listOf(matSemiconductor), examTraps = matTraps)
                else -> EasyExamNoteSheet("Topic 2 • Engineering Materials", subtopicTitle, "Special purpose materials change resistance or produce voltage with heat, light, pressure, or voltage surges.", listOf(matSpecial), examTraps = matTraps)
            }

            "ee_03_electronics" -> when (subtopicId) {
                "ee_03_electronics_sub_1" -> EasyExamNoteSheet("Topic 3 • Electronics", subtopicTitle, "Diode conducts in forward bias (Si ≈ 0.7 V, Ge ≈ 0.3 V). Zener works in reverse breakdown as a voltage regulator.", listOf(elecDiodes), listOf(rectifierTable), examTraps = elecTraps, quickChecks = elecQuickChecks)
                "ee_03_electronics_sub_2", "ee_03_electronics_sub_3", "ee_03_electronics_sub_4" -> EasyExamNoteSheet("Topic 3 • Electronics", subtopicTitle, "BJT is current-controlled (IE = IB + IC); FET/MOSFET is voltage-controlled with very high input impedance.", listOf(elecBjt, elecAmplifiers), examTraps = elecTraps, quickChecks = elecQuickChecks)
                "ee_03_electronics_sub_5" -> EasyExamNoteSheet("Topic 3 • Electronics", subtopicTitle, "Class A = best quality (low efficiency), Class B = 78.5% push-pull, Class AB = no crossover distortion, Class C = RF.", listOf(elecAmplifiers, elecBjt), examTraps = elecTraps, quickChecks = elecQuickChecks)
                "ee_03_electronics_sub_6", "ee_03_electronics_sub_7" -> EasyExamNoteSheet("Topic 3 • Electronics", subtopicTitle, "Negative feedback increases stability & bandwidth; positive feedback (Barkhausen = 1, 0°/360°) makes an oscillator.", listOf(elecFeedbackOsc), listOf(rectifierTable), examTraps = elecTraps, quickChecks = elecQuickChecks)
                "ee_03_electronics_sub_8", "ee_03_electronics_sub_10" -> EasyExamNoteSheet("Topic 3 • Electronics", subtopicTitle, "NAND and NOR are universal gates. One flip-flop stores 1 bit; n flip-flops build a MOD-2ⁿ counter.", listOf(elecDigital), examTraps = elecTraps, quickChecks = elecQuickChecks)
                else -> EasyExamNoteSheet("Topic 3 • Electronics", subtopicTitle, "Ideal op-amp has infinite gain & input impedance and zero output impedance. FM beats AM in noise immunity.", listOf(elecOpAmpComm, elecFeedbackOsc), examTraps = elecTraps, quickChecks = elecQuickChecks)
            }

            "ee_04_instruments" -> when (subtopicId) {
                "ee_04_instruments_sub_1", "ee_04_instruments_sub_2" -> EasyExamNoteSheet("Topic 4 • Instruments & Measurements", subtopicTitle, "Analog meters need 3 torques: deflecting (moves pointer), controlling (spring), damping (eddy current is best).", listOf(instErrorsTorques), listOf(metersTable), examTraps = instTraps, quickChecks = instQuickChecks)
                "ee_04_instruments_sub_3", "ee_04_instruments_sub_4", "ee_04_instruments_sub_5" -> EasyExamNoteSheet("Topic 4 • Instruments & Measurements", subtopicTitle, "Ammeter in series (shunt extends range). Voltmeter in parallel (multiplier extends range). Energy meter is induction type (kWh).", listOf(instAmmeterVoltmeter), listOf(metersTable), examTraps = instTraps, quickChecks = instQuickChecks)
                "ee_04_instruments_sub_6", "ee_04_instruments_sub_7", "ee_04_instruments_sub_8" -> EasyExamNoteSheet("Topic 4 • Instruments & Measurements", subtopicTitle, "Wheatstone = medium R, Kelvin = low R, Megger = insulation R, Maxwell/Hay = L, Schering = C.", listOf(instBridgesElectronic), examTraps = instTraps, quickChecks = instQuickChecks)
                else -> EasyExamNoteSheet("Topic 4 • Instruments & Measurements", subtopicTitle, "CT secondary must NEVER be open; PT secondary must NEVER be shorted. Active transducers generate their own voltage.", listOf(instCtPtTransducers), examTraps = instTraps, quickChecks = instQuickChecks)
            }

            "ee_05_machines" -> when (subtopicId) {
                "ee_05_machines_sub_1", "ee_05_machines_sub_2", "ee_05_machines_sub_3", "ee_05_machines_sub_6" -> EasyExamNoteSheet("Topic 5 • Electrical Machines (Most Important)", subtopicTitle, "DC Generator: E = V + IaRa. DC Motor: V = Eb + IaRa. Lap A = P, Wave A = 2. Never run a DC series motor without load!", listOf(machDc), examTraps = machTraps, quickChecks = machQuickChecks)
                "ee_05_machines_sub_4", "ee_05_machines_sub_5" -> EasyExamNoteSheet("Topic 5 • Electrical Machines (Most Important)", subtopicTitle, "Transformer works on AC mutual induction only (E = 4.44 f N Φm). Rated in kVA. Max efficiency when copper loss = iron loss.", listOf(machTransformer), examTraps = machTraps, quickChecks = machQuickChecks)
                "ee_05_machines_sub_7", "ee_05_machines_sub_11" -> EasyExamNoteSheet("Topic 5 • Electrical Machines (Most Important)", subtopicTitle, "Synchronous machines run at constant speed Ns = 120f/P. Over-excited no-load synchronous motor = synchronous condenser.", listOf(machSynchronous), examTraps = machTraps, quickChecks = machQuickChecks)
                "ee_05_machines_sub_8", "ee_05_machines_sub_9", "ee_05_machines_sub_10" -> EasyExamNoteSheet("Topic 5 • Electrical Machines (Most Important)", subtopicTitle, "Induction motor always runs below Ns. Rotor power ratio is 1 : s : (1 − s). Starting torque ∝ V².", listOf(machInduction), examTraps = machTraps, quickChecks = machQuickChecks)
                else -> EasyExamNoteSheet("Topic 5 • Electrical Machines (Most Important)", subtopicTitle, "Industrial control uses contactors, interlocking, and PLC ladder logic. 1 ton of refrigeration ≈ 3.5 kW.", listOf(machControlRac, machInduction), examTraps = machTraps, quickChecks = machQuickChecks)
            }

            "ee_06_design" -> when (subtopicId) {
                "ee_06_design_sub_1", "ee_06_design_sub_2", "ee_06_design_sub_5", "ee_06_design_sub_6", "ee_06_design_sub_7" -> EasyExamNoteSheet("Topic 6 • Electrical Design", subtopicTitle, "Conduit wiring is best and safest. Always connect the switch in the PHASE (live) wire, never in neutral.", listOf(desWiring, desProtectionEarthing), examTraps = desTraps)
                "ee_06_design_sub_3", "ee_06_design_sub_4" -> EasyExamNoteSheet("Topic 6 • Electrical Design", subtopicTitle, "Staircase uses two 2-way switches; 3+ places add an intermediate switch in between. Fan regulator goes in series.", listOf(desLightFanAlarm, desProtectionEarthing), examTraps = desTraps)
                else -> EasyExamNoteSheet("Topic 6 • Electrical Design", subtopicTitle, "Lap winding (A = P) = high current, low voltage. Wave winding (A = 2) = high voltage, low current.", listOf(desArmatureWinding), examTraps = desTraps)
            }

            else -> null
        }
    }
}
