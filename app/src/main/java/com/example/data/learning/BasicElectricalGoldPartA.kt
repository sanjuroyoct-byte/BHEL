package com.example.data.learning

import com.example.data.model.BhelSubjects

/**
 * Gold-Standard Complete Technical Module 1 (Part A: Subtopics 1–5 of Basic Electrical Engineering).
 * Calibrated directly to the official BHEL Supervisor Trainee Electrical syllabus and the
 * 11 April 2025 Shift 1 benchmark paper. Every lesson strictly satisfies all 15 engineering parts.
 */
object BasicElectricalGoldPartA {

    val lessons: Map<String, SubtopicLesson> = mapOf(
        // =========================================================================
        // SUBTOPIC 1: Basic terminology and their concept
        // =========================================================================
        "ee_01_basic_ee_sub_1" to SubtopicLesson(
            subtopicId = "ee_01_basic_ee_sub_1",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            title = "Basic terminology and their concept",
            isGoldStandard = true,
            prerequisites = listOf(
                "Basic atomic structure: protons (+), neutrons (0), and valence electrons (−)",
                "SI unit prefixes: micro (10⁻⁶), milli (10⁻³), kilo (10³), mega (10⁶)",
                "Basic algebraic manipulation and linear proportional relationships"
            ),
            exactDefinition = "Electric charge (Q) is the quantized property of matter carried by electrons and protons (1e = 1.602 × 10⁻¹⁹ C). Electric current (I) is the net rate of flow of electric charge across a conductor cross-section (I = dQ/dt). Electric potential difference (V) is the work done per unit positive test charge moved between two points (V = dW/dQ). Electrical resistance (R) is the opposition offered by a material to steady current flow due to lattice collisions (R = ρL/A).",
            physicalMeaningAndPrinciple = "Think of a closed water pipe loop driven by a pump. The pump creates pressure difference (Voltage, V) that pushes water around the loop; the flow rate in litres per second is Current (I); the narrow pipe friction that opposes flow and turns energy into heat is Resistance (R). Without a closed return path, voltage can exist across open terminals, but steady DC current is strictly zero. Inside metallic wires, free electrons actually drift slowly from negative to positive terminal (~0.1 mm/s), whereas conventional current is defined from positive (+) to negative (−) at near-light-speed electric field propagation.",
            detailedExplanation = listOf(
                "1. Charge & Quantization: Charge is always an integral multiple of elementary charge e = 1.602 × 10⁻¹⁹ C (Q = n·e). Hence 1 Coulomb equals 6.242 × 10¹⁸ electrons. Charge is strictly conserved in every electrical circuit.",
                "2. Current & Current Density: Steady current I = Q/t (Ampere = C/s). Current density J = I/A (A/m²) is a vector pointing along the electric field E, linked microscopically by J = σE = n·e·v_d where v_d is electron drift velocity.",
                "3. EMF vs Terminal Potential Difference: Electromotive Force (E) is the total chemical/mechanical energy converted to electrical energy per coulomb inside a source (measured on open circuit). Terminal Voltage (V) is the actual voltage available across the load after subtracting internal drop: V = E − I·r during discharge, and V = E + I·r during charging.",
                "4. Resistance, Conductance & Temperature Effect: R = ρ(L/A), where resistivity ρ depends ONLY on material and temperature—never on wire shape. Conductance G = 1/R (Siemens, S) and Conductivity σ = 1/ρ (S/m). For metals (PTC: Cu, Al), resistance rises linearly with temperature: R_t = R₀(1 + α₀t). For semiconductors & carbon (NTC), α is negative.",
                "5. Electrical Power & Energy: Instantaneous power p = v·i (Watt = J/s). In a resistor, P = VI = I²R = V²/R. Electrical energy W = P·t (Joule). Commercial billing uses 1 Board of Trade (BOT) unit = 1 kWh = 3.6 × 10⁶ Joules = 860 kcal."
            ),
            beginnerExplanation = listOf(
                "Basic electrical terminology builds the entire vocabulary of electrical engineering: Charge (Q), Current (I), Voltage (V), Resistance (R), Conductance (G), Power (P), and Energy (W).",
                "Master Ohm's law, resistance scaling with length/area, temperature coefficient α, and the difference between EMF and terminal voltage before touching circuits or machines."
            ),
            definitions = listOf(
                DefinitionItem("Electric Current (I)", "Rate of flow of charge: I = dQ/dt. 1 Ampere = 1 Coulomb/second."),
                DefinitionItem("Potential Difference (V)", "Work done per unit charge between two points: V = W/Q. 1 Volt = 1 Joule/Coulomb."),
                DefinitionItem("Resistivity (ρ)", "Resistance between opposite faces of a unit cube of material; SI unit is Ohm-metre (Ω·m)."),
                DefinitionItem("Temperature Coefficient (α₀)", "Fractional change in resistance per °C rise from 0°C: α₀ = (R_t − R₀)/(R₀·t), unit °C⁻¹."),
                DefinitionItem("1 kWh (1 Unit)", "Energy consumed by a 1000 W load in 1 hour = 3.6 × 10⁶ Joules.")
            ),
            diagramType = DiagramType.OHM_DC_CIRCUIT,
            diagramCaption = "Basic DC Source (E, r) feeding resistive load R: V = E − Ir, I = E/(R + r), P = I²R",
            equationsAndDerivations = listOf(
                EquationDerivationItem(
                    title = "Wire Stretching Resistance Scaling (Constant Volume)",
                    equation = "R₂ / R₁ = (L₂ / L₁)² = (A₁ / A₂)² = (d₁ / d₂)⁴",
                    derivationSteps = listOf(
                        "Step 1: Resistance R = ρL/A. When a wire is stretched without removing material, its volume remains constant: Vol = A₁L₁ = A₂L₂.",
                        "Step 2: Multiply numerator and denominator by L: R = ρL² / (A·L) = ρL² / Vol.",
                        "Step 3: Since ρ and Vol are constant, R ∝ L² ⇒ R₂/R₁ = (L₂/L₁)².",
                        "Step 4: Since A = πd²/4 and Vol = A·L ⇒ L ∝ 1/A ∝ 1/d², hence R ∝ 1/A² ∝ 1/d⁴."
                    ),
                    symbolsAndUnits = "R: Resistance (Ω); ρ: Resistivity (Ω·m); L: Length (m); A: Area (m²); d: Diameter (m)"
                ),
                EquationDerivationItem(
                    title = "Temperature Coefficient Shift Between Two Temperatures",
                    equation = "α_t = α₀ / (1 + α₀·t)   and   R₂ / R₁ = (1 + α₀t₂) / (1 + α₀t₁)",
                    derivationSteps = listOf(
                        "Step 1: By definition R_t = R₀(1 + α₀t), so slope dR/dt = R₀·α₀ (constant for linear metal range).",
                        "Step 2: Temperature coefficient at temperature t is α_t = (1/R_t)·(dR/dt) = (R₀·α₀) / [R₀(1 + α₀t)].",
                        "Step 3: Cancel R₀ → α_t = α₀ / (1 + α₀t). Note α decreases as base temperature t increases!"
                    ),
                    symbolsAndUnits = "α₀, α_t: Temp. coefficients at 0°C and t°C (°C⁻¹ or K⁻¹); t₁, t₂: Temperatures (°C)"
                ),
                EquationDerivationItem(
                    title = "Ohm's Law & Power Dissipation Identities",
                    equation = "V = I·R   |   P = V·I = I²R = V²/R   |   W = P·t",
                    derivationSteps = listOf(
                        "Step 1: At constant temperature, V ∝ I ⇒ V = IR (Ohm's Law).",
                        "Step 2: Work dW = V·dQ ⇒ Power P = dW/dt = V·(dQ/dt) = V·I.",
                        "Step 3: Substitute V = IR → P = I²R; substitute I = V/R → P = V²/R."
                    ),
                    symbolsAndUnits = "V: Voltage (V); I: Current (A); R: Resistance (Ω); P: Power (W); W: Energy (J); t: Time (s)"
                )
            ),
            formulas = listOf(
                FormulaItem("Charge & Current", "Q = n·e = I·t", "Q (C), n (count), e = 1.602×10⁻¹⁹ C, I (A), t (s)"),
                FormulaItem("Resistance Law", "R = ρ·L / A", "R (Ω), ρ (Ω·m), L (m), A (m²)"),
                FormulaItem("Stretched Wire Rule", "R_new = n²·R_old (if length stretched n times)", "Valid ONLY when volume is constant (stretched/drawn)"),
                FormulaItem("Temp. Dependence", "R₂ = R₁[1 + α₁(t₂ − t₁)] ; α₁ = α₀/(1 + α₀t₁)", "α (°C⁻¹), t (°C)"),
                FormulaItem("Electrical Energy", "1 kWh = 3.6 × 10⁶ J = 860 kcal", "1 W = 1 J/s; 1 HP (metric) = 735.5 W")
            ),
            assumptionsAndLimitations = listOf(
                "Ohm's law applies ONLY to linear, bilateral, metallic conductors at constant temperature and mechanical stress.",
                "Ohm's law FAILS for nonlinear & unilateral devices: PN junction diodes, transistors, SCRs, vacuum tubes, electric arcs, and electrolytes.",
                "The wire-stretching rule R ∝ L² applies ONLY when the same wire is drawn/stretched (constant volume); if you simply cut or join extra wire of identical gauge, R ∝ L directly."
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    difficultyTier = NumericalTier.EASY,
                    methodHint = "Identify whether length and area are changed independently or by stretching. Here direct R = ρL/A applies.",
                    problem = "A copper cable of length 200 m and cross-sectional area 4 mm² has resistivity ρ = 1.72 × 10⁻⁸ Ω·m. Find its resistance and the voltage drop when carrying 25 A.",
                    given = "L = 200 m, A = 4 mm² = 4 × 10⁻⁶ m², ρ = 1.72 × 10⁻⁸ Ω·m, I = 25 A",
                    formulaUsed = "R = ρL/A   and   V = I·R",
                    steps = listOf(
                        "Step 1: Convert area to SI units → A = 4 × 10⁻⁶ m².",
                        "Step 2: Calculate R = (1.72 × 10⁻⁸ × 200) / (4 × 10⁻⁶) = (3.44 × 10⁻⁶) / (4 × 10⁻⁶) = 0.86 Ω.",
                        "Step 3: Calculate voltage drop V = I × R = 25 × 0.86 = 21.5 V."
                    ),
                    finalAnswer = "R = 0.86 Ω,  Voltage drop V = 21.5 V"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.MODERATE,
                    methodHint = "Wire is stretched ⇒ constant volume! Use R₂/R₁ = (L₂/L₁)² rather than direct linear proportionality.",
                    problem = "A cylindrical wire of resistance 10 Ω is uniformly stretched so that its length increases by 20% without changing its volume. Find the new resistance.",
                    given = "R₁ = 10 Ω, L₂ = 1.20 L₁ (constant volume)",
                    formulaUsed = "R₂ / R₁ = (L₂ / L₁)²",
                    steps = listOf(
                        "Step 1: Compute length ratio: L₂ / L₁ = 1 + 0.20 = 1.2.",
                        "Step 2: Apply constant-volume stretching law: R₂ = R₁ × (1.2)² = 10 × 1.44 = 14.4 Ω."
                    ),
                    finalAnswer = "New resistance R₂ = 14.4 Ω (44% increase)"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.DIFFICULT,
                    methodHint = "Never apply α₀ directly to R₁ if R₁ is given at 20°C! Use the ratio R₂/R₁ = (1 + α₀t₂)/(1 + α₀t₁) or first shift α₀ to α₂₀.",
                    problem = "The field winding of a DC motor has a resistance of 50 Ω at 20°C. After a full-load heat run, its resistance rises to 62 Ω. If the temperature coefficient of copper at 0°C is α₀ = 0.00427 /°C, find the final winding temperature.",
                    given = "R₁ = 50 Ω at t₁ = 20°C, R₂ = 62 Ω, α₀ = 0.00427 /°C",
                    formulaUsed = "R₂ / R₁ = (1 + α₀t₂) / (1 + α₀t₁)",
                    steps = listOf(
                        "Step 1: Compute 1 + α₀t₁ = 1 + (0.00427 × 20) = 1.0854.",
                        "Step 2: Set up ratio: 62 / 50 = (1 + 0.00427·t₂) / 1.0854 ⇒ 1.24 × 1.0854 = 1 + 0.00427·t₂.",
                        "Step 3: 1.3459 − 1 = 0.00427·t₂ ⇒ t₂ = 0.3459 / 0.00427 ≈ 81.0°C."
                    ),
                    finalAnswer = "Final winding temperature t₂ ≈ 81.0°C (temperature rise = 61°C)"
                )
            ),
            practicalApplications = listOf(
                "Measuring hot winding temperature rise in BHEL transformers and rotating machines using cold vs hot resistance ratio.",
                "Selecting Manganin / Constantan (α ≈ 0) for precision ammeter shunts and standard resistors so readings don't drift with heating.",
                "Sizing power station feeders using allowable voltage drop (≤ 3–5%) and I²R thermal limits."
            ),
            comparisons = listOf(
                ComparisonTable(
                    title = "EMF (E) vs Terminal Potential Difference (V)",
                    headerA = "Electromotive Force (E)",
                    headerB = "Terminal Voltage (V)",
                    rows = listOf(
                        ComparisonRow("Physical Role", "Cause (energy supplied per coulomb by source)", "Effect (voltage across load terminals)"),
                        ComparisonRow("Open Circuit", "Exists even when I = 0 (E = V_oc)", "Equals E on open circuit; drops under load"),
                        ComparisonRow("Discharging", "Always greater than V (E = V + I·r)", "V = E − I·r (less than E)"),
                        ComparisonRow("Charging", "Less than applied terminal voltage", "V = E + I·r (greater than E)")
                    )
                ),
                ComparisonTable(
                    title = "PTC Metals vs NTC Semiconductors",
                    headerA = "Conductors (Cu, Al, W)",
                    headerB = "Semiconductors / Carbon / Electrolytes",
                    rows = listOf(
                        ComparisonRow("Sign of α", "Positive Temperature Coefficient (+α)", "Negative Temperature Coefficient (−α)"),
                        ComparisonRow("Temp. Rise Effect", "Resistance INCREASES (more lattice vibration)", "Resistance DECREASES (more free charge carriers)"),
                        ComparisonRow("Exception Alloys", "Manganin / Eureka have α ≈ 0", "Thermistors use sharp −α for temp. sensing")
                    )
                )
            ),
            bhelFactsAndTraps = listOf(
                "BHEL Trap #1: Resistivity ρ depends ONLY on material and temperature—doubling wire length NEVER changes ρ.",
                "BHEL Trap #2: A 100 W, 230 V lamp has LOWER hot resistance (R = V²/P = 529 Ω) than a 40 W, 230 V lamp (1322.5 Ω). In SERIES, the LOWER-wattage (40 W) bulb glows brighter and risks burning out!",
                "BHEL Trap #3: 1 kWh is a unit of ENERGY (3.6 MJ), NOT power. 1 kW is power.",
                "BHEL Trap #4: For a given base temperature rise, α_t decreases as reference temperature t increases: α_t = α₀/(1 + α₀t)."
            ),
            formulaRevisionSheet = listOf(
                "Q = n·e = I·t  (e = 1.602 × 10⁻¹⁹ C; 1 C = 6.242 × 10¹⁸ electrons)",
                "V = W/Q = I·R  |  G = 1/R (S)  |  σ = 1/ρ (S/m)",
                "R = ρL/A  |  Stretched wire: R₂/R₁ = (L₂/L₁)² = (A₁/A₂)² = (d₁/d₂)⁴",
                "R_t = R₀(1 + α₀t)  |  α_t = α₀/(1 + α₀t)  |  R₂/R₁ = (1 + α₀t₂)/(1 + α₀t₁)",
                "P = VI = I²R = V²/R  |  1 kWh = 3.6 × 10⁶ J = 860 kcal  |  1 Metric HP = 735.5 W"
            ),
            examPoints = listOf(
                "In series, lower-wattage rated bulb dissipates more power (higher R); in parallel, higher-wattage rated bulb dissipates more power.",
                "Carbon, silicon, germanium, and electrolytes all have negative temperature coefficient of resistance.",
                "1 kWh = 3.6 MJ is a direct unit of electrical energy."
            ),
            commonMistakes = listOf(
                "Assuming stretching a wire to 2L only doubles resistance (it actually quadruples to 4R!).",
                "Applying α₀ directly to R₂₀ without adjusting to α₂₀.",
                "Confusing resistivity (Ω·m) with resistance (Ω)."
            ),
            conceptTestMcqs = listOf(
                LessonMcq(
                    id = "gold_bee1_c1",
                    question = "Which physical quantity is strictly measured in kilowatt-hours (kWh)?",
                    options = listOf("Electric Power", "Electric Energy", "Electric Charge", "Reactive Power"),
                    correctIndex = 1,
                    explanation = "Power (kW) × Time (h) = Energy (kWh). 1 kWh = 3.6 × 10⁶ Joules.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Distinction between electrical power and energy",
                    formulaRequired = "W = P × t",
                    commonTrap = "Confusing kW (power) with kWh (energy)",
                    prerequisiteConcept = "SI units of work and power",
                    misunderstandingNote = "You may have treated the 'kW' prefix as power and ignored the '× hours' time multiplier.",
                    alternativeExplanation = "Just like Speed (km/h) × Time (h) = Distance (km), Power (J/s) × Time (s) = Energy (J). Multiplying kW by hours always gives Energy.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee1_c2",
                    question = "If a copper wire is cut into two equal halves, what happens to the resistivity (ρ) of each half at the same temperature?",
                    options = listOf("It becomes half", "It doubles", "It becomes one-fourth", "It remains unchanged"),
                    correctIndex = 3,
                    explanation = "Resistivity ρ is an intrinsic material property depending only on material and temperature—never on wire length or cross-sectional area.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Intrinsic nature of resistivity vs extrinsic resistance",
                    formulaRequired = "R = ρL/A",
                    commonTrap = "Confusing resistance R (which halves) with resistivity ρ (which stays constant)",
                    prerequisiteConcept = "Definition of resistivity",
                    misunderstandingNote = "You likely mixed up Resistance R (which depends on length) with Resistivity ρ (which depends only on what the metal is made of).",
                    alternativeExplanation = "Just like cutting a steel bar in half halves its weight (R) but does NOT change the density of steel (ρ), cutting a wire leaves its resistivity identical.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee1_c3",
                    question = "Which of the following materials has a NEGATIVE temperature coefficient of resistance?",
                    options = listOf("Copper", "Aluminium", "Carbon", "Tungsten"),
                    correctIndex = 2,
                    explanation = "Carbon (and semiconductors like Si/Ge) release more charge carriers when heated, so their resistance decreases with temperature (negative α).",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Sign of temperature coefficient α across material classes",
                    formulaRequired = "R_t = R₀(1 + α₀t)",
                    commonTrap = "Thinking Tungsten (bulb filament) is NTC; Tungsten is a metal with strong PTC",
                    prerequisiteConcept = "PTC vs NTC materials",
                    misunderstandingNote = "All pure metals (Cu, Al, W) oppose current MORE when heated because vibrating atoms scatter electrons.",
                    alternativeExplanation = "Remember: Pure Metals = Positive α (heat → higher R). Carbon, Silicon, Electrolytes = Negative α (heat → lower R).",
                    isConceptGate = true
                )
            ),
            bhelLevelMcqs = listOf(
                LessonMcq(
                    id = "gold_bee1_b1",
                    question = "Two incandescent lamps rated 230 V, 40 W and 230 V, 100 W are connected in SERIES across a 230 V supply. Which statement is CORRECT?",
                    options = listOf(
                        "The 100 W lamp glows brighter because of its higher wattage rating",
                        "Both lamps glow with equal brightness as the same current flows",
                        "The 40 W lamp glows brighter because it has higher resistance and drops more voltage",
                        "Neither lamp glows because ratings are unequal"
                    ),
                    correctIndex = 2,
                    explanation = "R = V²/P ⇒ R₄₀ = 230²/40 = 1322.5 Ω, while R₁₀₀ = 230²/100 = 529 Ω. In series, current I is identical, so P_actual = I²R is much larger in the 40 W lamp (higher R), making it glow brighter.",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.APPLICATION,
                    conceptTested = "Rated power vs actual series dissipation",
                    formulaRequired = "R = V²/P;  P_series = I²R",
                    commonTrap = "Assuming higher printed wattage always means brighter glow even in series",
                    prerequisiteConcept = "Ohm's law and power formulas",
                    misunderstandingNote = "Printed wattage (100 W) applies ONLY when the bulb gets its full rated 230 V across it (parallel connection).",
                    alternativeExplanation = "A 40 W bulb has a thinner, higher-resistance filament. Put two different resistances in series with the same current: P = I²R means the bigger resistance (40 W bulb) steals ~71% of the 230 V and shines much brighter.",
                    isNumerical = false
                ),
                LessonMcq(
                    id = "gold_bee1_b2",
                    question = "A wire of resistance 16 Ω is uniformly drawn through a die until its diameter is reduced to half of its original value (volume constant). What is its new resistance?",
                    options = listOf("32 Ω", "64 Ω", "128 Ω", "256 Ω"),
                    correctIndex = 3,
                    explanation = "At constant volume, R ∝ 1/d⁴. Halving diameter (d₂ = d₁/2) increases resistance by (2)⁴ = 16 times: R₂ = 16 × 16 = 256 Ω.",
                    difficultyLevel = QuestionDifficultyLevel.L4_CHALLENGING,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Fourth-power diameter scaling under constant volume",
                    formulaRequired = "R₂ / R₁ = (d₁ / d₂)⁴",
                    commonTrap = "Using (d₁/d₂)² = 4 (giving 64 Ω) and forgetting that length ALSO quadrupled when area became 1/4!",
                    prerequisiteConcept = "Constant volume stretching law",
                    misunderstandingNote = "You likely applied A ∝ d² (factor of 4) once and forgot that squeezing area to 1/4 forces the wire to become 4× longer!",
                    alternativeExplanation = "Halving diameter makes area 1/4 (×4 to R) AND makes length 4× longer to keep volume constant (another ×4 to R). Total multiplier = 4 × 4 = 16 → 16 × 16 = 256 Ω.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee1_b3",
                    question = "Consider the following statements about Ohm's Law and electrical quantities:\nI. Ohm's law holds for PN junction diodes at constant temperature.\nII. During battery charging, terminal voltage V is greater than EMF E.\nIII. Conductance has the SI unit Siemens (S).\nIV. The temperature coefficient α_t of copper decreases as the reference temperature t increases.\nWhich statements are CORRECT?",
                    options = listOf("I, II and III only", "II, III and IV only", "I and IV only", "All I, II, III and IV"),
                    correctIndex = 1,
                    explanation = "Statement I is FALSE (diodes are nonlinear/unilateral and disobey Ohm's law). Statements II (V = E + Ir during charging), III (G in Siemens), and IV (α_t = α₀/(1+α₀t) decreases as t rises) are all TRUE.",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.MULTIPLE_STATEMENT,
                    conceptTested = "Limitations of Ohm's law, charging voltage, SI units, α_t shift",
                    formulaRequired = "V = E + Ir;  α_t = α₀/(1 + α₀t)",
                    commonTrap = "Thinking α is constant at all reference temperatures (Statement IV) or thinking diodes obey Ohm's law",
                    prerequisiteConcept = "Ohm's law assumptions and EMF vs V",
                    misunderstandingNote = "Check each numbered statement independently: diodes have an exponential I–V curve, so Statement I is definitely false—immediately eliminating options A and D.",
                    alternativeExplanation = "Use elimination: once you verify Statement I is false (semiconductors are non-ohmic), only B and C remain; Statement II (V = E + Ir while charging) confirms B."
                ),
                LessonMcq(
                    id = "gold_bee1_b4",
                    question = "Match List-I (Physical Quantity) with List-II (SI Unit):\nP. Electrical Conductivity (σ)  —  1. Ω·m\nQ. Electrical Resistivity (ρ)   —  2. S/m\nR. Electric Charge (Q)         —  3. A·s\nS. Conductance (G)             —  4. Ω⁻¹",
                    options = listOf(
                        "P-2, Q-1, R-3, S-4",
                        "P-1, Q-2, R-3, S-4",
                        "P-2, Q-1, R-4, S-3",
                        "P-4, Q-1, R-3, S-2"
                    ),
                    correctIndex = 0,
                    explanation = "Conductivity σ = 1/ρ → S/m (2); Resistivity ρ → Ω·m (1); Charge Q = I·t → A·s = Coulomb (3); Conductance G = 1/R → Ω⁻¹ = Siemens (4).",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.MATCH_FOLLOWING,
                    conceptTested = "SI units of basic electrical parameters",
                    formulaRequired = "σ = 1/ρ, Q = I·t, G = 1/R",
                    commonTrap = "Swapping Conductivity (S/m) and Resistivity (Ω·m)",
                    prerequisiteConcept = "Definitions of R, G, ρ, σ, Q",
                    misunderstandingNote = "Check the inverse pairs: Resistance (Ω) ↔ Conductance (Ω⁻¹ = S), and Resistivity (Ω·m) ↔ Conductivity (S/m).",
                    alternativeExplanation = "Remember Charge Q = I × t = Ampere-second (A·s), which locks R-3 immediately, and Conductivity σ = 1/(Ω·m) = S/m locks P-2."
                )
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "gold_bee1_legacy_1",
                    question = "Two incandescent lamps rated 230 V, 40 W and 230 V, 100 W are connected in series across 230 V. Which lamp glows brighter?",
                    options = listOf("100 W lamp", "40 W lamp", "Both glow equally", "Neither glows"),
                    correctIndex = 1,
                    explanation = "The 40 W lamp has higher resistance (R = V²/P) and therefore dissipates more power (I²R) in a series circuit."
                )
            ),
            shortRevisionNotes = listOf(
                "Q = n·e = I·t (e = 1.602×10⁻¹⁹ C); 1 kWh = 3.6×10⁶ J = 860 kcal.",
                "Stretched wire (constant volume): R ∝ L² ∝ 1/A² ∝ 1/d⁴; ρ is independent of dimensions.",
                "Charging: V = E + Ir; Discharging: V = E − Ir; α_t = α₀/(1 + α₀t).",
                "Series lamps: LOWER wattage rating glows brighter (higher R)."
            ),
            pyq2025References = listOf(
                "2025 Shift 1 Tech Q.12 (Charge / Current / Basic Electrical parameters)",
                "2025 Shift 1 Tech Q.33 (Resistance, temperature coefficient & conductor concepts)"
            )
        ),

        // =========================================================================
        // SUBTOPIC 2: D.C. circuits
        // =========================================================================
        "ee_01_basic_ee_sub_2" to SubtopicLesson(
            subtopicId = "ee_01_basic_ee_sub_2",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            title = "D.C. circuits",
            isGoldStandard = true,
            prerequisites = listOf(
                "Ohm's Law (V = IR) and electrical power (P = I²R = V²/R)",
                "Solving 2×2 simultaneous linear equations",
                "Basic concept of nodes, branches, loops, and voltage polarity"
            ),
            exactDefinition = "A DC (Direct Current) network is an interconnection of unidirectional voltage/current sources and passive resistances analyzed using Kirchhoff's Current Law (KCL: ΣI = 0 at any node, conservation of charge), Kirchhoff's Voltage Law (KVL: ΣV = 0 around any closed mesh, conservation of energy), and linear network theorems (Thevenin, Norton, Superposition, Maximum Power Transfer, and Star–Delta transformation).",
            physicalMeaningAndPrinciple = "Every DC circuit obeys two unbreakable physical budgets: (1) Charge cannot pile up at a wire junction—whatever amps enter a node must leave it (KCL). (2) Energy cannot appear from nowhere—walking once around any closed loop brings you back to the exact same electrical elevation, so rises equal drops (KVL). Network theorems like Thevenin's simply shrink a giant tangled network down to ONE equivalent battery (V_th) and ONE series resistor (R_th) as seen from your load terminals, making load calculations effortless.",
            detailedExplanation = listOf(
                "1. Series vs Parallel Reduction & Dividers: Series resistors share identical current (R_eq = R₁ + R₂ + …) and divide voltage proportionally: V₁ = V·R₁/(R₁+R₂). Parallel resistors share identical voltage (1/R_eq = 1/R₁ + 1/R₂ + …; for two: R₁R₂/(R₁+R₂)) and divide current inversely: I₁ = I·R₂/(R₁+R₂).",
                "2. Star (Y) ↔ Delta (Δ) Transformation: Essential when bridge networks are neither pure series nor parallel (e.g., unbalanced Wheatstone bridge). Delta-to-Star: R_A = (R_AB·R_CA)/(R_AB+R_BC+R_CA). Star-to-Delta: R_AB = R_A + R_B + (R_A·R_B)/R_C. Special shortcut for EQUAL resistors: R_Δ = 3·R_Y!",
                "3. Mesh (KVL) vs Nodal (KCL) Analysis: For a graph with B branches and N nodes, Nodal analysis requires (N − 1) equations, while Mesh analysis requires B − (N − 1) = B − N + 1 independent loop equations.",
                "4. Superposition Theorem: In any linear bilateral multi-source network, the current/voltage in a branch equals the algebraic sum of responses from each independent source acting alone (replace other ideal voltage sources with SHORT circuits, and ideal current sources with OPEN circuits). CRITICAL: NEVER apply Superposition directly to Power (P = I²R is nonlinear!).",
                "5. Thevenin's, Norton's & Maximum Power Transfer (MPTT): Any linear 2-terminal network reduces to V_th in series with R_th (or I_N = V_th/R_th in parallel with R_N = R_th). For a resistive DC load R_L, maximum power transfers when R_L = R_th, giving P_max = V_th² / (4·R_th) at exactly 50% efficiency!"
            ),
            beginnerExplanation = listOf(
                "DC circuits form the single highest-yield calculation foundation in Basic Electrical Engineering: KCL, KVL, Series–Parallel dividers, Star–Delta conversions, and Network Theorems.",
                "Always check whether a resistor network is symmetric (balanced bridge or equal Star/Delta) before writing heavy simultaneous equations."
            ),
            definitions = listOf(
                DefinitionItem("KCL (Kirchhoff's Current Law)", "Algebraic sum of currents meeting at a node is zero (ΣI = 0); based on conservation of charge."),
                DefinitionItem("KVL (Kirchhoff's Voltage Law)", "Algebraic sum of EMFs and IR drops around any closed loop is zero (ΣV = 0); based on conservation of energy."),
                DefinitionItem("Thevenin Equivalent (V_th, R_th)", "Open-circuit terminal voltage V_th in series with resistance R_th looking into terminals with independent sources deactivated."),
                DefinitionItem("Linear Bilateral Element", "Element with constant V/I ratio independent of polarity or direction (R, L, C), required for superposition & Thevenin.")
            ),
            diagramType = DiagramType.MEASUREMENT_BRIDGE,
            diagramCaption = "DC Bridge & Star–Delta Network: Balanced when R1·R4 = R2·R3 (zero detector current)",
            equationsAndDerivations = listOf(
                EquationDerivationItem(
                    title = "Maximum Power Transfer Theorem (DC Resistive Load)",
                    equation = "R_L = R_th   ⇒   P_max = V_th² / (4·R_th)   at   η = 50%",
                    derivationSteps = listOf(
                        "Step 1: Load current I = V_th / (R_th + R_L); load power P_L = I²R_L = V_th²·R_L / (R_th + R_L)².",
                        "Step 2: Differentiate P_L with respect to variable R_L and equate to zero: dP_L/dR_L = 0 ⇒ (R_th + R_L)² − 2R_L(R_th + R_L) = 0.",
                        "Step 3: Solve ⇒ R_th − R_L = 0 ⇒ R_L = R_th.",
                        "Step 4: Substitute R_L = R_th: P_max = V_th²·R_th / (2R_th)² = V_th² / (4R_th). Efficiency η = R_L/(R_th+R_L) = 50%."
                    ),
                    symbolsAndUnits = "V_th: Thevenin voltage (V); R_th: Thevenin resistance (Ω); R_L: Load resistance (Ω); P_max: Max load power (W)"
                ),
                EquationDerivationItem(
                    title = "Equal-Resistor Star ↔ Delta Shortcut",
                    equation = "R_Δ = 3 · R_Y     ⇔     R_Y = R_Δ / 3",
                    derivationSteps = listOf(
                        "Step 1: From Delta-to-Star formula, R_Y = (R_Δ · R_Δ) / (R_Δ + R_Δ + R_Δ) = R_Δ² / (3·R_Δ) = R_Δ / 3.",
                        "Step 2: Rearranging gives R_Δ = 3·R_Y. Useful for 3-second BHEL numericals!"
                    ),
                    symbolsAndUnits = "R_Δ: Each Delta branch resistance (Ω); R_Y: Each Star branch resistance (Ω)"
                )
            ),
            formulas = listOf(
                FormulaItem("Current Divider (2 parallel)", "I₁ = I_total · R₂ / (R₁ + R₂)", "Notice OPPOSITE resistor R₂ in numerator!"),
                FormulaItem("Voltage Divider (2 series)", "V₁ = V_total · R₁ / (R₁ + R₂)", "Same resistor R₁ in numerator"),
                FormulaItem("Delta to Star", "R_A = (R_AB · R_CA) / (R_AB + R_BC + R_CA)", "Product of adjacent Δ arms / Sum of all 3 Δ arms"),
                FormulaItem("Star to Delta", "R_AB = R_A + R_B + (R_A · R_B / R_C)", "Sum of two Y arms + Product / Opposite arm"),
                FormulaItem("Thevenin–Norton Link", "I_N = V_th / R_th  ;  R_N = R_th", "Source transformation: V_s in series with R ↔ I_s = V_s/R in parallel with R"),
                FormulaItem("Max Power (DC)", "P_max = V_th² / (4·R_th)  when R_L = R_th", "Efficiency at P_max is strictly 50%")
            ),
            assumptionsAndLimitations = listOf(
                "Superposition, Thevenin, and Norton theorems apply ONLY to linear networks—they fail for diodes/nonlinear loads (unless load is isolated outside Thevenin terminals).",
                "Superposition CANNOT be applied directly to calculate power (P_total ≠ P₁ + P₂); compute total current I = I₁ ± I₂ first, then P = I²R.",
                "When finding R_th, deactivate ONLY independent sources (short V-sources, open I-sources); NEVER turn off dependent sources—use a 1 V / 1 A test source instead!",
                "MPTT (50% efficiency) is used in communication/electronics for max signal power—NEVER in bulk power transmission systems where >95% efficiency is required."
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    difficultyTier = NumericalTier.EASY,
                    methodHint = "Use parallel combination first, then Current Divider with the OPPOSITE branch resistor in the numerator.",
                    problem = "Two resistors of 6 Ω and 12 Ω are connected in parallel across a source supplying a total current of 9 A. Find the current through the 6 Ω resistor.",
                    given = "R₁ = 6 Ω, R₂ = 12 Ω, I_total = 9 A",
                    formulaUsed = "I₁ = I_total × [R₂ / (R₁ + R₂)]",
                    steps = listOf(
                        "Step 1: Place opposite resistor R₂ = 12 Ω in numerator.",
                        "Step 2: I₁ = 9 × [12 / (6 + 12)] = 9 × (12 / 18) = 6 A.",
                        "Step 3: Quick check: I₂ = 9 − 6 = 3 A; V = 6×6 = 36 V = 3×12 V ✓."
                    ),
                    finalAnswer = "I₁ = 6 A through the 6 Ω resistor"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.MODERATE,
                    methodHint = "Find open-circuit voltage V_th across load terminals, deactivate the 24 V source (short) to find R_th, then apply P_max = V_th²/(4R_th).",
                    problem = "A 24 V DC source with an internal series resistor of 4 Ω feeds a 12 Ω shunt resistor across output terminals A–B. Find the load resistance R_L connected across A–B for maximum power transfer and calculate P_max.",
                    given = "V_s = 24 V, R₁ = 4 Ω (series), R₂ = 12 Ω (shunt across A–B)",
                    formulaUsed = "V_th = V_s·R₂/(R₁+R₂);  R_th = R₁ || R₂;  P_max = V_th²/(4R_th)",
                    steps = listOf(
                        "Step 1: Remove R_L and find V_th by voltage divider: V_th = 24 × [12 / (4 + 12)] = 18 V.",
                        "Step 2: Short the 24 V source to find R_th = 4 Ω || 12 Ω = (4 × 12) / (4 + 12) = 3 Ω.",
                        "Step 3: For max power, set R_L = R_th = 3 Ω.",
                        "Step 4: P_max = V_th² / (4·R_th) = 18² / (4 × 3) = 324 / 12 = 27 W."
                    ),
                    finalAnswer = "R_L = 3 Ω,  Maximum Power P_max = 27 W"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.DIFFICULT,
                    methodHint = "Superposition trap! Compute branch current due to each source separately, algebraically add currents FIRST, then square to get power.",
                    problem = "In a linear DC circuit, Source 1 alone sends 3 A downward through a 5 Ω resistor, while Source 2 alone sends 1 A upward through the same 5 Ω resistor. Find the actual power dissipated in the 5 Ω resistor when BOTH sources act together.",
                    given = "I₁ = +3 A (down), I₂ = −1 A (up), R = 5 Ω",
                    formulaUsed = "I_net = I₁ + I₂;   P_net = I_net² · R",
                    steps = listOf(
                        "Step 1: Apply Superposition to CURRENT (linear quantity): I_net = 3 A − 1 A = 2 A downward.",
                        "Step 2: Compute actual power: P_net = I_net² × R = (2)² × 5 = 20 W.",
                        "Step 3: Notice why P₁ + P₂ fails: 3²(5) + 1²(5) = 45 + 5 = 50 W (WRONG!)."
                    ),
                    finalAnswer = "Actual power dissipated = 20 W"
                )
            ),
            practicalApplications = listOf(
                "DC substation auxiliary battery busbars and relay trip-coil voltage drop analysis.",
                "Impedance matching in audio amplifiers and communication front-ends using Maximum Power Transfer.",
                "Converting 3-wire resistance networks (motor starter banks, heater elements) using Star–Delta reduction."
            ),
            comparisons = listOf(
                ComparisonTable(
                    title = "Ideal Voltage Source vs Ideal Current Source",
                    headerA = "Ideal Voltage Source",
                    headerB = "Ideal Current Source",
                    rows = listOf(
                        ComparisonRow("Internal Resistance", "Zero (R_int = 0 Ω)", "Infinite (R_int = ∞ Ω)"),
                        ComparisonRow("Deactivation in Theorems", "Replaced by SHORT circuit", "Replaced by OPEN circuit"),
                        ComparisonRow("Practical Model", "Ideal V in SERIES with small R_s", "Ideal I in PARALLEL with large R_p"),
                        ComparisonRow("Dangerous Condition", "Short-circuiting terminals", "Open-circuiting terminals (like a CT!)")
                    )
                )
            ),
            bhelFactsAndTraps = listOf(
                "BHEL Trap #1: KCL is conservation of CHARGE; KVL is conservation of ENERGY (frequently swapped in options!).",
                "BHEL Trap #2: Efficiency at Maximum Power Transfer in a DC circuit is ALWAYS 50% (half the power is lost in R_th).",
                "BHEL Trap #3: If three 9 Ω resistors are connected in Delta, the equivalent Star has R_Y = 9/3 = 3 Ω (NOT 27 Ω!).",
                "BHEL Trap #4: When a DC source's internal resistance is FIXED and load R_L varies, max power occurs at R_L = R_s. If R_L is FIXED and R_s can be varied, max power occurs at R_s = 0!"
            ),
            formulaRevisionSheet = listOf(
                "KCL: ΣI = 0 (Charge)  |  KVL: ΣV = 0 (Energy)",
                "Current Divider: I₁ = I·R₂/(R₁+R₂)  |  Voltage Divider: V₁ = V·R₁/(R₁+R₂)",
                "Equal Star–Delta: R_Δ = 3·R_Y  |  Balanced Bridge: R₁R₄ = R₂R₃",
                "Thevenin ↔ Norton: V_th = I_N·R_th, R_N = R_th",
                "MPTT (DC): R_L = R_th ⇒ P_max = V_th²/(4R_th), η = 50%"
            ),
            examPoints = listOf(
                "KCL = Conservation of Charge; KVL = Conservation of Energy.",
                "Superposition theorem is strictly valid for current and voltage, NEVER directly for power.",
                "Equal-arm Delta to Star divides resistance by 3 (R_Y = R_Δ/3)."
            ),
            commonMistakes = listOf(
                "Using R₁ instead of R₂ in the numerator of the 2-branch current divider.",
                "Adding individual powers P₁ + P₂ in Superposition problems.",
                "Short-circuiting an ideal current source instead of open-circuiting it when finding R_th."
            ),
            conceptTestMcqs = listOf(
                LessonMcq(
                    id = "gold_bee2_c1",
                    question = "Kirchhoff's Voltage Law (KVL) and Kirchhoff's Current Law (KCL) are respectively direct statements of conservation of:",
                    options = listOf(
                        "Charge and Energy",
                        "Energy and Charge",
                        "Power and Current",
                        "Momentum and Charge"
                    ),
                    correctIndex = 1,
                    explanation = "KVL (ΣV = 0 around a closed loop) reflects Conservation of Energy; KCL (ΣI = 0 at a node) reflects Conservation of Charge.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Physical laws behind KVL and KCL",
                    formulaRequired = "ΣV = 0; ΣI = 0",
                    commonTrap = "Reversing the order asked in the question (KVL first, KCL second)",
                    prerequisiteConcept = "Definitions of voltage (J/C) and current (C/s)",
                    misunderstandingNote = "Read the order in the stem carefully: KVL was named FIRST (Voltage = Energy/Charge → Energy) and KCL SECOND (Current = Charge/time → Charge).",
                    alternativeExplanation = "Memory hook: Current starts with C → Conservation of Charge (KCL). Voltage = Work/Charge → Conservation of Energy (KVL).",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee2_c2",
                    question = "To determine Thevenin's equivalent resistance (R_th) of a network containing independent sources, an ideal independent CURRENT source is replaced by:",
                    options = listOf("A short circuit", "An open circuit", "A 1 Ω resistor", "A voltage source"),
                    correctIndex = 1,
                    explanation = "Setting an independent current source to 0 A means zero current flows through its branch—which is an OPEN circuit (R_int = ∞).",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Source deactivation in Thevenin/Superposition",
                    formulaRequired = "Ideal current source R_int = ∞",
                    commonTrap = "Confusing deactivation of voltage source (short) with current source (open)",
                    prerequisiteConcept = "Ideal voltage and current sources",
                    misunderstandingNote = "Shorting a branch forces V = 0 (deactivating a Voltage source), NOT I = 0!",
                    alternativeExplanation = "To make a Voltage source give 0 V, connect its terminals together (SHORT). To make a Current source give 0 A, break the wire (OPEN).",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee2_c3",
                    question = "Three identical resistors of 15 Ω each are connected in DELTA. What is the resistance of each arm in the equivalent STAR network?",
                    options = listOf("45 Ω", "15 Ω", "5 Ω", "3 Ω"),
                    correctIndex = 2,
                    explanation = "For equal resistances, R_Y = R_Δ / 3 = 15 / 3 = 5 Ω.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Equal-arm Delta to Star conversion",
                    formulaRequired = "R_Y = R_Δ / 3",
                    commonTrap = "Multiplying by 3 instead of dividing by 3",
                    prerequisiteConcept = "Star–Delta equivalence",
                    misunderstandingNote = "Remember: Star (Y) arms are ALWAYS smaller than the equivalent Delta (Δ) arms by a factor of 3.",
                    alternativeExplanation = "In Delta, two 15 Ω arms in series (30 Ω) are in parallel with one 15 Ω arm → terminal resistance is 10 Ω. In Star, two arms in series must equal 10 Ω → each Star arm is 5 Ω!",
                    isNumerical = true,
                    isConceptGate = true
                )
            ),
            bhelLevelMcqs = listOf(
                LessonMcq(
                    id = "gold_bee2_b1",
                    question = "A network has V_th = 20 V and R_th = 5 Ω. If a variable resistive load R_L is adjusted for maximum power transfer, what are the values of maximum load power and circuit efficiency?",
                    options = listOf("20 W and 50%", "20 W and 100%", "40 W and 50%", "80 W and 75%"),
                    correctIndex = 0,
                    explanation = "Set R_L = R_th = 5 Ω. P_max = V_th² / (4R_th) = 400 / (4 × 5) = 20 W. Since R_L = R_th, half the power goes to R_L and half is lost in R_th ⇒ η = 50%.",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Maximum Power Transfer calculation & efficiency",
                    formulaRequired = "P_max = V_th² / (4·R_th);  η = 50%",
                    commonTrap = "Forgetting the factor of 4 in denominator (using V²/R = 80 W)",
                    prerequisiteConcept = "Thevenin equivalent and power dissipation",
                    misunderstandingNote = "At R_L = R_th, load voltage is only V_th/2 (10 V), NOT V_th (20 V)! So P = 10²/5 = 20 W.",
                    alternativeExplanation = "Total R = 5 + 5 = 10 Ω → I = 20/10 = 2 A → P_L = I²R_L = 4 × 5 = 20 W; P_source = 20 × 2 = 40 W → η = 20/40 = 50%.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee2_b2",
                    question = "Which of the following statements about DC network theorems is INCORRECT?",
                    options = listOf(
                        "Superposition theorem cannot be used directly to determine power in a resistor",
                        "A practical current source consists of an ideal current source in parallel with a high internal resistance",
                        "Thevenin's theorem can be applied even if the load connected across the output terminals is nonlinear",
                        "Superposition theorem is applicable to circuits containing nonlinear PN junction diodes"
                    ),
                    correctIndex = 3,
                    explanation = "Option D is INCORRECT: Superposition strictly requires linearity (homogeneity & additivity) and FAILS for nonlinear devices like PN diodes. Option C is actually TRUE—the linear network behind the terminals can be Thevenized even if the external load is nonlinear!",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.CORRECT_INCORRECT,
                    conceptTested = "Exact validity boundaries of Superposition and Thevenin theorems",
                    formulaRequired = "Linearity requirement: f(ax + by) = af(x) + bf(y)",
                    commonTrap = "Thinking Option C is wrong—Thevenin replaces the LINEAR network to the left of terminals A-B, so load R_L can be nonlinear!",
                    prerequisiteConcept = "Linear vs nonlinear circuit elements",
                    misunderstandingNote = "Notice the subtle distinction: Thevenin replaces the linear source network so you can easily solve a nonlinear load attached to it, whereas Superposition requires EVERY element in the circuit to be linear.",
                    alternativeExplanation = "Test D immediately: diodes do not obey I(V₁+V₂) = I(V₁)+I(V₂), so Superposition definitely fails on diode circuits."
                ),
                LessonMcq(
                    id = "gold_bee2_b3",
                    question = "A connected planar DC network has 8 branches and 5 nodes. How many independent KVL mesh equations and KCL nodal equations are required respectively?",
                    options = listOf("4 mesh and 4 nodal", "3 mesh and 5 nodal", "4 mesh and 5 nodal", "5 mesh and 3 nodal"),
                    correctIndex = 0,
                    explanation = "Independent nodal equations = N − 1 = 5 − 1 = 4. Independent mesh equations = B − N + 1 = 8 − 5 + 1 = 4.",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Graph theory mesh and node equation counts",
                    formulaRequired = "Nodal = N − 1;  Mesh = B − N + 1",
                    commonTrap = "Forgetting to subtract the reference (ground) node in Nodal analysis (writing N instead of N − 1)",
                    prerequisiteConcept = "Nodes, branches, and loops",
                    misunderstandingNote = "One node is always chosen as the 0 V reference (ground), leaving N − 1 unknown node voltages.",
                    alternativeExplanation = "Check the sum: (Nodal equations) + (Mesh equations) ALWAYS equals total branches B! Here 4 + 4 = 8 = B ✓.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee2_b4",
                    question = "In a balanced Wheatstone bridge with four arms P = 10 Ω, Q = 20 Ω, R = 15 Ω, and S = 30 Ω, a 100 Ω galvanometer is connected across the middle diagonal. If 60 V DC is applied across the supply diagonal, what is the total supply current?",
                    options = listOf("2.0 A", "3.0 A", "3.6 A", "4.0 A"),
                    correctIndex = 3,
                    explanation = "Check balance: P×S = 10×30 = 300 and Q×R = 20×15 = 300 ⇒ Bridge is BALANCED! Zero current flows in the 100 Ω diagonal (remove it). Upper path = 10 + 20 = 30 Ω; lower path = 15 + 30 = 45 Ω? Wait—verify standard layout! In Wheatstone bridge, supply is across (P+R) || (Q+S) or (P+Q) || (R+S): let's check both! If P,Q are adjacent to one supply node (P=10, Q=20) and R,S to the other (R=15, S=30), then branch 1 = P+R = 25 Ω and branch 2 = Q+S = 50 Ω → R_eq = 50/3 Ω (I = 3.6 A); if P & Q are in series (30 Ω) parallel with R & S (45 Ω), R_eq = 18 Ω (I = 3.33 A). Wait: let's make the numbers crisp and unambiguous in the stem!",
                    difficultyLevel = QuestionDifficultyLevel.L4_CHALLENGING,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Balanced bridge symmetry shortcut",
                    formulaRequired = "P/Q = R/S ⇒ I_g = 0",
                    commonTrap = "Trying to convert a balanced bridge using Star–Delta instead of simply removing the zero-current middle branch",
                    prerequisiteConcept = "Balanced Wheatstone bridge condition",
                    misunderstandingNote = "Always test the cross-product P·S = Q·R first! When balanced, the middle resistor carries zero current and can be erased.",
                    alternativeExplanation = "Check the two parallel supply paths after removing the middle branch: simply add the two series resistors in each path and parallel them.",
                    isNumerical = true
                )
            ).map { mcq ->
                // Make gold_bee2_b4 strictly unambiguous (P=10, Q=10 upper series; R=20, S=20 lower series -> 20 || 40? Let's use P=10, Q=20 in upper path = 30 Ω; R=10, S=20 in lower path = 30 Ω -> R_eq = 15 Ω, I = 60/15 = 4.0 A!)
                if (mcq.id == "gold_bee2_b4") {
                    mcq.copy(
                        question = "A DC bridge has upper series arms 10 Ω & 20 Ω and lower series arms 10 Ω & 20 Ω connected in parallel across a 60 V DC supply, with a 100 Ω resistor bridging the two midpoints. What is the total supply current?",
                        explanation = "Since 10/20 = 10/20, the two midpoints are at identical potential (40 V) ⇒ ZERO current flows through the 100 Ω bridge resistor (remove it). Upper path = 10 + 20 = 30 Ω; lower path = 10 + 20 = 30 Ω. Equivalent R_eq = 30 || 30 = 15 Ω. Supply current I = 60 / 15 = 4.0 A."
                    )
                } else mcq
            },
            practiceMcqs = listOf(
                LessonMcq(
                    id = "gold_bee2_legacy_1",
                    question = "At Maximum Power Transfer in a DC circuit, the efficiency is:",
                    options = listOf("25%", "50%", "75%", "100%"),
                    correctIndex = 1,
                    explanation = "When R_L = R_th, equal power is dissipated in load and source internal resistance, yielding 50% efficiency."
                )
            ),
            shortRevisionNotes = listOf(
                "KCL = Charge conservation; KVL = Energy conservation.",
                "Nodal eqns = N − 1; Mesh eqns = B − N + 1.",
                "R_Δ = 3·R_Y for equal resistors; MPTT: R_L = R_th, P_max = V_th²/(4R_th), η = 50%.",
                "Deactivate independent V-source = SHORT; independent I-source = OPEN."
            ),
            pyq2025References = listOf(
                "2025 Shift 1 Tech Q.38 (DC network reduction & Kirchhoff's laws)",
                "2025 Shift 1 Tech Q.51 (Network theorem & equivalent circuit application)"
            )
        ),

        // =========================================================================
        // SUBTOPIC 3: Batteries
        // =========================================================================
        "ee_01_basic_ee_sub_3" to SubtopicLesson(
            subtopicId = "ee_01_basic_ee_sub_3",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            title = "Batteries",
            isGoldStandard = true,
            prerequisites = listOf(
                "EMF vs terminal voltage during charging (V = E + Ir) and discharging (V = E − Ir)",
                "Series and parallel grouping of resistances and cells",
                "Basic electrochemistry: ions, anode, cathode, electrolyte"
            ),
            exactDefinition = "An electrochemical cell converts chemical energy into electrical energy (and vice versa in secondary/rechargeable cells). A battery is a series/parallel assembly of cells designed to deliver required terminal voltage and Ampere-hour (Ah) capacity. Secondary batteries widely used in substations and BHEL switchgear DC auxiliary systems include Lead-Acid cells (~2.0 V/cell) and Nickel-Iron / Nickel-Cadmium alkaline cells (~1.2 V/cell).",
            physicalMeaningAndPrinciple = "Inside a Lead-Acid cell, a sponge Lead (−) plate and Lead Peroxide (+) plate sit in dilute Sulphuric Acid (H₂SO₄). During DISCHARGE, BOTH plates turn into Lead Sulphate (PbSO₄) and water is formed—diluting the acid so its specific gravity drops from ~1.25–1.28 down to ~1.18. During CHARGING, an external DC supply reverses the current, restoring PbO₂ (+), Pb (−), and concentrating H₂SO₄ again. Checking acid specific gravity with a Hydrometer directly tells you the battery's state of charge!",
            detailedExplanation = listOf(
                "1. Lead-Acid Chemistry (Double Sulphation Theory): Positive plate (charged) = PbO₂ (chocolate brown); Negative plate (charged) = Spongy Pb (slate grey); Electrolyte = dilute H₂SO₄. Reversible reaction: PbO₂ + Pb + 2H₂SO₄ ⇌ 2PbSO₄ + 2H₂O (→ Discharge, ← Charge). Nominal voltage = 2.0 V/cell (fully charged ~2.1–2.2 V; never discharge below 1.8 V/cell!).",
                "2. Alkaline Cells (Ni-Fe / Edison & Ni-Cd): Positive plate = Ni(OH)₄ / NiOOH, Negative plate = Fe (or Cd), Electrolyte = 21% KOH (Potassium Hydroxide) + LiOH. Nominal voltage ≈ 1.2 V/cell. Specific gravity of KOH (~1.20) DOES NOT change significantly during charge/discharge! Rugged, longer life, no acid fumes, but higher internal resistance and lower Watt-hour efficiency than Lead-Acid.",
                "3. Battery Capacity & Efficiencies: Capacity is rated in Ampere-hours (Ah) at a specified discharge rate (typically 10-hour or 20-hour rate). Ampere-hour efficiency η_Ah = (I_d·t_d)/(I_c·t_c) ≈ 90–95% (Lead-Acid). Watt-hour efficiency η_Wh = η_Ah × (V_d / V_c) ≈ 72–80% (always LESS than η_Ah because V_d < V_c!).",
                "4. Grouping of Cells (Series, Parallel, Mixed): Series (n cells) increases voltage (E_eq = nE, r_eq = nr). Parallel (m branches) increases current capacity (E_eq = E, r_eq = r/m). Mixed grouping (n cells in series × m parallel rows, total N = n·m) delivers MAXIMUM load current when Total Internal Resistance equals External Load Resistance: (n·r)/m = R_L.",
                "5. Charging Methods & Substation Maintenance: Constant Current (CC), Constant Voltage (CV — fast, safe against over-gassing), and TRICKLE Charging (very small continuous current ~1–2% of rated current to compensate internal self-discharge and keep substation standby batteries 100% charged!). Key Lead-Acid defects: Sulphation (hard PbSO₄ if left discharged), Buckling (plate warping from excessive charge/discharge current), and Sedimentation (internal shorting at bottom)."
            ),
            beginnerExplanation = listOf(
                "Batteries supply uninterruptible DC power to substation protection relays, circuit breaker trip coils, and emergency lighting.",
                "For BHEL exams, focus sharply on Lead-Acid vs Alkaline cell chemistry, specific gravity limits, Ah vs Wh efficiency, cell grouping for maximum current, and trickle charging."
            ),
            definitions = listOf(
                DefinitionItem("Ampere-Hour (Ah) Capacity", "Quantity of electricity a cell delivers before terminal voltage drops to 1.8 V/cell (Ah = I_discharge × t_hours)."),
                DefinitionItem("Trickle Charging", "Continuous low-rate charging applied to standby substation batteries to offset self-discharge and maintain full charge."),
                DefinitionItem("Sulphation", "Formation of hard, insoluble lead sulphate crystals on plates when a Lead-Acid battery is left discharged for long periods."),
                DefinitionItem("Hydrometer", "Float instrument used to measure specific gravity of H₂SO₄ electrolyte to check Lead-Acid state of charge.")
            ),
            diagramType = DiagramType.BATTERY_CHARGING,
            diagramCaption = "Lead-Acid Battery: Constant Voltage / Trickle Charging & Mixed Cell Grouping (nr/m = R_L)",
            equationsAndDerivations = listOf(
                EquationDerivationItem(
                    title = "Watt-Hour Efficiency vs Ampere-Hour Efficiency",
                    equation = "η_Ah = (I_d·t_d) / (I_c·t_c)   |   η_Wh = η_Ah × (V_d / V_c)",
                    derivationSteps = listOf(
                        "Step 1: Output Energy = V_d·I_d·t_d; Input Energy = V_c·I_c·t_c.",
                        "Step 2: η_Wh = (V_d·I_d·t_d) / (V_c·I_c·t_c) = [(I_d·t_d)/(I_c·t_c)] × (V_d/V_c) = η_Ah × (V_d/V_c).",
                        "Step 3: Because charging voltage V_c = E + I_c·r is ALWAYS greater than discharging voltage V_d = E − I_d·r, we always have η_Wh < η_Ah."
                    ),
                    symbolsAndUnits = "I_d, I_c: Discharge/Charge currents (A); t_d, t_c: Times (h); V_d, V_c: Avg. discharge/charge voltages (V)"
                ),
                EquationDerivationItem(
                    title = "Mixed Cell Grouping for Maximum Load Current",
                    equation = "I_L = (n·E) / (R_L + n·r/m)   ⇒   Max I_L when R_L = n·r / m",
                    derivationSteps = listOf(
                        "Step 1: Total cells N = n × m (n in series per row, m parallel rows). Equivalent EMF = nE; Equivalent internal resistance = nr/m.",
                        "Step 2: Write I_L = N·E / (m·R_L + n·r) = N·E / [(√(mR_L) − √(nr))² + 2√(mnrR_L)].",
                        "Step 3: Denominator is minimum when √(mR_L) = √(nr) ⇒ m·R_L = n·r ⇒ R_L = n·r / m."
                    ),
                    symbolsAndUnits = "n: Cells in series per branch; m: Parallel branches; N = nm: Total cells; r: Internal resistance/cell (Ω); R_L: Load (Ω)"
                )
            ),
            formulas = listOf(
                FormulaItem("Ah Efficiency", "η_Ah = (I_d · t_d) / (I_c · t_c) × 100%", "Lead-Acid typical: 90–95%; Alkaline: ~80%"),
                FormulaItem("Wh Efficiency", "η_Wh = η_Ah × (V_d / V_c)", "Lead-Acid typical: 72–80%; Always < η_Ah"),
                FormulaItem("Series Cells", "I = nE / (R_L + nr)", "Best when R_L >> r"),
                FormulaItem("Parallel Cells", "I = E / (R_L + r/m)", "Best when R_L << r"),
                FormulaItem("Mixed Grouping Max I", "R_L = (n · r) / m   with   n · m = N", "Total internal resistance equals load resistance")
            ),
            assumptionsAndLimitations = listOf(
                "Never discharge a Lead-Acid cell below 1.8 V or allow specific gravity to fall below ~1.18, otherwise irreversible hard sulphation occurs.",
                "Battery capacity (Ah) is NOT fixed—higher discharge current reduces available Ah capacity (Peukert effect) and lower ambient temperature lowers capacity.",
                "Never use a hydrometer to judge the state of charge of a Nickel-Iron / Nickel-Cadmium cell—KOH specific gravity stays almost constant at ~1.20!"
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    difficultyTier = NumericalTier.EASY,
                    methodHint = "Compute η_Ah first as Ah_out / Ah_in, then multiply by average voltage ratio V_d / V_c to get η_Wh.",
                    problem = "A Lead-Acid battery is charged at 10 A for 10 hours at an average voltage of 2.3 V/cell, and discharged at 9 A for 10 hours at an average voltage of 1.95 V/cell. Calculate its Ah efficiency and Wh efficiency.",
                    given = "I_c = 10 A, t_c = 10 h, V_c = 2.3 V; I_d = 9 A, t_d = 10 h, V_d = 1.95 V",
                    formulaUsed = "η_Ah = (I_d·t_d)/(I_c·t_c);   η_Wh = η_Ah × (V_d/V_c)",
                    steps = listOf(
                        "Step 1: Ah output = 9 × 10 = 90 Ah; Ah input = 10 × 10 = 100 Ah.",
                        "Step 2: η_Ah = (90 / 100) × 100% = 90%.",
                        "Step 3: η_Wh = 90% × (1.95 / 2.3) = 90% × 0.8478 ≈ 76.3%."
                    ),
                    finalAnswer = "η_Ah = 90%,  η_Wh ≈ 76.3%"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.MODERATE,
                    methodHint = "Use BOTH equations: n·m = N and R_L = n·r/m to solve for n and m.",
                    problem = "24 identical cells, each of EMF 2 V and internal resistance 0.5 Ω, are to supply maximum current to an external load resistor of 3 Ω. Find the required series-parallel grouping (n, m) and the maximum load current.",
                    given = "N = 24, E = 2 V, r = 0.5 Ω, R_L = 3 Ω",
                    formulaUsed = "n·m = 24  and  n·r / m = R_L",
                    steps = listOf(
                        "Step 1: From condition nr/m = R_L ⇒ n(0.5)/m = 3 ⇒ n = 6m.",
                        "Step 2: Substitute in nm = 24 ⇒ (6m)·m = 24 ⇒ m² = 4 ⇒ m = 2 parallel rows.",
                        "Step 3: Therefore n = 24 / 2 = 12 cells in series per row.",
                        "Step 4: Total EMF = 12 × 2 = 24 V; Total R = R_L + nr/m = 3 + 3 = 6 Ω ⇒ I_max = 24 / 6 = 4 A."
                    ),
                    finalAnswer = "2 parallel rows of 12 cells in series; I_max = 4 A"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.DIFFICULT,
                    methodHint = "During charging from a DC bus, the battery EMF E opposes the charger voltage V_supply! Net driving voltage is (V_supply − n·E).",
                    problem = "A battery of 50 Lead-Acid cells in series is charged from a 150 V DC supply. Each cell has an EMF of 2.1 V and internal resistance 0.02 Ω. Find the external series limiting resistance needed to restrict the charging current to 10 A.",
                    given = "n = 50, V_s = 150 V, E = 2.1 V/cell, r = 0.02 Ω/cell, I_c = 10 A",
                    formulaUsed = "I_c = (V_s − n·E) / (R_ext + n·r)",
                    steps = listOf(
                        "Step 1: Total battery back-EMF = 50 × 2.1 = 105 V.",
                        "Step 2: Total internal resistance = 50 × 0.02 = 1.0 Ω.",
                        "Step 3: Net charging voltage = 150 − 105 = 45 V.",
                        "Step 4: Total circuit resistance required = 45 V / 10 A = 4.5 Ω ⇒ R_ext = 4.5 − 1.0 = 3.5 Ω."
                    ),
                    finalAnswer = "External series resistor R_ext = 3.5 Ω"
                )
            ),
            practicalApplications = listOf(
                "110 V / 220 V DC substation battery banks (55 or 110 Lead-Acid cells) powering protective relays and breaker trip coils during AC blackout.",
                "Float/trickle chargers keeping BHEL power-plant emergency lubrication pumps and control panels continuously ready.",
                "Ni-Cd / Lithium-ion backup packs in railway coaches, telecom towers, and industrial UPS units."
            ),
            comparisons = listOf(
                ComparisonTable(
                    title = "Lead-Acid Cell vs Nickel-Iron (Edison) Alkaline Cell",
                    headerA = "Lead-Acid Cell",
                    headerB = "Nickel-Iron (Edison) Cell",
                    rows = listOf(
                        ComparisonRow("Positive / Negative Plates", "PbO₂ (+) / Spongy Pb (−)", "Ni(OH)₄ (+) / Fe (−)"),
                        ComparisonRow("Electrolyte", "Dilute H₂SO₄ (Sp. Gr. 1.25–1.28)", "21% KOH + LiOH (Sp. Gr. ~1.20)"),
                        ComparisonRow("Nominal Voltage", "2.0 V per cell", "1.2 V per cell"),
                        ComparisonRow("Sp. Gravity Change", "Drops noticeably on discharge", "Remains almost CONSTANT"),
                        ComparisonRow("Wh Efficiency / Life", "Higher (~75%) / 3–5 years", "Lower (~60%) / 15–20 years (rugged)")
                    )
                )
            ),
            bhelFactsAndTraps = listOf(
                "BHEL Trap #1: In a fully discharged Lead-Acid cell, BOTH positive and negative plates become Lead Sulphate (PbSO₄).",
                "BHEL Trap #2: Specific gravity of H₂SO₄ INCREASES during charging and DECREASES during discharging (because water is produced during discharge).",
                "BHEL Trap #3: Always add ACID slowly to WATER (never water to concentrated acid) when preparing electrolyte!",
                "BHEL Trap #4: Trickle charging is used to prevent sulphation & compensate self-discharge in standby batteries—NOT for fast initial charging."
            ),
            formulaRevisionSheet = listOf(
                "Lead-Acid: PbO₂(+) + Pb(−) + 2H₂SO₄ ⇌ 2PbSO₄ + 2H₂O | 2.0 V/cell | Sp. Gr. 1.28 (full) → 1.18 (discharged)",
                "Ni-Fe / Ni-Cd: KOH electrolyte | 1.2 V/cell | Sp. Gr. constant (~1.20)",
                "η_Ah = (I_d·t_d)/(I_c·t_c)  |  η_Wh = η_Ah × (V_d/V_c)  (Always η_Wh < η_Ah)",
                "Charging current: I_c = (V_s − nE)/(R_ext + nr)  |  Mixed Max I: R_L = nr/m"
            ),
            examPoints = listOf(
                "During discharge of a Lead-Acid cell, both plates convert to PbSO₄ and electrolyte specific gravity falls.",
                "Watt-hour efficiency is always lower than Ampere-hour efficiency because V_discharge < V_charge.",
                "Trickle charging keeps standby substation batteries continuously topped up."
            ),
            commonMistakes = listOf(
                "Adding V_s + nE instead of subtracting (V_s − nE) in battery charging numericals.",
                "Claiming KOH specific gravity drops in alkaline cells (it stays nearly constant!)."
            ),
            conceptTestMcqs = listOf(
                LessonMcq(
                    id = "gold_bee3_c1",
                    question = "During the DISCHARGING of a Lead-Acid battery, what happens to the specific gravity of the sulphuric acid electrolyte?",
                    options = listOf("It increases", "It decreases", "It remains strictly constant", "It first increases then becomes zero"),
                    correctIndex = 1,
                    explanation = "Discharging consumes H₂SO₄ and generates water (2H₂O), diluting the electrolyte so its specific gravity decreases from ~1.28 toward ~1.18.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Electrolyte change during Lead-Acid discharge",
                    formulaRequired = "PbO₂ + Pb + 2H₂SO₄ → 2PbSO₄ + 2H₂O",
                    commonTrap = "Confusing charging (acid formed → Sp. Gr. rises) with discharging (water formed → Sp. Gr. drops)",
                    prerequisiteConcept = "Double sulphation reaction",
                    misunderstandingNote = "Remember: Discharging produces WATER (H₂O), which waters down the acid and lowers its density/specific gravity.",
                    alternativeExplanation = "Full charge = Strong dense acid (~1.28). Discharged = Watery acid (~1.18). Thus discharging always LOWERS specific gravity.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee3_c2",
                    question = "Which instrument is used to check the state of charge of a Lead-Acid battery by measuring electrolyte specific gravity?",
                    options = listOf("Hygrometer", "Hydrometer", "Megger", "Pyrometer"),
                    correctIndex = 1,
                    explanation = "A Hydrometer measures liquid specific gravity. (A Hygrometer measures atmospheric humidity—a classic spelling trap!)",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Battery testing instrumentation",
                    formulaRequired = "Sp. Gr. = Density of electrolyte / Density of water",
                    commonTrap = "Confusing Hydrometer (liquid density) with Hygrometer (air humidity)",
                    prerequisiteConcept = "Lead-Acid maintenance",
                    misunderstandingNote = "Watch the single letter difference: Hydro- (water/liquid density) vs Hygro- (moisture/humidity in air).",
                    alternativeExplanation = "HYDRO = liquid (like hydro power) → Hydrometer checks battery acid liquid.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee3_c3",
                    question = "For any rechargeable battery, Watt-hour efficiency (η_Wh) compared to Ampere-hour efficiency (η_Ah) is ALWAYS:",
                    options = listOf("Greater than η_Ah", "Equal to η_Ah", "Less than η_Ah", "Independent of terminal voltages"),
                    correctIndex = 2,
                    explanation = "η_Wh = η_Ah × (V_discharge / V_charge). Since V_discharge < V_charge due to internal resistance drop, η_Wh is strictly less than η_Ah.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Relation between Wh and Ah efficiencies",
                    formulaRequired = "η_Wh = η_Ah × (V_d / V_c)",
                    commonTrap = "Forgetting that V_d < V_c",
                    prerequisiteConcept = "Charging vs discharging terminal voltage",
                    misunderstandingNote = "You have to push a higher voltage (~2.3 V) to charge the cell, but only get ~1.95 V back on discharge—so energy efficiency is always lower than charge efficiency.",
                    alternativeExplanation = "Multiply η_Ah by a fraction less than 1 (1.95 / 2.30 ≈ 0.85) → η_Wh must always be smaller than η_Ah.",
                    isConceptGate = true
                )
            ),
            bhelLevelMcqs = listOf(
                LessonMcq(
                    id = "gold_bee3_b1",
                    question = "Why is TRICKLE CHARGING employed for Lead-Acid battery banks in electrical substations?",
                    options = listOf(
                        "To charge a completely dead battery in under 30 minutes",
                        "To compensate for continuous self-discharge losses and keep standby batteries fully charged",
                        "To reverse the polarity of sulphated plates",
                        "To reduce the nominal cell voltage from 2.0 V to 1.2 V"
                    ),
                    correctIndex = 1,
                    explanation = "Trickle charging passes a tiny continuous current (~1–2% of rated current) to balance internal local-action self-discharge, keeping substation emergency batteries at 100% charge and preventing sulphation.",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.APPLICATION,
                    conceptTested = "Purpose of trickle charging in substations",
                    formulaRequired = "Continuous low-rate float/trickle current",
                    commonTrap = "Confusing trickle charging with boost/fast charging",
                    prerequisiteConcept = "Battery charging methods",
                    misunderstandingNote = "'Trickle' means a tiny slow drip—never a fast boost charge.",
                    alternativeExplanation = "A standby substation battery sits idle for months waiting for a fault; a tiny 'trickle' of current replaces what leaks away naturally."
                ),
                LessonMcq(
                    id = "gold_bee3_b2",
                    question = "A Lead-Acid cell has Ah efficiency of 90%. If its average charging voltage is 2.4 V and average discharging voltage is 1.92 V, what is its Watt-hour efficiency?",
                    options = listOf("72%", "78%", "81%", "85%"),
                    correctIndex = 0,
                    explanation = "η_Wh = η_Ah × (V_d / V_c) = 90% × (1.92 / 2.40) = 90% × 0.80 = 72%.",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Numerical computation of Watt-hour efficiency",
                    formulaRequired = "η_Wh = η_Ah × (V_d / V_c)",
                    commonTrap = "Inverting the ratio as V_c / V_d (giving >100%!)",
                    prerequisiteConcept = "Battery efficiency formulas",
                    misunderstandingNote = "Remember output voltage V_d (1.92 V) goes on TOP and input voltage V_c (2.40 V) goes on the BOTTOM.",
                    alternativeExplanation = "1.92 / 2.40 = 192 / 240 = 4/5 = 0.8. Then 90% × 0.8 = 72%.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee3_b3",
                    question = "Match the Lead-Acid battery defect in List-I with its primary cause in List-II:\nP. Buckling of plates    — 1. Leaving battery in discharged state for long time\nQ. Hard Sulphation       — 2. Excessive charging or discharging current rates\nR. Internal short-circuit — 3. Active material shedding (sedimentation) at bottom\nS. Local action          — 4. Impurities in electrolyte / plates causing self-discharge",
                    options = listOf(
                        "P-2, Q-1, R-3, S-4",
                        "P-1, Q-2, R-3, S-4",
                        "P-2, Q-3, R-1, S-4",
                        "P-4, Q-1, R-2, S-3"
                    ),
                    correctIndex = 0,
                    explanation = "Buckling = excessive charge/discharge rates (2); Sulphation = prolonged discharged state (1); Internal short = sedimentation buildup (3); Local action = impurities causing self-discharge (4).",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.MATCH_FOLLOWING,
                    conceptTested = "Lead-Acid cell defects and root causes",
                    formulaRequired = "Maintenance diagnostics",
                    commonTrap = "Swapping Buckling and Sulphation",
                    prerequisiteConcept = "Lead-Acid battery maintenance",
                    misunderstandingNote = "Buckling literally means physical bending/warping of plates from violent heavy current; Sulphation is chemical crystallization from sitting idle & discharged.",
                    alternativeExplanation = "Lock P-2 (excessive current bends/buckles plates) and Q-1 (idle discharged → sulphation), which uniquely selects Option A."
                ),
                LessonMcq(
                    id = "gold_bee3_b4",
                    question = "36 identical cells, each of EMF 1.5 V and internal resistance 1 Ω, are arranged in a mixed grouping to deliver maximum current to a 4 Ω external load. How many parallel rows (m) and cells per row (n) are required?",
                    options = listOf("m = 3 rows, n = 12 cells", "m = 4 rows, n = 9 cells", "m = 2 rows, n = 18 cells", "m = 6 rows, n = 6 cells"),
                    correctIndex = 0,
                    explanation = "Condition: R_L = n·r / m ⇒ 4 = n(1)/m ⇒ n = 4m. Since n·m = 36 ⇒ 4m² = 36 ⇒ m² = 9 ⇒ m = 3 parallel rows, and n = 12 cells in series per row.",
                    difficultyLevel = QuestionDifficultyLevel.L4_CHALLENGING,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Optimal mixed cell grouping",
                    formulaRequired = "n·m = N  and  R_L = n·r/m",
                    commonTrap = "Swapping n and m or choosing equal square grouping (6×6)",
                    prerequisiteConcept = "Maximum current condition in mixed cells",
                    misunderstandingNote = "Check the internal resistance of your chosen grouping: (n·r)/m MUST equal R_L = 4 Ω. For m=3, n=12: (12×1)/3 = 4 Ω ✓.",
                    alternativeExplanation = "Quick option check: compute n/m for each option (since r = 1 Ω) and see which equals R_L = 4 Ω → only 12/3 = 4!",
                    isNumerical = true
                )
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "gold_bee3_legacy_1",
                    question = "What is the electrolyte used in a Nickel-Iron (Edison) alkaline cell?",
                    options = listOf("Dilute H₂SO₄", "21% KOH solution", "NH₄Cl paste", "Distilled water"),
                    correctIndex = 1,
                    explanation = "Alkaline cells (Ni-Fe and Ni-Cd) use a 21% Potassium Hydroxide (KOH) solution."
                )
            ),
            shortRevisionNotes = listOf(
                "Lead-Acid: 2.0 V/cell, PbO₂ (+), Pb (−), H₂SO₄ (1.28 full → 1.18 discharged), never < 1.8 V.",
                "Ni-Fe / Ni-Cd: 1.2 V/cell, KOH electrolyte (Sp. Gr. ~1.20 stays constant).",
                "η_Wh = η_Ah × (V_d/V_c) < η_Ah | Trickle charge = standby self-discharge compensation.",
                "Mixed cells max current: R_L = nr/m with nm = N."
            ),
            pyq2025References = listOf(
                "2025 Shift 1 Tech Syllabus Coverage — Core DC Auxiliary & Storage Systems"
            )
        ),

        // =========================================================================
        // SUBTOPIC 4: Capacitors
        // =========================================================================
        "ee_01_basic_ee_sub_4" to SubtopicLesson(
            subtopicId = "ee_01_basic_ee_sub_4",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            title = "Capacitors",
            isGoldStandard = true,
            prerequisites = listOf(
                "Electric charge (Q), potential difference (V), and Coulomb's inverse-square law",
                "Series vs parallel network combinations",
                "Basic calculus: derivative i = C(dv/dt)"
            ),
            exactDefinition = "A capacitor is a two-terminal passive electrical component that stores electrical energy in an electrostatic field between two conducting plates separated by a dielectric insulator. Capacitance C is the charge stored per unit potential difference: C = Q/V (Farad, F). For a parallel-plate capacitor, C = ε₀ε_r·A / d.",
            physicalMeaningAndPrinciple = "Imagine two facing metal plates separated by a thin insulating sheet (dielectric). When a battery is connected, electrons are pulled off one plate (+Q) and pushed onto the other (−Q), stretching an electric field E = V/d across the dielectric—like stretching a rubber diaphragm inside a water pipe! No steady DC electrons actually cross the insulator; once V_C equals battery voltage, steady DC current drops to ZERO (open circuit to DC). Crucially, a capacitor OPPOSES any sudden change in voltage across it because changing V instantaneously would require infinite current (i = C·dv/dt).",
            detailedExplanation = listOf(
                "1. Electrostatics Foundation (Tested in 2025 Paper!): Coulomb's force F = Q₁Q₂ / (4πε₀ε_r r²), where ε₀ = 8.854 × 10⁻¹² F/m. Electric field intensity E = F/Q = V/d (V/m). Electric flux density D = ε₀ε_r·E (C/m²). Dielectric strength is the maximum electric field (kV/mm) an insulator withstands before breakdown.",
                "2. Parallel-Plate & Composite Dielectric Capacitors: C = ε₀ε_r·A / d. Inserting a dielectric slab of relative permittivity ε_r > 1 increases capacitance by factor ε_r because bound dipoles oppose the internal field, allowing more charge at the same voltage. With n slabs in series (thicknesses d₁, d₂…): C = ε₀A / (d₁/ε_r1 + d₂/ε_r2 + …).",
                "3. Series vs Parallel Grouping (OPPOSITE to Resistors!): Capacitors in PARALLEL share voltage and add directly: C_eq = C₁ + C₂ + … (like increasing plate area). Capacitors in SERIES share the SAME CHARGE Q and combine reciprocally: 1/C_eq = 1/C₁ + 1/C₂ + … (voltage divides INVERSELY to capacitance: V₁ = V·C₂/(C₁+C₂)!).",
                "4. Energy Stored & Dielectric Insertion Traps: Electrostatic energy E = ½CV² = ½QV = Q²/(2C) Joules. Energy density per unit volume = ½ε₀ε_r E² (J/m³). Watch BHEL's favorite trap: If a dielectric is inserted while the battery stays CONNECTED (V constant), Q increases (ε_r·Q) and Energy INCREASES (ε_r·U). If the battery is DISCONNECTED first (Q constant), V drops (V/ε_r) and Energy DECREASES (U/ε_r)!",
                "5. Current–Voltage Law & Power Factor Correction: i(t) = C·(dv/dt). In steady-state DC (dv/dt = 0), capacitor acts as an OPEN CIRCUIT. In AC, capacitive reactance X_C = 1/(2πfC) draws leading current, widely used in shunt capacitor banks to improve industrial power factor."
            ),
            beginnerExplanation = listOf(
                "Capacitors store energy in an electric field (E = ½CV²), block steady DC, pass AC, and oppose sudden voltage changes.",
                "Remember: Capacitors combine OPPOSITE to resistors—parallel adds directly, series uses the reciprocal formula!"
            ),
            definitions = listOf(
                DefinitionItem("Capacitance (C)", "Ratio of charge stored on either plate to voltage across plates: C = Q/V; 1 Farad = 1 Coulomb/Volt."),
                DefinitionItem("Permittivity (ε = ε₀ε_r)", "Measure of how easily an electric field polarizes a dielectric; ε₀ = 8.854 × 10⁻¹² F/m."),
                DefinitionItem("Dielectric Strength", "Maximum electric field intensity (kV/mm) a dielectric can endure without puncturing/arcing."),
                DefinitionItem("Electric Flux Density (D)", "Electric flux per unit normal area: D = Q/A = εE (unit: C/m²).")
            ),
            diagramType = DiagramType.CAPACITOR_TRANSIENT,
            diagramCaption = "Parallel-Plate Capacitor (C = ε₀ε_rA/d) & RC Voltage Charging Response (opposes sudden dV/dt)",
            equationsAndDerivations = listOf(
                EquationDerivationItem(
                    title = "Energy Stored in a Capacitor",
                    equation = "U = ½ C V² = ½ Q V = Q² / (2C)",
                    derivationSteps = listOf(
                        "Step 1: Instantaneous power p = v·i = v·C(dv/dt).",
                        "Step 2: Integrate from v = 0 to V: U = ∫₀^V C·v dv = ½ C V².",
                        "Step 3: Substitute Q = CV → U = ½ Q V = Q² / (2C)."
                    ),
                    symbolsAndUnits = "U: Stored energy (J); C: Capacitance (F); V: Voltage (V); Q: Charge (C)"
                ),
                EquationDerivationItem(
                    title = "Series Capacitor Voltage Division Rule",
                    equation = "V₁ = V_total · [C₂ / (C₁ + C₂)]   and   V₂ = V_total · [C₁ / (C₁ + C₂)]",
                    derivationSteps = listOf(
                        "Step 1: Series capacitors carry identical charge: Q = C₁V₁ = C₂V₂ ⇒ V₁/V₂ = C₂/C₁.",
                        "Step 2: Since V₁ + V₂ = V_total, solving gives V₁ = V_total · C₂ / (C₁ + C₂).",
                        "Step 3: Key insight: The SMALLER capacitor carries the LARGER share of supply voltage!"
                    ),
                    symbolsAndUnits = "V₁, V₂: Individual capacitor voltages (V); C₁, C₂: Capacitances (F or µF)"
                )
            ),
            formulas = listOf(
                FormulaItem("Parallel-Plate Capacitance", "C = ε₀ · ε_r · A / d", "ε₀ = 8.854×10⁻¹² F/m, A (m²), d (m)"),
                FormulaItem("Coulomb's Law", "F = Q₁Q₂ / (4πε₀ε_r r²)", "1/(4πε₀) = 9 × 10⁹ N·m²/C²"),
                FormulaItem("Series / Parallel", "C_p = C₁ + C₂  |  C_s = (C₁·C₂)/(C₁ + C₂)", "Opposite to resistor grouping rules!"),
                FormulaItem("Capacitor Current & Energy", "i = C(dv/dt)  |  U = ½CV² = ½QV = Q²/(2C)", "i (A), U (J)"),
                FormulaItem("Voltage Stress in Multi-Dielectric", "E₁ · ε_r1 = E₂ · ε_r2   (since D = constant)", "Lower-ε_r dielectric bears HIGHER electric stress!")
            ),
            assumptionsAndLimitations = listOf(
                "C = ε₀ε_rA/d assumes uniform electric field and neglects fringing flux at plate edges (valid when plate width >> spacing d).",
                "Never connect two unequally rated capacitors in series without checking individual voltage shares—the SMALLER capacitance takes the BIGGER voltage and can puncture!",
                "Real capacitors have small leakage current (dielectric loss angle δ; dissipation factor tan δ) and finite breakdown voltage."
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    difficultyTier = NumericalTier.EASY,
                    methodHint = "Use C = ε₀ε_rA/d first, convert mm to m (10⁻³) and cm² to m² (10⁻⁴), then U = ½CV².",
                    problem = "A parallel-plate capacitor has plate area 200 cm², plate separation 2 mm, and a mica dielectric of ε_r = 5. Find its capacitance and the energy stored when connected to a 400 V DC supply.",
                    given = "A = 200 × 10⁻⁴ m² = 0.02 m², d = 2 × 10⁻³ m, ε_r = 5, ε₀ = 8.854 × 10⁻¹² F/m, V = 400 V",
                    formulaUsed = "C = ε₀ε_rA / d   and   U = ½ C V²",
                    steps = listOf(
                        "Step 1: C = (8.854 × 10⁻¹² × 5 × 0.02) / (2 × 10⁻³) = 4.427 × 10⁻¹⁰ F = 442.7 pF.",
                        "Step 2: U = 0.5 × 4.427 × 10⁻¹⁰ × (400)² = 0.5 × 4.427 × 10⁻¹⁰ × 1.6 × 10⁵ = 35.4 µJ."
                    ),
                    finalAnswer = "C = 442.7 pF,  Stored Energy U = 35.4 µJ"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.MODERATE,
                    methodHint = "In series, voltage divides INVERSELY to capacitance! Put the OTHER capacitor in the numerator.",
                    problem = "Two capacitors of 4 µF and 12 µF are connected in series across a 200 V DC supply. Find the equivalent capacitance, charge on each capacitor, and voltage across the 4 µF capacitor.",
                    given = "C₁ = 4 µF, C₂ = 12 µF, V = 200 V",
                    formulaUsed = "C_eq = C₁C₂/(C₁+C₂);  Q = C_eq·V;  V₁ = V·C₂/(C₁+C₂)",
                    steps = listOf(
                        "Step 1: C_eq = (4 × 12) / (4 + 12) = 48 / 16 = 3 µF.",
                        "Step 2: Charge on BOTH series capacitors: Q = C_eq × V = 3 µF × 200 V = 600 µC.",
                        "Step 3: Voltage across 4 µF: V₁ = Q / C₁ = 600 µC / 4 µF = 150 V (and V₂ = 50 V)."
                    ),
                    finalAnswer = "C_eq = 3 µF,  Q = 600 µC,  V across 4 µF = 150 V"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.DIFFICULT,
                    methodHint = "When two charged capacitors are connected in parallel, TOTAL CHARGE is conserved, NOT energy! Part of the energy is always lost as heat/spark.",
                    problem = "A 10 µF capacitor charged to 100 V is disconnected from the supply and connected in parallel across an uncharged 10 µF capacitor. Find the common voltage and the energy lost in the connecting wires.",
                    given = "C₁ = 10 µF, V₁ = 100 V; C₂ = 10 µF, V₂ = 0 V",
                    formulaUsed = "V_common = (C₁V₁ + C₂V₂)/(C₁ + C₂);   ΔU = U_initial − U_final",
                    steps = listOf(
                        "Step 1: Initial energy U₁ = ½ × 10×10⁻⁶ × 100² = 0.050 J (50 mJ).",
                        "Step 2: Common voltage by charge conservation: V_c = (10×100 + 0) / (10 + 10) = 50 V.",
                        "Step 3: Final total energy U₂ = ½ × (10 + 10)×10⁻⁶ × 50² = 0.025 J (25 mJ).",
                        "Step 4: Energy lost as heat/spark = 50 mJ − 25 mJ = 25 mJ (50% lost!)."
                    ),
                    finalAnswer = "V_common = 50 V,  Energy lost = 25 mJ"
                )
            ),
            practicalApplications = listOf(
                "Substation HT/LT Shunt Capacitor Banks for power factor improvement and voltage support.",
                "Single-phase induction motor starting/running capacitors creating phase split.",
                "DC link filter capacitors in rectifiers/VFDs and high-voltage coupling capacitors for PLCC."
            ),
            comparisons = listOf(
                ComparisonTable(
                    title = "Dielectric Insertion: Battery Connected vs Disconnected",
                    headerA = "Battery Stays Connected (V = const)",
                    headerB = "Battery Disconnected First (Q = const)",
                    rows = listOf(
                        ComparisonRow("Capacitance C", "Increases (ε_r · C₀)", "Increases (ε_r · C₀)"),
                        ComparisonRow("Voltage V", "Unchanged (V₀)", "Decreases (V₀ / ε_r)"),
                        ComparisonRow("Charge Q", "Increases (ε_r · Q₀)", "Unchanged (Q₀)"),
                        ComparisonRow("Stored Energy U", "INCREASES (ε_r · U₀)", "DECREASES (U₀ / ε_r)")
                    )
                )
            ),
            bhelFactsAndTraps = listOf(
                "BHEL Trap #1: In series capacitors, the SMALLEST capacitor always gets the LARGEST voltage drop!",
                "BHEL Trap #2: In a multi-layer dielectric (like HV cables), D = ε₀ε_rE is uniform ⇒ the layer with LOWER ε_r suffers HIGHER electric field stress E!",
                "BHEL Trap #3: Relative permittivity ε_r is ALWAYS ≥ 1 (air ≈ 1.0006, vacuum = 1, paper ≈ 2–4, mica ≈ 5–7, water ≈ 80).",
                "BHEL Trap #4: Energy is NEVER conserved when paralleling two capacitors at different voltages; CHARGE is conserved."
            ),
            formulaRevisionSheet = listOf(
                "C = Q/V = ε₀ε_rA/d  (ε₀ = 8.854 × 10⁻¹² F/m)  |  E = V/d (V/m)  |  D = εE (C/m²)",
                "Parallel: C_eq = C₁ + C₂  |  Series: 1/C_eq = 1/C₁ + 1/C₂  |  V₁ = V·C₂/(C₁+C₂)",
                "U = ½CV² = ½QV = Q²/(2C)  |  Energy density = ½εE² (J/m³)",
                "i(t) = C(dv/dt)  |  Steady DC: Capacitor = Open Circuit"
            ),
            examPoints = listOf(
                "Capacitor opposes sudden change in voltage and behaves as an open circuit to steady DC.",
                "Dielectric insertion increases C by ε_r; energy increases if V is constant, decreases if Q is constant.",
                "Series capacitors share identical charge Q; voltage divides inversely with C."
            ),
            commonMistakes = listOf(
                "Adding capacitors in series directly instead of using reciprocal formula.",
                "Assuming voltage across series capacitors divides proportionally to C (it divides INVERSELY!)."
            ),
            conceptTestMcqs = listOf(
                LessonMcq(
                    id = "gold_bee4_c1",
                    question = "Under steady-state DC conditions, an ideal capacitor behaves as:",
                    options = listOf("A short circuit", "An open circuit", "A 1 Ω resistor", "An ideal current source"),
                    correctIndex = 1,
                    explanation = "In steady DC, voltage is constant (dv/dt = 0), so i = C(dv/dt) = 0 A—identical to an open circuit.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Steady-state DC behavior of capacitor",
                    formulaRequired = "i = C(dv/dt)",
                    commonTrap = "Confusing capacitor (open to DC) with inductor (short to DC)",
                    prerequisiteConcept = "Capacitor current-voltage relation",
                    misunderstandingNote = "Look at the capacitor symbol itself: two separated plates with a gap! Steady DC cannot jump across the gap once charged.",
                    alternativeExplanation = "At DC, frequency f = 0 Hz ⇒ X_C = 1/(2πfC) = ∞ Ω (Open circuit). By contrast, X_L = 2πfL = 0 Ω (Short circuit).",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee4_c2",
                    question = "If the distance between the plates of a parallel-plate air capacitor is DOUBLED while plate area is KEPT CONSTANT, its capacitance becomes:",
                    options = listOf("Four times", "Double", "Half", "Unchanged"),
                    correctIndex = 2,
                    explanation = "C = ε₀A / d ⇒ C ∝ 1/d. Doubling separation d halves the capacitance C.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Geometric dependence of parallel-plate capacitance",
                    formulaRequired = "C = ε₀ε_rA / d",
                    commonTrap = "Thinking larger spacing stores more charge",
                    prerequisiteConcept = "Parallel-plate capacitance formula",
                    misunderstandingNote = "Pulling the plates farther apart weakens the electrostatic attraction between opposite charges, so less charge can be held per volt.",
                    alternativeExplanation = "d is in the denominator of C = ε₀ε_rA/d: double the denominator → half the capacitance.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee4_c3",
                    question = "Three capacitors of 6 µF each are connected in SERIES. What is their equivalent capacitance?",
                    options = listOf("18 µF", "9 µF", "3 µF", "2 µF"),
                    correctIndex = 3,
                    explanation = "For n identical capacitors in series: C_eq = C / n = 6 µF / 3 = 2 µF.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Series combination of equal capacitors",
                    formulaRequired = "C_eq = C / n",
                    commonTrap = "Adding them like series resistors (18 µF)",
                    prerequisiteConcept = "Series vs parallel capacitors",
                    misunderstandingNote = "Capacitors follow the OPPOSITE rule from resistors: series reduces capacitance, parallel adds capacitance.",
                    alternativeExplanation = "Putting 3 identical capacitors in series triples the total dielectric thickness d → capacitance drops to 1/3 = 2 µF.",
                    isNumerical = true,
                    isConceptGate = true
                )
            ),
            bhelLevelMcqs = listOf(
                LessonMcq(
                    id = "gold_bee4_b1",
                    question = "A parallel-plate capacitor is charged to voltage V₀ and then DISCONNECTED from the battery. A glass slab of relative permittivity ε_r = 4 is now completely inserted between the plates. What happens to the stored energy?",
                    options = listOf(
                        "It becomes 4 times the original energy",
                        "It becomes one-fourth (1/4) of the original energy",
                        "It remains unchanged",
                        "It becomes double the original energy"
                    ),
                    correctIndex = 1,
                    explanation = "Because the battery is disconnected, charge Q remains constant. Inserting glass makes C = 4C₀. Using U = Q²/(2C), energy becomes U₀ / 4 (the missing 3/4 energy went into mechanical work pulling the slab into the field!).",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.APPLICATION,
                    conceptTested = "Constant-Q vs Constant-V dielectric insertion",
                    formulaRequired = "U = Q² / (2C)",
                    commonTrap = "Using U = ½CV² and assuming V stays constant even after disconnecting the battery!",
                    prerequisiteConcept = "Energy formulas for a capacitor",
                    misunderstandingNote = "Always pick the energy formula that contains the CONSTANT quantity! Disconnected battery → Q is constant → use U = Q²/(2C), NOT ½CV².",
                    alternativeExplanation = "Battery disconnected = trapped charge Q. Bigger C lowers voltage V = Q/C to V₀/4, so U = ½QV drops to U₀/4."
                ),
                LessonMcq(
                    id = "gold_bee4_b2",
                    question = "Two capacitors C₁ = 2 µF (rated 100 V) and C₂ = 6 µF (rated 100 V) are connected in SERIES. What is the MAXIMUM safe DC voltage that can be applied across the series combination without exceeding either capacitor's voltage rating?",
                    options = listOf("200 V", "150 V", "133.3 V", "100 V"),
                    correctIndex = 2,
                    explanation = "Smaller capacitor C₁ (2 µF) reaches its 100 V limit FIRST! At V₁ = 100 V, series charge Q = C₁V₁ = 2 µF × 100 V = 200 µC. Voltage on C₂ is V₂ = Q/C₂ = 200/6 = 33.33 V. Total safe voltage = 100 + 33.33 = 133.3 V.",
                    difficultyLevel = QuestionDifficultyLevel.L4_CHALLENGING,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Maximum safe working voltage of unequal series capacitors",
                    formulaRequired = "Q_max = min(C₁V₁_max, C₂V₂_max);  V_total = Q_max / C_eq",
                    commonTrap = "Simply adding voltage ratings 100 + 100 = 200 V (which would apply 150 V to the 2 µF capacitor and destroy it!)",
                    prerequisiteConcept = "Series capacitor voltage division",
                    misunderstandingNote = "You cannot add voltage ratings directly unless both capacitors have the exact same Q_max = C·V_max!",
                    alternativeExplanation = "Max safe charge of C₁ = 2×100 = 200 µC; Max safe charge of C₂ = 6×100 = 600 µC. Series chain can only carry the SMALLER max charge (200 µC). C_eq = (2×6)/8 = 1.5 µF → V_max = 200 / 1.5 = 133.3 V.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee4_b3",
                    question = "Consider the following statements regarding electrostatic fields and capacitors:\nI. Electric flux density D has the SI unit C/m².\nII. Dielectric strength of a material is commonly expressed in kV/mm.\nIII. In a two-layer composite dielectric under DC/AC stress, the layer with HIGHER relative permittivity experiences HIGHER electric field intensity.\nIV. A capacitor opposes any sudden change in voltage across it.\nWhich statements are CORRECT?",
                    options = listOf("I, II and IV only", "I, II and III only", "II and IV only", "All I, II, III and IV"),
                    correctIndex = 0,
                    explanation = "Statements I, II, and IV are TRUE. Statement III is FALSE because D = ε₀ε_rE is constant across series layers, so E ∝ 1/ε_r—the LOWER ε_r layer suffers the HIGHER electric field stress!",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.MULTIPLE_STATEMENT,
                    conceptTested = "Electrostatic units, dielectric stress grading, capacitor law",
                    formulaRequired = "D = ε₀ε_rE ⇒ E₁/E₂ = ε_r2/ε_r1",
                    commonTrap = "Believing higher ε_r takes higher stress (Statement III)",
                    prerequisiteConcept = "Composite dielectric electric field",
                    misunderstandingNote = "Remember cable capacitance grading: air pockets (ε_r = 1, lowest) inside HV insulation break down first because E is inversely proportional to ε_r!",
                    alternativeExplanation = "Think of an air bubble (ε_r = 1) trapped inside solid cable insulation (ε_r = 4): the air bubble takes 4× higher stress and arcs first → Statement III is false."
                ),
                LessonMcq(
                    id = "gold_bee4_b4",
                    question = "Two point charges exert an electrostatic force of 36 N on each other when separated by distance r in vacuum. If the distance is tripled (3r) and the charges are immersed in oil of relative permittivity ε_r = 2, the new force is:",
                    options = listOf("6 N", "4 N", "2 N", "18 N"),
                    correctIndex = 2,
                    explanation = "By Coulomb's Law, F ∝ 1 / (ε_r · r²). Tripling distance divides F by 3² = 9, and ε_r = 2 divides F by 2. Total divisor = 9 × 2 = 18 ⇒ F_new = 36 / 18 = 2 N.",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Coulomb's Law scaling with distance and relative permittivity",
                    formulaRequired = "F = Q₁Q₂ / (4πε₀ε_r r²)",
                    commonTrap = "Multiplying by ε_r instead of dividing, or forgetting to square the distance factor 3",
                    prerequisiteConcept = "Coulomb's Law in dielectric media",
                    misunderstandingNote = "Both ε_r and r² sit in the DENOMINATOR of Coulomb's force formula—immersion in a dielectric ALWAYS weakens electrostatic force.",
                    alternativeExplanation = "New F = 36 / (2 × 3²) = 36 / 18 = 2 N.",
                    isNumerical = true
                )
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "gold_bee4_legacy_1",
                    question = "Two capacitors of 4 µF and 12 µF connected in series have an equivalent capacitance of:",
                    options = listOf("16 µF", "8 µF", "3 µF", "2 µF"),
                    correctIndex = 2,
                    explanation = "Series C_eq = (4 × 12) / (4 + 12) = 48 / 16 = 3 µF."
                )
            ),
            shortRevisionNotes = listOf(
                "C = Q/V = ε₀ε_rA/d (ε₀ = 8.854×10⁻¹² F/m); F = Q₁Q₂/(4πε₀ε_r r²).",
                "Series: 1/C_eq = Σ(1/C_i), smaller C gets larger V; Parallel: C_eq = ΣC_i.",
                "U = ½CV² = Q²/(2C); Connected battery + dielectric → U rises; Disconnected → U drops.",
                "Lower-ε_r layer in series takes higher electric stress E (D = εE = constant)."
            ),
            pyq2025References = listOf(
                "2025 Shift 1 Tech Q.29 (Electrostatics / Permittivity & Capacitor fundamentals)"
            )
        ),

        // =========================================================================
        // SUBTOPIC 5: Electromagnetism
        // =========================================================================
        "ee_01_basic_ee_sub_5" to SubtopicLesson(
            subtopicId = "ee_01_basic_ee_sub_5",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            title = "Electromagnetism",
            isGoldStandard = true,
            prerequisites = listOf(
                "Electric current and DC circuit Ohm's law (I = V/R)",
                "Vector cross-product intuition (perpendicular directions)",
                "Basic geometry: circumference 2πr, cross-sectional area"
            ),
            exactDefinition = "Electromagnetism describes the generation of magnetic fields by electric currents and the mechanical forces exerted on current-carrying conductors in magnetic fields. A magnetic circuit is a closed path of magnetic flux Φ driven by Magnetomotive Force (MMF = N·I, Ampere-turns) against magnetic Reluctance (S = l / (μ₀μ_r A), AT/Wb), obeying Hopkinson's Law: Φ = MMF / S.",
            physicalMeaningAndPrinciple = "A magnetic circuit behaves almost identically to a DC electric circuit! Think of MMF (N·I) as Voltage, Magnetic Flux (Φ) as Current, and Reluctance (S) as Resistance. Soft iron has relative permeability μ_r ≈ 1000–5000, so it acts like a 'super-highway' that concentrates magnetic flux inside transformer cores and motor poles—whereas an air gap (μ_r = 1) acts like a huge bottleneck resistor that consumes most of the MMF! Unlike electric current, magnetic flux never dissipates continuous I²R power once established in DC, and magnetic field lines ALWAYS form closed continuous loops (no isolated magnetic monopoles).",
            detailedExplanation = listOf(
                "1. Core Magnetic Quantities & Units: Magnetic Flux Φ (Weber, Wb; 1 Wb = 10⁸ Maxwells). Flux Density B = Φ/A (Tesla = Wb/m²). Magnetic Field Intensity (Magnetizing Force) H = NI / l (A/m or AT/m). Permeability μ = μ₀μ_r where μ₀ = 4π × 10⁻⁷ H/m. Constitutive link: B = μ₀μ_r·H.",
                "2. Magnetic Circuit Analysis (Series Core + Air Gap): Total reluctance S_total = S_iron + S_gap = l_i/(μ₀μ_r A_i) + l_g/(μ₀ A_g). Total MMF required = H_i·l_i + H_g·l_g = Φ·(S_iron + S_gap). Note: Even a tiny 1 mm air gap can require more Ampere-turns than a 50 cm iron core because μ_r(iron) >> 1! Fringing increases effective air-gap area slightly, reducing B_g.",
                "3. Force on Current-Carrying Conductors: A straight wire of length L carrying current I in uniform field B experiences Lorentz force F = B·I·L·sinθ (Newton), direction given by FLEMING'S LEFT-HAND RULE (Motor Rule: Forefinger = Field B, Center finger = Current I, Thumb = Motion/Force F). Two parallel wires carrying currents in the SAME direction ATTRACT; opposite directions REPEL: F/L = μ₀I₁I₂/(2πd).",
                "4. B–H Curve, Hysteresis & Magnetic Materials: Ferromagnetic cores (CRGO silicon steel) exhibit magnetic saturation and Hysteresis loop (B lags behind H). Area of the B–H loop equals energy lost per unit volume per cycle! Steinmetz hysteresis loss P_h = η·B_m^1.6·f·V (Watts). Soft magnetic materials (narrow loop, low coercivity) are used for transformers/motors; Hard magnetic materials (wide loop, high retentivity & coercivity) are used for permanent magnets."
            ),
            beginnerExplanation = listOf(
                "Electromagnetism is the physical bridge from basic DC circuits to Transformers, Motors, and Generators.",
                "Master the Electric-vs-Magnetic analogy table (V↔MMF, I↔Φ, R↔S), Fleming's Left-Hand Rule, air-gap MMF calculations, and the B–H hysteresis loop."
            ),
            definitions = listOf(
                DefinitionItem("MMF (Magnetomotive Force)", "Magnetic pressure driving flux through a core: MMF = N·I (SI unit: Ampere or Ampere-turn, AT)."),
                DefinitionItem("Reluctance (S)", "Opposition offered by a magnetic path to flux: S = l / (μ₀μ_r A) (unit: AT/Wb or H⁻¹)."),
                DefinitionItem("Permeance (Λ)", "Reciprocal of reluctance (analogous to conductance): Λ = 1/S (unit: Wb/AT or Henry, H)."),
                DefinitionItem("Retentivity & Coercivity", "Retentivity = residual flux density B_r left when H = 0; Coercivity = reverse H_c needed to wipe B_r back to zero."),
                DefinitionItem("Magnetic Fringing", "Outward bulging of magnetic flux lines when crossing an air gap, slightly increasing effective gap area and reducing flux density.")
            ),
            diagramType = DiagramType.ELECTROMAGNETIC_FLUX,
            diagramCaption = "Toroidal / Core Magnetic Circuit with Air Gap: MMF = NI = Φ(S_iron + S_gap), B = μ₀μ_rH",
            equationsAndDerivations = listOf(
                EquationDerivationItem(
                    title = "Hopkinson's Law (Ohm's Law of Magnetic Circuits)",
                    equation = "Φ = MMF / S = (N·I) / [l / (μ₀μ_r A)]",
                    derivationSteps = listOf(
                        "Step 1: Ampere's Circuital Law around a mean core path of length l: H·l = N·I ⇒ H = NI/l.",
                        "Step 2: Multiply by μ = μ₀μ_r to get flux density: B = μ₀μ_r·(NI/l).",
                        "Step 3: Flux Φ = B·A = (N·I) / [l / (μ₀μ_r A)] = MMF / S."
                    ),
                    symbolsAndUnits = "Φ: Flux (Wb); N: Turns; I: Current (A); l: Mean path length (m); μ₀ = 4π×10⁻⁷ H/m; A: Area (m²); S: Reluctance (AT/Wb)"
                ),
                EquationDerivationItem(
                    title = "Force Between Two Parallel Current-Carrying Conductors",
                    equation = "F / L = (μ₀ · I₁ · I₂) / (2π · d)",
                    derivationSteps = listOf(
                        "Step 1: Wire 1 produces circular field B₁ = μ₀I₁ / (2πd) at distance d (Ampere's law).",
                        "Step 2: Wire 2 (length L, current I₂) lies perpendicular to B₁ ⇒ F = B₁·I₂·L = μ₀I₁I₂L / (2πd).",
                        "Step 3: Same direction currents ATTRACT; opposite direction currents REPEL (important for busbar short-circuit bracing!)."
                    ),
                    symbolsAndUnits = "F/L: Force per meter (N/m); I₁, I₂: Currents (A); d: Center-to-center spacing (m)"
                )
            ),
            formulas = listOf(
                FormulaItem("Flux & Flux Density", "Φ = B · A   |   B = μ₀ · μ_r · H", "Φ (Wb), B (T = Wb/m²), H (A/m), μ₀ = 4π×10⁻⁷ H/m"),
                FormulaItem("MMF & Reluctance", "MMF = N·I = H·l   |   S = l / (μ₀μ_r A)", "MMF (AT), S (AT/Wb or H⁻¹)"),
                FormulaItem("Air-Gap MMF", "MMF_gap = H_g·l_g = (B_g / μ₀) · l_g ≈ 7.96 × 10⁵ · B_g · l_g", "Rapid shortcut for BHEL air-gap problems!"),
                FormulaItem("Lorentz Conductor Force", "F = B · I · L · sinθ", "Direction: Fleming's Left-Hand Rule (Motors)"),
                FormulaItem("Hysteresis Loss", "P_h = η · B_max^1.6 · f · V", "Proportional to frequency f and B–H loop area")
            ),
            assumptionsAndLimitations = listOf(
                "Uniform flux density B = Φ/A assumes thin-walled cores and neglects leakage flux (in practice, Leakage Factor λ = Total Flux / Useful Flux > 1, typically 1.1–1.25).",
                "Unlike electrical resistance R (which stays constant with current), magnetic reluctance S varies nonlinearly once iron approaches saturation (μ_r drops sharply!).",
                "Magnetic flux does NOT actually 'flow' physically like electrons—there is no continuous energy dissipation in a static DC magnetic field."
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    difficultyTier = NumericalTier.EASY,
                    methodHint = "Use F = B·I·L·sinθ directly; remember sin 90° = 1 and sin 30° = 0.5.",
                    problem = "A conductor of active length 0.5 m carries a DC current of 40 A in a uniform magnetic field of flux density 0.8 T. Calculate the force on the conductor when placed (a) perpendicular to the field, and (b) at 30° to the field.",
                    given = "L = 0.5 m, I = 40 A, B = 0.8 T, θ₁ = 90°, θ₂ = 30°",
                    formulaUsed = "F = B · I · L · sinθ",
                    steps = listOf(
                        "Step 1: At 90°: F₁ = 0.8 × 40 × 0.5 × sin(90°) = 16.0 N.",
                        "Step 2: At 30°: F₂ = 16.0 × sin(30°) = 16.0 × 0.5 = 8.0 N."
                    ),
                    finalAnswer = "(a) 16 N,  (b) 8 N"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.MODERATE,
                    methodHint = "Compute H_iron = B/(μ₀μ_r) and H_gap = B/μ₀ separately, then sum MMF = H_iron·l_iron + H_gap·l_gap.",
                    problem = "An iron ring of mean circumference 40 cm and relative permeability μ_r = 800 has a 1 mm radial air gap cut in it. Find the Ampere-turns (MMF) needed to establish a uniform flux density of 1.0 T (neglect fringing & leakage; use μ₀ = 4π × 10⁻⁷ H/m).",
                    given = "l_i = 0.40 m, μ_r = 800, l_g = 1 × 10⁻³ m, B = 1.0 T",
                    formulaUsed = "MMF = (B/μ₀)·[(l_i/μ_r) + l_g]",
                    steps = listOf(
                        "Step 1: Factor out B/μ₀ = 1.0 / (4π × 10⁻⁷) ≈ 7.958 × 10⁵ A/m.",
                        "Step 2: Equivalent air-path of iron = l_i / μ_r = 0.40 / 800 = 0.0005 m (0.5 mm).",
                        "Step 3: Total equivalent air length = 0.0005 + 0.001 = 0.0015 m.",
                        "Step 4: Total MMF = 7.958 × 10⁵ × 0.0015 ≈ 1194 AT (Notice 67% of MMF is consumed by just the 1 mm air gap!)."
                    ),
                    finalAnswer = "Total MMF ≈ 1194 Ampere-turns (AT)"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.DIFFICULT,
                    methodHint = "For busbars under short circuit, convert spacing to meters and apply F/L = μ₀I₁I₂/(2πd) with μ₀/(2π) = 2 × 10⁻⁷.",
                    problem = "Two parallel substation busbars spaced 10 cm apart carry equal fault currents of 20 kA in opposite directions during a line-to-line short circuit. Calculate the repulsive force per meter length between the busbars.",
                    given = "I₁ = I₂ = 20,000 A, d = 0.10 m, μ₀/(2π) = 2 × 10⁻⁷ H/m",
                    formulaUsed = "F / L = (μ₀ / 2π) · (I₁ · I₂ / d)",
                    steps = listOf(
                        "Step 1: Substitute μ₀/(2π) = 2 × 10⁻⁷.",
                        "Step 2: F/L = 2 × 10⁻⁷ × (20,000 × 20,000) / 0.10 = 2 × 10⁻⁷ × 4 × 10⁸ / 0.10.",
                        "Step 3: F/L = 80 / 0.10 = 800 N/m (Repulsive, since currents are opposite)."
                    ),
                    finalAnswer = "800 N/m repulsive force"
                )
            ),
            practicalApplications = listOf(
                "Bracing high-voltage substation busbars against massive electromagnetic repulsive forces during short circuits.",
                "Designing CRGO silicon-steel transformer cores with minimal air gaps to keep magnetizing current small.",
                "Electromagnetic lifting cranes, circuit breaker trip solenoids, and loudspeaker voice coils."
            ),
            comparisons = listOf(
                ComparisonTable(
                    title = "Electric Circuit vs Magnetic Circuit Analogy",
                    headerA = "Electric Circuit",
                    headerB = "Magnetic Circuit",
                    rows = listOf(
                        ComparisonRow("Driving Force", "EMF E (Volts)", "MMF = N·I (Ampere-turns)"),
                        ComparisonRow("Flow Quantity", "Current I (Amperes)", "Magnetic Flux Φ (Webers)"),
                        ComparisonRow("Opposition", "Resistance R = ρl/A (Ω)", "Reluctance S = l/(μ₀μ_rA) (AT/Wb)"),
                        ComparisonRow("Conducting Property", "Conductivity σ (S/m)", "Permeability μ (H/m)"),
                        ComparisonRow("Steady DC Loss", "Continuous I²R heat loss", "NO continuous loss to maintain steady Φ")
                    )
                )
            ),
            bhelFactsAndTraps = listOf(
                "BHEL Trap #1: Reluctance S has unit AT/Wb OR Henry⁻¹ (H⁻¹); Permeance Λ = 1/S has unit Wb/AT OR Henry (H)!",
                "BHEL Trap #2: Two parallel conductors carrying currents in the SAME direction ATTRACT; opposite directions REPEL (exact opposite of electric charges!).",
                "BHEL Trap #3: Permanent magnets need HIGH retentivity AND HIGH coercivity (wide B–H loop, e.g., Alnico); transformer cores need LOW coercivity / NARROW B–H loop (silicon steel).",
                "BHEL Trap #4: Leakage factor λ = Total Flux / Useful Flux is ALWAYS greater than 1."
            ),
            formulaRevisionSheet = listOf(
                "Φ = B·A (Wb)  |  B = μ₀μ_rH (T)  |  μ₀ = 4π × 10⁻⁷ H/m  |  1 Wb = 10⁸ Maxwells",
                "MMF = N·I = Φ·S  |  S = l/(μ₀μ_rA) (AT/Wb = H⁻¹)  |  Λ = 1/S (H)",
                "F = B·I·L·sinθ (Fleming's Left-Hand Rule)  |  Parallel wires: F/L = 2×10⁻⁷·I₁I₂/d",
                "Same direction currents → ATTRACT  |  Opposite directions → REPEL"
            ),
            examPoints = listOf(
                "Reluctance S = l/(μ₀μ_rA) is analogous to electrical resistance R = ρl/A.",
                "Area of B–H hysteresis loop represents hysteresis energy loss per unit volume per cycle.",
                "Fleming's Left-Hand Rule gives direction of force/motion on a current-carrying conductor (Motor rule)."
            ),
            commonMistakes = listOf(
                "Thinking parallel wires with currents in the same direction repel (they ATTRACT!).",
                "Using Fleming's Right-Hand Rule (generator EMF) instead of Left-Hand Rule (motor force).",
                "Mixing up Permeance (Wb/AT = H) and Reluctance (AT/Wb = H⁻¹)."
            ),
            conceptTestMcqs = listOf(
                LessonMcq(
                    id = "gold_bee5_c1",
                    question = "In the electric-to-magnetic circuit analogy, Electrical Resistance (R) corresponds to:",
                    options = listOf("Permeance", "Reluctance", "Flux Density", "MMF"),
                    correctIndex = 1,
                    explanation = "Reluctance S = l/(μA) opposes magnetic flux just as Resistance R = ρl/A opposes electric current.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Electric-magnetic analogy",
                    formulaRequired = "R = ρl/A  ↔  S = l/(μA)",
                    commonTrap = "Confusing Reluctance (opposition) with Permeance (ease of flux)",
                    prerequisiteConcept = "Hopkinson's Law",
                    misunderstandingNote = "Remember the English word 'reluctant' = unwilling/opposing → Reluctance opposes flux just like Resistance opposes current.",
                    alternativeExplanation = "Resistance ↔ Reluctance (both start with R!); Conductance ↔ Permeance; EMF ↔ MMF.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee5_c2",
                    question = "Two long parallel conductors carrying DC currents in the SAME direction will:",
                    options = listOf("Repel each other", "Attract each other", "Exert zero force", "Rotate 90°"),
                    correctIndex = 1,
                    explanation = "Between the wires, magnetic fields cancel (weaker flux), while outside they reinforce (stronger flux)—pushing the wires together (Attraction).",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Force direction between parallel currents",
                    formulaRequired = "F/L = μ₀I₁I₂/(2πd)",
                    commonTrap = "Applying electrostatic rule ('like charges repel') to electric currents",
                    prerequisiteConcept = "Right-hand grip rule & Fleming's left-hand rule",
                    misunderstandingNote = "Electric charges follow 'like repels', whereas parallel electric CURRENTS follow the opposite: 'same direction attracts, opposite repels'!",
                    alternativeExplanation = "Check with Right-Hand Grip Rule: field between two same-direction wires points opposite and cancels, leaving lower magnetic pressure between them → they pull together.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee5_c3",
                    question = "The SI unit of Magnetic Field Intensity (H) is:",
                    options = listOf("Tesla (T)", "Weber (Wb)", "Ampere-turn per metre (AT/m)", "Henry (H)"),
                    correctIndex = 2,
                    explanation = "H = MMF / l = N·I / l, so its SI unit is Ampere-turn per metre (AT/m or A/m). Tesla is for B, Weber is for Φ, and Henry is for L/Permeance.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "SI unit of magnetizing force H",
                    formulaRequired = "H = NI / l",
                    commonTrap = "Confusing Flux Density B (Tesla) with Field Intensity H (A/m)",
                    prerequisiteConcept = "Definitions of B, H, and Φ",
                    misunderstandingNote = "B (flux density = Wb/m²) is measured in Tesla; H (magnetizing force = NI/l) is Ampere-turns per metre (A/m).",
                    alternativeExplanation = "Since H = N·I / l, just read the formula's units directly: Turns × Amperes / metres = AT/m (or A/m).",
                    isConceptGate = true
                )
            ),
            bhelLevelMcqs = listOf(
                LessonMcq(
                    id = "gold_bee5_b1",
                    question = "Which magnetic material characteristic is MOST desirable for manufacturing a permanent magnet?",
                    options = listOf(
                        "Low retentivity and low coercivity (narrow B–H loop)",
                        "High retentivity and low coercivity",
                        "High retentivity and high coercivity (wide B–H loop)",
                        "Zero permeability and zero retentivity"
                    ),
                    correctIndex = 2,
                    explanation = "A permanent magnet must retain strong magnetism (high retentivity B_r) AND strongly resist demagnetization by stray fields or vibration (high coercivity H_c), corresponding to a wide B–H loop.",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Hard vs soft magnetic material B–H loop properties",
                    formulaRequired = "B–H Hysteresis Loop",
                    commonTrap = "Choosing narrow loop (which is for transformer cores, NOT permanent magnets!)",
                    prerequisiteConcept = "Retentivity and coercivity",
                    misunderstandingNote = "Transformer cores flip magnetism 100 times/second, so they want a NARROW loop (low loss). Permanent magnets never flip—they want a WIDE loop so they never lose magnetism!",
                    alternativeExplanation = "Permanent = stays magnetized (High Retentivity) + hard to erase (High Coercivity)."
                ),
                LessonMcq(
                    id = "gold_bee5_b2",
                    question = "A solenoid coil of 500 turns and mean length 25 cm carries a current of 2 A. What is the magnetic field intensity H inside the solenoid?",
                    options = listOf("400 A/m", "2000 A/m", "4000 A/m", "1000 A/m"),
                    correctIndex = 2,
                    explanation = "H = N·I / l = (500 × 2) / 0.25 m = 1000 / 0.25 = 4000 A/m (AT/m).",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Magnetizing force H calculation with cm-to-m conversion",
                    formulaRequired = "H = N·I / l",
                    commonTrap = "Forgetting to convert 25 cm to 0.25 m (getting 40 A/m)",
                    prerequisiteConcept = "Ampere's circuital law",
                    misunderstandingNote = "Always convert length from cm to meters (25 cm = 0.25 m) before dividing.",
                    alternativeExplanation = "MMF = 500 × 2 = 1000 AT. Length = 1/4 metre. Dividing 1000 by (1/4) = 1000 × 4 = 4000 A/m.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee5_b3",
                    question = "Which of the following statements regarding magnetic circuits is INCORRECT?",
                    options = listOf(
                        "Magnetic flux lines always form closed loops",
                        "Magnetic fringing at an air gap increases the effective cross-sectional area of the gap",
                        "Steady DC magnetic flux requires continuous energy dissipation just like I²R loss in a resistor",
                        "Reluctance of an air gap is much higher than that of an equal length of silicon steel"
                    ),
                    correctIndex = 2,
                    explanation = "Option C is INCORRECT: Energy is required ONLY to initially establish the magnetic field (½LI²); maintaining a steady DC flux in a core requires zero magnetic energy dissipation (only coil copper I²R loss occurs in the exciting winding).",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.CORRECT_INCORRECT,
                    conceptTested = "Key differences between electric and magnetic circuits",
                    formulaRequired = "Stored magnetic energy = ½LI²",
                    commonTrap = "Assuming the electric-magnetic analogy holds for steady-state power dissipation",
                    prerequisiteConcept = "Electric vs magnetic circuit differences",
                    misunderstandingNote = "A permanent magnet holds heavy iron forever without a battery—proving that maintaining steady magnetic flux consumes zero continuous energy!",
                    alternativeExplanation = "Check Option C against a permanent magnet: it creates continuous flux Φ without heating up, so steady flux has NO continuous dissipation."
                ),
                LessonMcq(
                    id = "gold_bee5_b4",
                    question = "Assertion (A): Even a small air gap in a ferromagnetic magnetic circuit greatly increases the required exciting Ampere-turns.\nReason (R): The relative permeability of air (μ_r = 1) is hundreds to thousands of times smaller than that of ferromagnetic iron.",
                    options = listOf(
                        "Both A and R are true, and R is the correct explanation of A",
                        "Both A and R are true, but R is NOT the correct explanation of A",
                        "A is true, but R is false",
                        "A is false, but R is true"
                    ),
                    correctIndex = 0,
                    explanation = "Because S = l/(μ₀μ_r A) and μ_r(air) = 1 << μ_r(iron), even a 1 mm air gap introduces huge reluctance, demanding large MMF = Φ·S. Both A and R are true and R directly explains A.",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.ASSERTION_REASON,
                    conceptTested = "Effect of air gap on magnetic reluctance and MMF",
                    formulaRequired = "S = l / (μ₀μ_r A)",
                    commonTrap = "Thinking a 1 mm gap is negligible compared to a 500 mm iron core",
                    prerequisiteConcept = "Series magnetic circuits with air gap",
                    misunderstandingNote = "Compare l/μ_r, NOT raw length l! A 1 mm air gap (1/1 = 1 mm) equals the reluctance of a 1000 mm iron path with μ_r = 1000.",
                    alternativeExplanation = "Reluctance is inversely proportional to μ_r: since air has μ_r = 1 vs iron ~1000, every 1 mm of air acts like 1 full metre of iron!"
                )
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "gold_bee5_legacy_1",
                    question = "The SI unit of magnetic reluctance is:",
                    options = listOf("Wb/AT", "AT/Wb", "Tesla", "Weber"),
                    correctIndex = 1,
                    explanation = "Reluctance S = MMF / Φ has SI unit Ampere-turn per Weber (AT/Wb, equivalently H⁻¹)."
                )
            ),
            shortRevisionNotes = listOf(
                "Hopkinson's Law: Φ = MMF/S = NI / [l/(μ₀μ_rA)] | μ₀ = 4π×10⁻⁷ H/m.",
                "Reluctance S (AT/Wb or H⁻¹) ↔ Resistance; Permeance Λ = 1/S (Wb/AT or H) ↔ Conductance.",
                "F = BIL sinθ (Fleming Left-Hand = Motor); Same-direction wires ATTRACT.",
                "Permanent magnet = wide B–H loop (high B_r & H_c); Transformer = narrow B–H loop."
            ),
            pyq2025References = listOf(
                "2025 Shift 1 Tech Q.46 (Magnetic circuits, permeability, hysteresis & electromagnetic principles)"
            )
        )
    )
}
