package com.example.data.learning

/**
 * Easy Exam Notes for Electrical Topics 7 to 11 (from Part 2 of the user's BHEL ST Easy Exam Notes PDF):
 * - Topic 7: Power Plant Engineering
 * - Topic 8: Transmission and Distribution
 * - Topic 9: Power Electronics
 * - Topic 10: Electric Traction
 * - Topic 11: Microprocessor Development System
 */
object EasyExamNotesTopics7to11 {

    // ==================== TOPIC 7: POWER PLANT ENGINEERING ====================
    private val ppThermal = EasyNoteSection(
        heading = "Thermal power plant (coal)",
        bullets = listOf(
            EasyBullet("Flow (Rankine cycle)", "coal handling → boiler → steam → turbine → alternator. Exhaust steam goes to condenser and water returns by feed pump."),
            EasyBullet("Key parts", "economiser (heats feed water using flue gas), superheater (makes steam hotter), air pre-heater, ESP (electrostatic precipitator, removes fly ash), cooling tower, chimney."),
            EasyBullet("Efficiency & role", "Efficiency about 30% to 40%. Large units are base load plants.")
        )
    )
    private val ppHydro = EasyNoteSection(
        heading = "Hydro power plant",
        bullets = listOf(
            EasyBullet("Power formula", "P = 9.81 × Q × H × η kW (Q in m³/s, H in m)."),
            EasyBullet("Pelton", "impulse turbine, high head (above 300 m), low flow."),
            EasyBullet("Francis", "reaction turbine, medium head."),
            EasyBullet("Kaplan", "reaction turbine, low head, high flow, adjustable blades."),
            EasyBullet("Parts", "dam, spillway, intake, penstock, surge tank, powerhouse, tailrace."),
            EasyBullet("Cost & role", "Low running cost, high first cost, starts quickly. Good for peak load."),
            EasyBullet("Pumped storage", "pumps water up at night, generates in day.")
        )
    )
    private val ppNuclear = EasyNoteSection(
        heading = "Nuclear power plant",
        bullets = listOf(
            EasyBullet("Energy source", "fission of U-235 (chain reaction)."),
            EasyBullet("Moderator", "slows neutrons (graphite, heavy water, ordinary water)."),
            EasyBullet("Control rods", "absorb neutrons and control the reaction (cadmium, boron)."),
            EasyBullet("Coolant", "takes heat out (water, CO2, liquid sodium)."),
            EasyBullet("Shielding & role", "Concrete shielding protects from radiation. Very low fuel cost, very high first cost. Base load plant.")
        )
    )
    private val ppDieselGas = EasyNoteSection(
        heading = "Diesel and Gas turbine plants",
        bullets = listOf(
            EasyBullet("Diesel plant", "small capacity, quick start, used for standby (hospitals, buildings). Running cost high."),
            EasyBullet("Gas turbine", "Brayton cycle. Parts: compressor, combustion chamber, turbine. Quick start."),
            EasyBullet("Combined cycle", "gas plus steam gives efficiency of about 55% to 60%.")
        )
    )
    private val ppLoadTerms = EasyNoteSection(
        heading = "Load terms (very important) & Non-conventional energy",
        isFormulaSection = true,
        bullets = listOf(
            EasyBullet("Load factor", "average load / maximum demand. Higher load factor gives lower cost per unit."),
            EasyBullet("Demand factor", "maximum demand / connected load (always 1 or less)."),
            EasyBullet("Diversity factor", "sum of individual maximum demands / maximum demand of whole system (always 1 or more)."),
            EasyBullet("Plant capacity factor", "actual energy produced / (plant capacity × time)."),
            EasyBullet("Base vs Peak load", "Base load plants: nuclear and large thermal. Peak load plants: hydro, gas, diesel."),
            EasyBullet("Non-conventional", "Solar PV gives DC and needs inverter. Wind power ∝ v³ (wind speed cubed), Betz limit 59.3%. Others: biomass, geothermal, tidal, fuel cell (H₂ + O₂ → electricity + water), MHD.")
        )
    )
    private val ppTraps = listOf(
        "Diversity factor is ≥ 1. Demand factor and load factor are ≤ 1.",
        "Pelton for HIGH head, Kaplan for LOW head.",
        "Moderator SLOWS neutrons. Control rods ABSORB neutrons."
    )
    private val ppQuickChecks = listOf(
        EasyQuickCheck("Quick check 1: Hydro plant Q = 20 m³/s, H = 50 m, η = 0.9. Find power P.", "P = 9.81 × 20 × 50 × 0.9 = 8829 kW"),
        EasyQuickCheck("Quick check 2: Average load 40 MW, maximum demand 80 MW. Load factor?", "Load factor = 40 / 80 = 0.5")
    )

