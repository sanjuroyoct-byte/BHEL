package com.example.data.learning

/**
 * Complete Easy Exam Notes for Module 1 (Basic Electrical Engineering — Chapters 1 to 8),
 * Master Formula Sheet (revise daily), 15 Practice Questions, 30-Day Study Plan, and Exam Day Strategy.
 */
object EasyExamNotesTopic1 {

    val masterFormulaSheet: List<MasterFormulaRow> = listOf(
        MasterFormulaRow("Ohm's law", "V = IR"),
        MasterFormulaRow("Power", "P = VI = I²R = V²/R"),
        MasterFormulaRow("Resistance", "R = ρl/A"),
        MasterFormulaRow("Max power transfer", "R_L = R_th; Pmax = Vth² / (4Rth)"),
        MasterFormulaRow("Battery", "V = E − Ir (discharge)  |  V = E + Ir (charge)"),
        MasterFormulaRow("Capacitor", "Q = CV;  W = ½CV²"),
        MasterFormulaRow("Inductor", "e = −L di/dt;  W = ½LI²"),
        MasterFormulaRow("Magnetic force", "F = BIl sinθ"),
        MasterFormulaRow("Induced EMF", "e = −N dΦ/dt;  e = Blv"),
        MasterFormulaRow("RMS / Average", "0.707 Vm / 0.637 Vm  (FF = 1.11, PF = 1.414)"),
        MasterFormulaRow("Reactance", "X_L = 2πfL;  X_C = 1 / (2πfC)"),
        MasterFormulaRow("Resonance", "fr = 1 / (2π√(LC))"),
        MasterFormulaRow("AC power", "P = VI cosφ"),
        MasterFormulaRow("Time constant", "τ = RC (RC circuit)  or  τ = L/R (RL circuit)"),
        MasterFormulaRow("3-phase power", "P = √3 · V_L · I_L · cosφ")
    )

    val thirtyDayPlan: List<String> = listOf(
        "Days 1–16: 2 days per chapter (learn easy meaning + formulas + exam traps).",
        "Days 17–24: Solve practice questions & quick checks.",
        "Days 25–30: Revise formula sheet & exam traps only."
    )

    val examDayStrategy: List<String> = listOf(
        "Know the units. Many MCQs only test unit or direction (Fleming's rule, lead/lag).",
        "Do easy formula questions first. Skip long ones, return later.",
        "Check the options. Often you can reject 2 wrong answers by checking units.",
        "Watch for line vs phase, peak vs RMS, µF vs F, mH vs H. These are the most common mistakes.",
        "Revise the Exam Traps in each chapter the night before.",
        "Daily habit: write the Master Formula Sheet from memory once every day."
    )

    val topicPriorityGuide: List<EasyBullet> = listOf(
        EasyBullet("Highest marks per hour", "Basic Electrical, Electrical Machines, Electronics, Measurements, Transmission & Distribution. Study these first."),
        EasyBullet("Medium effort", "Power Electronics, Power Plant, Microprocessor, Engineering Materials."),
        EasyBullet("Quick revision topics", "Electrical Design, Electric Traction."),
        EasyBullet("Daily plan", "Learn one topic, solve its Quick Check, then write its key formulas from memory at night."),
        EasyBullet("General Section", "Reasoning (20), General Knowledge (10) and English (20) — these are easy marks.")
    )

