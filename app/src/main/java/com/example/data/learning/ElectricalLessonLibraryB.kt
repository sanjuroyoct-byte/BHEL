package com.example.data.learning

internal object ElectricalLessonLibraryB {

    val packs: Map<String, TopicLessonPack> = mapOf(
        "ee_06_design" to TopicLessonPack(
            topicId = "ee_06_design",
            subject = "Electrical Engineering",
            topicTitle = "Electrical Design",
            defaultDiagram = DiagramType.WIRING_DESIGN,
            baseExplanation = listOf(
                "Electrical Design turns engineering calculations into safe, standardized wiring diagrams and machine windings. Every technician reads standardized BIS/IEC symbols so a schematic drawn in one plant is understood immediately everywhere.",
                "In building internal wiring, circuits are split into Light & Fan sub-circuits (limited to 800 W or 10 points) and Power sub-circuits (limited to 3000 W or 2 outlets), protected by MCBs, RCCB/ELCBs, and proper earthing.",
                "In DC machine armature winding design, coils are connected to commutator segments either as Lap Winding (parallel paths A = P, for high-current low-voltage machines) or Wave Winding (A = 2, for high-voltage low-current machines)."
            ),
            definitions = listOf(
                DefinitionItem("Single-Line Diagram (SLD)", "Simplified blueprint showing a 3-phase power network using a single line per circuit along with standard transformer, busbar, and breaker symbols."),
                DefinitionItem("Two-Way Staircase Switching", "Lighting circuit using two SPDT switches wired via strappers so a lamp can be turned ON or OFF from either the bottom or top of stairs."),
                DefinitionItem("Pole Pitch (Yp)", "Number of armature slots or conductors per magnetic pole: Yp = Z / P."),
                DefinitionItem("Commutator Pitch (Yc)", "Number of commutator segments between the two ends of a single armature coil: Yc = ±1 for simplex lap; Yc = (2C ± 2)/P for simplex wave.")
            ),
            formulas = listOf(
                FormulaItem("Internal Wiring Sub-Circuit Limits (BIS)", "Light/Fan: ≤ 800 W or ≤ 10 Points  |  Power: ≤ 3000 W or ≤ 2 Sockets", "W = Watts, Points = Lamps + Fans + 5A sockets"),
                FormulaItem("Voltage Drop Limit in Consumer Wiring", "ΔV ≤ 3% of Declared Supply Voltage (Lighting)", "For 230 V supply, max permissible drop ≈ 6.9 V"),
                FormulaItem("DC Armature Winding Pitches", "Yb, Yf = odd integers   |   Wave: Yc = (2·C ± 2) / P", "C = Number of commutator segments/coils, P = Number of poles")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "A workshop hall has 14 LED lamps (40 W each) and 6 ceiling fans (60 W each). Find the total lighting load and minimum number of light/fan sub-circuits required per BIS norms.",
                    given = "14 lamps × 40 W, 6 fans × 60 W; Max per sub-circuit = 800 W or 10 points",
                    formulaUsed = "Total Points = 14 + 6 = 20;  Sub-circuits = max(⌈Load/800⌉, ⌈Points/10⌉)",
                    steps = listOf(
                        "Step 1: Total wattage = (14 × 40) + (6 × 60) = 560 + 360 = 920 W.",
                        "Step 2: By wattage limit: 920 / 800 = 1.15 → needs at least 2 sub-circuits.",
                        "Step 3: By points limit: 20 points / 10 = 2 sub-circuits.",
                        "Step 4: Take the higher integer → 2 light/fan sub-circuits required."
                    ),
                    finalAnswer = "Total Load = 920 W, Minimum 2 Light/Fan Sub-Circuits"
                )
            ),
            examPoints = listOf(
                "Switch must ALWAYS be connected in the LIVE (Phase) wire—never in the Neutral wire.",
                "Minimum insulation resistance between wiring and earth (Megger test) must not be less than 50 / (Number of outlets) MΩ (or ≥ 1 MΩ standard rule).",
                "Earthing conductor brings exposed metal frames safely to zero potential so leakage fault trips the MCB/ELCB instantly.",
                "Equalizer rings are used in Lap-wound DC armatures (not Wave) to prevent circulating currents between unequal parallel paths."
            ),
            commonMistakes = listOf(
                "Checking only total wattage and forgetting the '10 points max' rule when calculating lighting sub-circuits.",
                "Placing a fuse or switch in the neutral conductor, which leaves the appliance energized at 230 V even when switched OFF."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee06_1",
                    question = "In a domestic single-phase wiring installation, every control switch and fuse must always be connected in the:",
                    options = listOf("Neutral conductor", "Earth conductor", "Phase (Live) conductor", "Between Neutral and Earth"),
                    correctIndex = 2,
                    explanation = "Connecting switches and fuses in the Phase (Live) conductor ensures the appliance is completely isolated from live 230 V potential when turned off."
                ),
                LessonMcq(
                    id = "lm_ee06_2",
                    question = "Equalizer rings are used in which type of DC machine armature winding?",
                    options = listOf("Simplex wave winding", "Lap winding", "Squirrel-cage winding", "Damper winding"),
                    correctIndex = 1,
                    explanation = "Lap windings have A = P parallel paths; small flux asymmetries cause circulating currents, which equalizer rings safely bypass."
                )
            ),
            shortRevisionNotes = listOf(
                "Light/Fan sub-circuit: ≤ 800 W or ≤ 10 points | Power sub-circuit: ≤ 3000 W or ≤ 2 sockets.",
                "Standard wire colours (India): Phase R/Y/B, Neutral Black, Earth Green.",
                "Lap winding: A = P (high current, equalizer rings used) | Wave winding: A = 2 (high voltage).",
                "Mounting heights (BIS): Distribution board ~1.5 m, Switchboard ~1.3 m."
            )
        ),

        "ee_07_power_plant" to TopicLessonPack(
            topicId = "ee_07_power_plant",
            subject = "Electrical Engineering",
            topicTitle = "Power Plant Engineering",
            defaultDiagram = DiagramType.POWER_PLANT_FLOW,
            baseExplanation = listOf(
                "A power plant converts raw natural energy (coal heat, falling water, nuclear fission, gas, diesel, solar, or wind) into steady 50 Hz electrical energy. Most large stations spin a turbine coupled directly to a 3-phase synchronous alternator.",
                "Thermal (steam) and Nuclear stations take hours to start up and run most economically at steady output—so they serve as BASE LOAD plants. Hydroelectric, Diesel, and Gas Turbine plants start within minutes—making them ideal for PEAK LOAD demand.",
                "Combining different plant types on one national grid keeps electricity reliable and lowers the cost per unit (kWh)."
            ),
            definitions = listOf(
                DefinitionItem("Load Factor", "Ratio of Average Load to Maximum Demand over a period. Always ≤ 1; higher load factor lowers unit generation cost."),
                DefinitionItem("Diversity Factor", "Ratio of Sum of Individual Maximum Demands to Simultaneous Maximum Demand of the station. Always > 1."),
                DefinitionItem("Surge Tank (Hydro)", "Open water chamber near the turbine that absorbs dangerous pressure shock waves (water hammer) when turbine gates suddenly close."),
                DefinitionItem("Moderator (Nuclear)", "Material like Heavy Water (D2O) or Graphite that slows down fast neutrons to thermal speeds so U-235 fission continues smoothly.")
            ),
            formulas = listOf(
                FormulaItem("Hydroelectric Power Output", "P = 9.81 · η · Q · H", "P = Electrical power (kW), η = Overall efficiency (0–1), Q = Water discharge (m³/s), H = Net head (m)"),
                FormulaItem("Load Factor & Units Generated", "LF = Average Load / Max Demand   |   Units (kWh) = Avg Load (kW) × Hours", "LF is dimensionless (or %); 1 day = 24 h, 1 year = 8760 h"),
                FormulaItem("Plant Capacity Factor", "PCF = Average Load / Installed Plant Capacity", "Measures how heavily installed generators are utilized")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "A hydroelectric station operates under a net head of 100 m with water flow Q = 20 m³/s and overall efficiency η = 85%. Calculate the electrical power output in MW.",
                    given = "H = 100 m, Q = 20 m³/s, η = 0.85",
                    formulaUsed = "P = 9.81 · η · Q · H  (in kW)",
                    steps = listOf(
                        "Step 1: Substitute values → P = 9.81 × 0.85 × 20 × 100.",
                        "Step 2: Multiply 20 × 100 = 2000.",
                        "Step 3: Multiply 9.81 × 0.85 = 8.3385.",
                        "Step 4: P = 8.3385 × 2000 = 16,677 kW = 16.68 MW."
                    ),
                    finalAnswer = "Electrical Output Power = 16.68 MW"
                )
            ),
            examPoints = listOf(
                "Thermal Plant cycle = Rankine Cycle (overall efficiency ~30–40%); Gas Turbine = Brayton Cycle.",
                "Boiler efficiency boosters: Economizer (preheats feedwater), Air Preheater (preheats combustion air), Superheater (dries & superheats steam).",
                "Hydro turbines: Pelton (high head >300 m, impulse), Francis (medium head 30–300 m, reaction), Kaplan (low head <30 m, axial reaction).",
                "Nuclear control rods (Cadmium / Boron) ABSORB neutrons to control or shut down the chain reaction."
            ),
            commonMistakes = listOf(
                "Confusing Moderator (slows neutrons: Graphite/D2O) with Control Rods (absorbs neutrons: Cadmium/Boron).",
                "Thinking Diversity Factor is less than 1—Load Factor is ≤ 1, while Diversity Factor is ALWAYS > 1."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee07_1",
                    question = "In a nuclear power plant, which material is used for Control Rods to absorb excess neutrons and regulate reactor power?",
                    options = listOf("Graphite", "Heavy Water (D2O)", "Cadmium or Boron", "Liquid Sodium"),
                    correctIndex = 2,
                    explanation = "Cadmium and Boron have high neutron-absorption cross-sections, making them ideal for control rods; Graphite and D2O act as moderators."
                ),
                LessonMcq(
                    id = "lm_ee07_2",
                    question = "Why is a Surge Tank installed along the penstock of a hydroelectric power plant?",
                    options = listOf(
                        "To filter silt from river water",
                        "To relieve water hammer pressure surges during sudden load rejection",
                        "To heat the water before entering the turbine",
                        "To increase static head above the reservoir"
                    ),
                    correctIndex = 1,
                    explanation = "When turbine inlet valves close rapidly, kinetic energy of flowing water causes high-pressure water hammer; the surge tank absorbs this surge safely."
                )
            ),
            shortRevisionNotes = listOf(
                "Thermal = Rankine cycle | Base load: Thermal, Nuclear, Run-of-river Hydro | Peak load: Diesel, Gas, Pumped-storage Hydro.",
                "Hydro P(kW) = 9.81 η Q H | Pelton (High H), Francis (Med H), Kaplan (Low H).",
                "Load Factor ≤ 1 (higher is better) | Diversity Factor > 1 (higher reduces plant capacity needed).",
                "Electrostatic Precipitator (ESP) captures fly ash in coal thermal plants."
            )
        ),

        "ee_08_trans_dist" to TopicLessonPack(
            topicId = "ee_08_trans_dist",
            subject = "Electrical Engineering",
            topicTitle = "Transmission and Distribution",
            defaultDiagram = DiagramType.TRANSMISSION_LINE,
            baseExplanation = listOf(
                "Why do we transmit electricity at 132 kV, 220 kV, or 400 kV instead of 230 V? Because for the same power P = √3·V·I·cosφ, raising voltage 10× cuts current by 10× and slashes I²R heat losses by 100×!",
                "Overhead lines use ACSR conductors (aluminium for conductivity + steel core for tensile strength) hung from steel towers via porcelain/glass suspension insulator strings. Underground cables use XLPE insulation with metallic sheaths and armouring in dense cities.",
                "When lightning or a short-circuit Fault strikes, Instrument Transformers (CT/PT) sense the abnormal surge, Protective Relays (Overcurrent, Distance Mho, Differential, Buchholz) decide within milliseconds, and Circuit Breakers (SF6 / Vacuum) interrupt the arc safely."
            ),
            definitions = listOf(
                DefinitionItem("Ferranti Effect", "Phenomenon on long lightly-loaded transmission lines where receiving-end voltage becomes higher than sending-end voltage due to capacitive charging current."),
                DefinitionItem("Corona", "Violet glow, hissing sound, and ozone production around HV conductors when surface electric stress exceeds air breakdown strength (~30 kV/cm peak or 21.2 kV/cm rms)."),
                DefinitionItem("String Efficiency", "Ratio of total voltage across an insulator string to (number of discs × voltage across the disc nearest the conductor)."),
                DefinitionItem("Skin Effect", "Tendency of AC current to concentrate near the outer surface of a conductor, increasing effective AC resistance above DC resistance.")
            ),
            formulas = listOf(
                FormulaItem("Transmission Line ABCD Constants", "Vs = A·Vr + B·Ir   |   Is = C·Vr + D·Ir   |   A·D − B·C = 1", "A, D = Dimensionless; B = Ω; C = Siemens (S)"),
                FormulaItem("Surge Impedance Loading (SIL)", "Zc = √(L / C)   |   SIL = V_LL² / Zc", "Zc = Surge impedance (~400 Ω OH line, ~40 Ω cable), V_LL in kV gives SIL in MW"),
                FormulaItem("Conductor Sag (Level Supports)", "S = (w · L²) / (8 · T)", "S = Sag (m), w = Weight per unit length (N/m), L = Span length (m), T = Horizontal tension (N)"),
                FormulaItem("Circuit Breaker Making Capacity", "I_making (peak) = 2.55 × I_breaking (symmetrical rms)", "2.55 = √2 × 1.8 (accounts for DC offset asymmetry during initial fault half-cycle)")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "An overhead transmission line has span L = 200 m, conductor weight w = 8 N/m, and working tension T = 16,000 N. Calculate the sag at the center of the span.",
                    given = "L = 200 m, w = 8 N/m, T = 16,000 N",
                    formulaUsed = "S = (w · L²) / (8 · T)",
                    steps = listOf(
                        "Step 1: Square the span → L² = 200 × 200 = 40,000 m².",
                        "Step 2: Numerator w · L² = 8 × 40,000 = 320,000.",
                        "Step 3: Denominator 8 · T = 8 × 16,000 = 128,000.",
                        "Step 4: Divide → S = 320,000 / 128,000 = 2.5 m."
                    ),
                    finalAnswer = "Maximum Conductor Sag S = 2.5 meters"
                )
            ),
            examPoints = listOf(
                "Kelvin's Law: Most economical conductor cross-section occurs when annual cost of energy wasted equals annual interest & depreciation on conductor capital cost.",
                "Most frequent fault (~70–80%): Single Line-to-Ground (LG) fault; most severe: 3-phase symmetrical fault.",
                "Mho relay → Long transmission lines; Reactance relay → Short lines; Merz-Price differential → Transformers & Alternators; Buchholz → Oil-immersed transformers.",
                "SF6 gas has ~2.5–3× dielectric strength of air and exceptional arc-quenching electronegativity; Vacuum CBs dominate 11–33 kV distribution."
            ),
            commonMistakes = listOf(
                "Forgetting that Sag varies with L² (doubling span makes sag 4× larger, not 2×).",
                "Confusing making capacity (PEAK current = 2.55 × I_break) with breaking capacity (RMS current)."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee08_1",
                    question = "Which insulator disc in a vertical suspension insulator string experiences the highest electrical stress (largest share of voltage)?",
                    options = listOf("Disc closest to the steel tower cross-arm", "Middle disc", "Disc closest to the live line conductor", "All discs share equal voltage automatically"),
                    correctIndex = 2,
                    explanation = "Due to shunt capacitance between metal links and the grounded tower, the bottom disc nearest the live conductor carries the largest charging current and highest voltage."
                ),
                LessonMcq(
                    id = "lm_ee08_2",
                    question = "Which protective relay is inherently directional and preferred for protecting long EHV transmission lines?",
                    options = listOf("Plain Impedance Relay", "Mho (Admittance) Relay", "Buchholz Relay", "Thermal Overload Relay"),
                    correctIndex = 1,
                    explanation = "The Mho relay circle passes through the origin of the R-X plane, making it inherently directional and less susceptible to power swings."
                )
            ),
            shortRevisionNotes = listOf(
                "Transmission losses ∝ 1/V² | Conductor volume ∝ 1/(V²·cos²φ).",
                "Ferranti effect: Vr > Vs at light load (compensated by shunt reactors).",
                "LG fault: Z1, Z2, Z0 in SERIES | Buchholz relay: between main tank & conservator.",
                "Surge arresters (ZnO gapless) divert lightning overvoltages safely to earth."
            ),
            subtopicIntros = mapOf(
                "Faults" to ("Faults are abnormal short-circuits or open conductors. Symmetrical components split unbalanced fault currents into Positive (I1), Negative (I2), and Zero-sequence (I0) sets." to DiagramType.PROTECTION_RELAY),
                "Switch gear" to ("Switchgear includes isolators (off-load), fuses, and Circuit Breakers (SF6, Vacuum, Air-Blast) that safely break massive fault currents and extinguish the electric arc." to DiagramType.PROTECTION_RELAY),
                "Protective schemes" to ("A protective scheme must be Selective (trip only the faulted zone), Fast, Sensitive, and Reliable—combining Primary protection with Backup protection." to DiagramType.PROTECTION_RELAY)
            )
        ),

        "ee_09_power_elec" to TopicLessonPack(
            topicId = "ee_09_power_elec",
            subject = "Electrical Engineering",
            topicTitle = "Power Electronics",
            defaultDiagram = DiagramType.POWER_ELECTRONICS_SCR,
            baseExplanation = listOf(
                "Power Electronics uses high-power semiconductor switches (Diodes, SCRs/Thyristors, Power MOSFETs, IGBTs) operating purely ON or OFF to convert electrical power with >90% efficiency.",
                "Remember the 4 classic converter families: Rectifier (AC → DC), Chopper (Fixed DC → Variable DC), Inverter (DC → AC), and AC Voltage Controller / Cycloconverter (AC → Variable AC).",
                "An SCR (Silicon Controlled Rectifier) stays OFF even when forward biased until you fire a small gate pulse at firing angle α. Delaying α chops off the front slice of the AC sine wave, smoothly lowering average DC output voltage!"
            ),
            definitions = listOf(
                DefinitionItem("Firing Angle (α)", "Angle (in degrees or radians) after zero-crossing at which a gate pulse triggers an SCR into conduction."),
                DefinitionItem("Latching Current (IL) vs Holding Current (IH)", "Latching current is minimum anode current needed during TURN-ON so SCR stays ON after gate removal. Holding current is minimum current to stay ON before TURN-OFF. Always IL > IH."),
                DefinitionItem("Freewheeling Diode", "Diode placed across an inductive load to give stored inductor energy a bypass path during negative supply half-cycles, improving power factor and waveform smoothness."),
                DefinitionItem("Commutation", "Process of turning OFF a conducting SCR by reducing anode current below IH and applying reverse voltage for at least turn-off time tq.")
            ),
            formulas = listOf(
                FormulaItem("1-Phase Full Controlled Rectifier (Continuous)", "Vo = (2 · Vm / π) · cos α", "Vo = Average DC output (V), Vm = √2 · Vrms (V), α = Firing angle"),
                FormulaItem("3-Phase Full Controlled Rectifier (Continuous)", "Vo = (3 · Vml / π) · cos α", "Vml = Peak line-to-line voltage = √2 · V_LL (V)"),
                FormulaItem("DC-DC Choppers (Continuous Conduction)", "Buck: Vo = D · Vs   |   Boost: Vo = Vs / (1 − D)", "D = Duty cycle = Ton / T (0 < D < 1), Vs = DC input voltage (V)"),
                FormulaItem("SCR Protection", "RC Snubber across SCR → dv/dt protection  |  Series L → di/dt protection", "Limits rate of voltage rise and current rise during switching")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "A step-down (Buck) DC chopper operates from a 200 V DC supply at a chopping frequency of 1 kHz with ON-time Ton = 0.35 ms. Find its duty cycle D and ideal average output voltage Vo.",
                    given = "Vs = 200 V, f = 1 kHz, Ton = 0.35 ms",
                    formulaUsed = "T = 1/f,  D = Ton / T,  Vo = D · Vs",
                    steps = listOf(
                        "Step 1: Total time period T = 1 / 1000 Hz = 1 ms.",
                        "Step 2: Duty ratio D = Ton / T = 0.35 ms / 1 ms = 0.35.",
                        "Step 3: Output voltage Vo = D × Vs = 0.35 × 200 V = 70 V."
                    ),
                    finalAnswer = "Duty Cycle D = 0.35, Output Voltage Vo = 70 V"
                )
            ),
            examPoints = listOf(
                "In a 1-phase full controlled rectifier with continuous current: α < 90° works as Rectifier (power flows AC → DC); α > 90° works as Line-Commutated Inverter (power returns DC → AC).",
                "IGBT combines the easy voltage-driven MOS gate of a MOSFET with the low conduction drop of a BJT—widely used in VFDs and inverters.",
                "TRIAC is a bidirectional thyristor switch (like two antiparallel SCRs) used in fan regulators and AC dimmers.",
                "Servo mechanisms use closed-loop position/speed feedback (error detector + power amplifier + servo motor) for high-precision motion."
            ),
            commonMistakes = listOf(
                "Using Vrms instead of peak voltage Vm (= √2 · Vrms) inside the rectifier formula Vo = (2Vm/π)cosα.",
                "Swapping Latching Current (turn-on, larger) and Holding Current (turn-off, smaller)."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee09_1",
                    question = "Which power electronic converter converts fixed DC input voltage directly into variable DC output voltage?",
                    options = listOf("Controlled Rectifier", "Chopper (DC-DC Converter)", "Inverter", "Cycloconverter"),
                    correctIndex = 1,
                    explanation = "A Chopper switches a fixed DC supply ON and OFF at high frequency to produce a controlled variable DC output."
                ),
                LessonMcq(
                    id = "lm_ee09_2",
                    question = "A series inductor is connected with an SCR primarily to protect the device against:",
                    options = listOf("High dv/dt", "High di/dt during turn-on", "Reverse leakage current", "Thermal runaway"),
                    correctIndex = 1,
                    explanation = "Because an inductor opposes sudden changes in current, a small series inductor limits di/dt during SCR turn-on (while an RC snubber limits dv/dt)."
                )
            ),
            shortRevisionNotes = listOf(
                "Rectifier (AC→DC) | Chopper (DC→DC) | Inverter (DC→AC) | AC Controller (AC→AC).",
                "SCR: 4 layers (PNPN), 3 junctions, IL > IH | RC snubber = dv/dt | Series L = di/dt.",
                "Buck Vo = D·Vs | Boost Vo = Vs/(1−D) | Buck-Boost Vo = −Vs·D/(1−D).",
                "PWM inverters suppress lower-order harmonics and control AC motor V/f smoothly."
            )
        ),

        "ee_10_traction" to TopicLessonPack(
            topicId = "ee_10_traction",
            subject = "Electrical Engineering",
            topicTitle = "Electric Traction",
            defaultDiagram = DiagramType.TRACTION_OHE,
            baseExplanation = listOf(
                "Electric Traction powers trains, metros, and trams using electricity drawn from an Overhead Equipment (OHE) wire via a spring-loaded Pantograph, with the steel running rails acting as the return current path.",
                "Indian Railways standardized on 25 kV, single-phase, 50 Hz AC overhead supply. Inside the locomotive, a step-down transformer and rectifier/converter feed either traditional DC series traction motors or modern 3-phase VVVF induction motors.",
                "Understanding a train's journey uses the Speed–Time Curve: Acceleration → Free Running → Coasting (power OFF, gliding on momentum) → Braking (regenerative braking feeds energy back to the OHE!)."
            ),
            definitions = listOf(
                DefinitionItem("Tractive Effort (Ft)", "Total tangential force at the driving wheel rims required to accelerate the train, climb gradients, and overcome track/air resistance."),
                DefinitionItem("Coasting", "Running period with motor power switched OFF so the train glides using its own kinetic energy—saving substantial energy on suburban routes."),
                DefinitionItem("Track Circuit", "Low-voltage electrical circuit through the steel rails that detects whether a train axle occupies a track section for fail-safe railway signalling."),
                DefinitionItem("Coefficient of Adhesion (μ)", "Ratio of maximum tractive effort without wheel slipping to the adhesive weight on the driving axles.")
            ),
            formulas = listOf(
                FormulaItem("Total Tractive Effort", "Ft = 277.8 · Me · α + 98.1 · M · G + M · r", "Ft = Force (N), Me = Accelerating mass (tonnes), α = Acceleration (km/h/s), M = Dead mass (tonnes), G = % Gradient, r = Specific resistance (N/tonne)"),
                FormulaItem("Crest Speed (Trapezoidal Approximation)", "Distance S = ½ · Vm · (t1 + t3) + Vm · t2", "Vm = Max speed, t1 = Acceleration time, t2 = Free-run time, t3 = Braking time"),
                FormulaItem("Indian Railways Standard OHE", "25 kV, 1-Phase, 50 Hz AC (Substation spacing ~50–80 km)", "Metro rail typically uses 750 V DC third-rail or 25 kV AC OHE")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "A 200-tonne train climbs a 1% up-gradient (G = 1) at constant speed (α = 0). If specific train resistance r = 40 N/tonne, calculate the required tractive effort Ft.",
                    given = "M = 200 tonnes, G = 1%, α = 0, r = 40 N/tonne",
                    formulaUsed = "Ft = 277.8·Me·α + 98.1·M·G + M·r",
                    steps = listOf(
                        "Step 1: Acceleration term = 0 (since speed is constant, α = 0).",
                        "Step 2: Gradient force = 98.1 × 200 × 1 = 19,620 N.",
                        "Step 3: Train resistance force = 200 × 40 = 8,000 N.",
                        "Step 4: Total Tractive Effort Ft = 19,620 + 8,000 = 27,620 N = 27.62 kN."
                    ),
                    finalAnswer = "Required Tractive Effort Ft = 27.62 kN"
                )
            ),
            examPoints = listOf(
                "Urban/Suburban trains have short station spacing → NO free-running period, high acceleration/braking, quadrilateral speed-time curve.",
                "Mainline express trains have long distances → long free-running period, trapezoidal speed-time curve.",
                "A Neutral Section (dead zone) separates adjacent traction substations fed from different phases of the 3-phase grid.",
                "Supervisory Remote Control (SCADA) lets the Traction Power Controller (TPC) open/close OHE circuit breakers remotely."
            ),
            commonMistakes = listOf(
                "Using dead mass M instead of effective/accelerating mass Me (~1.08–1.12 × M, accounting for rotational inertia of wheels and armatures) in the acceleration term.",
                "Forgetting that for a DOWN gradient, the gradient term (98.1·M·G) is SUBTRACTED instead of added."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee10_1",
                    question = "On an electrified 25 kV AC railway line, what is the purpose of a Neutral Section in the Overhead Equipment (OHE)?",
                    options = listOf(
                        "To boost locomotive voltage",
                        "To electrically isolate adjacent OHE sections fed by different phases",
                        "To ground the pantograph permanently",
                        "To increase track circuit voltage"
                    ),
                    correctIndex = 1,
                    explanation = "Adjacent traction substations draw from different phases of the 3-phase grid; a Neutral Section prevents phase-to-phase short circuit as the pantograph crosses over."
                ),
                LessonMcq(
                    id = "lm_ee10_2",
                    question = "During which part of a train's speed–time curve is motor power turned OFF while the train glides forward on momentum?",
                    options = listOf("Notching period", "Free running period", "Coasting period", "Regenerative braking"),
                    correctIndex = 2,
                    explanation = "During coasting, traction power is cut off and speed falls gradually due to track and wind resistance, saving electrical energy."
                )
            ),
            shortRevisionNotes = listOf(
                "Indian Railways mainline: 25 kV, 1-Φ, 50 Hz AC | Return path: Running rails (bonded).",
                "DC Series Motor: T ∝ Ia² (classic traction) | Modern locos: 3-Φ VVVF Induction Motors.",
                "Suburban service = Quadrilateral speed-time curve | Mainline = Trapezoidal curve.",
                "Regenerative braking returns kinetic energy back to OHE and reduces brake-shoe wear."
            )
        ),

        "ee_11_microprocessors" to TopicLessonPack(
            topicId = "ee_11_microprocessors",
            subject = "Electrical Engineering",
            topicTitle = "Microprocessors Development System",
            defaultDiagram = DiagramType.MICROPROCESSOR_8085,
            baseExplanation = listOf(
                "A Microprocessor (like the classic Intel 8085) is a programmable digital CPU on a single silicon chip. It repeatedly executes a simple loop: Fetch an instruction from memory → Decode what it means → Execute it in the Arithmetic Logic Unit (ALU).",
                "The 8085 is an 8-bit processor (8-bit Data Bus & 8-bit Accumulator) with a 16-bit Address Bus that can directly address 64 KB of memory. To save pins, the lower 8 address lines and 8 data lines share pins AD0–AD7 and are separated using the ALE (Address Latch Enable) signal.",
                "To talk to real-world switches, displays, ADCs, and motors, the 8085 uses peripheral I/O chips like 8255 (Programmable Peripheral Interface) and 8253 (Timer). Unlike a Microprocessor (needs external RAM/ROM/I/O), a Microcontroller (like 8051) packs CPU + RAM + ROM + I/O + Timers onto ONE single chip!"
            ),
            definitions = listOf(
                DefinitionItem("Program Counter (PC)", "16-bit special register in 8085 that always holds the memory address of the NEXT instruction to be fetched."),
                DefinitionItem("Stack Pointer (SP)", "16-bit register holding the address of the top of the LIFO (Last-In First-Out) stack in RAM, used during CALL/RET and interrupts."),
                DefinitionItem("ALE (Address Latch Enable)", "Control pulse going HIGH during the first clock cycle (T1) of a machine cycle to latch lower address A0–A7 off multiplexed lines AD0–AD7."),
                DefinitionItem("Microprocessor vs Microcontroller", "Microprocessor = CPU only (external memory & I/O); Microcontroller = CPU + on-chip RAM, ROM, Timers, and I/O ports.")
            ),
            formulas = listOf(
                FormulaItem("Memory Capacity from Address Bus", "Memory Locations = 2^n", "n = Number of address lines. For 8085 (n = 16): 2¹⁶ = 65,536 Bytes = 64 KB"),
                FormulaItem("8085 Interrupt Vector Address", "Vector Address = n × 8  (converted to 4-digit Hex)", "Example: RST 5.5 → 5.5 × 8 = 44 = 002CH; TRAP (RST 4.5) = 0024H"),
                FormulaItem("8085 Flag Register Layout (8 bits)", "[ S | Z | X | AC | X | P | X | CY ]", "5 Active Flags: Sign, Zero, Auxiliary Carry, Parity, Carry")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "An 8085 microprocessor operates with a 6 MHz crystal oscillator connected to X1–X2. Find its internal operating clock frequency and the duration of one T-state (clock cycle).",
                    given = "Crystal frequency f_xtal = 6 MHz (8085 internally divides crystal frequency by 2)",
                    formulaUsed = "f_clk = f_xtal / 2   and   T_state = 1 / f_clk",
                    steps = listOf(
                        "Step 1: Internal clock frequency f_clk = 6 MHz / 2 = 3 MHz.",
                        "Step 2: Duration of one T-state T = 1 / (3 × 10⁶ Hz).",
                        "Step 3: T = 0.333 × 10⁻⁶ s = 0.333 μs (333.3 ns)."
                    ),
                    finalAnswer = "Operating Clock = 3 MHz, One T-state = 333.3 ns"
                )
            ),
            examPoints = listOf(
                "8085 has 40 pins, +5 V single supply, 8-bit ALU, 16-bit address bus (64 KB), and 5 hardware interrupts.",
                "Interrupt priority order: TRAP (non-maskable, 0024H) > RST 7.5 (003CH) > RST 6.5 (0034H) > RST 5.5 (002CH) > INTR (non-vectored).",
                "I/O-Mapped I/O uses 8-bit port addresses (256 ports, IN/OUT instructions); Memory-Mapped I/O uses 16-bit addresses (LDA/STA/MOV).",
                "Testing & debugging tools: Single-step execution, Breakpoints, Logic Analyzer, and In-Circuit Emulator (ICE)."
            ),
            commonMistakes = listOf(
                "Forgetting that 8085 divides the external crystal frequency by 2 internally (6 MHz crystal → 3 MHz CPU clock).",
                "Thinking TRAP can be disabled by the DI instruction—TRAP is NON-MASKABLE and can never be ignored."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_ee11_1",
                    question = "Which 16-bit register in the 8085 microprocessor always stores the memory address of the next instruction to be executed?",
                    options = listOf("Accumulator", "Flag Register", "Program Counter (PC)", "Instruction Register"),
                    correctIndex = 2,
                    explanation = "The Program Counter (PC) is a 16-bit register that automatically points to the address of the next instruction byte to be fetched."
                ),
                LessonMcq(
                    id = "lm_ee11_2",
                    question = "Which peripheral IC is commonly interfaced with the 8085 microprocessor as a Programmable Peripheral Interface (PPI) with Ports A, B, and C?",
                    options = listOf("8255", "8253", "8259", "8251"),
                    correctIndex = 0,
                    explanation = "Intel 8255 is the Programmable Peripheral Interface (PPI); 8253 is Timer, 8259 is Interrupt Controller, and 8251 is USART."
                )
            ),
            shortRevisionNotes = listOf(
                "8085: 8-bit CPU, 40 pins, 16-bit Address Bus (64 KB), 5 Flags (S, Z, AC, P, CY).",
                "AD0–AD7 multiplexed address/data lines demultiplexed by ALE signal.",
                "Interrupts: TRAP (0024H, non-maskable) > RST 7.5 > RST 6.5 > RST 5.5 > INTR.",
                "Key ICs: 8255 PPI | 8253 Timer | 8257 DMA | 8259 PIC | 8086 = 16-bit (1 MB)."
            )
        )
    )
}