    // ==================== TOPIC 8: TRANSMISSION & DISTRIBUTION ====================
    private val tdLines = EasyNoteSection(
        heading = "Voltage levels, Kelvin's law & Transmission line",
        bullets = listOf(
            EasyBullet("Voltage levels", "generation 11 kV, transmission 132/220/400/765 kV, primary distribution 11 kV, consumer 415 V (3-phase) or 230 V (1-phase)."),
            EasyBullet("Why high voltage?", "Same power at higher voltage means lower current, so I²R loss is less and conductor is thinner."),
            EasyBullet("Kelvin's law", "most economical conductor size is when yearly cost of energy loss = yearly interest and depreciation on conductor cost."),
            EasyBullet("Line lengths", "Short: < 80 km (ignore capacitance). Medium: 80 to 250 km (nominal T or π). Long: > 250 km."),
            EasyBullet("Regulation & Efficiency", "Voltage regulation = (Vs − Vr)/Vr × 100. Efficiency = receiving power / sending power."),
            EasyBullet("Skin effect", "AC flows near the surface of the conductor. Increases with frequency and diameter, so AC resistance > DC resistance."),
            EasyBullet("Corona", "air around conductor ionises at very high voltage. Gives power loss, radio noise, ozone. Reduced by bundled conductors and larger diameter."),
            EasyBullet("Ferranti effect", "on a long, lightly loaded line, receiving-end voltage becomes higher than sending-end voltage (due to line capacitance)."),
            EasyBullet("Transposition & Sag", "Transposition balances inductance and reduces telephone interference. Sag: S = wl²/(8T) — more in summer, less in winter. ACSR is most common.")
        )
    )
    private val tdInsulatorsDist = EasyNoteSection(
        heading = "Insulators, Distribution & Power factor improvement",
        bullets = listOf(
            EasyBullet("Insulator types", "Pin: up to 33 kV. Suspension: above 33 kV (string of discs). Strain: dead ends & sharp turns. Shackle: low voltage distribution."),
            EasyBullet("String efficiency", "voltage across whole string / (n × voltage across disc nearest conductor) × 100. Always < 100%. Unit nearest conductor has max voltage. Improved by grading and guard ring."),
            EasyBullet("Distribution systems", "Radial: simple, cheap, one fault cuts supply. Ring main: supply from two sides. Interconnected: best."),
            EasyBullet("Feeder vs Distributor", "Feeder: no tapping, current constant. Distributor: has tappings. Service mains: connects to consumer. 3-phase 4-wire gives 415 V / 230 V."),
            EasyBullet("Power factor improvement", "Methods: static capacitor bank (most common), synchronous condenser, phase advancer. kVAR needed = P × (tan φ1 − tan φ2).")
        )
    )
    private val tdCablesFaults = EasyNoteSection(
        heading = "Underground cables, Faults & Protection",
        bullets = listOf(
            EasyBullet("Cable parts & types", "Parts: conductor, insulation, bedding, armour, serving. Types: belted (≤ 11 kV), screened (22–66 kV), pressure (> 66 kV). Modern cables use XLPE."),
            EasyBullet("Faults", "Most common: single line to ground (≈ 70%). Most severe but rarest: three-phase (symmetrical) fault."),
            EasyBullet("Relays", "overcurrent, earth fault, differential, distance (impedance), Buchholz (transformer)."),
            EasyBullet("CB vs Isolator", "Circuit breaker (CB) opens under load and fault. Isolator opens ONLY with no load (for maintenance). CB types: air blast, oil, VCB (11–33 kV), SF6 (high voltage)."),
            EasyBullet("Overvoltage protection", "Lightning arrester (line to earth near equipment) protects from surges. Earth wire on top of tower protects lines from direct strikes."),
            EasyBullet("Substation & PLCC", "Parts: transformer, CB, isolator, CT, PT, lightning arrester, busbar, wave trap, capacitor bank, earthing. PLCC uses the power line for signals; wave trap stops carrier signal from entering substation.")
        )
    )
    private val tdTraps = listOf(
        "Isolator NEVER operates on load. Always open CB first, then isolator.",
        "Corona and skin effect increase with frequency or voltage.",
        "Sag grows with temperature (more in summer, less in winter)."
    )
    private val tdQuickChecks = listOf(
        EasyQuickCheck("Quick check 1: Load 100 kW, pf improved from 0.8 to unity. Find kVAR needed.", "tan φ1 = 0.75, tan φ2 = 0 → kVAR = 100 × 0.75 = 75 kVAR"),
        EasyQuickCheck("Quick check 2: Which insulator is used for 66 kV?", "Suspension type (used above 33 kV)")
    )

