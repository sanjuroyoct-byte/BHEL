package com.example.data.learning

import com.example.data.model.BhelSubjects

/**
 * Gold-Standard Complete Technical Module 1 (Part B: Subtopics 6–9 of Basic Electrical Engineering).
 * Covers Electromagnetic induction, A.C. circuits, Transients, and Harmonic & Polyphase circuits
 * with strict 15-part engineering structure calibrated to the 11 April 2025 Shift 1 benchmark paper.
 */
object BasicElectricalGoldPartB {

    val lessons: Map<String, SubtopicLesson> = mapOf(
        // =========================================================================
        // SUBTOPIC 6: Electromagnetic induction
        // =========================================================================
        "ee_01_basic_ee_sub_6" to SubtopicLesson(
            subtopicId = "ee_01_basic_ee_sub_6",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            title = "Electromagnetic induction",
            isGoldStandard = true,
            prerequisites = listOf(
                "Magnetic flux (Φ), flux density (B), and reluctance (S = l/μ₀μ_rA)",
                "Rate of change (dΦ/dt and di/dt) and conservation of energy",
                "Difference between steady DC and time-varying currents"
            ),
            exactDefinition = "Electromagnetic induction is the generation of an electromotive force (EMF) across a conductor or coil whenever the magnetic flux linking it changes with time. By Faraday's Laws and Lenz's Law, the induced EMF equals the negative time rate of change of flux linkage: e = −N(dΦ/dt) = −L(di/dt), where the minus sign signifies that induced current opposes the flux change producing it.",
            physicalMeaningAndPrinciple = "Nature dislikes sudden changes in magnetic flux! If you push a magnet into a coil (increasing flux), the coil induces a current that turns its front face into a matching pole to push the magnet back (Lenz's Law—strictly required by Conservation of Energy, otherwise you'd get free perpetual motion!). Inductance L is therefore 'electrical inertia'—just as a heavy flywheel resists sudden changes in speed, an inductor resists any sudden jump or interruption in current (e = L·di/dt). That's why opening a live inductive switch creates a bright high-voltage arc!",
            detailedExplanation = listOf(
                "1. Faraday's Two Laws & Lenz's Law: First Law—an EMF is induced whenever magnetic flux linking a circuit changes. Second Law—magnitude of induced EMF is proportional to rate of change of flux linkages: |e| = N(dΦ/dt). Lenz's Law gives polarity: induced EMF/current ALWAYS opposes the cause producing it (Conservation of Energy).",
                "2. Dynamically vs Statically Induced EMF: Dynamically induced EMF occurs when a conductor moves across a stationary magnetic field (DC/AC Generators): e = B·L·v·sinθ (direction by FLEMING'S RIGHT-HAND RULE). Statically induced EMF occurs when a stationary coil experiences changing flux (Transformers & Inductors), split into Self-Induced EMF (e = −L di/dt) and Mutually Induced EMF (e₂ = −M di₁/dt).",
                "3. Self-Inductance (L) & Mutual Inductance (M): L = NΦ / I = N² / S = μ₀μ_r N² A / l (Henry, H). Notice L ∝ N²! Mutual inductance M = N₂Φ₁₂ / I₁ = k·√(L₁·L₂), where Coefficient of Coupling k = M / √(L₁L₂) lies strictly in 0 ≤ k ≤ 1 (k ≈ 0.98 in iron-core transformers, k < 0.3 in air-core coils).",
                "4. Series-Aiding, Series-Opposing & Parallel Coupled Coils: Two coils in series with fluxes aiding give L_eq = L₁ + L₂ + 2M; with fluxes opposing give L_eq = L₁ + L₂ − 2M. Notice the difference between aiding and opposing is ALWAYS 4M! In parallel aiding: L_eq = (L₁L₂ − M²)/(L₁ + L₂ − 2M); parallel opposing: (L₁L₂ − M²)/(L₁ + L₂ + 2M).",
                "5. Stored Magnetic Energy & Eddy Currents: Energy stored in an inductor's magnetic field is U = ½ L I² (Joules), and energy density = B² / (2μ₀μ_r) (J/m³). Alternating flux in solid iron cores also induces circulating Eddy Currents (P_e ∝ B_m² f² t²), minimized by stacking thin insulated silicon-steel laminations."
            ),
            beginnerExplanation = listOf(
                "Electromagnetic induction is the working heart of every generator, transformer, and choke coil in a power system.",
                "Master Faraday's & Lenz's laws, Fleming's Right-Hand Rule, L = N²/S, coupled coils (L₁ + L₂ ± 2M), and stored energy U = ½LI²."
            ),
            definitions = listOf(
                DefinitionItem("Lenz's Law", "Direction of induced EMF/current always opposes the change in flux causing it (consequence of Conservation of Energy)."),
                DefinitionItem("Self-Inductance (L)", "Flux linkages per unit current in the same coil: L = NΦ/I (1 Henry = 1 Wb-turn/A = 1 V·s/A)."),
                DefinitionItem("Coefficient of Coupling (k)", "Fraction of flux from Coil 1 linking Coil 2: k = M / √(L₁L₂), always 0 ≤ k ≤ 1."),
                DefinitionItem("Dot Convention", "If current enters BOTH dotted terminals (or leaves both), mutual flux AIDS self-flux (+2M); if one enters and one leaves, fluxes OPPOSE (−2M).")
            ),
            diagramType = DiagramType.ELECTROMAGNETIC_FLUX,
            diagramCaption = "Faraday–Lenz Induction & Coupled Coils: e = −N(dΦ/dt), M = k√(L1·L2), L_series = L1 + L2 ± 2M",
            equationsAndDerivations = listOf(
                EquationDerivationItem(
                    title = "Self-Inductance in Terms of Turns & Reluctance",
                    equation = "L = N² / S = (μ₀ · μ_r · N² · A) / l",
                    derivationSteps = listOf(
                        "Step 1: By definition, L = N·Φ / I.",
                        "Step 2: From Hopkinson's law, Φ = MMF / S = (N·I) / S.",
                        "Step 3: Substitute Φ → L = N·(NI/S) / I = N² / S = μ₀μ_r N² A / l. Doubling turns N QUADRUPLES inductance L!"
                    ),
                    symbolsAndUnits = "L: Inductance (H); N: Number of turns; S: Reluctance (AT/Wb); μ₀ = 4π×10⁻⁷ H/m; A: Area (m²); l: Length (m)"
                ),
                EquationDerivationItem(
                    title = "Energy Stored in an Inductor & Coupled Pair",
                    equation = "U = ½ L I²   |   Coupled pair: U = ½ L₁I₁² + ½ L₂I₂² ± M·I₁I₂",
                    derivationSteps = listOf(
                        "Step 1: Instantaneous power absorbed against back-EMF: p = e·i = L·i·(di/dt).",
                        "Step 2: Integrate from i = 0 to I: U = ∫₀^I L·i di = ½ L I² Joules."
                    ),
                    symbolsAndUnits = "U: Magnetic field energy (J); L: Inductance (H); I: Steady current (A); M: Mutual inductance (H)"
                )
            ),
            formulas = listOf(
                FormulaItem("Faraday–Lenz Law", "e = −N(dΦ/dt) = −L(di/dt)", "e (V), N (turns), dΦ/dt (Wb/s)"),
                FormulaItem("Dynamically Induced EMF", "e = B · L · v · sinθ", "Direction: Fleming's Right-Hand Rule (Generators)"),
                FormulaItem("Self-Inductance", "L = NΦ / I = N² / S", "Doubling N makes L = 4× original!"),
                FormulaItem("Mutual Inductance", "M = k · √(L₁ · L₂)   (0 ≤ k ≤ 1)", "M (H), k (dimensionless coupling coefficient)"),
                FormulaItem("Series Coupled Coils", "L_eq = L₁ + L₂ ± 2M", "+2M for series-aiding, −2M for series-opposing; L_aid − L_opp = 4M"),
                FormulaItem("Stored Magnetic Energy", "U = ½ L I²   |   Energy Density = B² / (2μ)", "U (J), Energy density (J/m³)")
            ),
            assumptionsAndLimitations = listOf(
                "L = N²/S assumes linear magnetic core (constant μ_r); under core saturation, incremental inductance drops sharply.",
                "Never interrupt a high-current DC inductive circuit (like a DC generator field winding) abruptly without a freewheeling / field-discharge resistor—e = L(di/dt) spikes to thousands of volts and punctures insulation!",
                "Inductors oppose sudden change in CURRENT (not voltage) and behave as a SHORT CIRCUIT in steady-state DC."
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    difficultyTier = NumericalTier.EASY,
                    methodHint = "Use e = B·L·v·sinθ for a moving conductor; check units (m, m/s, T).",
                    problem = "A straight conductor of length 0.4 m moves at a uniform speed of 15 m/s perpendicular to a magnetic field of flux density 0.6 T. Calculate the dynamically induced EMF across its ends.",
                    given = "L = 0.4 m, v = 15 m/s, B = 0.6 T, θ = 90°",
                    formulaUsed = "e = B · L · v · sinθ",
                    steps = listOf(
                        "Step 1: Since motion is perpendicular, sin 90° = 1.",
                        "Step 2: e = 0.6 × 0.4 × 15 × 1 = 3.6 V."
                    ),
                    finalAnswer = "Induced EMF e = 3.6 V"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.MODERATE,
                    methodHint = "Use the super-fast BHEL shortcut: L_aiding − L_opposing = 4M!",
                    problem = "Two coils connected in series-aiding have a total inductance of 0.8 H, and when connected in series-opposing have a total inductance of 0.4 H. If L₁ = 0.4 H, find the mutual inductance M, L₂, and the coefficient of coupling k.",
                    given = "L_aid = 0.8 H, L_opp = 0.4 H, L₁ = 0.4 H",
                    formulaUsed = "L_aid − L_opp = 4M;  L_aid + L_opp = 2(L₁ + L₂);  k = M / √(L₁L₂)",
                    steps = listOf(
                        "Step 1: 4M = 0.8 − 0.4 = 0.4 H ⇒ M = 0.1 H.",
                        "Step 2: L₁ + L₂ = (0.8 + 0.4) / 2 = 0.6 H ⇒ L₂ = 0.6 − 0.4 = 0.2 H.",
                        "Step 3: k = M / √(L₁L₂) = 0.1 / √(0.4 × 0.2) = 0.1 / √0.08 = 0.1 / 0.2828 ≈ 0.354."
                    ),
                    finalAnswer = "M = 0.1 H,  L₂ = 0.2 H,  k ≈ 0.354"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.DIFFICULT,
                    methodHint = "Notice the wording 'current REVERSES from +5 A to −5 A' ⇒ ΔI = 10 A, NOT 5 A!",
                    problem = "A coil of 400 turns has a self-inductance of 0.25 H. If a DC current of 5 A flowing in the coil is completely reversed in direction within 20 milliseconds, calculate the average induced EMF and the energy initially stored in the magnetic field.",
                    given = "N = 400, L = 0.25 H, I₁ = +5 A, I₂ = −5 A, Δt = 20 × 10⁻³ s",
                    formulaUsed = "e_avg = L · |ΔI| / Δt   and   U = ½ L I²",
                    steps = listOf(
                        "Step 1: Compute total current change upon reversal: |ΔI| = |−5 − (+5)| = 10 A.",
                        "Step 2: Average induced EMF e_avg = 0.25 × (10 / 0.020) = 0.25 × 500 = 125 V.",
                        "Step 3: Initially stored magnetic energy U = 0.5 × 0.25 × 5² = 3.125 J."
                    ),
                    finalAnswer = "e_avg = 125 V,  Stored Energy U = 3.125 J"
                )
            ),
            practicalApplications = listOf(
                "Power transformers (mutual induction between primary and secondary windings).",
                "Synchronous alternators & DC generators (dynamically induced EMF in rotating armature conductors).",
                "DC smoothing reactors, surge arrestor chokes, and induction heating furnaces."
            ),
            comparisons = listOf(
                ComparisonTable(
                    title = "Fleming's Left-Hand Rule vs Right-Hand Rule",
                    headerA = "Fleming's Left-Hand Rule",
                    headerB = "Fleming's Right-Hand Rule",
                    rows = listOf(
                        ComparisonRow("Machine Type", "Electric MOTORS (Force/Motion)", "Electric GENERATORS (Induced EMF)"),
                        ComparisonRow("Input Knowns", "Field (Forefinger) + Current (Center)", "Field (Forefinger) + Motion (Thumb)"),
                        ComparisonRow("Output Found", "Direction of Force/Motion (Thumb)", "Direction of Induced EMF/Current (Center)"),
                        ComparisonRow("Memory Hook", "Left = Motor (L-M alphabetical)", "Right = Generator (R-G / 'Right Generates')")
                    )
                )
            ),
            bhelFactsAndTraps = listOf(
                "BHEL Trap #1: Lenz's law is a direct consequence of the Law of CONSERVATION OF ENERGY.",
                "BHEL Trap #2: If the number of turns N of a coil is doubled on the same core, self-inductance L becomes 4 TIMES (L ∝ N²), NOT double!",
                "BHEL Trap #3: When current is REVERSED from +I to −I, ΔI = 2I (twice the current!), doubling the induced EMF.",
                "BHEL Trap #4: An ideal inductor behaves as a SHORT CIRCUIT to steady DC and opposes sudden change in CURRENT."
            ),
            formulaRevisionSheet = listOf(
                "e = −N(dΦ/dt) = −L(di/dt)  |  Dynamic: e = BLv sinθ (Fleming Right-Hand Rule)",
                "L = NΦ/I = N²/S = μ₀μ_rN²A/l (L ∝ N²)  |  M = k√(L₁L₂)  (0 ≤ k ≤ 1)",
                "Series coupled: L_eq = L₁ + L₂ ± 2M  |  L_aid − L_opp = 4M",
                "U = ½LI² (J)  |  Energy density = B²/(2μ₀μ_r)  |  Steady DC: Inductor = Short Circuit"
            ),
            examPoints = listOf(
                "Lenz's law upholds Conservation of Energy.",
                "L ∝ N²; L_aiding − L_opposing = 4M; M_max = √(L₁L₂) when k = 1.",
                "Fleming's Right-Hand Rule gives dynamically induced EMF direction in generators."
            ),
            commonMistakes = listOf(
                "Using ΔI = I instead of 2I when current reverses direction.",
                "Forgetting the factor of 2 in L₁ + L₂ ± 2M."
            ),
            conceptTestMcqs = listOf(
                LessonMcq(
                    id = "gold_bee6_c1",
                    question = "Lenz's Law in electromagnetic induction is a direct consequence of the law of conservation of:",
                    options = listOf("Charge", "Linear Momentum", "Energy", "Mass"),
                    correctIndex = 2,
                    explanation = "Opposing the flux change requires mechanical/electrical work to be done against the opposing force, converting that work into electrical energy—upholding Conservation of Energy.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Physical basis of Lenz's law",
                    formulaRequired = "e = −N(dΦ/dt)",
                    commonTrap = "Selecting Charge (which is KCL)",
                    prerequisiteConcept = "Faraday's and Lenz's laws",
                    misunderstandingNote = "If induced current aided the magnet instead of opposing it, the magnet would accelerate infinitely for free—violating Energy Conservation!",
                    alternativeExplanation = "Lenz's minus sign guarantees you must spend mechanical Energy to generate electrical Energy.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee6_c2",
                    question = "If the number of turns on an iron-cored coil is DOUBLED while keeping core dimensions and permeability constant, its self-inductance becomes:",
                    options = listOf("Half", "Double", "Four times", "Eight times"),
                    correctIndex = 2,
                    explanation = "L = N² / S ⇒ L ∝ N². Doubling N multiplies inductance by 2² = 4 times.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Quadratic dependence of L on turns N",
                    formulaRequired = "L = N² / S",
                    commonTrap = "Thinking L is linear in N (selecting Double)",
                    prerequisiteConcept = "Self-inductance formula",
                    misunderstandingNote = "Doubling N doubles the flux Φ per amp AND doubles the number of turns linking that flux—giving 2 × 2 = 4 times the flux linkage!",
                    alternativeExplanation = "L = NΦ/I. Since Φ ∝ N, L ∝ N × N = N² → 2² = 4 times.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee6_c3",
                    question = "Which rule determines the direction of dynamically induced EMF in a generator armature conductor?",
                    options = listOf(
                        "Fleming's Left-Hand Rule",
                        "Fleming's Right-Hand Rule",
                        "Cork-Screw Rule",
                        "Ampere's Swimming Rule"
                    ),
                    correctIndex = 1,
                    explanation = "Fleming's Right-Hand Rule (Generator Rule) gives the direction of induced EMF/current when magnetic field and conductor motion are known.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Fleming's Right-Hand vs Left-Hand Rule",
                    formulaRequired = "e = B·L·v·sinθ",
                    commonTrap = "Selecting Left-Hand Rule (used for Motors)",
                    prerequisiteConcept = "Dynamically induced EMF",
                    misunderstandingNote = "Left-Hand = Motor (force). Right-Hand = Generator (induced EMF).",
                    alternativeExplanation = "Easy mnemonic: 'Right Generates' (Right-Hand Rule → Generator EMF); 'Left Moves' (Left-Hand Rule → Motor Force).",
                    isConceptGate = true
                )
            ),
            bhelLevelMcqs = listOf(
                LessonMcq(
                    id = "gold_bee6_b1",
                    question = "Two coils with self-inductances L₁ = 4 H and L₂ = 9 H have a coefficient of coupling k = 0.5. What is their total inductance when connected in SERIES-OPPOSING?",
                    options = listOf("19 H", "13 H", "10 H", "7 H"),
                    correctIndex = 3,
                    explanation = "M = k√(L₁L₂) = 0.5 × √(4 × 9) = 0.5 × 6 = 3 H. Series-opposing L_eq = L₁ + L₂ − 2M = 4 + 9 − 2(3) = 13 − 6 = 7 H.",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Coupled inductance series-opposing formula",
                    formulaRequired = "M = k√(L₁L₂);  L_opp = L₁ + L₂ − 2M",
                    commonTrap = "Subtracting M instead of 2M (getting 10 H) or adding 2M (getting 19 H)",
                    prerequisiteConcept = "Mutual inductance and dot convention",
                    misunderstandingNote = "Each coil induces mutual voltage in the OTHER coil, so there are TWO mutual terms: −2M (not −M)!",
                    alternativeExplanation = "M = 0.5 × 6 = 3 H. Sum = 13 H. Opposing subtracts 2 × 3 = 6 H → 13 − 6 = 7 H.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee6_b2",
                    question = "A 500-turn coil is linked by a magnetic flux of 2 mWb when carrying 2 A. If the current is switched off uniformly in 10 ms, find the average induced EMF across the coil.",
                    options = listOf("10 V", "50 V", "100 V", "200 V"),
                    correctIndex = 2,
                    explanation = "e_avg = N·(ΔΦ / Δt) = 500 × (2 × 10⁻³ Wb / 10 × 10⁻³ s) = 500 × 0.2 = 100 V.",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Faraday's law average EMF calculation",
                    formulaRequired = "e = N · (ΔΦ / Δt)",
                    commonTrap = "Forgetting to multiply by N = 500 or misplacing milli (10⁻³) powers",
                    prerequisiteConcept = "Faraday's Second Law",
                    misunderstandingNote = "Notice BOTH 2 mWb and 10 ms have 'milli' (10⁻³), which cancel cleanly: 2/10 = 0.2 Wb/s, then × 500 = 100 V!",
                    alternativeExplanation = "Alternative via L: L = NΦ/I = 500×0.002/2 = 0.5 H. Then e = L·ΔI/Δt = 0.5 × (2 / 0.01) = 100 V.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee6_b3",
                    question = "Which of the following statements about electromagnetic induction is INCORRECT?",
                    options = listOf(
                        "The coefficient of coupling k between two coils can never exceed unity",
                        "A static transformer operates on the principle of mutually induced EMF",
                        "Opening a live highly inductive DC circuit causes minimal sparking because inductors oppose voltage changes",
                        "Eddy current losses are reduced by laminating the magnetic core"
                    ),
                    correctIndex = 2,
                    explanation = "Option C is INCORRECT: Inductors oppose sudden changes in CURRENT (not voltage!). Opening a live inductive switch creates a huge di/dt and a massive voltage spike e = L(di/dt), causing severe arcing/sparking!",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.CORRECT_INCORRECT,
                    conceptTested = "Inductor switching behavior vs capacitor behavior",
                    formulaRequired = "e = L (di/dt)",
                    commonTrap = "Swapping inductor (opposes current change) and capacitor (opposes voltage change)",
                    prerequisiteConcept = "Physical meaning of inductance",
                    misunderstandingNote = "Inductor = opposes sudden CURRENT change (causes high voltage kick on opening). Capacitor = opposes sudden VOLTAGE change (causes high current inrush on closing).",
                    alternativeExplanation = "Remember real switches: pulling a motor plug out makes a bright spark because the inductive motor winding creates a huge L(di/dt) voltage kick!"
                ),
                LessonMcq(
                    id = "gold_bee6_b4",
                    question = "Two identical coils of self-inductance L each are wound tightly on a common closed iron core (k = 1). If connected in PARALLEL-AIDING, their equivalent inductance is:",
                    options = listOf("2L", "L", "L/2", "Zero"),
                    correctIndex = 1,
                    explanation = "For parallel aiding, L_eq = (L₁L₂ − M²)/(L₁ + L₂ − 2M). Wait: with L₁ = L₂ = L and k = 1 (M = L), both coils share identical voltage and flux—so v = L·di₁/dt + M·di₂/dt = L·d(i₁+i₂)/dt = L·di_total/dt ⇒ L_eq = L! (Applying limit as k → 1: L(1−k²)/(2(1−k)) = L(1+k)/2 → L.)",
                    difficultyLevel = QuestionDifficultyLevel.L4_CHALLENGING,
                    format = QuestionFormat.APPLICATION,
                    conceptTested = "Indeterminate limit of perfectly coupled parallel-aiding coils",
                    formulaRequired = "L_eq = L(1 + k) / 2  for identical parallel-aiding coils",
                    commonTrap = "Writing L/2 (which holds only for uncoupled k = 0) or 0/0 = Zero!",
                    prerequisiteConcept = "Parallel coupled inductance formula",
                    misunderstandingNote = "Factor (1 − k²) = (1 − k)(1 + k) before plugging k = 1! Cancelling (1 − k) gives L(1 + k)/2 = L(1 + 1)/2 = L.",
                    alternativeExplanation = "Physically, two identical parallel wires wound together on the same core just act like ONE thicker wire with the same number of turns N → same inductance L = N²/S!"
                )
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "gold_bee6_legacy_1",
                    question = "Two coils of 4 H and 9 H with coupling k = 0.5 have mutual inductance M equal to:",
                    options = listOf("2 H", "3 H", "6 H", "18 H"),
                    correctIndex = 1,
                    explanation = "M = k√(L₁L₂) = 0.5 × √36 = 3 H."
                )
            ),
            shortRevisionNotes = listOf(
                "e = −N(dΦ/dt) = −L(di/dt); Lenz's law = Conservation of Energy.",
                "Dynamic EMF: e = BLv sinθ (Fleming Right-Hand Rule).",
                "L = N²/S (L ∝ N²); M = k√(L₁L₂); Series: L₁ + L₂ ± 2M; L_aid − L_opp = 4M.",
                "U = ½LI²; Inductor opposes sudden di/dt and acts as SHORT circuit in steady DC."
            ),
            pyq2025References = listOf(
                "2025 Shift 1 Tech Q.46 (Faraday's law, Lenz's law & Inductance concepts)"
            )
        ),

        // =========================================================================
        // SUBTOPIC 7: A.C. circuits
        // =========================================================================
        "ee_01_basic_ee_sub_7" to SubtopicLesson(
            subtopicId = "ee_01_basic_ee_sub_7",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            title = "A.C. circuits",
            isGoldStandard = true,
            prerequisites = listOf(
                "Trigonometry (sin, cos, tan, Pythagoras) and complex numbers (a + jb = Z∠φ)",
                "Ohm's law and DC series–parallel network reduction",
                "Basic inductor (v = L di/dt) and capacitor (i = C dv/dt) definitions"
            ),
            exactDefinition = "An Alternating Current (AC) sinusoidal waveform varies periodically as v(t) = V_m sin(ωt + φ), characterized by RMS value (effective DC heating value), Average value, Frequency f = ω/(2π), Form Factor (K_f = RMS/Avg), and Peak Factor (K_p = Max/RMS). In steady-state AC circuits, opposition is expressed as complex Impedance Z = R + j(X_L − X_C), and electrical power splits into Active (P = VI cosφ), Reactive (Q = VI sinφ), and Apparent (S = VI).",
            physicalMeaningAndPrinciple = "In a DC circuit, resistors only turn electricity into heat. In an AC circuit, current reverses 100 times per second (at 50 Hz in India!). Inductors fight current changes, making current LAG behind voltage by 90°; capacitors fight voltage changes, making current LEAD voltage by 90°. That 180° tug-of-war means inductive reactance (+jX_L) and capacitive reactance (−jX_C) cancel each other! At the exact frequency where X_L = X_C (Resonance), they cancel completely—leaving pure resistance R, unity power factor, and dramatic voltage (series) or current (parallel) magnification by Quality Factor Q.",
            detailedExplanation = listOf(
                "1. Waveform Parameters (BHEL Super-High-Yield!): For a pure sine wave: V_rms = V_m / √2 = 0.707 V_m; Half-cycle average V_avg = 2V_m / π = 0.637 V_m (full-cycle average = 0!). Form Factor K_f = V_rms / V_avg = π / (2√2) ≈ 1.11. Peak (Crest) Factor K_p = V_m / V_rms = √2 ≈ 1.414. Also memorize Square wave (K_f = 1, K_p = 1), Triangular/Sawtooth (K_f = 1.155, K_p = √3 = 1.732), Half-wave rectified sine (V_rms = V_m/2, V_avg = V_m/π, K_f = 1.57, K_p = 2).",
                "2. Pure R, L, C Phase & Impedance: Pure R → I in phase with V (φ = 0°, cosφ = 1). Pure L → X_L = 2πfL, I LAGS V by 90° (P_avg = 0). Pure C → X_C = 1/(2πfC), I LEADS V by 90° (P_avg = 0). Series RLC: Z = √[R² + (X_L − X_C)²], tanφ = (X_L − X_C)/R, Power Factor cosφ = R/Z.",
                "3. Power Triangle & Power Factor: Apparent Power S = V·I (VA), Active/Real Power P = V·I·cosφ = I²R (Watts), Reactive Power Q = V·I·sinφ (VAR), related by S² = P² + Q². Low lagging power factor increases line current I = P/(V cosφ), causing higher I²R losses, worse voltage regulation, and larger kVA equipment rating—corrected using parallel capacitor banks.",
                "4. Series Resonance (Acceptor Circuit) vs Parallel Resonance (Rejector Circuit): Series RLC resonates at f_r = 1/(2π√(LC)) where Z_min = R, I_max = V/R, cosφ = 1, Bandwidth BW = R/(2πL) = f_r/Q, and Quality Factor Q = (1/R)√(L/C) = V_L/V = V_C/V (Voltage magnification!). Practical Parallel (Tank) circuit (coil R–L in parallel with C) resonates at f_r = (1/2π)√[1/(LC) − R²/L²], Dynamic Impedance Z_D = L/(C·R) (MAXIMUM impedance, MINIMUM line current, cosφ = 1)."
            ),
            beginnerExplanation = listOf(
                "AC Circuits is one of the top-tested subtopics in BHEL Supervisor Trainee Electrical—covering RMS/Average/Form Factor, RLC impedance, Power Triangle, and Series/Parallel Resonance.",
                "Learn the phrase 'CIVIL': in a Capacitor (C), I comes before V (I leads V); in an Inductor (L), V comes before I (I lags V)!"
            ),
            definitions = listOf(
                DefinitionItem("RMS Value (Effective Value)", "Equivalent steady DC value producing the exact same heat in a given resistor over one cycle (V_rms = 0.707 V_m for sine)."),
                DefinitionItem("Form Factor (K_f) & Peak Factor (K_p)", "K_f = RMS / Avg (1.11 for sine); K_p = Peak / RMS (1.414 for sine)."),
                DefinitionItem("Power Factor (cosφ)", "Ratio of active power to apparent power (P/S = R/Z); cosine of phase angle between voltage and current."),
                DefinitionItem("Quality Factor (Q) & Bandwidth (BW)", "Q = 2π(Max Energy Stored / Energy Dissipated per cycle) = f_r / BW; sharper selectivity means higher Q and narrower BW.")
            ),
            diagramType = DiagramType.RLC_AC_PHASOR,
            diagramCaption = "Series R–L–C AC Circuit & Impedance Triangle (Z² = R² + (XL − XC)², cosφ = R/Z)",
            equationsAndDerivations = listOf(
                EquationDerivationItem(
                    title = "Series Resonance Frequency, Q-Factor & Bandwidth",
                    equation = "f_r = 1 / (2π√LC)   |   Q = (1/R)√(L/C)   |   BW = f₂ − f₁ = R / (2πL) = f_r / Q",
                    derivationSteps = listOf(
                        "Step 1: At series resonance, net reactance vanishes: X_L = X_C ⇒ ω_r L = 1 / (ω_r C).",
                        "Step 2: Solve for ω_r: ω_r² = 1/(LC) ⇒ f_r = 1 / (2π√LC).",
                        "Step 3: Voltage magnification Q = V_L / V = (I·ω_r L) / (I·R) = ω_r L / R = (1/R)√(L/C).",
                        "Step 4: At half-power (−3 dB) points, I = I_max/√2 ⇒ |X_L − X_C| = R, yielding BW = R/(2πL) = f_r/Q and f_r = √(f₁·f₂)."
                    ),
                    symbolsAndUnits = "f_r: Resonant frequency (Hz); L (H); C (F); R (Ω); Q: Quality factor (unitless); BW: Bandwidth (Hz)"
                ),
                EquationDerivationItem(
                    title = "Practical Parallel Tank Circuit Dynamic Impedance",
                    equation = "Z_D = L / (C · R)   at   f_r = (1/2π)√[(1/LC) − (R²/L²)]",
                    derivationSteps = listOf(
                        "Step 1: Total admittance Y = 1/(R + jωL) + jωC = [R/(R² + ω²L²)] + j[ωC − ωL/(R² + ω²L²)].",
                        "Step 2: Set imaginary part (susceptance) to zero: ωC = ωL / (R² + ω²L²) ⇒ R² + ω²L² = L/C.",
                        "Step 3: Solve for f_r = (1/2π)√(1/LC − R²/L²). Substitute R² + ω²L² = L/C into real admittance: G = R/(L/C) = CR/L.",
                        "Step 4: Dynamic impedance Z_D = 1/G = L / (C·R) (purely resistive & MAXIMUM!)."
                    ),
                    symbolsAndUnits = "Z_D: Dynamic impedance at parallel resonance (Ω); L (H); C (F); R (Ω)"
                )
            ),
            formulas = listOf(
                FormulaItem("Sine Wave Factors", "V_rms = V_m/√2 = 0.707V_m | V_avg = 2V_m/π = 0.637V_m | K_f = 1.11 | K_p = 1.414", "Half-wave rectified: V_rms = V_m/2, V_avg = V_m/π, K_f = 1.57"),
                FormulaItem("Reactance & Impedance", "X_L = 2πfL  |  X_C = 1/(2πfC)  |  Z = √[R² + (X_L − X_C)²]", "All in Ohms (Ω)"),
                FormulaItem("AC Power Triangle", "S = VI (VA)  |  P = VI cosφ (W)  |  Q = VI sinφ (VAR)  |  S² = P² + Q²", "cosφ = R/Z = P/S"),
                FormulaItem("Series Resonance", "f_r = 1/(2π√LC) | Q = (1/R)√(L/C) | BW = f_r/Q = R/(2πL) | f_r = √(f₁f₂)", "Z_min = R, I_max = V/R (Acceptor)"),
                FormulaItem("Parallel Resonance (Tank)", "Z_D = L/(CR)  |  f_r = (1/2π)√(1/LC − R²/L²)", "Z_max = Z_D, I_min = V/Z_D (Rejector)")
            ),
            assumptionsAndLimitations = listOf(
                "Phasor notation (Z = R + jX) applies ONLY to linear circuits operating at a SINGLE sinusoidal frequency in steady state.",
                "Series resonance voltage V_L = Q·V can be MUCH higher than the supply voltage V (dangerous insulation stress in power systems!).",
                "Half-power frequencies f₁, f₂ obey geometric mean f_r = √(f₁f₂) exactly; arithmetic mean (f₁+f₂)/2 is only an approximation for high Q (≥ 10)."
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    difficultyTier = NumericalTier.EASY,
                    methodHint = "Compare standard form v(t) = V_m sin(2πft + φ) term-by-term to extract V_m and f immediately.",
                    problem = "An AC voltage is given by v(t) = 282.8 sin(314.16t + 30°) V. Find its RMS value, frequency, time period, and instantaneous value at t = 0.",
                    given = "V_m = 282.8 V, ω = 314.16 rad/s, φ = 30°",
                    formulaUsed = "V_rms = V_m / √2;  f = ω / (2π);  T = 1/f",
                    steps = listOf(
                        "Step 1: V_rms = 282.8 / 1.414 = 200 V.",
                        "Step 2: f = 314.16 / (2 × 3.1416) = 50 Hz.",
                        "Step 3: T = 1 / 50 = 0.02 s = 20 ms.",
                        "Step 4: At t = 0: v(0) = 282.8 × sin(30°) = 282.8 × 0.5 = 141.4 V."
                    ),
                    finalAnswer = "V_rms = 200 V, f = 50 Hz, T = 20 ms, v(0) = 141.4 V"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.MODERATE,
                    methodHint = "Find net reactance X = X_L − X_C first, then Z = √(R² + X²), I = V/Z, cosφ = R/Z, P = I²R.",
                    problem = "A series RLC circuit with R = 6 Ω, X_L = 14 Ω, and X_C = 6 Ω is connected across a 200 V, 50 Hz AC supply. Calculate impedance Z, current I, power factor, and active power consumed.",
                    given = "R = 6 Ω, X_L = 14 Ω, X_C = 6 Ω, V = 200 V",
                    formulaUsed = "Z = √[R² + (X_L − X_C)²];  I = V/Z;  cosφ = R/Z;  P = I²R",
                    steps = listOf(
                        "Step 1: Net reactance X = 14 − 6 = 8 Ω (inductive, since X_L > X_C).",
                        "Step 2: Z = √(6² + 8²) = √(36 + 64) = 10 Ω.",
                        "Step 3: I = 200 / 10 = 20 A.",
                        "Step 4: Power factor cosφ = R / Z = 6 / 10 = 0.6 lagging. Active power P = I²R = 20² × 6 = 2400 W (2.4 kW)."
                    ),
                    finalAnswer = "Z = 10 Ω, I = 20 A, pf = 0.6 lagging, P = 2.4 kW"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.DIFFICULT,
                    methodHint = "At series resonance, I = V/R, V_C = Q·V, and BW = f_r / Q. Watch the micro/milli prefixes carefully!",
                    problem = "A series RLC circuit has R = 10 Ω, L = 0.1 H, and C = 10 µF connected across a 100 V variable-frequency source. Calculate (a) resonant frequency f_r, (b) Q-factor, (c) voltage across the capacitor at resonance, and (d) bandwidth BW.",
                    given = "R = 10 Ω, L = 0.1 H, C = 10 × 10⁻⁶ F, V = 100 V",
                    formulaUsed = "f_r = 1/(2π√LC);  Q = (1/R)√(L/C);  V_C = Q·V;  BW = R/(2πL)",
                    steps = listOf(
                        "Step 1: √(LC) = √(0.1 × 10 × 10⁻⁶) = √(10⁻⁶) = 10⁻³ s ⇒ f_r = 1 / (2π × 10⁻³) ≈ 159.15 Hz.",
                        "Step 2: Q = (1/10) × √(0.1 / 10⁻⁵) = 0.1 × √(10⁴) = 0.1 × 100 = 10.",
                        "Step 3: Voltage across C (and L) at resonance: V_C = Q × V = 10 × 100 = 1000 V (10× supply!).",
                        "Step 4: Bandwidth BW = f_r / Q = 159.15 / 10 ≈ 15.92 Hz."
                    ),
                    finalAnswer = "f_r = 159.2 Hz, Q = 10, V_C = 1000 V, BW = 15.92 Hz"
                )
            ),
            practicalApplications = listOf(
                "Tuning radio/communication receivers (series acceptor vs parallel rejector filter circuits).",
                "Industrial power factor improvement using capacitor banks to avoid utility kVA penalties.",
                "Avoiding accidental series ferroresonance in lightly loaded HV transformers and cables."
            ),
            comparisons = listOf(
                ComparisonTable(
                    title = "Series Resonance vs Parallel Resonance",
                    headerA = "Series Resonance (Acceptor)",
                    headerB = "Parallel Resonance (Rejector)",
                    rows = listOf(
                        ComparisonRow("Impedance at f_r", "MINIMUM (Z = R)", "MAXIMUM (Z_D = L / CR)"),
                        ComparisonRow("Supply Current at f_r", "MAXIMUM (I = V / R)", "MINIMUM (I = V / Z_D)"),
                        ComparisonRow("Power Factor at f_r", "Unity (cosφ = 1)", "Unity (cosφ = 1)"),
                        ComparisonRow("Magnified Quantity", "VOLTAGE (V_L = V_C = Q·V)", "CURRENT (I_L ≈ I_C = Q·I)"),
                        ComparisonRow("Below f_r Behavior", "Capacitive (Leading pf)", "Inductive (Lagging pf)")
                    )
                )
            ),
            bhelFactsAndTraps = listOf(
                "BHEL Trap #1: Below series resonant frequency f_r, X_C > X_L ⇒ circuit is CAPACITIVE (leading pf). Above f_r, X_L > X_C ⇒ INDUCTIVE (lagging pf). Parallel resonance is the EXACT OPPOSITE!",
                "BHEL Trap #2: Pure inductor and pure capacitor both consume ZERO average active power (P = VI cos 90° = 0).",
                "BHEL Trap #3: Peak factor of a sine wave is 1.414 (√2) and Form factor is 1.11—do NOT swap them! For a square wave BOTH are 1.0.",
                "BHEL Trap #4: Dynamic impedance of a parallel RLC tank is L/(CR), independent of frequency directly, and purely resistive."
            ),
            formulaRevisionSheet = listOf(
                "Sine: RMS = 0.707 V_m | Avg = 0.637 V_m | K_f = 1.11 | K_p = 1.414",
                "Square: K_f = 1, K_p = 1  |  Triangular: K_f = 1.155, K_p = 1.732  |  Half-wave sine: K_f = 1.57, K_p = 2",
                "Z = √[R² + (X_L − X_C)²]  |  P = VI cosφ, Q = VI sinφ, S = VI = √(P² + Q²)",
                "Series Res: f_r = 1/(2π√LC), Q = (1/R)√(L/C), BW = f_r/Q = R/(2πL), f_r = √(f₁f₂)",
                "Parallel Res: Z_D = L/(CR), f_r = (1/2π)√(1/LC − R²/L²)"
            ),
            examPoints = listOf(
                "Form factor = RMS / Average = 1.11 for sine wave; Peak factor = Max / RMS = 1.414.",
                "Series resonance = Acceptor (Z_min = R, V magnification); Parallel resonance = Rejector (Z_max = L/CR, I magnification).",
                "Below f_r, a series RLC circuit is capacitive (leading pf); above f_r it is inductive (lagging pf)."
            ),
            commonMistakes = listOf(
                "Swapping Form Factor (1.11) and Peak Factor (1.414).",
                "Forgetting that resonant frequency f_r = √(f₁·f₂) is the geometric mean of half-power frequencies."
            ),
            conceptTestMcqs = listOf(
                LessonMcq(
                    id = "gold_bee7_c1",
                    question = "What are the Form Factor and Peak Factor of a pure sinusoidal waveform respectively?",
                    options = listOf("1.414 and 1.11", "1.11 and 1.414", "1.0 and 1.0", "1.57 and 2.0"),
                    correctIndex = 1,
                    explanation = "Form Factor = RMS / Avg = 0.707 / 0.637 = 1.11. Peak Factor = Max / RMS = 1 / 0.707 = √2 = 1.414.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Sinusoidal Form Factor and Peak Factor",
                    formulaRequired = "K_f = RMS/Avg;  K_p = Peak/RMS",
                    commonTrap = "Reversing the pair as 1.414 and 1.11",
                    prerequisiteConcept = "RMS and average values of sine wave",
                    misunderstandingNote = "Peak Factor is ALWAYS larger than Form Factor for a sine wave (1.414 > 1.11).",
                    alternativeExplanation = "Peak/RMS = √2 = 1.414 (so Peak Factor = 1.414, listed second); Form Factor = 1.11 (listed first).",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee7_c2",
                    question = "At resonance in a SERIES R–L–C circuit, the circuit impedance is:",
                    options = listOf("Maximum and purely resistive", "Minimum and equal to R", "Zero", "Purely inductive"),
                    correctIndex = 1,
                    explanation = "At series resonance, X_L = X_C so net reactance (X_L − X_C) = 0, giving minimum impedance Z_min = R.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Series resonance impedance",
                    formulaRequired = "Z = √[R² + (X_L − X_C)²]",
                    commonTrap = "Saying impedance is zero (forgetting R!) or confusing with parallel resonance (maximum)",
                    prerequisiteConcept = "Series RLC impedance",
                    misunderstandingNote = "Reactance becomes zero, NOT total impedance—the resistor R is still in the circuit, so Z_min = R!",
                    alternativeExplanation = "Plug X_L = X_C into Z = √(R² + 0²) = R, which is the smallest possible value Z can ever take.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee7_c3",
                    question = "What is the average active power consumed by a pure 100 µF capacitor connected across a 230 V, 50 Hz AC supply?",
                    options = listOf("1662 W", "230 W", "Zero", "100 W"),
                    correctIndex = 2,
                    explanation = "In a pure capacitor, current leads voltage by 90° ⇒ Active power P = VI cos(90°) = 0 W (energy merely shuttles back and forth as reactive power Q).",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Active power in pure reactive elements",
                    formulaRequired = "P = V·I·cosφ",
                    commonTrap = "Calculating V²/X_C (which gives Reactive Power Q in VAR, not Active Power P in Watts!)",
                    prerequisiteConcept = "AC power triangle",
                    misunderstandingNote = "V²/X_C gives Reactive Power (VAR), NOT real power (Watts). Pure L and pure C never dissipate real heat power!",
                    alternativeExplanation = "Only Resistance R dissipates active power P = I²R. Pure C has R = 0 → P = 0 W.",
                    isConceptGate = true
                )
            ),
            bhelLevelMcqs = listOf(
                LessonMcq(
                    id = "gold_bee7_b1",
                    question = "A series RLC circuit operates at a frequency LOWER than its resonant frequency f_r. Which statement correctly describes its behavior?",
                    options = listOf(
                        "X_L > X_C, so the circuit is inductive with lagging power factor",
                        "X_C > X_L, so the circuit is capacitive with leading power factor",
                        "X_L = X_C, so power factor is unity",
                        "Current is at its maximum value"
                    ),
                    correctIndex = 1,
                    explanation = "When f < f_r, X_L = 2πfL drops while X_C = 1/(2πfC) rises ⇒ X_C > X_L. Hence the series circuit is net capacitive and draws LEADING current.",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Series RLC frequency response below and above resonance",
                    formulaRequired = "X_L = 2πfL;  X_C = 1/(2πfC)",
                    commonTrap = "Confusing series RLC (capacitive below f_r) with parallel RLC (inductive below f_r)",
                    prerequisiteConcept = "Frequency dependence of X_L and X_C",
                    misunderstandingNote = "Test f → 0 (DC): at very low frequency, X_C → ∞ dominates the series string, so below f_r a series RLC is ALWAYS capacitive!",
                    alternativeExplanation = "Lower f makes X_C huge and X_L tiny → Capacitor wins in series → Leading power factor."
                ),
                LessonMcq(
                    id = "gold_bee7_b2",
                    question = "A practical parallel resonant circuit consists of a coil of R = 20 Ω, L = 40 mH in parallel with a capacitor C = 10 µF. What is its dynamic impedance Z_D at resonance?",
                    options = listOf("200 Ω", "400 Ω", "20 Ω", "800 Ω"),
                    correctIndex = 0,
                    explanation = "Dynamic impedance Z_D = L / (C·R) = (40 × 10⁻³) / (10 × 10⁻⁶ × 20) = 0.04 / 0.0002 = 200 Ω.",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Parallel resonance dynamic impedance",
                    formulaRequired = "Z_D = L / (C · R)",
                    commonTrap = "Slipping a decimal place between mH (10⁻³) and µF (10⁻⁶)",
                    prerequisiteConcept = "Parallel tank circuit resonance",
                    misunderstandingNote = "Write powers of 10 cleanly: 40×10⁻³ / (200×10⁻⁶) = (40/200) × 10³ = 0.2 × 1000 = 200 Ω.",
                    alternativeExplanation = "L/C = 40×10⁻³ / 10⁻⁵ = 4000. Divide by R = 20 Ω → Z_D = 4000 / 20 = 200 Ω.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee7_b3",
                    question = "A series RLC circuit has upper and lower half-power (−3 dB) frequencies of f₂ = 1600 Hz and f₁ = 900 Hz. What are its resonant frequency f_r and Quality factor Q?",
                    options = listOf(
                        "f_r = 1250 Hz, Q = 1.79",
                        "f_r = 1200 Hz, Q = 1.71",
                        "f_r = 1200 Hz, Q = 2.50",
                        "f_r = 1440 Hz, Q = 2.06"
                    ),
                    correctIndex = 1,
                    explanation = "Exact resonant frequency is the geometric mean: f_r = √(f₁·f₂) = √(900 × 1600) = 30 × 40 = 1200 Hz. Bandwidth BW = f₂ − f₁ = 1600 − 900 = 700 Hz. Quality factor Q = f_r / BW = 1200 / 700 ≈ 1.71.",
                    difficultyLevel = QuestionDifficultyLevel.L4_CHALLENGING,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Exact geometric-mean resonance relation & Q-factor",
                    formulaRequired = "f_r = √(f₁·f₂);  BW = f₂ − f₁;  Q = f_r / BW",
                    commonTrap = "Using arithmetic mean (900+1600)/2 = 1250 Hz when Q is low (<10)!",
                    prerequisiteConcept = "Half-power frequencies and bandwidth",
                    misunderstandingNote = "Arithmetic mean (f₁+f₂)/2 is ONLY an approximation for very narrow high-Q filters (Q ≥ 10). The EXACT identity is ALWAYS geometric mean √(f₁·f₂)!",
                    alternativeExplanation = "Notice 900 = 30² and 1600 = 40²—the examiner chose perfect squares specifically so you compute √(900×1600) = 30×40 = 1200 Hz!",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee7_b4",
                    question = "Match List-I (Waveform) with List-II (Form Factor K_f):\nP. Pure Sine Wave           — 1. 1.00\nQ. Square / Rectangular Wave — 2. 1.11\nR. Triangular Wave          — 3. 1.155\nS. Half-Wave Rectified Sine — 4. 1.57",
                    options = listOf(
                        "P-2, Q-1, R-3, S-4",
                        "P-1, Q-2, R-3, S-4",
                        "P-2, Q-1, R-4, S-3",
                        "P-3, Q-1, R-2, S-4"
                    ),
                    correctIndex = 0,
                    explanation = "Sine = 1.11 (2); Square = 1.00 (1); Triangular = 2/√3 = 1.155 (3); Half-wave rectified sine = π/2 = 1.57 (4).",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.MATCH_FOLLOWING,
                    conceptTested = "Form factors of standard engineering waveforms",
                    formulaRequired = "K_f = RMS / Avg",
                    commonTrap = "Swapping Triangular (1.155) and Half-wave sine (1.57)",
                    prerequisiteConcept = "RMS and average definitions",
                    misunderstandingNote = "Rank them from flattest to spikiest: Square (1.00) < Sine (1.11) < Triangular (1.155) < Half-wave sine (1.57)!",
                    alternativeExplanation = "More spiky/gapped waveforms always have higher Form Factor: 1.00 < 1.11 < 1.155 < 1.57."
                )
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "gold_bee7_legacy_1",
                    question = "The dynamic impedance of a parallel RLC resonant circuit is given by:",
                    options = listOf("CR/L", "L/(CR)", "√(L/C)", "1/(2π√LC)"),
                    correctIndex = 1,
                    explanation = "At parallel resonance, dynamic impedance Z_D = L / (C·R)."
                )
            ),
            shortRevisionNotes = listOf(
                "Sine: V_rms = 0.707 V_m, V_avg = 0.637 V_m, K_f = 1.11, K_p = 1.414.",
                "Series Res: f_r = 1/(2π√LC), Z_min = R, Q = (1/R)√(L/C), BW = f_r/Q, f_r = √(f₁f₂).",
                "Parallel Res: Z_D = L/(CR), minimum line current, unity pf.",
                "Below f_r: Series RLC is Capacitive; Parallel RLC is Inductive."
            ),
            pyq2025References = listOf(
                "2025 Shift 1 Tech Q.54 (AC Circuits, RLC Impedance, Resonance & Power Factor)"
            )
        ),

        // =========================================================================
        // SUBTOPIC 8: Transients
        // =========================================================================
        "ee_01_basic_ee_sub_8" to SubtopicLesson(
            subtopicId = "ee_01_basic_ee_sub_8",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            title = "Transients",
            isGoldStandard = true,
            prerequisites = listOf(
                "Capacitor law i = C(dv/dt) and Inductor law v = L(di/dt)",
                "Exponential function e⁻ˣ (e⁰ = 1, e⁻¹ ≈ 0.368, 1 − e⁻¹ ≈ 0.632, e⁻⁵ ≈ 0.0067)",
                "Steady-state DC equivalent of L (short) and C (open)"
            ),
            exactDefinition = "An electrical transient is the temporary, time-varying natural response of a circuit containing energy-storage elements (L and/or C) when a switching operation, fault, or sudden load change occurs, transitioning smoothly from initial conditions at t = 0⁺ to the final steady state as t → ∞. First-order RL and RC circuits transition exponentially governed by their Time Constant τ (τ_RL = L/R, τ_RC = R·C).",
            physicalMeaningAndPrinciple = "Because stored energy (½LI² or ½CV²) cannot jump instantaneously with finite power, two golden continuity laws govern every switching event at t = 0⁺: (1) Inductor current CANNOT jump instantaneously: i_L(0⁺) = i_L(0⁻) (an uncharged inductor acts as an OPEN circuit at t = 0⁺, then becomes a SHORT circuit at t = ∞!). (2) Capacitor voltage CANNOT jump instantaneously: v_C(0⁺) = v_C(0⁻) (an uncharged capacitor acts as a SHORT circuit at t = 0⁺, then becomes an OPEN circuit at t = ∞!). Every transient is practically 99.3% complete after 5 time constants (5τ).",
            detailedExplanation = listOf(
                "1. Initial (t = 0⁺) vs Final (t = ∞) Switching Table (Exam Lifesaver!): Uncharged Inductor → OPEN at t = 0⁺, SHORT at t = ∞. Uncharged Capacitor → SHORT at t = 0⁺, OPEN at t = ∞. If pre-charged with I₀ or V₀, at t = 0⁺ replace L with a constant current source I₀ and C with a constant voltage source V₀!",
                "2. Series R–L DC Step Response (Time Constant τ = L / R): Growth of current: i(t) = (V/R)(1 − e^(−t/τ)). Inductor voltage decays from V to 0: v_L(t) = V·e^(−t/τ). Initial rate of rise (di/dt at t = 0⁺) = V / L (independent of R!). Source-free decay from I₀: i(t) = I₀·e^(−t/τ).",
                "3. Series R–C DC Step Response (Time Constant τ = R · C): Capacitor voltage rises smoothly: v_C(t) = V(1 − e^(−t/τ)). Charging current starts at V/R and decays exponentially to zero: i(t) = (V/R)·e^(−t/τ). Initial rate of voltage rise (dv_C/dt at t = 0⁺) = V / (RC) = V / τ. Source-free discharge from V₀: v_C(t) = V₀·e^(−t/τ).",
                "4. Physical Meaning of Time Constant τ & 5τ Rule: During growth, after 1τ the quantity reaches (1 − e⁻¹) = 63.2% of its final value; during decay, after 1τ it drops to e⁻¹ = 36.8% of its initial value. Equivalently, τ is the time required to reach final value IF the initial rate of change stayed constant. After 5τ, transient error is < 0.7% (steady state reached).",
                "5. Second-Order RLC Damping Cases: Characteristic equation s² + (R/L)s + 1/(LC) = 0 with damping ratio ζ = (R/2)√(C/L). Underdamped (ζ < 1, R < 2√(L/C)) → decaying oscillations; Critically damped (ζ = 1, R = 2√(L/C)) → fastest return with NO overshoot; Overdamped (ζ > 1, R > 2√(L/C)) → sluggish non-oscillatory decay."
            ),
            beginnerExplanation = listOf(
                "Transients test what happens right after a switch closes (t = 0⁺), after one time constant (t = τ), and after a long time (t = ∞).",
                "Never memorize 20 separate equations—use the Universal First-Order Formula: x(t) = x(∞) + [x(0⁺) − x(∞)]·e^(−t/τ)!"
            ),
            definitions = listOf(
                DefinitionItem("Time Constant (τ)", "Time for a rising transient to reach 63.2% of final value, or decaying transient to fall to 36.8% of initial value (τ = L/R for RL; τ = RC for RC)."),
                DefinitionItem("Natural vs Forced Response", "Natural (transient) response decays to zero depending only on R, L, C; Forced (steady-state) response persists and matches source shape."),
                DefinitionItem("Critical Damping (Series RLC)", "Boundary condition R = 2√(L/C) (ζ = 1) giving the fastest possible settling without oscillations.")
            ),
            diagramType = DiagramType.CAPACITOR_TRANSIENT,
            diagramCaption = "First-Order Exponential Growth 1 − e^(−t/τ) (63.2% at τ) & Decay e^(−t/τ) (36.8% at τ)",
            equationsAndDerivations = listOf(
                EquationDerivationItem(
                    title = "Universal First-Order Transient Equation",
                    equation = "x(t) = x(∞) + [x(0⁺) − x(∞)] · e^(−t/τ)",
                    derivationSteps = listOf(
                        "Step 1: Find initial value x(0⁺) using continuity: i_L(0⁺) = i_L(0⁻), v_C(0⁺) = v_C(0⁻).",
                        "Step 2: Find final steady-state value x(∞) by setting L = short and C = open.",
                        "Step 3: Find Thevenin resistance R_th seen by the single L or C with independent sources deactivated → τ = L/R_th or R_th·C.",
                        "Step 4: Plug into x(∞) + [x(0⁺) − x(∞)]·e^(−t/τ). Works for EVERY first-order RL or RC circuit!"
                    ),
                    symbolsAndUnits = "x(0⁺): Value just after switching; x(∞): Final steady value; τ: Time constant (seconds)"
                ),
                EquationDerivationItem(
                    title = "Series RLC Critical Damping Resistance",
                    equation = "ζ = (R / 2) · √(C / L)   ⇒   R_critical = 2 · √(L / C)",
                    derivationSteps = listOf(
                        "Step 1: KVL yields L(d²i/dt²) + R(di/dt) + (1/C)i = 0 ⇒ s² + (R/L)s + 1/(LC) = 0.",
                        "Step 2: Discriminant Δ = (R/L)² − 4/(LC) = 0 for repeated real roots (critical damping).",
                        "Step 3: Solve ⇒ R²/L² = 4/(LC) ⇒ R_critical = 2√(L/C)."
                    ),
                    symbolsAndUnits = "ζ: Damping ratio (unitless); R_critical: Critical resistance (Ω); L (H); C (F)"
                )
            ),
            formulas = listOf(
                FormulaItem("RL & RC Time Constants", "τ_RL = L / R_th   |   τ_RC = R_th · C", "SI unit: seconds (s)"),
                FormulaItem("Growth & Decay Milestones", "At t = τ: Growth = 63.2%, Decay = 36.8%  |  At t = 5τ: 99.3% complete", "e⁻¹ = 0.3679; 1 − e⁻¹ = 0.6321"),
                FormulaItem("Initial Derivatives", "RL: (di/dt)₀⁺ = V / L   |   RC: (dv_C/dt)₀⁺ = V / (RC)", "Initial RL slope depends ONLY on V and L!"),
                FormulaItem("Energy During RC Charging", "Energy stored in C = ½CV²  |  Energy lost in R = ½CV²  |  Source = CV²", "Charging efficiency of RC from DC step is ALWAYS 50% (independent of R!)"),
                FormulaItem("Series RLC Critical Damping", "R_crit = 2√(L/C)   |   Parallel RLC: R_crit = ½√(L/C)", "Note series vs parallel factor (2 vs ½)!")
            ),
            assumptionsAndLimitations = listOf(
                "Purely resistive networks have NO energy storage elements and therefore produce NO transients—voltages and currents jump instantly.",
                "When charging an uncharged capacitor from a constant DC voltage source through ANY series resistor R, EXACTLY 50% of source energy is lost as heat in R—even if R is very small!",
                "If a circuit has multiple resistors around L or C, ALWAYS use Thevenin resistance R_th looking from the L or C terminals to compute τ."
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    difficultyTier = NumericalTier.EASY,
                    methodHint = "Compute τ = L/R first, then final steady current I_∞ = V/R, then apply 63.2% at t = τ.",
                    problem = "A coil of resistance 20 Ω and inductance 4 H is suddenly connected across a 100 V DC supply. Find (a) time constant τ, (b) initial rate of rise of current, and (c) current after 0.2 seconds.",
                    given = "R = 20 Ω, L = 4 H, V = 100 V, t = 0.2 s",
                    formulaUsed = "τ = L/R;  (di/dt)₀⁺ = V/L;  i(t) = (V/R)(1 − e^(−t/τ))",
                    steps = listOf(
                        "Step 1: τ = L / R = 4 / 20 = 0.2 seconds.",
                        "Step 2: Initial slope (di/dt)₀⁺ = V / L = 100 / 4 = 25 A/s.",
                        "Step 3: Final steady current I_∞ = 100 / 20 = 5 A. Notice t = 0.2 s = 1·τ!",
                        "Step 4: i(τ) = 0.632 × 5 A = 3.16 A."
                    ),
                    finalAnswer = "τ = 0.2 s,  (di/dt)₀⁺ = 25 A/s,  i(0.2 s) = 3.16 A"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.MODERATE,
                    methodHint = "Find R_th across the capacitor terminals first (short the DC source) to get the true time constant τ = R_th·C!",
                    problem = "A 50 µF capacitor is charged through a 2 kΩ resistor in series, while a 2 kΩ resistor is also connected in parallel across the capacitor. Find the time constant of this RC circuit.",
                    given = "C = 50 × 10⁻⁶ F, R₁ = 2 kΩ, R₂ = 2 kΩ (in parallel as seen from C)",
                    formulaUsed = "R_th = R₁ || R₂;   τ = R_th · C",
                    steps = listOf(
                        "Step 1: Deactivate DC supply (short) and look into the capacitor terminals: R₁ and R₂ are in PARALLEL.",
                        "Step 2: R_th = 2 kΩ || 2 kΩ = 1 kΩ = 1000 Ω.",
                        "Step 3: τ = R_th × C = 1000 × 50 × 10⁻⁶ = 0.05 s = 50 ms."
                    ),
                    finalAnswer = "Time constant τ = 50 ms (0.05 s)"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.DIFFICULT,
                    methodHint = "For series RLC damping, compare given R against R_crit = 2√(L/C).",
                    problem = "A series RLC circuit has L = 0.5 H and C = 50 µF. Find the value of resistance R required for critical damping. What type of transient response occurs if R = 100 Ω?",
                    given = "L = 0.5 H, C = 50 × 10⁻⁶ F",
                    formulaUsed = "R_crit = 2 · √(L / C)",
                    steps = listOf(
                        "Step 1: Compute L / C = 0.5 / (50 × 10⁻⁶) = 0.5 / (5 × 10⁻⁵) = 10,000.",
                        "Step 2: √(L/C) = √10,000 = 100 Ω.",
                        "Step 3: R_crit = 2 × 100 = 200 Ω.",
                        "Step 4: Since 100 Ω < 200 Ω (ζ = 0.5 < 1), the circuit is UNDERDAMPED (oscillatory decaying response)."
                    ),
                    finalAnswer = "R_crit = 200 Ω; at R = 100 Ω the response is Underdamped"
                )
            ),
            practicalApplications = listOf(
                "Circuit breaker Transient Recovery Voltage (TRV) and switching overvoltages on EHV lines.",
                "RC snubber circuits protecting SCRs/IGBTs from high dv/dt false triggering.",
                "Transformer magnetizing inrush currents when energized near voltage zero-crossing."
            ),
            comparisons = listOf(
                ComparisonTable(
                    title = "Uncharged Inductor vs Uncharged Capacitor Switching Behavior",
                    headerA = "Inductor (L) — Continuity of i_L",
                    headerB = "Capacitor (C) — Continuity of v_C",
                    rows = listOf(
                        ComparisonRow("At t = 0⁺ (Just switched)", "OPEN circuit (i_L = 0)", "SHORT circuit (v_C = 0)"),
                        ComparisonRow("At t = ∞ (Steady DC)", "SHORT circuit (v_L = 0)", "OPEN circuit (i_C = 0)"),
                        ComparisonRow("Time Constant τ", "τ = L / R_th", "τ = R_th · C"),
                        ComparisonRow("Opposes Sudden Change In", "CURRENT (i_L)", "VOLTAGE (v_C)")
                    )
                )
            ),
            bhelFactsAndTraps = listOf(
                "BHEL Trap #1: At t = 0⁺, an uncharged capacitor acts as a SHORT circuit (NOT open!), and an uncharged inductor acts as an OPEN circuit (NOT short!). They flip roles at t = ∞.",
                "BHEL Trap #2: Charging an uncharged capacitor from a DC battery through ANY resistor R ALWAYS dissipates ½CV² in R (50% efficiency), regardless of R's value!",
                "BHEL Trap #3: Pure resistive circuits have ZERO transient duration (instantaneous steady state).",
                "BHEL Trap #4: Increasing R makes an RL circuit FASTER (τ = L/R drops) but makes an RC circuit SLOWER (τ = RC rises)!"
            ),
            formulaRevisionSheet = listOf(
                "Uncharged at t=0⁺: L = Open, C = Short  |  Steady DC t=∞: L = Short, C = Open",
                "τ_RL = L / R_th  |  τ_RC = R_th · C  |  1τ → 63.2% rise / 36.8% decay  |  5τ → 99.3%",
                "Universal First-Order: x(t) = x(∞) + [x(0⁺) − x(∞)]·e^(−t/τ)",
                "Series RLC R_crit = 2√(L/C)  |  RC DC step charging loss = ½CV² (50% η)"
            ),
            examPoints = listOf(
                "τ_RL = L/R and τ_RC = RC; at t = τ rising response reaches 63.2% and decaying response falls to 36.8%.",
                "Uncharged L = Open at t = 0⁺, Short at t = ∞; Uncharged C = Short at t = 0⁺, Open at t = ∞.",
                "Series RLC critical damping occurs at R = 2√(L/C)."
            ),
            commonMistakes = listOf(
                "Confusing t = 0⁺ and t = ∞ states of inductors and capacitors.",
                "Thinking RC time constant is C/R instead of R·C."
            ),
            conceptTestMcqs = listOf(
                LessonMcq(
                    id = "gold_bee8_c1",
                    question = "At the exact instant t = 0⁺ when a DC voltage is switched onto an initially UNCHARGED capacitor, the capacitor behaves as:",
                    options = listOf("An open circuit", "A short circuit", "A constant current source", "An infinite impedance"),
                    correctIndex = 1,
                    explanation = "Since v_C(0⁺) = v_C(0⁻) = 0 V across its terminals regardless of current, an initially uncharged capacitor acts as a SHORT circuit at t = 0⁺.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Initial switching state of uncharged capacitor",
                    formulaRequired = "v_C(0⁺) = v_C(0⁻) = 0 V",
                    commonTrap = "Choosing Open circuit (which is its steady-state t = ∞ behavior!)",
                    prerequisiteConcept = "Continuity of capacitor voltage",
                    misunderstandingNote = "Open circuit happens AFTER it finishes charging (t = ∞). At the very first instant (t = 0⁺) it is empty (0 V across it) → Short circuit!",
                    alternativeExplanation = "Zero voltage across two points = Short circuit! Since v_C starts at 0 V, an uncharged capacitor is a short circuit at t = 0⁺.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee8_c2",
                    question = "What are the time constants of a series R–L circuit and a series R–C circuit respectively?",
                    options = listOf("R/L and R·C", "L/R and R·C", "L·R and C/R", "L/R and C/R"),
                    correctIndex = 1,
                    explanation = "τ_RL = L / R (Henry / Ohm = seconds) and τ_RC = R · C (Ohm × Farad = seconds).",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "RL and RC time constant expressions",
                    formulaRequired = "τ_RL = L/R;  τ_RC = RC",
                    commonTrap = "Writing R/L or C/R",
                    prerequisiteConcept = "Units of R, L, and C",
                    misunderstandingNote = "Check units! Since v = L(di/dt) ⇒ H = Ω·s ⇒ L/R has units of seconds. Since i = C(dv/dt) ⇒ F = s/Ω ⇒ R·C has units of seconds.",
                    alternativeExplanation = "Higher resistance R drains magnetic energy faster (smaller τ = L/R), but restricts capacitor charging flow (larger τ = R·C).",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee8_c3",
                    question = "In a series R–C charging circuit connected to a 100 V DC supply, what is the capacitor voltage after ONE time constant (t = τ)?",
                    options = listOf("36.8 V", "50.0 V", "63.2 V", "86.5 V"),
                    correctIndex = 2,
                    explanation = "v_C(τ) = V(1 − e⁻¹) = 100 × (1 − 0.368) = 63.2 V.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "63.2% growth at one time constant",
                    formulaRequired = "v_C(t) = V(1 − e^(−t/τ))",
                    commonTrap = "Choosing 36.8 V (which is the DECAYING voltage across the resistor, or discharging voltage!)",
                    prerequisiteConcept = "Exponential rise vs decay",
                    misunderstandingNote = "36.8% is what remains on a DECAYING curve; 63.2% is what is reached on a RISING curve (note 63.2 + 36.8 = 100%).",
                    alternativeExplanation = "Capacitor starts at 0 V and RISES toward 100 V: after 1τ it covers 63.2% of the journey → 63.2 V.",
                    isNumerical = true,
                    isConceptGate = true
                )
            ),
            bhelLevelMcqs = listOf(
                LessonMcq(
                    id = "gold_bee8_b1",
                    question = "An uncharged capacitor C is charged to voltage V from a constant DC battery through a series resistor R. The ratio of energy stored in the capacitor to the total energy supplied by the battery is:",
                    options = listOf("Depends on R", "1.0 (100%)", "0.5 (50%)", "0.632 (63.2%)"),
                    correctIndex = 2,
                    explanation = "Total charge transferred Q = CV ⇒ Energy supplied by battery = Q·V = CV². Energy stored in capacitor = ½CV². Ratio = (½CV²)/(CV²) = 0.5 (50%), completely independent of R!",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.APPLICATION,
                    conceptTested = "RC step-charging energy efficiency paradox",
                    formulaRequired = "U_C = ½CV²;  W_battery = QV = CV²",
                    commonTrap = "Thinking reducing R makes charging efficiency approach 100%",
                    prerequisiteConcept = "Capacitor energy and battery work",
                    misunderstandingNote = "Smaller R gives a larger peak current spike for a shorter time—the integral ∫i²R dt STILL equals exactly ½CV²!",
                    alternativeExplanation = "Battery delivers Q at constant full voltage V (work = QV), while capacitor rises linearly from 0 to V (average voltage = V/2, stored = ½QV) → always 50%!"
                ),
                LessonMcq(
                    id = "gold_bee8_b2",
                    question = "A 10 V DC source is switched at t = 0 onto a series circuit of R = 5 Ω and L = 2 H (initially zero current). What is the initial rate of rise of current (di/dt) at t = 0⁺?",
                    options = listOf("2 A/s", "5 A/s", "10 A/s", "2.5 A/s"),
                    correctIndex = 1,
                    explanation = "At t = 0⁺, i(0⁺) = 0, so resistor drop iR = 0 and the ENTIRE 10 V appears across L: L(di/dt)₀⁺ = 10 V ⇒ (di/dt)₀⁺ = V / L = 10 / 2 = 5 A/s.",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Initial derivative (di/dt)₀⁺ in RL transient",
                    formulaRequired = "(di/dt)₀⁺ = V / L",
                    commonTrap = "Dividing V by R (getting final steady current 2 A instead of initial slope 5 A/s)",
                    prerequisiteConcept = "KVL at t = 0⁺",
                    misunderstandingNote = "Notice R = 5 Ω is NOT even used in (di/dt)₀⁺ because current is zero at t = 0⁺, making the drop across R zero!",
                    alternativeExplanation = "KVL: V = iR + L(di/dt). Plug i(0⁺) = 0 → 10 = 0 + 2(di/dt) → di/dt = 5 A/s.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee8_b3",
                    question = "Consider a series R–L–C circuit with L = 1 H and C = 1 F. For which value of resistance R will the natural transient response be CRITICALLY DAMPED?",
                    options = listOf("R = 0.5 Ω", "R = 1.0 Ω", "R = 2.0 Ω", "R = 4.0 Ω"),
                    correctIndex = 2,
                    explanation = "For a series RLC circuit, R_crit = 2√(L/C) = 2√(1/1) = 2.0 Ω. (Note: R < 2 Ω is underdamped; R > 2 Ω is overdamped.)",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Series RLC critical damping condition",
                    formulaRequired = "R_crit = 2√(L/C)",
                    commonTrap = "Forgetting the factor of 2 (choosing 1.0 Ω) or using parallel formula ½√(L/C) (0.5 Ω)",
                    prerequisiteConcept = "Second-order RLC characteristic equation",
                    misunderstandingNote = "For series RLC, ζ = (R/2)√(C/L) = 1 ⇒ R = 2√(L/C).",
                    alternativeExplanation = "Characteristic equation s² + Rs + 1 = 0 has equal roots when R² − 4(1)(1) = 0 ⇒ R = 2 Ω.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee8_b4",
                    question = "Consider the following statements about electrical transients:\nI. A purely resistive network produces no switching transients.\nII. Increasing resistance R in a series RL circuit DECREASES its time constant.\nIII. After 5 time constants (5τ), a first-order transient has completed over 99% of its change.\nIV. In a series RC circuit, increasing R DECREASES its time constant.\nWhich statements are CORRECT?",
                    options = listOf("I, II and III only", "I and IV only", "II, III and IV only", "All I, II, III and IV"),
                    correctIndex = 0,
                    explanation = "Statements I, II (τ_RL = L/R decreases as R increases), and III (1 − e⁻⁵ = 99.3%) are TRUE. Statement IV is FALSE because τ_RC = R·C INCREASES when R increases!",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.MULTIPLE_STATEMENT,
                    conceptTested = "Comprehensive RL vs RC transient behavior",
                    formulaRequired = "τ_RL = L/R;  τ_RC = RC",
                    commonTrap = "Assuming higher R always slows down or always speeds up both RL and RC circuits",
                    prerequisiteConcept = "RL and RC time constants",
                    misunderstandingNote = "Look at where R sits in each formula: denominator in L/R (higher R → smaller τ), numerator in R·C (higher R → larger τ)!",
                    alternativeExplanation = "Statement IV fails immediately because τ_RC = R×C grows proportionally with R, locking Option A."
                )
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "gold_bee8_legacy_1",
                    question = "The time constant of a series RL circuit with R = 10 Ω and L = 2 H is:",
                    options = listOf("20 s", "5 s", "0.2 s", "0.05 s"),
                    correctIndex = 2,
                    explanation = "τ = L / R = 2 / 10 = 0.2 s."
                )
            ),
            shortRevisionNotes = listOf(
                "Uncharged t=0⁺: L = Open, C = Short | Steady DC t=∞: L = Short, C = Open.",
                "τ_RL = L/R_th; τ_RC = R_th·C | At 1τ: 63.2% rise / 36.8% decay | At 5τ: 99.3% done.",
                "RC step charging efficiency = 50% (½CV² lost in R regardless of R).",
                "Series RLC critical damping: R = 2√(L/C)."
            ),
            pyq2025References = listOf(
                "2025 Shift 1 Tech Q.61 (RL/RC Switching Transients & Time Constant)"
            )
        ),

        // =========================================================================
        // SUBTOPIC 9: Harmonic & Polyphase circuits
        // =========================================================================
        "ee_01_basic_ee_sub_9" to SubtopicLesson(
            subtopicId = "ee_01_basic_ee_sub_9",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            title = "Harmonic & Polyphase circuits",
            isGoldStandard = true,
            prerequisites = listOf(
                "Single-phase AC phasors, complex impedance, and power triangle (P, Q, S)",
                "Trigonometric sum/difference identities and 120° phase symmetry",
                "Basic concept of Fourier series (non-sinusoidal periodic waves)"
            ),
            exactDefinition = "A balanced 3-phase polyphase system consists of three sinusoidal EMFs of equal magnitude and frequency displaced by 120° electrically (R–Y–B sequence), connected in Star (Y: V_L = √3 V_ph, I_L = I_ph) or Delta (Δ: V_L = V_ph, I_L = √3 I_ph), delivering constant instantaneous total power P = √3 V_L I_L cosφ. Harmonics are integer-multiple frequency components (n·f₁) present in distorted non-sinusoidal waveforms; in balanced 3-phase systems, triplen harmonics (3rd, 9th, 15th…) are co-phasal (zero-sequence) and circulate inside Delta windings while cancelling in line-to-line voltages.",
            physicalMeaningAndPrinciple = "Why does the entire world generate and transmit 3-phase power instead of single-phase? First, single-phase power pulsates to zero twice every cycle (causing motor vibration), whereas balanced 3-phase total instantaneous power is 100% SMOOTH and CONSTANT! Second, 3-phase requires far less conductor copper for the same power and naturally creates a rotating magnetic field in induction motors. Meanwhile, nonlinear loads (rectifiers, VFDs, saturated cores) distort pure 50 Hz sine waves into fundamental (50 Hz) + odd harmonics (150 Hz 3rd, 250 Hz 5th, 350 Hz 7th). Because 3 × 120° = 360° ≡ 0°, all three phases' 3rd harmonics line up in phase—so they CANCEL out in line-to-line voltages (V_RY = V_R − V_Y) but ADD UP to 3× in a Star neutral wire!",
            detailedExplanation = listOf(
                "1. Balanced Star (Y) vs Delta (Δ) Relations: In STAR, line current equals phase current (I_L = I_ph), while line voltage is √3 times phase voltage and LEADS phase voltage by 30° (V_L = √3 V_ph ∠+30°). In DELTA, line voltage equals phase voltage (V_L = V_ph), while line current is √3 times phase current and LAGS phase current by 30° (I_L = √3 I_ph ∠−30°). Total balanced 3-phase power for BOTH Y and Δ is identical in line quantities: P = √3 V_L I_L cosφ!",
                "2. Power Comparison (Same 3 Impedances Connected in Δ vs Y across same V_L): Moving three identical impedances from Star to Delta triples the power drawn! Proof: P_Δ = 3·(V_L²/Z)cosφ, while P_Y = 3·((V_L/√3)²/Z)cosφ = (V_L²/Z)cosφ ⇒ P_Δ = 3·P_Y (that is the exact reason a Star–Delta motor starter cuts starting current and torque to 1/3!).",
                "3. Two-Wattmeter Method (BHEL Exam Favorite!): Measures 3-phase 3-wire power (balanced OR unbalanced!) using W₁ = V_L I_L cos(30° − φ) and W₂ = V_L I_L cos(30° + φ). Total Active Power P = W₁ + W₂. Total Reactive Power Q = √3(W₁ − W₂). Power factor angle: tanφ = √3(W₁ − W₂) / (W₁ + W₂). Memorize the 4 golden checkpoints: φ = 0° (pf = 1) → W₁ = W₂; φ = 60° (pf = 0.5) → W₂ = 0 (one wattmeter reads zero!); φ > 60° (pf < 0.5) → W₂ is NEGATIVE (reverse pressure coil); φ = 90° (pf = 0) → W₁ = −W₂ (total P = 0).",
                "4. Harmonics in Non-Sinusoidal & 3-Phase Circuits: Total RMS value of a distorted waveform with DC + harmonics: I_rms = √(I₀² + I₁² + I₂² + I₃² + …) where I_n are RMS harmonic components! Total Active Power P = V₀I₀ + V₁I₁cosφ₁ + V₂I₂cosφ₂ + … (ONLY same-frequency harmonics produce average power!). Total Harmonic Distortion THD = √(I₂² + I₃² + …) / I₁. Half-wave symmetry eliminates ALL EVEN harmonics (leaving only odd harmonics: 3rd, 5th, 7th…). In 3-phase: Triplen harmonics (3rd, 9th, 15th) are ZERO-sequence—absent in line-to-line voltage, trapped circulating inside closed Delta windings, and sum to 3I₃ in a 4-wire Star neutral!"
            ),
            beginnerExplanation = listOf(
                "Three-phase polyphase systems and harmonics are high-scoring pillars of the BHEL paper—especially Star/Delta √3 ratios, P_Δ = 3P_Y, the Two-Wattmeter method, and Triplen (3rd) harmonic behavior.",
                "Memorize the 2-Wattmeter angle table (pf = 1, 0.5, <0.5, 0) and the harmonic RMS formula—they yield fast, guaranteed exam marks."
            ),
            definitions = listOf(
                DefinitionItem("Phase Sequence (R–Y–B)", "Order in which the three phase voltages reach their positive maxima (120° apart); reversing any two phases reverses 3-phase motor rotation."),
                DefinitionItem("Triplen Harmonics", "Odd multiples of the 3rd harmonic (3rd, 9th, 15th…); co-phasal (zero-sequence) across all three phases."),
                DefinitionItem("Total Harmonic Distortion (THD)", "Ratio of RMS value of all harmonic components to RMS value of the fundamental component."),
                DefinitionItem("Balanced 3-Phase Load", "Three identical impedances (same magnitude |Z| and same phase angle φ) connected across a balanced 3-phase supply.")
            ),
            diagramType = DiagramType.THREE_PHASE_STAR_DELTA,
            diagramCaption = "3-Phase Balanced Star (VL = √3 Vph ∠+30°) & Delta (IL = √3 Iph ∠−30°): P = √3 VL IL cosφ",
            equationsAndDerivations = listOf(
                EquationDerivationItem(
                    title = "Two-Wattmeter Power & Power Factor Formula",
                    equation = "P = W₁ + W₂   |   Q = √3(W₁ − W₂)   |   tanφ = √3(W₁ − W₂) / (W₁ + W₂)",
                    derivationSteps = listOf(
                        "Step 1: For a balanced lagging load (angle φ), W₁ = V_L I_L cos(30° − φ) and W₂ = V_L I_L cos(30° + φ).",
                        "Step 2: Sum W₁ + W₂ = V_L I_L [2 cos 30° cos φ] = √3 V_L I_L cos φ = P.",
                        "Step 3: Difference W₁ − W₂ = V_L I_L [2 sin 30° sin φ] = V_L I_L sin φ ⇒ √3(W₁ − W₂) = √3 V_L I_L sin φ = Q.",
                        "Step 4: Divide Q / P ⇒ tanφ = √3(W₁ − W₂) / (W₁ + W₂)."
                    ),
                    symbolsAndUnits = "W₁, W₂: Wattmeter readings (W); P: Active power (W); Q: Reactive power (VAR); φ: Load phase angle"
                ),
                EquationDerivationItem(
                    title = "RMS Value & Power of Non-Sinusoidal Harmonic Waveforms",
                    equation = "I_rms = √(I_dc² + I₁² + I₂² + I₃² + …)   |   P = V_dc I_dc + Σ(V_n I_n cosφ_n)",
                    derivationSteps = listOf(
                        "Step 1: Because sine/cosine functions of different integer frequencies are orthogonal over a full fundamental period, all cross-product integrals vanish.",
                        "Step 2: Only squared same-frequency terms survive ⇒ I_rms² = I_dc² + Σ(I_mn²/2) = I_dc² + ΣI_n².",
                        "Step 3: Similarly, a 3rd harmonic voltage multiplied by a fundamental current produces ZERO net average power!"
                    ),
                    symbolsAndUnits = "I_n, V_n: RMS values of nth harmonic (I_n = I_mn/√2); φ_n: Phase angle between nth voltage and current"
                )
            ),
            formulas = listOf(
                FormulaItem("Star (Y) System", "V_L = √3 V_ph (leads by 30°)  |  I_L = I_ph", "Neutral carries I_N = 0 when balanced"),
                FormulaItem("Delta (Δ) System", "V_L = V_ph  |  I_L = √3 I_ph (lags by 30°)", "No neutral point; P_Δ = 3 · P_Y"),
                FormulaItem("3-Phase Power", "P = √3 V_L I_L cosφ  |  Q = √3 V_L I_L sinφ  |  S = √3 V_L I_L", "Identical expression in line values for both Y & Δ!"),
                FormulaItem("2-Wattmeter Checkpoints", "pf=1: W₁=W₂ | pf=0.5: W₂=0 | pf<0.5: W₂<0 | pf=0: W₁=−W₂", "tanφ = √3(W₁−W₂)/(W₁+W₂)"),
                FormulaItem("Harmonic RMS & THD", "I_rms = √(I₀² + Σ(I_mn²/2))  |  THD = √(Σ_{n≥2} I_n²) / I₁", "3rd harmonic neutral current in 4-wire Y: I_N = 3·I₃")
            ),
            assumptionsAndLimitations = listOf(
                "The Two-Wattmeter method works for BOTH balanced AND unbalanced 3-phase 3-wire loads, but the tanφ formula applies ONLY to balanced sinusoidal loads!",
                "Never use the Two-Wattmeter method on a 3-phase 4-wire unbalanced system with neutral current (Blondel's theorem requires n − 1 = 3 wattmeters for 4 wires).",
                "Do NOT confuse peak harmonic amplitude I_m with RMS value I_rms = I_m/√2 when computing total RMS of a harmonic waveform!"
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    difficultyTier = NumericalTier.EASY,
                    methodHint = "Use P = √3 V_L I_L cosφ directly; remember √3 ≈ 1.732.",
                    problem = "A balanced 3-phase 400 V, 50 Hz induction motor draws a line current of 20 A at 0.8 lagging power factor. Calculate the active power input and apparent power kVA.",
                    given = "V_L = 400 V, I_L = 20 A, cosφ = 0.8",
                    formulaUsed = "S = √3 · V_L · I_L;   P = S · cosφ",
                    steps = listOf(
                        "Step 1: Apparent power S = 1.732 × 400 × 20 = 13,856 VA = 13.86 kVA.",
                        "Step 2: Active power P = 13.856 kVA × 0.8 = 11.085 kW."
                    ),
                    finalAnswer = "S = 13.86 kVA,  Active Power P = 11.08 kW"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.MODERATE,
                    methodHint = "Plug W₁ and W₂ directly into P = W₁ + W₂ and tanφ = √3(W₁ − W₂)/(W₁ + W₂).",
                    problem = "In a two-wattmeter test on a balanced 3-phase inductive load, the readings are W₁ = 6 kW and W₂ = 2 kW. Find the total active power, reactive power, and load power factor.",
                    given = "W₁ = 6 kW, W₂ = 2 kW",
                    formulaUsed = "P = W₁ + W₂;  Q = √3(W₁ − W₂);  tanφ = Q / P",
                    steps = listOf(
                        "Step 1: Total active power P = 6 + 2 = 8 kW.",
                        "Step 2: Total reactive power Q = √3 × (6 − 2) = 4√3 ≈ 6.928 kVAR.",
                        "Step 3: tanφ = 4√3 / 8 = √3 / 2 ≈ 0.866 ⇒ φ = 40.89° ⇒ cosφ = cos(40.89°) ≈ 0.756 lagging."
                    ),
                    finalAnswer = "P = 8 kW,  Q = 6.93 kVAR,  pf ≈ 0.756 lagging"
                ),
                SolvedNumerical(
                    difficultyTier = NumericalTier.DIFFICULT,
                    methodHint = "Watch out! Sinusoidal terms are given as PEAK values (divide by √2 before squaring), while DC is already its own RMS! Power comes ONLY from matching frequencies.",
                    problem = "A non-sinusoidal voltage v(t) = 100√2 sin(ωt) + 40√2 sin(3ωt) V drives a current i(t) = 10√2 sin(ωt − 60°) + 5√2 sin(3ωt) A in a circuit. Find the total RMS current and total average active power.",
                    given = "V₁ = 100 V (rms), V₃ = 40 V (rms); I₁ = 10 A (rms, φ₁ = 60°), I₃ = 5 A (rms, φ₃ = 0°)",
                    formulaUsed = "I_rms = √(I₁² + I₃²);   P = V₁I₁ cosφ₁ + V₃I₃ cosφ₃",
                    steps = listOf(
                        "Step 1: Extract RMS values by dividing peak amplitudes by √2: V₁ = 100 V, V₃ = 40 V, I₁ = 10 A, I₃ = 5 A.",
                        "Step 2: Total RMS current I_rms = √(10² + 5²) = √125 ≈ 11.18 A.",
                        "Step 3: Fundamental power P₁ = 100 × 10 × cos(60°) = 1000 × 0.5 = 500 W.",
                        "Step 4: 3rd harmonic power P₃ = 40 × 5 × cos(0°) = 200 W ⇒ Total P = 500 + 200 = 700 W."
                    ),
                    finalAnswer = "I_rms = 11.18 A,  Total Active Power P = 700 W"
                )
            ),
            practicalApplications = listOf(
                "3-phase power generation, transmission, and Star–Delta induction motor starting (P_Y = P_Δ / 3).",
                "Delta-connected transformer tertiary windings trapping 3rd harmonic circulating currents so output line voltages stay sinusoidal.",
                "Sizing neutral conductors in commercial 3-phase 4-wire panels feeding LED/SMPS loads due to 3× triplen harmonic addition."
            ),
            comparisons = listOf(
                ComparisonTable(
                    title = "Balanced Star (Y) vs Balanced Delta (Δ) Connection",
                    headerA = "Star (Y) Connection",
                    headerB = "Delta (Δ) Connection",
                    rows = listOf(
                        ComparisonRow("Voltage Relation", "V_L = √3 V_ph (V_L leads V_ph by 30°)", "V_L = V_ph"),
                        ComparisonRow("Current Relation", "I_L = I_ph", "I_L = √3 I_ph (I_L lags I_ph by 30°)"),
                        ComparisonRow("Neutral Wire", "Available (for 4-wire & earthing)", "Not available"),
                        ComparisonRow("Power (same Z, V_L)", "P_Y = (V_L² / Z) cosφ", "P_Δ = 3 · P_Y (Triple power!)"),
                        ComparisonRow("3rd Harmonic Behavior", "Cancels in V_L; adds 3× in neutral", "Circulates inside closed Δ; absent in line")
                    )
                )
            ),
            bhelFactsAndTraps = listOf(
                "BHEL Trap #1: In the Two-Wattmeter method, if one wattmeter reads ZERO while the other reads positive, the power factor is EXACTLY 0.5 (φ = 60°)—NOT zero!",
                "BHEL Trap #2: When a balanced 3-phase load is reconnected from Star to Delta across the same 3-phase supply, line current and total power BOTH become 3 TIMES (not √3 times!).",
                "BHEL Trap #3: By Blondel's theorem, an n-wire polyphase system requires (n − 1) wattmeters to measure total power (so 3-wire → 2 wattmeters; 4-wire → 3 wattmeters).",
                "BHEL Trap #4: Third harmonics are completely ABSENT from the line-to-line voltage of a balanced Star-connected alternator."
            ),
            formulaRevisionSheet = listOf(
                "Star: V_L = √3 V_ph, I_L = I_ph  |  Delta: V_L = V_ph, I_L = √3 I_ph  |  P_Δ = 3·P_Y",
                "3-Phase Power: P = √3 V_L I_L cosφ  |  Q = √3 V_L I_L sinφ  |  S = √3 V_L I_L",
                "2-Wattmeter: P = W₁ + W₂, Q = √3(W₁ − W₂), tanφ = √3(W₁−W₂)/(W₁+W₂)",
                "pf=1 → W₁=W₂  |  pf=0.5 → W₂=0  |  pf<0.5 → W₂<0  |  pf=0 → W₁=−W₂",
                "Harmonics: I_rms = √(I₀² + ΣI_n²);  3rd harmonic absent in line voltage, 3I₃ in 4-wire neutral"
            ),
            examPoints = listOf(
                "In Two-Wattmeter method: W₂ = 0 ⇒ pf = 0.5; W₁ = W₂ ⇒ pf = 1.0; W₂ < 0 ⇒ pf < 0.5.",
                "Reconnecting 3 equal impedances from Star to Delta triples line current and power (P_Δ = 3·P_Y).",
                "Triplen (3rd, 9th) harmonics are zero-sequence: they cancel in line-to-line voltages and circulate inside Delta windings."
            ),
            commonMistakes = listOf(
                "Thinking W₂ = 0 means zero power factor (it means pf = 0.5!).",
                "Forgetting to divide sinusoidal peak harmonic amplitudes by √2 before squaring for RMS."
            ),
            conceptTestMcqs = listOf(
                LessonMcq(
                    id = "gold_bee9_c1",
                    question = "In a balanced 3-phase STAR-connected system, the relationship between line voltage (V_L) and phase voltage (V_ph) is:",
                    options = listOf("V_L = V_ph", "V_L = √3 V_ph", "V_L = V_ph / √3", "V_L = 3 V_ph"),
                    correctIndex = 1,
                    explanation = "In Star, each line-to-line voltage is the phasor difference of two phase voltages 120° apart: V_L = √3 V_ph (leading V_ph by 30°).",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Star line-to-phase voltage ratio",
                    formulaRequired = "V_L = √3 V_ph",
                    commonTrap = "Confusing Star (V_L = √3 V_ph) with Delta (V_L = V_ph)",
                    prerequisiteConcept = "3-phase phasor geometry",
                    misunderstandingNote = "Remember Indian 415 V 3-phase / 240 V single-phase supply: 240 × √3 = 415 V! That's a Star secondary!",
                    alternativeExplanation = "Household socket is 230–240 V (phase-to-neutral), while 3-phase line-to-line is 400–415 V = √3 × 230 V.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee9_c2",
                    question = "In the Two-Wattmeter method of measuring balanced 3-phase power, if one wattmeter reads ZERO and the other reads positive, the power factor of the load is:",
                    options = listOf("Zero", "0.5", "0.866", "1.0 (Unity)"),
                    correctIndex = 1,
                    explanation = "W₂ = V_L I_L cos(30° + φ) = 0 ⇒ 30° + φ = 90° ⇒ φ = 60° ⇒ cos(60°) = 0.5.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Two-wattmeter zero-reading checkpoint",
                    formulaRequired = "W₂ = V_L I_L cos(30° + φ)",
                    commonTrap = "Answering 'Zero' just because one meter reads zero",
                    prerequisiteConcept = "Two-wattmeter equations",
                    misunderstandingNote = "Total power is W₁ + 0 = W₁ (NOT zero!), so power factor cannot be zero! Zero power factor happens when W₁ = −W₂.",
                    alternativeExplanation = "Plug W₂ = 0 into tanφ = √3(W₁ − 0)/(W₁ + 0) = √3 ⇒ φ = 60° ⇒ cos 60° = 0.5.",
                    isConceptGate = true
                ),
                LessonMcq(
                    id = "gold_bee9_c3",
                    question = "According to Blondel's Theorem, what is the minimum number of wattmeters required to measure total power in an UNBALANCED 3-phase, 4-wire system?",
                    options = listOf("1", "2", "3", "4"),
                    correctIndex = 2,
                    explanation = "Blondel's theorem states that an n-wire system requires (n − 1) wattmeters. For a 4-wire unbalanced system, 4 − 1 = 3 wattmeters are needed.",
                    difficultyLevel = QuestionDifficultyLevel.L1_FOUNDATION,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Blondel's theorem for polyphase metering",
                    formulaRequired = "Minimum wattmeters = n − 1",
                    commonTrap = "Picking 2 (which is valid only for 3-wire systems!)",
                    prerequisiteConcept = "3-phase 3-wire vs 4-wire systems",
                    misunderstandingNote = "Count the wires carefully! 3-wire → 2 wattmeters; 4-wire → 3 wattmeters.",
                    alternativeExplanation = "Simply subtract 1 from the number of conductors: 4 wires − 1 = 3 wattmeters.",
                    isConceptGate = true
                )
            ),
            bhelLevelMcqs = listOf(
                LessonMcq(
                    id = "gold_bee9_b1",
                    question = "Three identical resistors connected in STAR across a 400 V, 3-phase supply consume a total power of 3 kW. If the SAME three resistors are reconnected in DELTA across the SAME 400 V supply, the total power consumed will be:",
                    options = listOf("1 kW", "3 kW", "5.2 kW", "9 kW"),
                    correctIndex = 3,
                    explanation = "Reconnecting identical impedances from Star to Delta increases voltage across each resistor by √3, tripling the power per phase: P_Δ = 3 × P_Y = 3 × 3 kW = 9 kW.",
                    difficultyLevel = QuestionDifficultyLevel.L2_DIPLOMA,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "Delta vs Star power ratio (P_Δ = 3·P_Y)",
                    formulaRequired = "P_Δ = 3 · P_Y",
                    commonTrap = "Multiplying by √3 (5.2 kW) instead of 3 (9 kW)",
                    prerequisiteConcept = "Star and Delta phase voltages",
                    misunderstandingNote = "Voltage across each resistor rises by √3, and power P = V²/R squares that factor: (√3)² = 3 times!",
                    alternativeExplanation = "Star–Delta motor starters cut power/torque to 1/3 in Star; going back from Star to Delta triples it: 3 × 3 kW = 9 kW.",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee9_b2",
                    question = "In a balanced 3-phase Star-connected alternator, which harmonic is completely ABSENT from the line-to-line terminal voltage?",
                    options = listOf("3rd harmonic", "5th harmonic", "7th harmonic", "11th harmonic"),
                    correctIndex = 0,
                    explanation = "Third (and all triplen: 9th, 15th) harmonics have phase shift 3 × 120° = 360° ≡ 0° (in phase across R, Y, B), so they cancel completely in line-to-line voltage V_RY = V_R − V_Y.",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.DIRECT_CONCEPT,
                    conceptTested = "Cancellation of triplen harmonics in 3-phase line voltage",
                    formulaRequired = "Phase shift of nth harmonic = n × 120°",
                    commonTrap = "Selecting 5th or 7th (5th is negative sequence, 7th is positive sequence—both appear in line voltage!)",
                    prerequisiteConcept = "Triplen (zero-sequence) harmonics",
                    misunderstandingNote = "Any multiple of 3 (3rd, 9th, 15th) shifts by a multiple of 360°, making all three phase waves identical—so subtracting V_R − V_Y gives zero!",
                    alternativeExplanation = "Remember: 3rd = Zero-sequence (cancels in line voltage); 5th = Negative-sequence; 7th = Positive-sequence."
                ),
                LessonMcq(
                    id = "gold_bee9_b3",
                    question = "A distorted current waveform is given by i(t) = 3 + 4√2 sin(ωt) + 12√2 sin(3ωt) A. What is its total RMS value?",
                    options = listOf("19 A", "13 A", "12.69 A", "15 A"),
                    correctIndex = 1,
                    explanation = "DC component I₀ = 3 A; Fundamental RMS I₁ = 4√2 / √2 = 4 A; 3rd harmonic RMS I₃ = 12√2 / √2 = 12 A. Total I_rms = √(3² + 4² + 12²) = √(9 + 16 + 144) = √169 = 13 A!",
                    difficultyLevel = QuestionDifficultyLevel.L4_CHALLENGING,
                    format = QuestionFormat.NUMERICAL,
                    conceptTested = "RMS value of DC + multi-harmonic current",
                    formulaRequired = "I_rms = √(I₀² + I₁² + I₃²)",
                    commonTrap = "Dividing the DC term 3 by √2 (wrong!) or adding amplitudes linearly 3 + 4 + 12 = 19 A",
                    prerequisiteConcept = "Orthogonality of harmonics",
                    misunderstandingNote = "DC has RMS = DC itself (do NOT divide 3 by √2!), whereas sinusoidal peaks 4√2 and 12√2 must be divided by √2 to get 4 and 12.",
                    alternativeExplanation = "Spot the Pythagorean triples: 3² + 4² = 5², then 5² + 12² = 13² → I_rms = 13 A cleanly!",
                    isNumerical = true
                ),
                LessonMcq(
                    id = "gold_bee9_b4",
                    question = "Consider the following statements about 3-phase systems and the Two-Wattmeter method:\nI. In a balanced Delta system, line current lags phase current by 30°.\nII. When power factor is 0.4 lagging, one wattmeter gives a negative (downscale) reading.\nIII. In a balanced 3-phase 4-wire system with significant 3rd harmonic currents, the neutral wire carries ZERO current.\nIV. Balanced 3-phase instantaneous total power is constant and non-pulsating.\nWhich statements are CORRECT?",
                    options = listOf("I, II and IV only", "I, II and III only", "II and IV only", "All I, II, III and IV"),
                    correctIndex = 0,
                    explanation = "Statements I, II (pf < 0.5 ⇒ W₂ < 0), and IV are TRUE. Statement III is FALSE: fundamental currents cancel in neutral, but 3rd harmonic currents are co-phasal and ADD UP to I_N = 3·I₃ in the neutral wire (causing neutral overheating in modern buildings!).",
                    difficultyLevel = QuestionDifficultyLevel.L3_BHEL_STANDARD,
                    format = QuestionFormat.MULTIPLE_STATEMENT,
                    conceptTested = "Delta phase shift, 2-wattmeter negative reading, triplen neutral current",
                    formulaRequired = "I_N(3rd) = 3 · I₃",
                    commonTrap = "Assuming balanced 3-phase neutral current is ALWAYS zero even when 3rd harmonics exist!",
                    prerequisiteConcept = "Balanced 3-phase & triplen harmonics",
                    misunderstandingNote = "Fundamental 50 Hz currents are 120° apart so they sum to zero in neutral; 3rd harmonic 150 Hz currents are 0° apart so they sum to 3× in neutral!",
                    alternativeExplanation = "Once you catch Statement III as FALSE (neutral carries 3I₃!), options B and D vanish; Statement I (Delta I_L lags I_ph by 30°) confirms A."
                )
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "gold_bee9_legacy_1",
                    question = "In the two-wattmeter method, if W₁ = W₂ and both are positive, the load power factor is:",
                    options = listOf("0", "0.5", "0.866", "1.0 (Unity)"),
                    correctIndex = 3,
                    explanation = "When W₁ = W₂, tanφ = √3(0)/(2W₁) = 0 ⇒ φ = 0° ⇒ cosφ = 1.0 (Unity power factor)."
                )
            ),
            shortRevisionNotes = listOf(
                "Star: V_L = √3 V_ph (leads 30°), I_L = I_ph | Delta: V_L = V_ph, I_L = √3 I_ph (lags 30°).",
                "P = √3 V_L I_L cosφ; P_Δ = 3·P_Y; Instantaneous balanced 3-phase power is constant.",
                "2-Wattmeter: P = W₁ + W₂, Q = √3(W₁ − W₂), pf=1 → W₁=W₂, pf=0.5 → W₂=0, pf<0.5 → W₂<0.",
                "Harmonics: I_rms = √(I₀² + ΣI_n²); 3rd harmonic absent in V_L, sums to 3I₃ in 4-wire neutral."
            ),
            pyq2025References = listOf(
                "2025 Shift 1 Tech Q.74 (3-Phase Star–Delta Power, Two-Wattmeter & Polyphase Systems)"
            )
        )
    )
}