    val subtopicNotes: Map<String, EasyExamNoteSheet> = mapOf(
        // 1.1 Basic terminology and their concept
        "ee_01_basic_ee_sub_1" to EasyExamNoteSheet(
            chapterLabel = "Chapter 1 • Basic Electrical",
            title = "Basic Terms & Kirchhoff's Laws",
            easyMeaning = "In the BHEL exam, questions are mostly MCQ, formula-based, 1 or 2 steps. You need only three things: (1) formula, (2) unit, (3) one small trick.",
            sections = listOf(
                EasyNoteSection(
                    heading = "Easy meaning",
                    bullets = listOf(
                        EasyBullet("Charge (Q)", "unit coulomb (C). One electron = 1.6 × 10⁻¹⁹ C."),
                        EasyBullet("Current (I)", "flow of charge per second. Unit ampere (A)."),
                        EasyBullet("Voltage (V)", "energy given to 1 coulomb of charge. Unit volt (V)."),
                        EasyBullet("Resistance (R)", "stops the current. Unit ohm (Ω)."),
                        EasyBullet("Power (P)", "work done per second. Unit watt (W)."),
                        EasyBullet("Energy", "power × time. Unit joule or kWh.")
                    )
                ),
                EasyNoteSection(
                    heading = "Formulas to remember",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Charge", "Q = I × t"),
                        EasyBullet("Ohm's law", "V = I × R"),
                        EasyBullet("Power", "P = V × I = I²R = V²/R"),
                        EasyBullet("Wire resistance", "R = ρl/A (longer wire = more R, thicker wire = less R)"),
                        EasyBullet("Series", "R = R₁ + R₂ + R₃"),
                        EasyBullet("Parallel", "1/R = 1/R₁ + 1/R₂ + 1/R₃"),
                        EasyBullet("Two in parallel", "R = (R₁ × R₂) / (R₁ + R₂)"),
                        EasyBullet("n equal in parallel", "R / n"),
                        EasyBullet("Electricity unit", "1 kWh = 3.6 × 10⁶ J = 1 unit of electricity"),
                        EasyBullet("Heat", "H = I²Rt joule"),
                        EasyBullet("Temperature", "R₂ = R₁[1 + α(T₂ − T₁)]")
                    )
                ),
                EasyNoteSection(
                    heading = "Kirchhoff's laws",
                    bullets = listOf(
                        EasyBullet("KCL", "Current coming into a node = current going out. (Based on charge conservation.)"),
                        EasyBullet("KVL", "Sum of voltages in a closed loop = 0. (Based on energy conservation.)")
                    )
                )
            ),
            examTraps = listOf(
                "Series = same current. Parallel = same voltage.",
                "Conductance G = 1/R, unit siemens (S).",
                "Ideal voltage source has zero internal resistance. Ideal current source has infinite internal resistance.",
                "Metals: resistance goes UP when temperature goes up. Semiconductors: resistance goes DOWN.",
                "EMF is not a force. It is energy per charge."
            ),
            quickChecks = listOf(
                EasyQuickCheck(
                    question = "Quick example: A 100 W bulb runs 10 hours. Find energy in units.",
                    answer = "Energy = 100 × 10 = 1000 Wh = 1 kWh = 1 unit."
                ),
                EasyQuickCheck(
                    question = "Practice 1: A 2 Ω and 3 Ω resistor are in parallel. Total R?",
                    answer = "(2 × 3) / (2 + 3) = 6 / 5 = 1.2 Ω"
                ),
                EasyQuickCheck(
                    question = "Practice 2: A 60 W bulb runs for 5 hours daily for 30 days. Units used?",
                    answer = "60 × 5 × 30 = 9000 Wh = 9 kWh = 9 units"
                )
            )
        ),