    // ==================== TOPIC 9: POWER ELECTRONICS ====================
    private val peDevices = EasyNoteSection(
        heading = "Power semiconductor devices",
        bullets = listOf(
            EasyBullet("SCR (thyristor)", "4 layers (PNPN), 3 junctions, 3 terminals (anode, cathode, gate). Turns ON with gate pulse when forward biased. Turns OFF only when current falls below holding current (or reverse voltage)."),
            EasyBullet("Latching vs Holding", "Latching current is MORE than holding current."),
            EasyBullet("SCR protection", "Snubber circuit (R and C) protects from dv/dt. Inductor protects from di/dt."),
            EasyBullet("TRIAC & DIAC", "TRIAC: bidirectional, controls both halves of AC (dimmer, fan regulator). DIAC: bidirectional trigger device for TRIAC."),
            EasyBullet("GTO, IGBT, MOSFET, UJT", "GTO: can be switched OFF via gate. IGBT: voltage controlled, high power, widely used. Power MOSFET: fast, low power, high frequency. UJT: firing circuits (relaxation oscillator).")
        )
    )
    private val peConverters = EasyNoteSection(
        heading = "Converters (very common question) & Motor control",
        isFormulaSection = true,
        bullets = listOf(
            EasyBullet("5 converters to know", "Rectifier: AC→DC. Inverter: DC→AC. Chopper: DC→DC. Cycloconverter: AC→AC (different freq). AC voltage controller: AC→AC (same freq, different voltage)."),
            EasyBullet("Controlled rectifier", "1-Φ half-wave (R load): Vdc = Vm(1 + cos α)/(2π). 1-Φ full-wave bridge: Vdc = (2Vm/π) cos α. Larger α = lower output; α > 90° in full converter = inverter mode."),
            EasyBullet("Free-wheeling diode", "gives a path for inductive load current and improves power factor."),
            EasyBullet("Chopper", "Vo = D × Vs, where D = Ton/(Ton + Toff). Buck (step down): Vo = D·Vs. Boost (step up): Vo = Vs/(1 − D)."),
            EasyBullet("Inverter, SMPS & UPS", "Inverter types: VSI and CSI; PWM reduces harmonics. SMPS is smaller & more efficient than linear supply. UPS keeps supply on during power cut."),
            EasyBullet("Motor control & Servo", "DC motor: controlled rectifier or chopper. AC motor: VVVF inverter (V/f control). Servo mechanism: closed-loop position/speed control. Heat sink removes heat.")
        )
    )
    private val peTraps = listOf(
        "SCR cannot be turned off by the gate (but GTO can).",
        "Chopper is DC to DC. Inverter is DC to AC. Do not mix them.",
        "In AC circuits, SCR switches off naturally at current zero (natural commutation)."
    )
    private val peQuickChecks = listOf(
        EasyQuickCheck("Quick check 1: Buck chopper Vs = 200 V, duty ratio D = 0.4. Find Vo.", "Vo = D × Vs = 0.4 × 200 = 80 V"),
        EasyQuickCheck("Quick check 2: Full-converter, Vm = 325 V, α = 0°. Find Vdc.", "Vdc = (2 × 325 / π) × cos 0° ≈ 207 V")
    )

