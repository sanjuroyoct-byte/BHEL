package com.example.data.exam

import com.example.data.model.BhelSubjects
import com.example.data.model.PracticeQuestion

/**
 * 50 original exam-style General Section practice MCQs following the exact uploaded
 * BHEL ST Common Section pattern:
 * - Reasoning: 20 questions (4 Venn, 4 Analogies, 4 DI, 2 Passage/T-F, 2 Logical, 2 Basic Maths, 2 Numbers)
 * - English: 20 questions (4 Synonyms/Antonyms, 4 RC, 4 Sentence Rearrangement, 4 Completion/Prepositions, 4 Misspelling/Usage)
 * - General Knowledge: 10 questions (Current Trends, History, Geography, Political, Sports)
 * (Not official BHEL previous-year questions.)
 */
object GeneralQuestionBank {

    private const val REAS = BhelSubjects.REASONING
    private const val ENG = BhelSubjects.ENGLISH
    private const val GK = BhelSubjects.GENERAL_KNOWLEDGE

    val reasoningQuestions: List<PracticeQuestion> = listOf(
        // 04 Venn Diagrams
        PracticeQuestion(
            id = "reas_q01", topicId = "reas_01_venn", subject = REAS, difficulty = "Venn Diagrams",
            question = "In a batch of 60 trainees, 35 study Machines, 30 study Power Systems, and 15 study both. How many trainees study at least one of these two subjects?",
            options = listOf("45", "50", "55", "60"),
            correctIndex = 1,
            explanation = "n(A ∪ B) = n(A) + n(B) − n(A ∩ B) = 35 + 30 − 15 = 50."
        ),
        PracticeQuestion(
            id = "reas_q02", topicId = "reas_01_venn", subject = REAS, difficulty = "Venn Diagrams",
            question = "Which Venn diagram relationship best represents: Metals, Copper, and Plastic?",
            options = listOf("Three concentric circles", "Copper completely inside Metals; Plastic completely separate", "All three mutually overlapping", "Plastic inside Metals"),
            correctIndex = 1,
            explanation = "All Copper is Metal (nested circle), while Plastic is a non-metal polymer (disjoint circle)."
        ),
        PracticeQuestion(
            id = "reas_q03", topicId = "reas_01_venn", subject = REAS, difficulty = "Venn Diagrams",
            question = "Out of 80 candidates, 48 passed Technical, 42 passed General, and 18 passed both. How many candidates passed ONLY Technical?",
            options = listOf("24", "30", "48", "18"),
            correctIndex = 1,
            explanation = "Only Technical = n(Technical) − n(Both) = 48 − 18 = 30."
        ),
        PracticeQuestion(
            id = "reas_q04", topicId = "reas_01_venn", subject = REAS, difficulty = "Venn Diagrams",
            question = "In a group of 100 technicians, 65 know PLC, 45 know SCADA, and 10 know neither. How many know BOTH PLC and SCADA?",
            options = listOf("10", "15", "20", "25"),
            correctIndex = 2,
            explanation = "Know at least one = 100 − 10 = 90. Both = 65 + 45 − 90 = 20."
        ),

        // 04 Similar Pairs / Analogies
        PracticeQuestion(
            id = "reas_q05", topicId = "reas_02_analogies", subject = REAS, difficulty = "Analogies",
            question = "Ammeter : Current :: Wattmeter : ?",
            options = listOf("Resistance", "Power", "Frequency", "Charge"),
            correctIndex = 1,
            explanation = "An Ammeter measures Current; a Wattmeter measures electrical Power."
        ),
        PracticeQuestion(
            id = "reas_q06", topicId = "reas_02_analogies", subject = REAS, difficulty = "Analogies",
            question = "Find the missing number in the analogy: 7 : 56 :: 9 : ?",
            options = listOf("81", "88", "90", "99"),
            correctIndex = 2,
            explanation = "Pattern is n : n × (n + 1). 7 × 8 = 56, so 9 × 10 = 90."
        ),
        PracticeQuestion(
            id = "reas_q07", topicId = "reas_02_analogies", subject = REAS, difficulty = "Analogies",
            question = "Choose the matching letter pair: ACE : BDF :: GIK : ?",
            options = listOf("HJL", "HJK", "IJL", "GJL"),
            correctIndex = 0,
            explanation = "Each letter shifts forward by +1: G→H, I→J, K→L, giving HJL."
        ),
        PracticeQuestion(
            id = "reas_q08", topicId = "reas_02_analogies", subject = REAS, difficulty = "Analogies",
            question = "Volt : Potential Difference :: Tesla : ?",
            options = listOf("Magnetic Flux", "Magnetic Flux Density", "Inductance", "Capacitance"),
            correctIndex = 1,
            explanation = "Volt is the SI unit of Potential Difference; Tesla (Wb/m²) is the SI unit of Magnetic Flux Density."
        ),

        // 04 Data Interpretation
        PracticeQuestion(
            id = "reas_q09", topicId = "reas_03_di", subject = REAS, difficulty = "Data Interpretation",
            question = "A plant produced 200 MW in Q1, 240 MW in Q2, 260 MW in Q3, and 300 MW in Q4. What was the average quarterly output?",
            options = listOf("240 MW", "250 MW", "260 MW", "270 MW"),
            correctIndex = 1,
            explanation = "Average = (200 + 240 + 260 + 300) / 4 = 1000 / 4 = 250 MW."
        ),
        PracticeQuestion(
            id = "reas_q10", topicId = "reas_03_di", subject = REAS, difficulty = "Data Interpretation",
            question = "If monthly substation output rose from 400 MWh in January to 500 MWh in February, what is the percentage increase?",
            options = listOf("20%", "25%", "30%", "15%"),
            correctIndex = 1,
            explanation = "% Increase = ((500 − 400) / 400) × 100 = (100 / 400) × 100 = 25%."
        ),
        PracticeQuestion(
            id = "reas_q11", topicId = "reas_03_di", subject = REAS, difficulty = "Data Interpretation",
            question = "In a pie chart of a ₹360 crore budget, Thermal receives 120° and Hydro receives 60°. How much more does Thermal receive than Hydro?",
            options = listOf("₹40 crore", "₹60 crore", "₹80 crore", "₹120 crore"),
            correctIndex = 1,
            explanation = "Difference = 120° − 60° = 60°. Since 360° = ₹360 crore (₹1 crore per degree), 60° = ₹60 crore."
        ),
        PracticeQuestion(
            id = "reas_q12", topicId = "reas_03_di", subject = REAS, difficulty = "Data Interpretation",
            question = "A factory manufactured 150 transformers in 2024 and 180 in 2025. What is the ratio of 2024 to 2025 production?",
            options = listOf("4 : 5", "5 : 6", "6 : 5", "3 : 4"),
            correctIndex = 1,
            explanation = "150 : 180 divided by 30 gives 5 : 6."
        ),

        // 02 Passage – True/False statements / analogies
        PracticeQuestion(
            id = "reas_q13", topicId = "reas_04_passage_tf", subject = REAS, difficulty = "Passage Logic",
            question = "Passage: 'Every supervisor at Unit-B completes safety training before entering the HV bay. Ravi works inside the HV bay at Unit-B.' Statement: 'Ravi has completed safety training.' This statement is:",
            options = listOf("Definitely True", "Definitely False", "Cannot be determined", "Contradictory"),
            correctIndex = 0,
            explanation = "If the passage rule holds strictly for every person in the HV bay, Ravi working there implies he completed safety training."
        ),
        PracticeQuestion(
            id = "reas_q14", topicId = "reas_04_passage_tf", subject = REAS, difficulty = "Passage Logic",
            question = "Passage: 'Some solar parks in State X use battery storage. All battery-backed parks supply night-time power.' Which conclusion MUST be true?",
            options = listOf("All solar parks supply night-time power", "Some solar parks in State X supply night-time power", "No solar park supplies night-time power", "State X has no thermal plants"),
            correctIndex = 1,
            explanation = "Since some solar parks use battery storage and all battery-backed parks supply night power, at least those solar parks supply night power."
        ),

        // 02 Logical Reasoning
        PracticeQuestion(
            id = "reas_q15", topicId = "reas_05_logical", subject = REAS, difficulty = "Logical Reasoning",
            question = "A technician walks 8 km North, then turns right and walks 6 km East. How far is he from his starting point?",
            options = listOf("10 km", "12 km", "14 km", "2 km"),
            correctIndex = 0,
            explanation = "By Pythagoras theorem, distance = √(8² + 6²) = √(64 + 36) = √100 = 10 km."
        ),
        PracticeQuestion(
            id = "reas_q16", topicId = "reas_05_logical", subject = REAS, difficulty = "Logical Reasoning",
            question = "Statements: All Transformers are Machines. All Machines need Maintenance. Conclusion I: All Transformers need Maintenance. Conclusion II: Some Machines are Transformers.",
            options = listOf("Only I follows", "Only II follows", "Both I and II follow", "Neither follows"),
            correctIndex = 2,
            explanation = "By syllogism, Transformers ⊂ Machines ⊂ Maintenance, so both conclusions follow logically."
        ),

        // 02 Basic Maths / Aptitude
        PracticeQuestion(
            id = "reas_q17", topicId = "reas_06_basic_maths", subject = REAS, difficulty = "Basic Maths",
            question = "Two engineers A and B can complete a switchgear checklist in 12 hours and 18 hours respectively. Working together, how long will they take?",
            options = listOf("6.5 hours", "7.2 hours", "7.5 hours", "8.0 hours"),
            correctIndex = 1,
            explanation = "Combined rate = 1/12 + 1/18 = 5/36 per hour → Time = 36/5 = 7.2 hours."
        ),
        PracticeQuestion(
            id = "reas_q18", topicId = "reas_06_basic_maths", subject = REAS, difficulty = "Basic Maths",
            question = "A train 180 m long crosses an electric pole in 9 seconds. What is its speed in km/h?",
            options = listOf("54 km/h", "60 km/h", "72 km/h", "80 km/h"),
            correctIndex = 2,
            explanation = "Speed = 180 / 9 = 20 m/s = 20 × (18 / 5) = 72 km/h."
        ),

        // 02 Integers / Percentages / Prime Numbers
        PracticeQuestion(
            id = "reas_q19", topicId = "reas_07_numbers", subject = REAS, difficulty = "Numbers",
            question = "Find the next term in the sequence: 7, 15, 31, 63, 127, ?",
            options = listOf("245", "253", "255", "259"),
            correctIndex = 2,
            explanation = "Rule: next = 2 × current + 1 → 2 × 127 + 1 = 255."
        ),
        PracticeQuestion(
            id = "reas_q20", topicId = "reas_07_numbers", subject = REAS, difficulty = "Prime Numbers",
            question = "How many prime numbers exist between 10 and 30?",
            options = listOf("5", "6", "7", "8"),
            correctIndex = 1,
            explanation = "The primes between 10 and 30 are 11, 13, 17, 19, 23, and 29 — a total of 6 prime numbers."
        )
    )