        // 1.2 D.C. circuits
        "ee_01_basic_ee_sub_2" to EasyExamNoteSheet(
            chapterLabel = "Chapter 2 • Basic Electrical",
            title = "D.C. Circuits & Network Theorems",
            easyMeaning = "Divide voltages in series, divide currents in parallel, and simplify big networks into one source + one resistor using Thevenin or Norton.",
            sections = listOf(
                EasyNoteSection(
                    heading = "Voltage & Current Dividers",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Voltage divider (series)", "Voltage across one resistor = Supply × (that R ÷ total R)."),
                        EasyBullet("Current divider (parallel, 2 branches)", "I₁ = I_total × R₂ / (R₁ + R₂). Trick: the smaller resistor gets the bigger current.")
                    )
                ),
                EasyNoteSection(
                    heading = "Star–Delta conversion",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Delta to Star", "R_star = (product of two resistors touching that point) ÷ (sum of all three delta resistors)."),
                        EasyBullet("Equal Delta → Star", "If all three delta resistors = R, then star resistor = R / 3."),
                        EasyBullet("Equal Star → Delta", "If all three star resistors = R, then delta resistor = 3R."),
                        EasyBullet("Star to Delta", "R_delta = (sum of all pair-products of star) ÷ (opposite star resistor).")
                    )
                ),
                EasyNoteSection(
                    heading = "Network theorems – one-line memory",
                    bullets = listOf(
                        EasyBullet("Thevenin", "Any circuit = one voltage source (Vth) + one resistor (Rth) in series. Vth = open-circuit voltage at load. Rth = remove load, switch off sources (voltage → short, current → open), find R."),
                        EasyBullet("Norton", "Any circuit = one current source (In) + one resistor (Rth) in parallel. In = Vth / Rth."),
                        EasyBullet("Superposition", "Use one source at a time, add the answers. Works only for linear circuits. Does NOT work for power."),
                        EasyBullet("Maximum power transfer", "Load gets maximum power when R_L = R_th. Pmax = Vth² / (4Rth). Efficiency at that time = 50%."),
                        EasyBullet("Source transformation", "Voltage source V with series R ⇄ current source I = V/R with parallel R.")
                    )
                ),
                EasyNoteSection(
                    heading = "Nodal vs Mesh",
                    bullets = listOf(
                        EasyBullet("Nodal analysis", "uses KCL, finds node voltages. Few nodes → use nodal."),
                        EasyBullet("Mesh analysis", "uses KVL, finds loop currents. Few loops → use mesh.")
                    )
                )
            ),
            examTraps = listOf(
                "Switching off sources: voltage source becomes a wire (short). Current source becomes a gap (open).",
                "Thevenin and Norton do not work directly for non-linear parts like diodes.",
                "Superposition works for voltage and current, NEVER for power (because P = I²R is non-linear).",
                "Efficiency at maximum power transfer is always 50% (NOT 100%)."
            ),
            quickChecks = listOf(
                EasyQuickCheck(
                    question = "Three equal 9 Ω resistors are in Delta. What is each Star resistor?",
                    answer = "R_star = R / 3 = 9 / 3 = 3 Ω"
                ),
                EasyQuickCheck(
                    question = "A circuit has Vth = 20 V and Rth = 5 Ω. Find maximum power delivered to a matched load.",
                    answer = "R_L = Rth = 5 Ω. Pmax = Vth² / (4Rth) = 400 / 20 = 20 W (at 50% efficiency)."
                )
            )
        ),

        // 1.3 Batteries
        "ee_01_basic_ee_sub_3" to EasyExamNoteSheet(
            chapterLabel = "Chapter 3 • Basic Electrical",
            title = "Batteries (Cells & Lead-Acid)",
            easyMeaning = "Cell = one unit. Battery = many cells joined. Primary cell cannot be recharged (dry cell). Secondary cell can be recharged (lead-acid, Ni-Cd, Li-ion).",
            sections = listOf(
                EasyNoteSection(
                    heading = "Formulas",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Discharging", "V = E − Ir (terminal voltage is less than EMF)."),
                        EasyBullet("Charging", "V = E + Ir (terminal voltage is more than EMF)."),
                        EasyBullet("Capacity (Ah)", "current × time."),
                        EasyBullet("Energy (Wh)", "voltage × Ah."),
                        EasyBullet("n cells in series", "each E and r → total EMF = nE, total r = nr. Series gives more voltage."),
                        EasyBullet("n cells in parallel", "total EMF = E, total r = r/n. Parallel gives more current capacity.")
                    )
                ),
                EasyNoteSection(
                    heading = "Lead-acid battery (most asked)",
                    bullets = listOf(
                        EasyBullet("Plates & Liquid", "Positive plate: lead dioxide (PbO₂). Negative plate: spongy lead (Pb). Liquid: dilute sulphuric acid (H₂SO₄)."),
                        EasyBullet("Cell voltage", "One cell gives about 2 V. A 12 V battery has 6 cells."),
                        EasyBullet("While discharging", "acid becomes weak, specific gravity falls, both plates turn into lead sulphate (PbSO₄)."),
                        EasyBullet("While charging", "acid becomes strong again, specific gravity rises."),
                        EasyBullet("Specific gravity", "Full charge ≈ 1.25 to 1.28. Checked with a hydrometer."),
                        EasyBullet("Safety rule", "Never add water into acid. Add acid slowly into water.")
                    )
                ),
                EasyNoteSection(
                    heading = "Other batteries & C-rate",
                    bullets = listOf(
                        EasyBullet("Ni-Cd", "about 1.2 V per cell."),
                        EasyBullet("Li-ion", "about 3.6–3.7 V per cell, highest energy for its weight."),
                        EasyBullet("Efficiency", "Charge efficiency is always below 100%. Ampere-hour efficiency is higher than watt-hour efficiency."),
                        EasyBullet("C-rate", "1C for a 100 Ah battery = 100 A. 0.5C = 50 A.")
                    )
                )
            ),
            examTraps = listOf(
                "Discharging: V = E − Ir (less than E). Charging: V = E + Ir (more than E).",
                "A 12 V lead-acid battery has 6 cells in series (2 V each).",
                "Specific gravity is measured by a hydrometer (NOT hygrometer!).",
                "Ampere-hour (Ah) efficiency is always greater than Watt-hour (Wh) efficiency."
            ),
            quickChecks = listOf(
                EasyQuickCheck(
                    question = "Practice 3: A 12 V battery has internal resistance 0.5 Ω and gives 4 A. Terminal voltage?",
                    answer = "V = E − Ir = 12 − (4 × 0.5) = 10 V"
                ),
                EasyQuickCheck(
                    question = "During discharging of a lead-acid battery, what do both plates turn into?",
                    answer = "Lead sulphate (PbSO₄), and specific gravity of H₂SO₄ falls."
                )
            )
        ),

        // 1.4 Capacitors
        "ee_01_basic_ee_sub_4" to EasyExamNoteSheet(
            chapterLabel = "Chapter 4 • Basic Electrical",
            title = "Capacitors",
            easyMeaning = "A capacitor stores energy in an electric field between two plates with an insulator (dielectric) in between.",
            memoryTrick = "Opposite to resistors! Resistors: series add directly, parallel use reciprocal. Capacitors: parallel add directly, series use reciprocal.",
            sections = listOf(
                EasyNoteSection(
                    heading = "Formulas",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Charge", "Q = C × V"),
                        EasyBullet("Parallel-plate C", "C = ε₀εᵣA / d (more area = more C, more gap = less C, better dielectric = more C)"),
                        EasyBullet("Series", "1/C = 1/C₁ + 1/C₂ (total is smaller). Two in series: C = (C₁ × C₂)/(C₁ + C₂)."),
                        EasyBullet("Parallel", "C = C₁ + C₂ (total is bigger)."),
                        EasyBullet("Energy stored", "W = ½CV²"),
                        EasyBullet("Current", "i = C × dv/dt"),
                        EasyBullet("Permittivity of free space", "ε₀ = 8.854 × 10⁻¹² F/m")
                    )
                ),
                EasyNoteSection(
                    heading = "Series vs Parallel capacitors",
                    bullets = listOf(
                        EasyBullet("Series capacitors", "same charge Q on each. Voltage divides inversely to capacitance (smaller C gets more voltage)."),
                        EasyBullet("Parallel capacitors", "same voltage on each. Charge divides in proportion to C.")
                    )
                )
            ),
            examTraps = listOf(
                "Capacitor blocks DC in steady state (acts like open circuit). Passes AC.",
                "At the first instant of charging, an empty capacitor acts like a short circuit.",
                "Voltage across a capacitor cannot change suddenly.",
                "Doubling the voltage makes the stored energy 4 times (because W = ½CV²).",
                "Electrolytic capacitors have polarity. Wrong connection can burst them. Discharge before touching."
            ),
            quickChecks = listOf(
                EasyQuickCheck(
                    question = "Practice 4: Two capacitors of 6 µF and 3 µF are in series. Total C?",
                    answer = "(6 × 3) / (6 + 3) = 18 / 9 = 2 µF"
                ),
                EasyQuickCheck(
                    question = "Practice 5: A 10 µF capacitor is charged to 100 V. Energy stored?",
                    answer = "W = ½ × 10×10⁻⁶ × 100² = 0.05 J"
                )
            )
        ),

        // 1.5 Electromagnetism
        "ee_01_basic_ee_sub_5" to EasyExamNoteSheet(
            chapterLabel = "Chapter 5 • Basic Electrical",
            title = "Electromagnetism & Magnetic Circuits",
            easyMeaning = "A current-carrying wire makes a magnetic field around it. Magnetic circuits follow their own Ohm's law: Flux = MMF ÷ Reluctance.",
            sections = listOf(
                EasyNoteSection(
                    heading = "Terms and units",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Flux Φ", "unit weber (Wb)."),
                        EasyBullet("Flux density B", "B = Φ/A – unit tesla (T)."),
                        EasyBullet("MMF", "N × I – unit ampere-turn (AT)."),
                        EasyBullet("Field strength H", "H = NI/l – unit AT/m."),
                        EasyBullet("Reluctance S", "S = l/(μA) – unit AT/Wb."),
                        EasyBullet("B–H relation", "B = μ₀μᵣH, with μ₀ = 4π × 10⁻⁷ H/m."),
                        EasyBullet("Magnetic Ohm's law", "Φ = MMF / Reluctance (just like I = V / R).")
                    )
                ),
                EasyNoteSection(
                    heading = "Forces & Rules",
                    bullets = listOf(
                        EasyBullet("Force on conductor", "F = B I l sinθ (maximum when conductor is at 90° to the field)."),
                        EasyBullet("Force on moving charge", "F = q v B sinθ."),
                        EasyBullet("Fleming's left-hand rule", "motor action (force direction): thumb = force, first finger = field, second finger = current."),
                        EasyBullet("Right-hand grip rule", "direction of magnetic field around a current-carrying wire.")
                    )
                ),
                EasyNoteSection(
                    heading = "Hysteresis and losses",
                    bullets = listOf(
                        EasyBullet("B–H curve", "shows saturation (B stops increasing) and hysteresis (B lags behind H)."),
                        EasyBullet("Hysteresis loss", "depends on the area of the B–H loop. Reduce it by using silicon steel. Hysteresis loss ∝ f × Bmax^1.6 (Steinmetz)."),
                        EasyBullet("Eddy current loss", "reduce by using laminated core. Eddy loss ∝ f² × Bmax² × t²."),
                        EasyBullet("Core / Iron loss", "Hysteresis loss + Eddy current loss together are called iron loss or core loss.")
                    )
                )
            ),
            examTraps = listOf(
                "A small air gap needs a large MMF, because air has very low permeability.",
                "Soft iron: easy to magnetise and demagnetise (use in transformers, relays). Steel: hard, keeps magnetism (permanent magnets).",
                "Laminated core cuts eddy loss. Silicon steel cuts hysteresis loss."
            ),
            quickChecks = listOf(
                EasyQuickCheck(
                    question = "Practice 14: Which loss is reduced by laminating the core?",
                    answer = "Eddy current loss (since eddy loss ∝ lamination thickness squared, t²)."
                ),
                EasyQuickCheck(
                    question = "Which hand rule gives the direction of force in a motor?",
                    answer = "Fleming's left-hand rule (Thumb = Force, Forefinger = Field, Middle finger = Current)."
                )
            )
        ),

        // 1.6 Electromagnetic induction
        "ee_01_basic_ee_sub_6" to EasyExamNoteSheet(
            chapterLabel = "Chapter 6 • Basic Electrical",
            title = "Electromagnetic Induction & Inductance",
            easyMeaning = "When magnetic flux linked with a coil changes, an EMF is induced. An inductor stores energy in a magnetic field and opposes sudden changes in current.",
            sections = listOf(
                EasyNoteSection(
                    heading = "Faraday's laws & Lenz's law",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("First law", "When flux linked with a coil changes, an EMF is induced."),
                        EasyBullet("Second law", "Size of EMF = rate of change of flux linkage: e = −N × dΦ/dt."),
                        EasyBullet("Lenz's law", "The induced EMF always opposes the change that causes it (that is the minus sign).")
                    )
                ),
                EasyNoteSection(
                    heading = "Two types of induced EMF",
                    bullets = listOf(
                        EasyBullet("Dynamically induced", "conductor moves in a field. e = B l v sinθ (generator principle). Direction by Fleming's right-hand rule."),
                        EasyBullet("Statically induced", "coil is fixed, flux changes. Two kinds: self-induced and mutual-induced (transformer principle).")
                    )
                ),
                EasyNoteSection(
                    heading = "Inductance formulas",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Self inductance", "e = −L × di/dt. L = N²/Reluctance = N²μA/l. Unit henry (H)."),
                        EasyBullet("Mutual inductance", "e₂ = −M × di₁/dt. M = k√(L₁L₂). Coupling coefficient k is between 0 and 1."),
                        EasyBullet("Energy stored in inductor", "W = ½LI²"),
                        EasyBullet("Series (no coupling)", "L = L₁ + L₂. Parallel: 1/L = 1/L₁ + 1/L₂."),
                        EasyBullet("Series with coupling", "L = L₁ + L₂ ± 2M (+ if fluxes aid, − if they oppose).")
                    )
                )
            ),
            examTraps = listOf(
                "Current through an inductor cannot change suddenly.",
                "At the first instant, an inductor acts like an open circuit. In steady DC, like a short circuit.",
                "Capacitor stores energy in electric field. Inductor stores energy in magnetic field.",
                "Inductance depends on turns squared: double the turns → 4 times L."
            ),
            quickChecks = listOf(
                EasyQuickCheck(
                    question = "Practice 6: A 0.5 H inductor carries 4 A. Energy stored?",
                    answer = "W = ½ × 0.5 × 4² = ½ × 0.5 × 16 = 4 J"
                ),
                EasyQuickCheck(
                    question = "If the number of turns on a coil is doubled, what happens to its self-inductance L?",
                    answer = "It becomes 4 times (since L ∝ N²)."
                )
            )
        ),

        // 1.7 A.C. circuits
        "ee_01_basic_ee_sub_7" to EasyExamNoteSheet(
            chapterLabel = "Chapter 7 • Basic Electrical",
            title = "A.C. Circuits, Resonance & AC Power",
            easyMeaning = "India's AC supply is 50 Hz (T = 20 ms) and 230 V is always the RMS value. Remember ELI the ICE man to never mix up lead and lag!",
            memoryTrick = "ELI the ICE man — in L (inductor) E (voltage) comes before I (current lags); in C (capacitor) I comes before E (current leads).",
            sections = listOf(
                EasyNoteSection(
                    heading = "Basic terms & Sine wave values (very important)",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Frequency & Period", "f (Hz), T = 1/f, ω = 2πf. India: 50 Hz → T = 20 ms. Sine wave: v = Vm sin(ωt)."),
                        EasyBullet("RMS value", "Vm / √2 = 0.707 Vm. The voltage you read on a meter or supply (230 V) is the RMS value."),
                        EasyBullet("Average (half cycle)", "2Vm / π = 0.637 Vm."),
                        EasyBullet("Form factor", "RMS / Average = 1.11."),
                        EasyBullet("Peak factor", "Peak / RMS = 1.414.")
                    )
                ),
                EasyNoteSection(
                    heading = "Pure circuits & Series RLC",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Resistor", "voltage and current in phase."),
                        EasyBullet("Inductor", "current lags voltage by 90°. X_L = 2πfL."),
                        EasyBullet("Capacitor", "current leads voltage by 90°. X_C = 1/(2πfC)."),
                        EasyBullet("Frequency effect", "Higher frequency: X_L goes UP, X_C goes DOWN."),
                        EasyBullet("Series RLC", "Z = √[R² + (X_L − X_C)²], I = V/Z, φ = tan⁻¹[(X_L − X_C)/R]."),
                        EasyBullet("Circuit nature", "If X_L > X_C → inductive (current lags). If X_C > X_L → capacitive (current leads).")
                    )
                ),
                EasyNoteSection(
                    heading = "Resonance",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Series resonance", "X_L = X_C → Z is minimum (= R), current is maximum, power factor = 1."),
                        EasyBullet("Resonant frequency", "fr = 1 / (2π√(LC))."),
                        EasyBullet("Quality factor & BW", "Q = (1/R)√(L/C) = X_L/R. Bandwidth BW = fr / Q. Higher Q = sharper (narrower) curve."),
                        EasyBullet("Magnification", "Series resonance gives voltage magnification (V_L = V_C = Q × V). Parallel resonance gives max Z, min line current, and current magnification.")
                    )
                ),
                EasyNoteSection(
                    heading = "Power in AC",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Real power", "P = VI cosφ (watt)"),
                        EasyBullet("Reactive power", "Q = VI sinφ (VAR)"),
                        EasyBullet("Apparent power", "S = VI (VA), and S² = P² + Q²"),
                        EasyBullet("Power factor", "cosφ = P/S = R/Z. Pure L or C consumes ZERO real power."),
                        EasyBullet("PF improvement", "Low power factor means more current, more loss, bigger cables. Improve it by connecting a capacitor in parallel with the load.")
                    )
                )
            ),
            examTraps = listOf(
                "Use RMS values in power formulas.",
                "Power factor has no unit.",
                "Power is wasted only in resistance, not in L or C.",
                "Series resonance = minimum Z (voltage magnification). Parallel resonance = maximum Z (current magnification)."
            ),
            quickChecks = listOf(
                EasyQuickCheck(
                    question = "Practice 7: Peak value of an AC is 100 V. RMS value?",
                    answer = "100 / 1.414 = 70.7 V"
                ),
                EasyQuickCheck(
                    question = "Practice 8: 50 Hz supply, L = 0.1 H. Find X_L (use π = 3.14).",
                    answer = "X_L = 2 × 3.14 × 50 × 0.1 = 31.4 Ω"
                ),
                EasyQuickCheck(
                    question = "Practice 9: Series RLC with L = 1 mH and C = 10 µF. Find resonant frequency (approx).",
                    answer = "fr = 1 / (2π√(10⁻³ × 10⁻⁵)) = 1 / (2π × 10⁻⁴) ≈ 1592 Hz"
                ),
                EasyQuickCheck(
                    question = "Practice 10: A load takes 2 kW at power factor 0.8. Apparent power?",
                    answer = "S = P / cosφ = 2 / 0.8 = 2.5 kVA"
                ),
                EasyQuickCheck(
                    question = "Practice 15: At resonance in a series RLC circuit, impedance is maximum or minimum?",
                    answer = "Minimum (Z = R, current is maximum, power factor = 1)."
                )
            )
        ),

        // 1.8 Transients
        "ee_01_basic_ee_sub_8" to EasyExamNoteSheet(
            chapterLabel = "Chapter 8 (Part A) • Basic Electrical",
            title = "Transients (RC & RL Time Constants)",
            easyMeaning = "Time constant (τ) tells how fast a circuit settles after switching. After 1τ it reaches 63.2%; after 5τ it is practically settled (99.3%).",
            sections = listOf(
                EasyNoteSection(
                    heading = "Formulas to remember",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("RC time constant", "τ = R × C (seconds)"),
                        EasyBullet("RL time constant", "τ = L / R (seconds)"),
                        EasyBullet("After 1τ", "63.2% of final value reached (charging/growth); falls to 36.8% during decay/discharging."),
                        EasyBullet("After 5τ", "circuit is practically settled (99.3%)."),
                        EasyBullet("RC charging", "v = V(1 − e^(−t/RC)). Current starts at V/R and falls to zero."),
                        EasyBullet("RC discharging", "v = V₀ e^(−t/RC). After 1τ, voltage falls to 36.8%."),
                        EasyBullet("RL growth", "i = (V/R)(1 − e^(−tR/L))."),
                        EasyBullet("RL decay", "i = I₀ e^(−tR/L).")
                    )
                ),
                EasyNoteSection(
                    heading = "Beginning vs end (DC source)",
                    bullets = listOf(
                        EasyBullet("Capacitor", "at start (t = 0⁺) = short circuit, at end (steady state) = open circuit."),
                        EasyBullet("Inductor", "at start (t = 0⁺) = open circuit, at end (steady state) = short circuit.")
                    )
                )
            ),
            examTraps = listOf(
                "Unit watch: always convert kΩ → Ω, µF → F, and mH → H before computing τ!",
                "Capacitor opposes sudden voltage change; Inductor opposes sudden current change.",
                "At 1τ during charging = 63.2% reached; during discharging = 36.8% remaining."
            ),
            quickChecks = listOf(
                EasyQuickCheck(
                    question = "Practice 11: RC circuit with R = 10 kΩ, C = 100 µF. Time constant?",
                    answer = "τ = 10,000 × 100×10⁻⁶ = 1 second"
                ),
                EasyQuickCheck(
                    question = "In a DC circuit at the exact instant of switching ON, how do an uncharged capacitor and uncharged inductor behave?",
                    answer = "Capacitor acts as a short circuit; Inductor acts as an open circuit."
                )
            )
        ),

        // 1.9 Harmonic & Polyphase circuits
        "ee_01_basic_ee_sub_9" to EasyExamNoteSheet(
            chapterLabel = "Chapter 8 (Parts B & C) • Basic Electrical",
            title = "Harmonics & Three-Phase Circuits",
            easyMeaning = "Harmonics are whole-number multiples of 50 Hz caused by non-linear loads. Three-phase power uses three equal voltages 120° apart and powers almost the entire world.",
            sections = listOf(
                EasyNoteSection(
                    heading = "Part B – Harmonics",
                    bullets = listOf(
                        EasyBullet("What is a harmonic", "A wave whose frequency is a whole-number multiple of the fundamental frequency. Example: 3rd harmonic of 50 Hz = 150 Hz."),
                        EasyBullet("Cause", "non-linear loads like rectifiers, drives, computers, arc furnaces."),
                        EasyBullet("Effects", "extra heating, transformer and cable overheating, meter errors, capacitor damage, noise."),
                        EasyBullet("THD formula", "THD = √(V₂² + V₃² + …) / V₁ × 100%."),
                        EasyBullet("Control", "filters, 12-pulse rectifiers, better design."),
                        EasyBullet("Key fact", "A pure sine wave has zero harmonics. A symmetrical wave has only odd harmonics.")
                    )
                ),
                EasyNoteSection(
                    heading = "Part C – Three-Phase formulas & facts",
                    isFormulaSection = true,
                    bullets = listOf(
                        EasyBullet("Total power (any balanced connection)", "P = √3 × V_L × I_L × cosφ"),
                        EasyBullet("Reactive & Apparent power", "Q = √3 V_L I_L sinφ  |  S = √3 V_L I_L"),
                        EasyBullet("Standard India example", "415 V line voltage in star → phase voltage = 415/√3 = 240 V."),
                        EasyBullet("Star vs Delta power", "For the same load, delta takes 3 times the power compared to star."),
                        EasyBullet("Balanced load neutral", "Neutral current = zero."),
                        EasyBullet("Phase sequence", "R–Y–B. Reversing any two lines reverses motor direction."),
                        EasyBullet("Two-wattmeter method", "P = W₁ + W₂. Power factor = cos[tan⁻¹(√3(W₁ − W₂)/(W₁ + W₂))].")
                    )
                )
            ),
            tables = listOf(
                EasyNoteTable(
                    title = "Star (Y) vs Delta (Δ)",
                    headers = listOf("Property", "Star (Y)", "Delta (Δ)"),
                    rows = listOf(
                        listOf("Line voltage", "√3 × phase voltage", "= phase voltage"),
                        listOf("Line current", "= phase current", "√3 × phase current"),
                        listOf("Neutral wire", "Available", "Not available")
                    )
                )
            ),
            examTraps = listOf(
                "Always check: is the given voltage line or phase? Most questions give line voltage.",
                "The formula P = √3 V_L I_L cosφ uses LINE values, while angle φ is between PHASE voltage and PHASE current.",
                "Same 3 impedances connected in Delta consume 3 times the power of Star."
            ),
            quickChecks = listOf(
                EasyQuickCheck(
                    question = "Practice 12: Star connection, line voltage 400 V. Phase voltage (approx)?",
                    answer = "Vph = 400 / 1.732 ≈ 231 V"
                ),
                EasyQuickCheck(
                    question = "Practice 13: Three-phase balanced load: V_L = 400 V, I_L = 10 A, pf = 0.8. Power (approx)?",
                    answer = "P = 1.732 × 400 × 10 × 0.8 ≈ 5.54 kW"
                )
            )
        )
    )
}