    // ==================== TOPIC 10: ELECTRIC TRACTION ====================
    private val trSystemsOhe = EasyNoteSection(
        heading = "Traction systems & Overhead equipment (OHE)",
        bullets = listOf(
            EasyBullet("Main-line Indian Railways", "25 kV, 50 Hz single-phase AC."),
            EasyBullet("Metro & tram", "600 to 750 V DC or 1500 V DC. Also 25 kV AC in many new metros."),
            EasyBullet("Traction motors", "DC series motor used traditionally (high starting torque). Modern locos use 3-phase induction motors with VVVF inverter."),
            EasyBullet("Advantages", "clean, high efficiency, quick acceleration, regenerative braking."),
            EasyBullet("OHE parts", "Contact wire carries current; Catenary (messenger wire) supports it; Droppers join them; Masts hold structure; Pantograph collects current by sliding contact."),
            EasyBullet("Neutral section & Return path", "Neutral section (insulated gap) separates two supply phases. Return path is through the rails. Booster transformers reduce telephone interference. Substations step down 132/220 kV → 25 kV.")
        )
    )
    private val trMechanicsBraking = EasyNoteSection(
        heading = "Mechanics, Braking & Signalling",
        bullets = listOf(
            EasyBullet("Speed-time curve", "acceleration, free running, coasting, braking. Trapezoidal (long distance) and quadrilateral (short, suburban)."),
            EasyBullet("Speed order", "Crest speed (maximum) > average speed > schedule speed (includes stop time)."),
            EasyBullet("Tractive effort", "Total = Fa + Fg + Fr. Fa = 277.8 × We × α (N); Fg = 98.1 × W × G (N); Fr = r × W (N). We ≈ 1.10 W (rotating parts)."),
            EasyBullet("Adhesion & Energy", "Max tractive effort = μ × weight on driving wheels. Specific energy consumption is in Wh per tonne-km."),
            EasyBullet("Braking", "Regenerative: motor works as generator, sends energy back (saves energy). Rheostatic (dynamic): wasted as heat in resistors. Plugging: reverse supply for fast stop."),
            EasyBullet("Signalling & SCADA", "Track circuit uses rails; relay is de-energised when train is present (fail-safe). SCADA controls substations remotely. Silicon rectifier converts AC→DC for DC traction.")
        )
    )
    private val trTraps = listOf(
        "Regenerative braking RETURNS energy. Rheostatic braking WASTES it as heat.",
        "Schedule speed is LESS than average speed because stop time is included.",
        "DC series motor is used for traction because of its high starting torque."
    )