    val englishQuestions: List<PracticeQuestion> = listOf(
        // 04 Closest meaning / Synonyms / Antonyms
        PracticeQuestion(
            id = "eng_q01", topicId = "eng_01_vocab", subject = ENG, difficulty = "Synonyms",
            question = "Choose the word closest in meaning to 'MITIGATE':",
            options = listOf("Aggravate", "Alleviate", "Provoke", "Accelerate"),
            correctIndex = 1,
            explanation = "'Mitigate' means to make less severe or intense, closest in meaning to 'Alleviate'."
        ),
        PracticeQuestion(
            id = "eng_q02", topicId = "eng_01_vocab", subject = ENG, difficulty = "Antonyms",
            question = "Choose the word OPPOSITE in meaning to 'PRUDENT':",
            options = listOf("Wise", "Reckless", "Careful", "Thrifty"),
            correctIndex = 1,
            explanation = "'Prudent' means wise and cautious; its antonym is 'Reckless'."
        ),
        PracticeQuestion(
            id = "eng_q03", topicId = "eng_01_vocab", subject = ENG, difficulty = "Synonyms",
            question = "Choose the word closest in meaning to 'DILIGENT':",
            options = listOf("Careless", "Industrious", "Hesitant", "Idle"),
            correctIndex = 1,
            explanation = "'Diligent' means showing steady, careful effort — synonymous with 'Industrious'."
        ),
        PracticeQuestion(
            id = "eng_q04", topicId = "eng_01_vocab", subject = ENG, difficulty = "Antonyms",
            question = "Choose the word OPPOSITE in meaning to 'OBSOLETE':",
            options = listOf("Outdated", "Ancient", "Modern", "Broken"),
            correctIndex = 2,
            explanation = "'Obsolete' means out of date or no longer used; its antonym is 'Modern'."
        ),

        // 04 Reading Comprehension / Small Passages
        PracticeQuestion(
            id = "eng_q05", topicId = "eng_02_rc", subject = ENG, difficulty = "Reading Comp.",
            question = "Passage: 'Preventive maintenance schedules inspect transformers before breakdown occurs, cutting unplanned outages and extending equipment life.' What is the main benefit described?",
            options = listOf("Higher purchase price", "Reduced unplanned outages and longer life", "Faster oil leakage", "Eliminating inspections"),
            correctIndex = 1,
            explanation = "The passage directly states that preventive maintenance cuts unplanned outages and extends equipment life."
        ),
        PracticeQuestion(
            id = "eng_q06", topicId = "eng_02_rc", subject = ENG, difficulty = "Reading Comp.",
            question = "Passage: 'Smart grids use two-way digital communication to balance electricity supply with fluctuating renewable generation.' What enables balancing in smart grids?",
            options = listOf("Manual billing", "Two-way digital communication", "Coal stockpiles", "Diesel generators"),
            correctIndex = 1,
            explanation = "The sentence explicitly identifies two-way digital communication as the enabling mechanism."
        ),
        PracticeQuestion(
            id = "eng_q07", topicId = "eng_02_rc", subject = ENG, difficulty = "Reading Comp.",
            question = "Passage: 'Although early electric vehicles had limited range, advances in lithium-ion cells have tripled driving distance per charge.' What does the author imply about lithium-ion cells?",
            options = listOf("They decreased driving range", "They significantly improved vehicle range", "They replaced solar panels", "They are no longer used"),
            correctIndex = 1,
            explanation = "Tripling driving distance per charge shows a major improvement in EV range."
        ),
        PracticeQuestion(
            id = "eng_q08", topicId = "eng_02_rc", subject = ENG, difficulty = "Reading Comp.",
            question = "Passage: 'Clear technical documentation saves hours during fault diagnosis because engineers can trace circuits without trial-and-error.' Why does documentation save time?",
            options = listOf("It removes all faults permanently", "It allows systematic circuit tracing without guesswork", "It replaces circuit breakers", "It increases wire gauge"),
            correctIndex = 1,
            explanation = "The passage explains documentation avoids trial-and-error by enabling direct tracing."
        ),

        // 04 Sentence Re-arrangement
        PracticeQuestion(
            id = "eng_q09", topicId = "eng_03_rearrangement", subject = ENG, difficulty = "Rearrangement",
            question = "Arrange the parts to form a meaningful sentence: (P) the technician (Q) before opening the panel (R) switched off the main isolator (S) carefully.",
            options = listOf("P-R-S-Q", "Q-S-P-R", "R-P-Q-S", "S-Q-R-P"),
            correctIndex = 0,
            explanation = "P-R-S-Q reads cleanly: 'The technician switched off the main isolator carefully before opening the panel.'"
        ),
        PracticeQuestion(
            id = "eng_q10", topicId = "eng_03_rearrangement", subject = ENG, difficulty = "Rearrangement",
            question = "Arrange the parts: (P) high-efficiency motors (Q) industrial energy consumption (R) can significantly reduce (S) across manufacturing plants.",
            options = listOf("Q-R-P-S", "P-R-Q-S", "S-Q-P-R", "R-P-S-Q"),
            correctIndex = 1,
            explanation = "P-R-Q-S forms the natural Subject-Verb-Object sentence: 'High-efficiency motors can significantly reduce industrial energy consumption across manufacturing plants.'"
        ),
        PracticeQuestion(
            id = "eng_q11", topicId = "eng_03_rearrangement", subject = ENG, difficulty = "Rearrangement",
            question = "Arrange the parts: (P) regular revision (Q) helps candidates retain (R) complex electrical formulae (S) during competitive exams.",
            options = listOf("P-Q-R-S", "Q-P-S-R", "R-S-P-Q", "S-R-Q-P"),
            correctIndex = 0,
            explanation = "P-Q-R-S reads grammatically and logically: 'Regular revision helps candidates retain complex electrical formulae during competitive exams.'"
        ),
        PracticeQuestion(
            id = "eng_q12", topicId = "eng_03_rearrangement", subject = ENG, difficulty = "Rearrangement",
            question = "Arrange the parts: (P) must be calibrated (Q) measuring instruments (R) to ensure accurate readings (S) at scheduled intervals.",
            options = listOf("P-Q-S-R", "Q-P-S-R", "R-P-Q-S", "S-Q-R-P"),
            correctIndex = 1,
            explanation = "Q-P-S-R reads smoothly: 'Measuring instruments must be calibrated at scheduled intervals to ensure accurate readings.'"
        ),

        // 04 Sentence Completion / Preposition Use
        PracticeQuestion(
            id = "eng_q13", topicId = "eng_04_completion", subject = ENG, difficulty = "Prepositions",
            question = "All substation personnel must strictly comply ____ the high-voltage safety protocol.",
            options = listOf("to", "with", "for", "at"),
            correctIndex = 1,
            explanation = "The correct fixed prepositional phrase is 'comply with'."
        ),
        PracticeQuestion(
            id = "eng_q14", topicId = "eng_04_completion", subject = ENG, difficulty = "Prepositions",
            question = "The new apprentice is very proficient ____ reading single-line electrical diagrams.",
            options = listOf("on", "in", "by", "from"),
            correctIndex = 1,
            explanation = "'Proficient in' is the standard grammatical collocation."
        ),
        PracticeQuestion(
            id = "eng_q15", topicId = "eng_04_completion", subject = ENG, difficulty = "Completion",
            question = "Neither the senior engineer nor the trainees ____ informed about the schedule change.",
            options = listOf("was", "were", "is", "has been"),
            correctIndex = 1,
            explanation = "With 'neither...nor', the verb agrees with the nearer subject ('trainees' = plural → 'were')."
        ),
        PracticeQuestion(
            id = "eng_q16", topicId = "eng_04_completion", subject = ENG, difficulty = "Prepositions",
            question = "The relay tripped immediately ____ detecting an earth fault on Feeder 3.",
            options = listOf("upon", "between", "among", "under"),
            correctIndex = 0,
            explanation = "'Upon detecting' expresses immediate action right after an event."
        ),

        // 04 Misspelling / Wrong Usage of Word
        PracticeQuestion(
            id = "eng_q17", topicId = "eng_05_spelling", subject = ENG, difficulty = "Spelling",
            question = "Identify the correctly spelled word referring to routine upkeep of machinery:",
            options = listOf("Maintanance", "Maintainance", "Maintenance", "Maintenence"),
            correctIndex = 2,
            explanation = "'Maintenance' is the correct spelling (note '-ten-' in the middle)."
        ),
        PracticeQuestion(
            id = "eng_q18", topicId = "eng_05_spelling", subject = ENG, difficulty = "Spelling",
            question = "Choose the correctly spelled word meaning 'to provide space or adjust to':",
            options = listOf("Accomodate", "Acommodate", "Accommodate", "Accommadate"),
            correctIndex = 2,
            explanation = "'Accommodate' has double 'c' and double 'm'."
        ),
        PracticeQuestion(
            id = "eng_q19", topicId = "eng_05_spelling", subject = ENG, difficulty = "Word Usage",
            question = "Choose the sentence with CORRECT usage of 'affect' / 'effect':",
            options = listOf("Voltage drops effect motor speed.", "Voltage drops affect motor speed.", "The affect of low voltage is overheating.", "High harmonics has no affect."),
            correctIndex = 1,
            explanation = "'Affect' is normally a verb (to influence); 'effect' is normally a noun (result)."
        ),
        PracticeQuestion(
            id = "eng_q20", topicId = "eng_05_spelling", subject = ENG, difficulty = "Spelling",
            question = "Identify the MISSPELLED word among the following:",
            options = listOf("Calibration", "Efficiency", "Occurance", "Resistance"),
            correctIndex = 2,
            explanation = "The correct spelling is 'Occurrence' (with '-ence', not '-ance')."
        )
    )

