package com.example.data.learning

import com.example.data.model.BhelSubjects
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity

object LearningContentEngine {

    private val generalPacks: Map<String, TopicLessonPack> = mapOf(
        // ==================== REASONING – 20 QUESTIONS ====================
        "reas_01_venn" to TopicLessonPack(
            topicId = "reas_01_venn",
            subject = BhelSubjects.REASONING,
            topicTitle = "Venn Diagrams",
            defaultDiagram = DiagramType.VENN_LOGIC,
            baseExplanation = listOf(
                "Venn diagrams turn word relationships into simple overlapping circles so you can see answers visually in seconds without guessing.",
                "There are three core shapes: (1) One circle completely inside another means 'All A are B' (e.g., Copper inside Metals); (2) Two overlapping circles mean 'Some A are B' (e.g., Engineers and Athletes); (3) Separate circles mean 'No A is B' (e.g., Conductors and Insulators)."
            ),
            definitions = listOf(
                DefinitionItem("Union (A ∪ B)", "All elements belonging to A, or B, or both."),
                DefinitionItem("Intersection (A ∩ B)", "Elements common to BOTH sets A and B (the overlapping middle lens).")
            ),
            formulas = listOf(
                FormulaItem("2-Set Inclusion–Exclusion Principle", "n(A ∪ B) = n(A) + n(B) − n(A ∩ B)", "n(A), n(B) = Counts in sets A & B; n(A ∩ B) = Count in both"),
                FormulaItem("Only A Count", "Only A = n(A) − n(A ∩ B)", "Excludes items that also belong to B")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "In a class of 50 trainees, 30 study Machines, 25 study Power Systems, and 10 study both. How many study NEITHER subject?",
                    given = "Total = 50, n(M) = 30, n(P) = 25, n(M ∩ P) = 10",
                    formulaUsed = "n(M ∪ P) = n(M) + n(P) − n(M ∩ P)",
                    steps = listOf(
                        "Step 1: Study at least one = 30 + 25 − 10 = 45 trainees.",
                        "Step 2: Study neither = Total − 45 = 50 − 45 = 5 trainees."
                    ),
                    finalAnswer = "5 trainees study neither subject"
                )
            ),
            examPoints = listOf(
                "BHEL General Section allocates 04 Questions directly to Venn Diagrams—high-scoring and quick.",
                "Always read carefully whether the question asks 'A and B' (includes C) vs 'ONLY A and B' (excludes C)."
            ),
            commonMistakes = listOf(
                "Adding n(A) + n(B) without subtracting the overlap n(A ∩ B), double-counting the middle region."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_reas01_1",
                    question = "Which Venn relationship best represents: Engineers, Electrical Engineers, and Doctors?",
                    options = listOf(
                        "Three completely separate circles",
                        "Electrical Engineers inside Engineers; Doctors separate",
                        "All three concentric circles",
                        "Doctors inside Engineers"
                    ),
                    correctIndex = 1,
                    explanation = "Every Electrical Engineer is an Engineer (inner circle inside outer circle), while Doctors form a distinct profession circle."
                )
            ),
            shortRevisionNotes = listOf(
                "n(A ∪ B) = n(A) + n(B) − n(A ∩ B).",
                "All = nested circle | Some = overlapping | None = separate.",
                "Check the word 'ONLY' before summing regions."
            )
        ),
        "reas_02_analogies" to TopicLessonPack(
            topicId = "reas_02_analogies",
            subject = BhelSubjects.REASONING,
            topicTitle = "Similar Pairs / Analogies",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "An analogy tests whether you can spot the exact relationship linking Pair 1 (A : B) and apply the SAME rule in the SAME direction to Pair 2 (C : ?).",
                "First make a short sentence linking A and B (e.g., 'An Ammeter measures Current'). Then plug C into the exact same sentence ('A Barometer measures Atmospheric Pressure')."
            ),
            definitions = listOf(
                DefinitionItem("Semantic Analogy", "Relationship based on meaning: Instrument–Quantity, Cause–Effect, Worker–Workplace, Synonym/Antonym."),
                DefinitionItem("EJOTY Rule", "Quick alphabet index positions: E=5, J=10, O=15, T=20, Y=25 to decode letter shifts rapidly.")
            ),
            formulas = listOf(
                FormulaItem("Opposite Alphabet Pair Sum", "Position(Letter) + Position(Opposite) = 27", "Example: A(1) + Z(26) = 27; C(3) + X(24) = 27")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Find the missing number: 6 : 42 :: 9 : ?",
                    given = "Pair 1 is 6 → 42",
                    formulaUsed = "Pattern: n → n × (n + 1)",
                    steps = listOf(
                        "Step 1: Check 6 × 7 = 42 (i.e., n × (n + 1)).",
                        "Step 2: Apply to 9 → 9 × (9 + 1) = 9 × 10 = 90."
                    ),
                    finalAnswer = "90"
                )
            ),
            examPoints = listOf(
                "04 Questions in BHEL Reasoning—check squares (n² ± 1), cubes (n³ ± n), and prime offsets for number pairs.",
                "Order matters! If Pair 1 is Tool : Worker, Pair 2 must also be Tool : Worker (never reversed)."
            ),
            commonMistakes = listOf(
                "Picking an option with the right link but in reverse order (e.g., Quantity : Instrument instead of Instrument : Quantity)."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_reas02_1",
                    question = "Ohm : Resistance :: Henry : ?",
                    options = listOf("Capacitance", "Inductance", "Conductance", "Magnetic Flux"),
                    correctIndex = 1,
                    explanation = "Ohm is the SI unit of Resistance; similarly, Henry is the SI unit of Inductance."
                )
            ),
            shortRevisionNotes = listOf(
                "Make a 5-word bridge sentence for Pair 1 before reading options.",
                "EJOTY = 5, 10, 15, 20, 25 | Opposite letter sum = 27.",
                "Number analogies: check ×k, n²±1, n³±1, n(n+1)."
            )
        ),
        "reas_03_di" to TopicLessonPack(
            topicId = "reas_03_di",
            subject = BhelSubjects.REASONING,
            topicTitle = "Data Interpretation",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "Data Interpretation gives you a table, bar graph, pie chart, or line chart and asks 4 quick calculation questions using averages, ratios, and percentage change.",
                "Never start multiplying huge numbers immediately—read the axis units first (in thousands? crores? MW?), simplify ratios, and use clean percentage approximations."
            ),
            definitions = listOf(
                DefinitionItem("Percentage Increase / Decrease", "Change divided by the ORIGINAL (base) value, multiplied by 100."),
                DefinitionItem("Pie Chart Sector Angle", "Every 1% of a full 360° pie chart equals 3.6°.")
            ),
            formulas = listOf(
                FormulaItem("Percentage Change", "% Change = [(New − Old) / Old] × 100", "Always divide by Old (initial reference value)"),
                FormulaItem("Pie Chart Degrees", "Angle θ = (% Share) × 3.6°", "Full circle = 100% = 360°")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "A manufacturing unit produced 400 transformers in 2025 and 500 in 2026. Find the percentage increase.",
                    given = "Old = 400, New = 500",
                    formulaUsed = "% Increase = [(New − Old) / Old] × 100",
                    steps = listOf(
                        "Step 1: Increase = 500 − 400 = 100.",
                        "Step 2: Divide by Old (400) → 100 / 400 = 0.25.",
                        "Step 3: Multiply by 100 → 25%."
                    ),
                    finalAnswer = "25% increase"
                )
            ),
            examPoints = listOf(
                "04 Questions in BHEL Reasoning—usually 1 chart with 4 linked questions.",
                "Learn key fractions: 1/4 = 25%, 1/5 = 20%, 1/6 = 16.67%, 1/8 = 12.5%, 1/3 = 33.33%."
            ),
            commonMistakes = listOf(
                "Dividing by the NEW value instead of the OLD/reference value in 'percent more than' questions."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_reas03_1",
                    question = "In a pie chart representing total plant expenditure, a sector of 25% corresponds to what central angle?",
                    options = listOf("45°", "72°", "90°", "108°"),
                    correctIndex = 2,
                    explanation = "Angle = 25% × 3.6° = 90° (a quarter of 360°)."
                )
            ),
            shortRevisionNotes = listOf(
                "1% of Pie = 3.6° | 10% = 36° | 25% = 90°.",
                "Average = Sum of observations / Count.",
                "Check axis units before calculating."
            )
        ),
        "reas_04_passage_tf" to TopicLessonPack(
            topicId = "reas_04_passage_tf",
            subject = BhelSubjects.REASONING,
            topicTitle = "Passage – True/False statements / analogies",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "You are given a short paragraph followed by statements. Your job is strictly to judge whether each statement is definitely True, definitely False, or Not Supported based ONLY on the printed text.",
                "Pretend you know nothing outside the paragraph—even if a statement is true in real life, if the passage does not support it, do not treat it as proven."
            ),
            definitions = listOf(
                DefinitionItem("Explicit Fact", "Information directly stated in the passage."),
                DefinitionItem("Extreme Qualifier", "Words like 'always', 'never', 'only', 'every' that frequently turn a plausible statement into False.")
            ),
            formulas = listOf(
                FormulaItem("Verification Rule", "Passage Text Only → No Outside Assumptions", "Match subject, scope, and qualifiers word-for-word")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Passage: 'Most modern thermal plants use electrostatic precipitators to reduce fly ash emissions.' Statement: 'Every thermal plant uses an electrostatic precipitator.' True or False?",
                    given = "Passage says 'Most', Statement says 'Every'",
                    formulaUsed = "Qualifier Scope Check ('Most' ≠ 'Every')",
                    steps = listOf(
                        "Step 1: Compare the quantifier: 'Most' allows exceptions.",
                        "Step 2: 'Every' claims 100% with zero exceptions, which goes beyond the passage."
                    ),
                    finalAnswer = "False / Cannot be concluded as definitely true"
                )
            ),
            examPoints = listOf(
                "02 Questions in BHEL Reasoning—watch subtle shifts between 'some', 'most', and 'all'."
            ),
            commonMistakes = listOf(
                "Using general knowledge instead of what the passage actually states."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_reas04_1",
                    question = "Passage: 'Solar PV output drops during heavy cloud cover, so grid operators pair it with battery storage.' Which statement is definitely TRUE?",
                    options = listOf(
                        "Solar PV produces zero power in winter",
                        "Heavy cloud cover reduces Solar PV output",
                        "Battery storage is cheaper than coal",
                        "Wind energy is never used with batteries"
                    ),
                    correctIndex = 1,
                    explanation = "Only option B is directly stated in the passage; the other options introduce unsupported claims."
                )
            ),
            shortRevisionNotes = listOf(
                "Stick 100% to given passage facts.",
                "Be alert to extreme words: all, never, only, always."
            )
        ),
        "reas_05_logical" to TopicLessonPack(
            topicId = "reas_05_logical",
            subject = BhelSubjects.REASONING,
            topicTitle = "Logical Reasoning",
            defaultDiagram = DiagramType.VENN_LOGIC,
            baseExplanation = listOf(
                "Logical Reasoning covers statement-conclusion deductions, direction sense, blood relations, coding-decoding, and linear/circular seating puzzles.",
                "Always sketch a quick diagram: a N-S-E-W compass for directions, a generation tree for blood relations, and letter shifts for coding."
            ),
            definitions = listOf(
                DefinitionItem("Valid Conclusion", "A statement that MUST follow from the premises in every possible scenario."),
                DefinitionItem("Direction Sense Rule", "Facing North: Right is East, Left is West. Facing South: Right is West, Left is East.")
            ),
            formulas = listOf(
                FormulaItem("Shortest Displacement (Direction Sense)", "d = √(Δx² + Δy²)", "Δx = Net East–West movement (m), Δy = Net North–South movement (m)")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "An engineer walks 6 km North, then turns right and walks 8 km East. How far is he from the starting point?",
                    given = "Δy = 6 km (North), Δx = 8 km (East)",
                    formulaUsed = "d = √(Δx² + Δy²)",
                    steps = listOf(
                        "Step 1: Square both legs → 6² + 8² = 36 + 64 = 100.",
                        "Step 2: Take square root → √100 = 10 km (North-East)."
                    ),
                    finalAnswer = "10 km (North-East)"
                )
            ),
            examPoints = listOf(
                "02 Questions in BHEL Reasoning—classic Pythagorean triples (3-4-5, 5-12-13, 6-8-10, 8-15-17) appear frequently."
            ),
            commonMistakes = listOf(
                "Mixing up left and right when a person is facing South."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_reas05_1",
                    question = "Statements: All motors are machines. Some machines are noisy. Which conclusion definitely follows?",
                    options = listOf(
                        "All motors are noisy",
                        "Some motors are noisy",
                        "Some machines are motors",
                        "No motor is noisy"
                    ),
                    correctIndex = 2,
                    explanation = "Since 'All motors are machines', the reverse 'Some machines are motors' always follows logically."
                )
            ),
            shortRevisionNotes = listOf(
                "Draw N-S-E-W compass for direction questions.",
                "All A are B ⇒ Some B are A (always true).",
                "Remember triples: 3-4-5, 5-12-13, 8-15-17."
            )
        ),
        "reas_06_basic_maths" to TopicLessonPack(
            topicId = "reas_06_basic_maths",
            subject = BhelSubjects.REASONING,
            topicTitle = "Basic Maths / Aptitude",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "Basic Aptitude covers everyday school arithmetic: Ratio & Proportion, Time & Work, Speed–Distance–Time, Averages, and Profit & Loss.",
                "For Time & Work, assume Total Work = LCM of the given days/hours so you avoid messy fractions!"
            ),
            definitions = listOf(
                DefinitionItem("Speed, Distance, Time", "Distance = Speed × Time. Keep units consistent (km & hours, or meters & seconds)."),
                DefinitionItem("Profit / Loss %", "Always calculated on Cost Price (CP), unless stated otherwise.")
            ),
            formulas = listOf(
                FormulaItem("Combined Work Formula", "1/T = 1/A + 1/B   ⇒   T = (A · B) / (A + B)", "A, B = Individual times to complete 1 job; T = Combined time"),
                FormulaItem("Speed Unit Conversion", "1 km/h = (5 / 18) m/s   |   1 m/s = (18 / 5) km/h", "Multiply km/h by 5/18 to get m/s"),
                FormulaItem("Profit Percentage", "Profit % = [(SP − CP) / CP] × 100", "SP = Selling Price, CP = Cost Price")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "A train travels at 72 km/h. How many seconds will it take to cross a 200 m electric pole/platform if the train itself is 100 m long?",
                    given = "Speed = 72 km/h, Train length = 100 m, Platform = 200 m",
                    formulaUsed = "Speed (m/s) = 72 × (5/18);  Time = Total Distance / Speed",
                    steps = listOf(
                        "Step 1: Convert speed → 72 × (5 / 18) = 20 m/s.",
                        "Step 2: Total distance = 100 m + 200 m = 300 m.",
                        "Step 3: Time = 300 m / 20 m/s = 15 seconds."
                    ),
                    finalAnswer = "15 seconds"
                )
            ),
            examPoints = listOf(
                "02 Questions in BHEL Reasoning—speed conversion (×5/18) and Time & Work (AB/(A+B)) are high-frequency."
            ),
            commonMistakes = listOf(
                "Forgetting to add the train's own length when crossing a bridge or platform."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_reas06_1",
                    question = "A pump fills a cooling tank in 6 hours and another pump fills it in 12 hours. Working together, how long will they take?",
                    options = listOf("3 hours", "4 hours", "4.5 hours", "9 hours"),
                    correctIndex = 1,
                    explanation = "T = (6 × 12) / (6 + 12) = 72 / 18 = 4 hours."
                )
            ),
            shortRevisionNotes = listOf(
                "Together work: T = AB / (A + B).",
                "km/h → m/s: × 5/18 | m/s → km/h: × 18/5.",
                "Profit/Loss % is always on Cost Price (CP)."
            )
        ),
        "reas_07_numbers" to TopicLessonPack(
            topicId = "reas_07_numbers",
            subject = BhelSubjects.REASONING,
            topicTitle = "Integers / Percentages / Prime Numbers etc.",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "Number system questions test your comfort with integers, prime numbers, divisibility shortcuts, LCM/HCF, and percentages.",
                "A Prime Number has exactly TWO distinct positive factors: 1 and itself. Remember: 1 is NOT prime, and 2 is the smallest (and ONLY even) prime number!"
            ),
            definitions = listOf(
                DefinitionItem("Prime Number", "Natural number > 1 divisible only by 1 and itself (2, 3, 5, 7, 11, 13, 17, 19, 23…)."),
                DefinitionItem("HCF & LCM", "HCF = Highest Common Factor (largest divisor); LCM = Least Common Multiple (smallest common multiple).")
            ),
            formulas = listOf(
                FormulaItem("LCM & HCF Identity", "LCM(a, b) × HCF(a, b) = a × b", "Valid for any two positive integers a and b"),
                FormulaItem("Successive Percentage Change", "Net % = a + b + (a · b / 100)", "Use + for increase and − for decrease")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "The price of a component is first increased by 20% and then decreased by 20%. Find the net percentage change.",
                    given = "a = +20%, b = −20%",
                    formulaUsed = "Net % = a + b + (a · b / 100)",
                    steps = listOf(
                        "Step 1: Substitute → 20 + (−20) + [(20 × −20) / 100].",
                        "Step 2: Simplify → 0 + (−400 / 100) = −4%."
                    ),
                    finalAnswer = "Net 4% decrease"
                )
            ),
            examPoints = listOf(
                "02 Questions in BHEL Reasoning—there are 25 prime numbers between 1 and 100.",
                "Divisibility by 9: sum of digits divisible by 9. Divisibility by 11: difference of alternating digit sums is 0 or multiple of 11."
            ),
            commonMistakes = listOf(
                "Thinking 1 is a prime number, or thinking +20% followed by −20% returns to 0% change."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_reas07_1",
                    question = "Which of the following is the ONLY even prime number?",
                    options = listOf("0", "1", "2", "4"),
                    correctIndex = 2,
                    explanation = "2 has exactly two positive divisors (1 and 2); every larger even number is divisible by 2."
                )
            ),
            shortRevisionNotes = listOf(
                "1 is neither prime nor composite | 2 is the only even prime | 25 primes from 1–100.",
                "LCM × HCF = Product of two numbers.",
                "+x% then −x% always equals −(x²/100)% net decrease."
            )
        ),

        // ==================== ENGLISH – 20 QUESTIONS ====================
        "eng_01_vocab" to TopicLessonPack(
            topicId = "eng_01_vocab",
            subject = BhelSubjects.ENGLISH,
            topicTitle = "Closest Meaning Words / Synonyms / Antonyms",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "Vocabulary questions give a target word and ask for either its closest meaning (Synonym) or opposite meaning (Antonym).",
                "Even if you forget a word's exact dictionary definition, break it into Prefix + Root (e.g., 'mal-' = bad, 'bene-' = good, 'anti-' = against, 'pre-' = before) and match the part of speech (noun with noun, verb with verb)."
            ),
            definitions = listOf(
                DefinitionItem("Synonym", "A word with the same or nearly the same meaning (e.g., Resilient ↔ Durable)."),
                DefinitionItem("Antonym", "A word with the opposite meaning (e.g., Abundant ↔ Scarce).")
            ),
            formulas = listOf(
                FormulaItem("3-Step Elimination Method", "Check Prompt (Syn vs Ant) → Match Polarity (+/−) → Match Part of Speech", "Eliminates 2 distractors immediately")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Find the closest meaning (Synonym) of 'PRAGMATIC' from: (A) Theoretical  (B) Practical  (C) Careless  (D) Rigid",
                    given = "Word: Pragmatic (adjective, positive/realistic tone)",
                    formulaUsed = "Tone & Meaning Match",
                    steps = listOf(
                        "Step 1: 'Pragmatic' means dealing with things sensibly and realistically.",
                        "Step 2: 'Theoretical' is its opposite; 'Careless' and 'Rigid' are negative.",
                        "Step 3: 'Practical' matches both tone and meaning."
                    ),
                    finalAnswer = "(B) Practical"
                )
            ),
            examPoints = listOf(
                "04 Questions in BHEL English—double-check whether the prompt asks for Synonym or Antonym before clicking!"
            ),
            commonMistakes = listOf(
                "Selecting the synonym when the question actually asked for the antonym."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_eng01_1",
                    question = "Choose the word OPPOSITE in meaning (Antonym) to 'TRANSIENT':",
                    options = listOf("Brief", "Temporary", "Permanent", "Sudden"),
                    correctIndex = 2,
                    explanation = "'Transient' means lasting only for a short time; its direct opposite is 'Permanent'."
                )
            ),
            shortRevisionNotes = listOf(
                "Always check Synonym vs Antonym in the prompt.",
                "Use prefixes: bene (good), mal (bad), sub (under), inter (between).",
                "If 3 options are synonyms of each other, the odd 4th word is often the antonym."
            )
        ),
        "eng_02_rc" to TopicLessonPack(
            topicId = "eng_02_rc",
            subject = BhelSubjects.ENGLISH,
            topicTitle = "Reading Comprehension / Small Passages",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "Reading Comprehension tests how accurately you extract facts, main ideas, and word meanings from a short 100–200 word passage.",
                "Time-saving habit: Read the 4 questions FIRST (15 seconds) to spot keywords, then read the passage once carefully and underline where each answer sits."
            ),
            definitions = listOf(
                DefinitionItem("Main Idea", "The central message covering the entire passage—not just one example from a single sentence."),
                DefinitionItem("Contextual Meaning", "How a word is used inside that specific sentence, even if it has another common meaning.")
            ),
            formulas = listOf(
                FormulaItem("RC Reading Workflow", "Preview Questions → Active Read → Locate Evidence → Eliminate Extremes", "Saves 30–40% reading time")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Passage: 'Preventive maintenance checks insulation resistance before failure occurs, reducing unplanned plant shutdowns.' What is the key benefit mentioned?",
                    given = "Short passage excerpt",
                    formulaUsed = "Direct Fact Extraction",
                    steps = listOf(
                        "Step 1: Locate keyword 'benefit / reducing'.",
                        "Step 2: Text directly states 'reducing unplanned plant shutdowns'."
                    ),
                    finalAnswer = "Reduces unplanned plant shutdowns"
                )
            ),
            examPoints = listOf(
                "04 Questions in BHEL English—never skip small passages; they offer near-100% accuracy."
            ),
            commonMistakes = listOf(
                "Choosing a true-sounding answer that wasn't mentioned in the passage."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_eng02_1",
                    question = "When answering a 'Best Title for the Passage' question, you should choose an option that:",
                    options = listOf(
                        "Mentions only the first example",
                        "Summarizes the central theme of the whole passage",
                        "Contains the longest vocabulary words",
                        "Introduces a new topic not discussed"
                    ),
                    correctIndex = 1,
                    explanation = "A good title captures the overarching theme of the entire passage without being too narrow or off-topic."
                )
            ),
            shortRevisionNotes = listOf(
                "Scan questions first → read passage with purpose.",
                "Direct facts are stated in text; main idea covers all paragraphs."
            )
        ),
        "eng_03_rearrangement" to TopicLessonPack(
            topicId = "eng_03_rearrangement",
            subject = BhelSubjects.ENGLISH,
            topicTitle = "Sentence Re-arrangement",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "Sentence Re-arrangement (PQRS) gives jumbled phrases or sentences and asks you to restore the natural logical order.",
                "Look for TWO strong anchors: (1) The Opening piece (introduces a full noun, never starts with 'however', 'therefore', 'they', or 'it'); (2) Mandatory Pairs (a noun followed by its pronoun, or cause followed by effect)."
            ),
            definitions = listOf(
                DefinitionItem("Mandatory Pair", "Two parts that must stay adjacent—such as 'not only... but also', 'either... or', or a noun followed by 'it/they'."),
                DefinitionItem("Transition Marker", "Words like 'therefore', 'finally', 'however' that belong in the middle or conclusion, not the start.")
            ),
            formulas = listOf(
                FormulaItem("PQRS Solving Formula", "Find Opener → Lock 1 Mandatory Pair → Eliminate Non-Matching Options", "Usually narrows 4 options to 1 in under 20 seconds")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Arrange: (P) converts mechanical energy  (Q) into electrical energy  (R) An electric generator  (S) using electromagnetic induction.",
                    given = "4 jumbled segments P, Q, R, S",
                    formulaUsed = "Subject → Verb → Object → Modifier",
                    steps = listOf(
                        "Step 1: Identify Subject opener → (R) 'An electric generator'.",
                        "Step 2: Attach verb → (P) 'converts mechanical energy'.",
                        "Step 3: Complete 'converts X into Y' pair → (Q) 'into electrical energy'.",
                        "Step 4: Add method modifier → (S) 'using electromagnetic induction'."
                    ),
                    finalAnswer = "R – P – Q – S"
                )
            ),
            examPoints = listOf(
                "04 Questions in BHEL English—use the answer options actively once you spot the opener or closing link."
            ),
            commonMistakes = listOf(
                "Trying to reorder all 4 pieces in your head without checking which starting letters appear in the options."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_eng03_1",
                    question = "Rearrange: (P) must wear insulated gloves  (Q) All maintenance technicians  (R) near energized panels  (S) while working",
                    options = listOf("Q-P-S-R", "P-Q-R-S", "Q-S-P-R", "S-R-Q-P"),
                    correctIndex = 0,
                    explanation = "Q (Subject: All maintenance technicians) → P (Verb: must wear insulated gloves) → S (while working) → R (near energized panels)."
                )
            ),
            shortRevisionNotes = listOf(
                "Order: Subject → Verb → Object → Prepositional phrase.",
                "Pronouns (he/it/they/this) come AFTER the noun they refer to.",
                "Check options immediately after finding the opener."
            )
        ),
        "eng_04_completion" to TopicLessonPack(
            topicId = "eng_04_completion",
            subject = BhelSubjects.ENGLISH,
            topicTitle = "Sentence Completion / Preposition Use",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "Sentence Completion tests grammar flow, verb tense agreement, and especially fixed English prepositions (in, on, at, with, to, from, of).",
                "Many verbs and adjectives pair with one fixed preposition—memorizing the top 25 fixed pairs gives instant marks in BHEL English."
            ),
            definitions = listOf(
                DefinitionItem("Fixed Preposition", "Specific preposition permanently paired with a verb/adjective (e.g., comply WITH, abide BY, prefer TO, abstain FROM)."),
                DefinitionItem("Subject–Verb Agreement", "Singular subjects take singular verbs (The engineer checks); plural subjects take plural verbs (The engineers check).")
            ),
            formulas = listOf(
                FormulaItem("High-Frequency Preposition Pairs", "Comply WITH | Abide BY | Superior TO | Consist OF | Insist ON | Prevent FROM", "Never use 'than' after senior/junior/superior/prefer — always use 'TO'")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Fill in the blank: 'This transformer oil is superior ____ the previous grade.' (Options: than / to / from / over)",
                    given = "Adjective ending in '-ior': superior",
                    formulaUsed = "Rule: senior, junior, superior, inferior, prior ALWAYS take 'to'",
                    steps = listOf(
                        "Step 1: Spot comparative adjective 'superior'.",
                        "Step 2: Apply fixed preposition rule → 'superior to'."
                    ),
                    finalAnswer = "to"
                )
            ),
            examPoints = listOf(
                "04 Questions in BHEL English—watch 'since' (point of time: since 2020) vs 'for' (duration: for 5 hours).",
                "'Neither... nor' and 'Either... or' agree with the NEARER subject."
            ),
            commonMistakes = listOf(
                "Writing 'prefer A than B' or 'superior than' instead of 'prefer A to B' and 'superior to'."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_eng04_1",
                    question = "The technician has been inspecting the substation switchgear ____ 8:00 AM.",
                    options = listOf("for", "since", "from", "by"),
                    correctIndex = 1,
                    explanation = "'Since' is used with a specific starting point in time (8:00 AM) in present perfect continuous tense."
                )
            ),
            shortRevisionNotes = listOf(
                "Since = point of time | For = duration.",
                "Superior/Junior/Senior/Prefer + TO (never 'than').",
                "Comply with | Abide by | Abstain from | Proficient in | Responsible for."
            )
        ),
        "eng_05_spelling" to TopicLessonPack(
            topicId = "eng_05_spelling",
            subject = BhelSubjects.ENGLISH,
            topicTitle = "Misspelling / Wrong Usage of Word",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "This section tests two practical skills: spotting misspelled words (usually double letters or tricky vowels like 'ei/ie') and catching words that sound similar but have totally different meanings.",
                "Read each spelling syllable-by-syllable: e.g., Ac-com-mo-da-tion (double c, double m), Com-mit-tee (double m, double t, double e), Main-te-nance (ten, not tain)."
            ),
            definitions = listOf(
                DefinitionItem("Homophones", "Words pronounced identically with different spellings & meanings: Principal (head) vs Principle (law); Stationary (still) vs Stationery (paper)."),
                DefinitionItem("Affect vs Effect", "'Affect' is usually a verb (to influence); 'Effect' is usually a noun (the result).")
            ),
            formulas = listOf(
                FormulaItem("I-Before-E Spelling Aid", "I before E, except after C (e.g., achieve, believe vs receive, ceiling)", "Watch exceptions: weird, seize, height")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Spot the wrong word usage: 'The principle of Faraday's law explains how a stationary magnet has no affect on a stationary coil.'",
                    given = "Words to verify: principle, stationary, affect",
                    formulaUsed = "Noun vs Verb Check (Effect = Noun, Affect = Verb)",
                    steps = listOf(
                        "Step 1: 'Principle' (rule/law) → Correct.",
                        "Step 2: 'Stationary' (not moving) → Correct.",
                        "Step 3: 'no affect' needs a NOUN → must be 'no effect'."
                    ),
                    finalAnswer = "'affect' is wrong usage → should be 'effect'"
                )
            ),
            examPoints = listOf(
                "04 Questions in BHEL English—drill high-frequency PSU spellings: Maintenance, Superintendent, Occurrence, Accommodation, Separate, Calibration, Commutator."
            ),
            commonMistakes = listOf(
                "Spelling 'Separate' as 'Seperate' or 'Maintenance' as 'Maintainance'."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_eng05_1",
                    question = "Identify the CORRECTLY spelled word:",
                    options = listOf("Accomodation", "Acommodation", "Accommodation", "Accommadation"),
                    correctIndex = 2,
                    explanation = "'Accommodation' contains BOTH double 'c' and double 'm'."
                )
            ),
            shortRevisionNotes = listOf(
                "Correct spellings: Maintenance, Accommodation, Committee, Occurrence, Separate, Receive.",
                "Principle (law) vs Principal (chief) | Stationary (still) vs Stationery (pens/paper).",
                "Affect (verb) vs Effect (noun)."
            )
        ),

        // ==================== GENERAL KNOWLEDGE – 10 QUESTIONS ====================
        "gk_01_current" to TopicLessonPack(
            topicId = "gk_01_current",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            topicTitle = "Current Trends",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "General Knowledge carries 10 quick, high-ROI questions covering current national/international trends, Indian power & PSU highlights, science, defence, and major schemes.",
                "Because you are preparing for BHEL, focus especially on India's energy transition, Maharatna PSUs, renewable energy capacity milestones, railways electrification, and major national initiatives."
            ),
            definitions = listOf(
                DefinitionItem("Maharatna PSU", "Top-tier Central Public Sector Enterprise status granted by the Government of India (includes BHEL, NTPC, Power Grid, ONGC, IOCL, SAIL, GAIL, etc.)."),
                DefinitionItem("National Grid (One Nation One Grid)", "Synchronized 50 Hz AC national power transmission grid operated across India by Grid-India (POSOCO) and PGCIL.")
            ),
            formulas = listOf(
                FormulaItem("BHEL Quick Facts (from Advt. 03/2026)", "Incorporated: 1964 | 15 Manufacturing Units | 8 Service Centres | 95 Countries", "Key sectors: Power, Transmission, Renewables, Defence, Rail Transportation")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Quick Recall Check: Which Ministry of the Government of India oversees Bharat Heavy Electricals Limited (BHEL)?",
                    given = "BHEL is India's largest engineering and capital goods PSU",
                    formulaUsed = "Administrative Ministry Mapping",
                    steps = listOf(
                        "Step 1: Distinguish Power Generation PSUs (NTPC → Ministry of Power) from Heavy Electrical Equipment Manufacturing (BHEL).",
                        "Step 2: BHEL operates under the Ministry of Heavy Industries."
                    ),
                    finalAnswer = "Ministry of Heavy Industries"
                )
            ),
            examPoints = listOf(
                "Review the last 6–12 months of national science missions (ISRO), summits, Union Budget highlights, and renewable energy initiatives.",
                "Note: Static study notes here are for conceptual revision—always cross-verify current events from recent news/official releases before the exam."
            ),
            commonMistakes = listOf(
                "Spending excessive hours on GK at the cost of the core Technical Electrical section—keep GK crisp and consistent (15–20 min/day)."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_gk01_1",
                    question = "Which Indian organization serves as the Central Transmission Utility operating the inter-state high-voltage transmission network?",
                    options = listOf("NHPC", "Power Grid Corporation of India (PGCIL)", "Coal India Limited", "NPCIL"),
                    correctIndex = 1,
                    explanation = "Power Grid Corporation of India Limited (PGCIL) is India's Maharatna transmission utility managing the inter-state EHV grid."
                )
            ),
            shortRevisionNotes = listOf(
                "BHEL: Est. 1964, Maharatna PSU, Ministry of Heavy Industries.",
                "Power PSUs: NTPC (Thermal/Power), NHPC (Hydro), NPCIL (Nuclear), PGCIL (Transmission).",
                "Revise last 6 months' national awards, ISRO launches, and summits."
            )
        ),
        "gk_02_history" to TopicLessonPack(
            topicId = "gk_02_history",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            topicTitle = "History",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "History questions in PSU exams mostly focus on iconic Indian History milestones: Indus Valley Civilization, Mauryan & Gupta empires, Bhakti/Sufi movements, and especially the Modern Indian Freedom Struggle (1857–1947).",
                "Organizing events on a simple chronological timeline makes memorizing dates and leaders effortless."
            ),
            definitions = listOf(
                DefinitionItem("Non-Cooperation Movement (1920)", "Nationwide mass movement led by Mahatma Gandhi advocating peaceful boycott of British institutions."),
                DefinitionItem("Quit India Movement (1942)", "Final mass struggle launched on 8 August 1942 in Bombay with the call 'Do or Die'.")
            ),
            formulas = listOf(
                FormulaItem("Modern India Timeline Anchor", "1857 (Revolt) → 1885 (INC) → 1905 (Bengal Partition) → 1920 (NCM) → 1930 (Dandi) → 1942 (Quit India) → 1947", "Covers ~70% of standard PSU history MCQs")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Timeline Check: Arrange chronologically — (1) Dandi Salt March, (2) Quit India Movement, (3) First War of Independence.",
                    given = "Three major modern history events",
                    formulaUsed = "Chronological Timeline Mapping",
                    steps = listOf(
                        "Step 1: First War of Independence = 1857.",
                        "Step 2: Dandi Salt March = 1930.",
                        "Step 3: Quit India Movement = 1942."
                    ),
                    finalAnswer = "1857 → 1930 → 1942  (3, 1, 2)"
                )
            ),
            examPoints = listOf(
                "Key founders: Brahmo Samaj (Raja Ram Mohan Roy, 1828), Arya Samaj (Swami Dayananda Saraswati, 1875), Ramakrishna Mission (Swami Vivekananda, 1897)."
            ),
            commonMistakes = listOf(
                "Confusing the dates of Non-Cooperation (1920) and Civil Disobedience / Dandi March (1930)."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_gk02_1",
                    question = "In which year was the Indian National Congress (INC) founded?",
                    options = listOf("1857", "1875", "1885", "1905"),
                    correctIndex = 2,
                    explanation = "The Indian National Congress was founded in December 1885 in Bombay, with W.C. Bonnerjee as its first President."
                )
            ),
            shortRevisionNotes = listOf(
                "Indus Valley ports/sites: Lothal (dockyard), Harappa, Mohenjo-daro.",
                "1885 INC | 1919 Jallianwala Bagh | 1930 Dandi March | 1942 Quit India."
            )
        ),
        "gk_03_geography" to TopicLessonPack(
            topicId = "gk_03_geography",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            topicTitle = "Geography",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "Geography in engineering PSU exams frequently links to India's physical map: major Himalayan & Peninsular rivers, multipurpose hydroelectric dams, coal & mineral belts, mountain passes, and national parks."
            ),
            definitions = listOf(
                DefinitionItem("Peninsular vs Himalayan Rivers", "Himalayan rivers (Ganga, Indus, Brahmaputra) are perennial (snow + rain); Peninsular rivers (Godavari, Krishna, Kaveri) are mostly rain-fed."),
                DefinitionItem("Tropic of Cancer (23.5°N)", "Passes through 8 Indian states: Gujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram.")
            ),
            formulas = listOf(
                FormulaItem("Key Indian Dams & Rivers", "Tehri (Bhagirathi) | Bhakra (Sutlej) | Hirakud (Mahanadi) | Sardar Sarovar (Narmada) | Nagarjuna Sagar (Krishna)", "High-yield links with Power Plant Engineering")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Map Check: Which major peninsular rivers flow WESTWARD into the Arabian Sea instead of the Bay of Bengal?",
                    given = "Indian drainage system",
                    formulaUsed = "Rift Valley West-Flowing Rivers",
                    steps = listOf(
                        "Step 1: Most peninsular rivers (Godavari, Krishna, Kaveri, Mahanadi) flow East into the Bay of Bengal.",
                        "Step 2: Narmada and Tapi (Tapti) flow West through rift valleys into the Arabian Sea."
                    ),
                    finalAnswer = "Narmada and Tapi"
                )
            ),
            examPoints = listOf(
                "Longest river in India: Ganga; Longest peninsular river ('Dakshin Ganga'): Godavari.",
                "Largest coal-producing belt: Damodar Valley (Jharia, Raniganj, Bokaro)."
            ),
            commonMistakes = listOf(
                "Mixing up Hirakud (Longest dam, Mahanadi, Odisha) with Tehri (Highest dam, Bhagirathi, Uttarakhand)."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_gk03_1",
                    question = "The Hirakud Dam, one of the longest earthen dams in the world, is built across which river?",
                    options = listOf("Godavari", "Mahanadi", "Krishna", "Narmada"),
                    correctIndex = 1,
                    explanation = "Hirakud Dam is constructed across the Mahanadi River in Odisha."
                )
            ),
            shortRevisionNotes = listOf(
                "West-flowing rivers: Narmada, Tapi, Mahi, Sabarmati.",
                "Highest dam = Tehri (Bhagirathi) | Longest = Hirakud (Mahanadi).",
                "Tropic of Cancer crosses 8 Indian states."
            )
        ),
        "gk_04_political" to TopicLessonPack(
            topicId = "gk_04_political",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            topicTitle = "Political",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "Indian Polity questions cover the structure of the Indian Constitution: Preamble, Fundamental Rights, Directive Principles (DPSP), Parliament (Lok Sabha & Rajya Sabha), President, Supreme Court, and key Constitutional Bodies."
            ),
            definitions = listOf(
                DefinitionItem("Fundamental Rights (Part III, Art. 12–35)", "Justiciable basic rights guaranteed to citizens, including Right to Equality (Art. 14–18) and Right to Constitutional Remedies (Art. 32)."),
                DefinitionItem("Fundamental Duties (Part IVA, Art. 51A)", "11 civic duties added by the 42nd Amendment (1976) on recommendation of the Swaran Singh Committee.")
            ),
            formulas = listOf(
                FormulaItem("Key Constitutional Articles", "Art. 14 (Equality) | Art. 21 (Life) | Art. 32 (Writs) | Art. 148 (CAG) | Art. 280 (Finance Comm.) | Art. 324 (Election Comm.)", "Core articles tested in PSU general exams")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Polity Check: What is the minimum age required to become a member of the Lok Sabha vs the Rajya Sabha?",
                    given = "Indian Parliament eligibility",
                    formulaUsed = "Minimum Age Thresholds",
                    steps = listOf(
                        "Step 1: Lok Sabha (House of the People) minimum age = 25 years.",
                        "Step 2: Rajya Sabha (Council of States) minimum age = 30 years.",
                        "Step 3: President / Vice-President / Governor minimum age = 35 years."
                    ),
                    finalAnswer = "Lok Sabha = 25 years; Rajya Sabha = 30 years"
                )
            ),
            examPoints = listOf(
                "Dr. B.R. Ambedkar called Article 32 (Right to Constitutional Remedies) the 'Heart and Soul of the Constitution'.",
                "Money Bills can ONLY be introduced in the Lok Sabha (Article 110); the Speaker certifies whether a bill is a Money Bill."
            ),
            commonMistakes = listOf(
                "Confusing Constitutional Adoption date (26 Nov 1949) with Enforcement/Republic Day date (26 Jan 1950)."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_gk04_1",
                    question = "Which Article of the Indian Constitution is known as the 'Right to Constitutional Remedies' empowering the Supreme Court to issue writs?",
                    options = listOf("Article 19", "Article 21", "Article 32", "Article 44"),
                    correctIndex = 2,
                    explanation = "Article 32 grants citizens the right to move the Supreme Court directly for enforcement of Fundamental Rights via writs."
                )
            ),
            shortRevisionNotes = listOf(
                "Part III = Fundamental Rights (12–35) | Part IV = DPSP (36–51) | Part IVA = Duties (51A).",
                "Min Ages: Voting 18 | Panchayat 21 | Lok Sabha 25 | Rajya Sabha 30 | President 35.",
                "42nd Amendment (1976) = 'Mini Constitution'."
            )
        ),
        "gk_05_sports" to TopicLessonPack(
            topicId = "gk_05_sports",
            subject = BhelSubjects.GENERAL_KNOWLEDGE,
            topicTitle = "Sports & Etc.",
            defaultDiagram = DiagramType.NONE,
            baseExplanation = listOf(
                "Sports & General Awareness questions test classic national/international trophies, Olympic facts, Indian national awards, prominent books, and headquarters of international bodies."
            ),
            definitions = listOf(
                DefinitionItem("Major Dhyan Chand Khel Ratna", "India's highest sporting honour awarded annually for outstanding sports performance."),
                DefinitionItem("Grand Slam (Tennis)", "The 4 major annual tournaments: Australian Open, French Open, Wimbledon, and US Open.")
            ),
            formulas = listOf(
                FormulaItem("Classic Trophies → Sports", "Ranji/Deodhar (Cricket) | Santosh/Durand (Football) | Thomas/Uber (Badminton) | Davis (Tennis) | Aga Khan (Hockey)", "Frequently tested 1-mark static GK facts")
            ),
            solvedNumericals = listOf(
                SolvedNumerical(
                    problem = "Quick Match: Which sport is associated with the Thomas Cup and Uber Cup?",
                    given = "International team trophies",
                    formulaUsed = "Trophy–Sport Association",
                    steps = listOf(
                        "Step 1: Thomas Cup = Men's World Team Championship in Badminton.",
                        "Step 2: Uber Cup = Women's World Team Championship in Badminton."
                    ),
                    finalAnswer = "Badminton"
                )
            ),
            examPoints = listOf(
                "UN Headquarters: New York | WHO / WTO / ILO: Geneva | UNESCO: Paris | ICJ: The Hague."
            ),
            commonMistakes = listOf(
                "Confusing Durand Cup (Football) with Davis Cup (Tennis) or Deodhar Trophy (Cricket)."
            ),
            practiceMcqs = listOf(
                LessonMcq(
                    id = "lm_gk05_1",
                    question = "Which sport is the Santosh Trophy associated with in India?",
                    options = listOf("Hockey", "Football", "Cricket", "Badminton"),
                    correctIndex = 1,
                    explanation = "Santosh Trophy is India's premier inter-state national Football championship."
                )
            ),
            shortRevisionNotes = listOf(
                "National Sports Day: 29 August (Major Dhyan Chand's birth anniversary).",
                "Santosh/Durand = Football | Thomas/Uber = Badminton | Ranji = Cricket.",
                "WHO, ILO, WTO HQ = Geneva | UNESCO = Paris."
            )
        )
    )

    private val allPacks: Map<String, TopicLessonPack> by lazy {
        ElectricalLessonLibraryA.packs + ElectricalLessonLibraryB.packs + generalPacks
    }

    private val goldStandardLessons: Map<String, SubtopicLesson> by lazy {
        BasicElectricalGoldPartA.lessons + BasicElectricalGoldPartB.lessons
    }

    fun isGoldStandardSubtopic(subtopicId: String): Boolean =
        goldStandardLessons.containsKey(subtopicId)

    fun getLessonForSubtopic(
        subtopic: SyllabusSubtopicEntity,
        topic: SyllabusTopicEntity
    ): SubtopicLesson {
        goldStandardLessons[subtopic.id]?.let { return it }

        val pack = allPacks[topic.id]
        if (pack == null) {
            return SubtopicLesson(
                subtopicId = subtopic.id,
                topicId = topic.id,
                subject = topic.subject,
                title = subtopic.title,
                beginnerExplanation = listOf(
                    "This lesson introduces '${subtopic.title}' from ${topic.title} in plain, beginner-friendly terms.",
                    topic.summary
                ),
                definitions = topic.keyConcepts.mapIndexed { idx, c ->
                    DefinitionItem("Key Concept ${idx + 1}", c)
                },
                diagramType = DiagramType.NONE,
                diagramCaption = "",
                formulas = topic.formulas.mapIndexed { idx, f ->
                    FormulaItem("Key Formula ${idx + 1}", f, "Refer to standard SI units")
                },
                solvedNumericals = emptyList(),
                examPoints = topic.keyConcepts,
                commonMistakes = listOf("Skipping unit conversions before substituting values."),
                practiceMcqs = emptyList(),
                shortRevisionNotes = topic.keyConcepts.take(3),
                exactDefinition = topic.summary,
                detailedExplanation = listOf(topic.summary),
                bhelFactsAndTraps = topic.keyConcepts,
                formulaRevisionSheet = topic.formulas
            )
        }

        val customIntro = pack.subtopicIntros[subtopic.title]
        val leadParagraph = customIntro?.first
            ?: "Focus Subtopic — ${subtopic.title}: Let's rebuild this concept from the ground up inside ${topic.title}. Read the plain-English overview below first, check the key definitions and formulas with SI units, follow the worked example, and then test yourself with the practice MCQs."

        val chosenDiagram = customIntro?.second ?: pack.defaultDiagram
        val explanationList = listOf(leadParagraph) + pack.baseExplanation

        return SubtopicLesson(
            subtopicId = subtopic.id,
            topicId = topic.id,
            subject = topic.subject,
            title = subtopic.title,
            beginnerExplanation = explanationList,
            definitions = pack.definitions,
            diagramType = chosenDiagram,
            diagramCaption = if (chosenDiagram != DiagramType.NONE) {
                "${chosenDiagram.caption} (${subtopic.title})"
            } else "",
            formulas = pack.formulas,
            solvedNumericals = pack.solvedNumericals,
            examPoints = pack.examPoints,
            commonMistakes = pack.commonMistakes,
            practiceMcqs = pack.practiceMcqs,
            shortRevisionNotes = pack.shortRevisionNotes,
            prerequisites = listOf(
                "Basic Electrical fundamentals & SI units",
                "Core concepts of ${topic.title}"
            ),
            exactDefinition = pack.definitions.firstOrNull()?.let { "${it.term}: ${it.meaning}" } ?: topic.summary,
            physicalMeaningAndPrinciple = leadParagraph,
            detailedExplanation = pack.baseExplanation,
            bhelFactsAndTraps = pack.examPoints + pack.commonMistakes.map { "Common Trap: $it" },
            formulaRevisionSheet = pack.formulas.map { "${it.title}: ${it.expression}" },
            bhelLevelMcqs = pack.practiceMcqs
        )
    }

    fun getAllFormulaBookEntries(): List<FormulaBookEntry> {
        val orderedTopicIds = listOf(
            "ee_01_basic_ee", "ee_02_materials", "ee_03_electronics", "ee_04_instruments",
            "ee_05_machines", "ee_06_design", "ee_07_power_plant", "ee_08_trans_dist",
            "ee_09_power_elec", "ee_10_traction", "ee_11_microprocessors",
            "reas_01_venn", "reas_02_analogies", "reas_03_di", "reas_05_logical",
            "reas_06_basic_maths", "reas_07_numbers",
            "eng_04_completion", "eng_05_spelling",
            "gk_01_current", "gk_03_geography", "gk_04_political", "gk_05_sports"
        )
        return buildList {
            orderedTopicIds.forEach { tid ->
                val pack = allPacks[tid] ?: return@forEach
                pack.formulas.forEachIndexed { idx, formula ->
                    add(
                        FormulaBookEntry(
                            id = "${tid}_f_$idx",
                            subject = pack.subject,
                            topicId = pack.topicId,
                            topicTitle = pack.topicTitle,
                            formula = formula
                        )
                    )
                }
            }
        }
    }

    fun getRevisionNotesForTopic(topicId: String): List<String> {
        return allPacks[topicId]?.shortRevisionNotes.orEmpty()
    }
}