    // ==================== TOPIC 11: MICROPROCESSORS ====================
    private val mp8085 = EasyNoteSection(
        heading = "8085 Microprocessor & Common instructions",
        bullets = listOf(
            EasyBullet("8085 specs", "8-bit processor, 16-bit address bus (2¹⁶ = 64 KB memory), 40 pins, +5 V supply."),
            EasyBullet("Buses & ALE", "Address bus is one-way. Data bus is two-way (bidirectional). AD0–AD7 are shared with data, separated using ALE (address latch enable)."),
            EasyBullet("Registers", "A (accumulator), B, C, D, E, H, L (8-bit each). SP and PC are 16-bit. HL pair is memory pointer (M)."),
            EasyBullet("Five flags", "Sign (S), Zero (Z), Auxiliary carry (AC), Parity (P), Carry (CY)."),
            EasyBullet("Interrupts (priority order)", "TRAP (highest, non-maskable), RST 7.5, RST 6.5, RST 5.5, INTR (lowest)."),
            EasyBullet("Stack & Control", "Stack works as LIFO (PUSH and POP). Control signals: RD, WR, IO/M, ALE, READY, HOLD, RESET."),
            EasyBullet("Common instructions", "MOV A,B; MVI A,data; LDA addr; STA addr; ADD, SUB, INR, DCR, CMP; JMP, JNZ, CALL, RET, HLT, NOP. Length: 1, 2 or 3 bytes. Addressing: immediate, register, direct, indirect, implied.")
        )
    )
    private val mpInterfacingOthers = EasyNoteSection(
        heading = "Interfacing chips, 8086/8051 & Debugging",
        bullets = listOf(
            EasyBullet("Interfacing chips", "8255: PPI (3 ports A, B, C; 24 I/O lines). 8253/8254: timer. 8259: interrupt controller. 8237: DMA controller. 8251: serial (USART). 8279: keyboard & display."),
            EasyBullet("Data transfer", "programmed I/O, interrupt driven, DMA (fastest, no CPU involvement)."),
            EasyBullet("8086", "16-bit, 20-bit address (1 MB), 40 pins, BIU and EU (pipelined). Segment registers: CS, DS, SS, ES."),
            EasyBullet("8051 microcontroller", "8-bit, 4 KB ROM, 128 bytes RAM, 4 ports (32 I/O lines), two 16-bit timers, serial port."),
            EasyBullet("µP vs µC", "Microprocessor needs external memory & I/O chips. Microcontroller has CPU, memory & I/O on one chip (used in embedded systems with RTOS; PIC & AVR popular). Sensors connect via ADC."),
            EasyBullet("Testing & debugging", "single-step, breakpoints, simulator, in-circuit emulator (ICE), logic analyser.")
        )
    )
    private val mpTraps = listOf(
        "8085: 16-bit address (64 KB), 8-bit data. 8086: 20-bit address (1 MB), 16-bit data.",
        "TRAP is highest priority and CANNOT be masked.",
        "DMA is faster than interrupt-driven I/O."
    )
    private val mpQuickChecks = listOf(
        EasyQuickCheck("Quick check 1: Memory size with 12 address lines?", "2¹² = 4096 bytes = 4 KB"),
        EasyQuickCheck("Quick check 2: Which flag shows that an arithmetic result is zero?", "Zero flag (Z)")
    )