    val gkQuestions: List<PracticeQuestion> = listOf(
        // Current Trends (2)
        PracticeQuestion(
            id = "gk_q01", topicId = "gk_01_current", subject = GK, difficulty = "Current Trends",
            question = "In which year was Bharat Heavy Electricals Limited (BHEL) incorporated as a Public Sector Undertaking?",
            options = listOf("1956", "1964", "1972", "1981"),
            correctIndex = 1,
            explanation = "BHEL was incorporated in 1964 and is one of India's flagship Maharatna engineering PSUs."
        ),
        PracticeQuestion(
            id = "gk_q02", topicId = "gk_01_current", subject = GK, difficulty = "Current Trends",
            question = "What is the standard AC power grid frequency maintained across India's national electricity grid?",
            options = listOf("60 Hz", "50 Hz", "40 Hz", "100 Hz"),
            correctIndex = 1,
            explanation = "India operates its synchronized national grid at a nominal frequency of 50 Hz."
        ),

        // History (2)
        PracticeQuestion(
            id = "gk_q03", topicId = "gk_02_history", subject = GK, difficulty = "History",
            question = "In which year did the Quit India Movement begin under Mahatma Gandhi's leadership?",
            options = listOf("1920", "1930", "1942", "1947"),
            correctIndex = 2,
            explanation = "The Quit India Movement was launched on 8 August 1942."
        ),
        PracticeQuestion(
            id = "gk_q04", topicId = "gk_02_history", subject = GK, difficulty = "History",
            question = "Who was the Chairman of the Drafting Committee of the Constitution of India?",
            options = listOf("Dr. Rajendra Prasad", "Dr. B. R. Ambedkar", "Sardar Vallabhbhai Patel", "Jawaharlal Nehru"),
            correctIndex = 1,
            explanation = "Dr. B. R. Ambedkar chaired the Drafting Committee of the Indian Constituent Assembly."
        ),

        // Geography (2)
        PracticeQuestion(
            id = "gk_q05", topicId = "gk_03_geography", subject = GK, difficulty = "Geography",
            question = "The Tehri Dam, India's tallest hydroelectric dam, is built across which river?",
            options = listOf("Mahanadi", "Bhagirathi", "Sutlej", "Narmada"),
            correctIndex = 1,
            explanation = "Tehri Dam in Uttarakhand is constructed across the Bhagirathi River."
        ),
        PracticeQuestion(
            id = "gk_q06", topicId = "gk_03_geography", subject = GK, difficulty = "Geography",
            question = "Which Indian state has the longest coastline?",
            options = listOf("Maharashtra", "Tamil Nadu", "Gujarat", "Andhra Pradesh"),
            correctIndex = 2,
            explanation = "Gujarat has the longest coastline among all Indian states."
        ),

        // Political / Polity (2)
        PracticeQuestion(
            id = "gk_q07", topicId = "gk_04_political", subject = GK, difficulty = "Political",
            question = "Which Article of the Indian Constitution establishes the Election Commission of India?",
            options = listOf("Article 148", "Article 280", "Article 324", "Article 356"),
            correctIndex = 2,
            explanation = "Article 324 provides for the independent Election Commission of India."
        ),
        PracticeQuestion(
            id = "gk_q08", topicId = "gk_04_political", subject = GK, difficulty = "Political",
            question = "What is the minimum age required to become a member of the Lok Sabha in India?",
            options = listOf("21 years", "25 years", "30 years", "35 years"),
            correctIndex = 1,
            explanation = "A citizen must be at least 25 years old for Lok Sabha membership (and 30 years for Rajya Sabha)."
        ),

        // Sports (2)
        PracticeQuestion(
            id = "gk_q09", topicId = "gk_05_sports", subject = GK, difficulty = "Sports",
            question = "Which trophy is India's premier domestic first-class cricket championship?",
            options = listOf("Santosh Trophy", "Ranji Trophy", "Durand Cup", "Thomas Cup"),
            correctIndex = 1,
            explanation = "The Ranji Trophy is India's premier domestic first-class cricket tournament."
        ),
        PracticeQuestion(
            id = "gk_q10", topicId = "gk_05_sports", subject = GK, difficulty = "Sports",
            question = "The Thomas Cup is an international championship associated with which sport?",
            options = listOf("Table Tennis", "Hockey", "Badminton", "Lawn Tennis"),
            correctIndex = 2,
            explanation = "The Thomas Cup is the premier international men's team badminton championship."
        )
    )

    val allQuestions: List<PracticeQuestion> =
        ElectricalQuestionBank.questions + reasoningQuestions + gkQuestions + englishQuestions
}