    fun getNoteForSubtopic(subtopicId: String, topicId: String, subtopicTitle: String): EasyExamNoteSheet? {
        return when (topicId) {
            "ee_07_power_plant" -> when (subtopicId) {
                "ee_07_power_plant_sub_1" -> EasyExamNoteSheet("Topic 7 • Power Plant Engineering", subtopicTitle, "Coal thermal plant runs on Rankine cycle (30–40% efficiency) and serves as a base load plant.", listOf(ppThermal, ppLoadTerms), examTraps = ppTraps, quickChecks = ppQuickChecks)
                "ee_07_power_plant_sub_2" -> EasyExamNoteSheet("Topic 7 • Power Plant Engineering", subtopicTitle, "Hydro power P = 9.81 Q H η kW. Pelton = high head, Francis = medium, Kaplan = low head.", listOf(ppHydro, ppLoadTerms), examTraps = ppTraps, quickChecks = ppQuickChecks)
                "ee_07_power_plant_sub_3" -> EasyExamNoteSheet("Topic 7 • Power Plant Engineering", subtopicTitle, "Nuclear plant uses U-235 fission. Moderator slows neutrons; control rods absorb them.", listOf(ppNuclear, ppLoadTerms), examTraps = ppTraps, quickChecks = ppQuickChecks)
                "ee_07_power_plant_sub_4", "ee_07_power_plant_sub_5" -> EasyExamNoteSheet("Topic 7 • Power Plant Engineering", subtopicTitle, "Diesel and gas turbine plants start quickly and handle standby or peak loads. Combined cycle reaches 55–60%.", listOf(ppDieselGas, ppLoadTerms), examTraps = ppTraps, quickChecks = ppQuickChecks)
                else -> EasyExamNoteSheet("Topic 7 • Power Plant Engineering", subtopicTitle, "Load factor = Avg/Max (≤1); Diversity factor ≥ 1. Base load = nuclear & thermal; Peak load = hydro, gas, diesel.", listOf(ppLoadTerms, ppThermal), examTraps = ppTraps, quickChecks = ppQuickChecks)
            }

            "ee_08_trans_dist" -> when (subtopicId) {
                "ee_08_trans_dist_sub_1", "ee_08_trans_dist_sub_2", "ee_08_trans_dist_sub_3", "ee_08_trans_dist_sub_4" -> EasyExamNoteSheet("Topic 8 • Transmission & Distribution", subtopicTitle, "Higher transmission voltage means lower current and less I²R loss. Sag S = wl²/(8T) is more in summer.", listOf(tdLines, tdInsulatorsDist), examTraps = tdTraps, quickChecks = tdQuickChecks)
                "ee_08_trans_dist_sub_5", "ee_08_trans_dist_sub_6", "ee_08_trans_dist_sub_7" -> EasyExamNoteSheet("Topic 8 • Transmission & Distribution", subtopicTitle, "Ring main beats radial in reliability. Static capacitor banks improve power factor: kVAR = P(tan φ1 − tan φ2).", listOf(tdInsulatorsDist), examTraps = tdTraps, quickChecks = tdQuickChecks)
                else -> EasyExamNoteSheet("Topic 8 • Transmission & Distribution", subtopicTitle, "SLG is the most common fault (~70%); 3-phase is most severe. Never open an isolator under load.", listOf(tdCablesFaults), examTraps = tdTraps, quickChecks = tdQuickChecks)
            }

            "ee_09_power_elec" -> when (subtopicId) {
                "ee_09_power_elec_sub_1", "ee_09_power_elec_sub_2", "ee_09_power_elec_sub_3", "ee_09_power_elec_sub_4", "ee_09_power_elec_sub_10", "ee_09_power_elec_sub_11" -> EasyExamNoteSheet("Topic 9 • Power Electronics", subtopicTitle, "SCR turns ON with a gate pulse but CANNOT be turned off by the gate (GTO can). Snubber protects dv/dt; L protects di/dt.", listOf(peDevices), examTraps = peTraps, quickChecks = peQuickChecks)
                else -> EasyExamNoteSheet("Topic 9 • Power Electronics", subtopicTitle, "Rectifier = AC→DC, Inverter = DC→AC, Chopper = DC→DC, Cycloconverter = AC→AC (diff freq).", listOf(peConverters, peDevices), examTraps = peTraps, quickChecks = peQuickChecks)
            }

            "ee_10_traction" -> when (subtopicId) {
                "ee_10_traction_sub_1", "ee_10_traction_sub_2", "ee_10_traction_sub_5", "ee_10_traction_sub_8" -> EasyExamNoteSheet("Topic 10 • Electric Traction", subtopicTitle, "Indian Railways main line uses 25 kV, 50 Hz 1-Φ AC via OHE contact wire + pantograph, with rails as return path.", listOf(trSystemsOhe), examTraps = trTraps)
                else -> EasyExamNoteSheet("Topic 10 • Electric Traction", subtopicTitle, "Crest speed > average speed > schedule speed. Regenerative braking returns energy; track circuit relay is fail-safe.", listOf(trMechanicsBraking, trSystemsOhe), examTraps = trTraps)
            }

            "ee_11_microprocessors" -> when (subtopicId) {
                "ee_11_microprocessors_sub_1", "ee_11_microprocessors_sub_2" -> EasyExamNoteSheet("Topic 11 • Microprocessors", subtopicTitle, "8085 is an 8-bit processor with 16-bit address bus (64 KB memory), 5 flags (S, Z, AC, P, CY), and TRAP as highest non-maskable interrupt.", listOf(mp8085), examTraps = mpTraps, quickChecks = mpQuickChecks)
                else -> EasyExamNoteSheet("Topic 11 • Microprocessors", subtopicTitle, "8255 = PPI (24 I/O lines), 8253 = timer, 8259 = interrupt, 8237 = DMA (fastest). 8086 = 16-bit (1 MB); 8051 = 8-bit microcontroller.", listOf(mpInterfacingOthers, mp8085), examTraps = mpTraps, quickChecks = mpQuickChecks)
            }

            else -> null
        }
    }
}
