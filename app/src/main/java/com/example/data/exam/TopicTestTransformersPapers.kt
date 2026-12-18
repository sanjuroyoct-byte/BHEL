package com.example.data.exam

import com.example.data.model.BhelSubjects
import com.example.data.model.PracticeQuestion

internal fun topicMcq(
    id: String,
    topicId: String,
    question: String,
    a: String,
    b: String,
    c: String,
    d: String,
    ans: Int,
    explanation: String,
    difficulty: String = "BHEL ST"
): PracticeQuestion = PracticeQuestion(
    id = id,
    topicId = topicId,
    subject = BhelSubjects.ELECTRICAL_ENGINEERING,
    difficulty = difficulty,
    question = question,
    options = listOf(a, b, c, d),
    correctIndex = ans,
    explanation = explanation
)

internal object TopicTestTransformersPapers {

    // Exact 30 MCQs from uploaded PDF: "BHEL ST Electrical - Transformers Practice Paper 1 (30 MCQs).pdf"
    val paper1Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "xfmr_p1_q01", "ee_05_machines",
            "Which quantity remains constant in both the primary and secondary windings of an ideal transformer?",
            "Voltage", "Current", "Frequency", "Number of turns", 2,
            "Transformers are static devices; frequency stays identical on both sides."
        ),
        topicMcq(
            "xfmr_p1_q02", "ee_05_machines",
            "What happens if a transformer is connected to a rated DC supply instead of an AC supply?",
            "It operates at higher efficiency",
            "Zero back EMF is induced, so high current burns the primary winding",
            "It steps up the DC voltage safely",
            "Core loss doubles while current remains zero", 1,
            "DC has f = 0, so no back EMF is induced; low winding resistance draws destructive current."
        ),
        topicMcq(
            "xfmr_p1_q03", "ee_05_machines",
            "The RMS value of the EMF induced in a transformer winding for a sinusoidal flux is given by:",
            "E = 4.0 f Φm N", "E = 4.44 f Φm N", "E = 2.22 f Φm N", "E = 6.28 f Φm N", 1,
            "Standard sinusoidal EMF equation: E = 4.44 f Φm N."
        ),
        topicMcq(
            "xfmr_p1_q04", "ee_05_machines",
            "If a transformer is excited by a square-wave AC voltage instead of a sine wave (same frequency and peak flux), the form-factor constant in the EMF equation becomes:",
            "4.44", "4.0", "1.11", "3.14", 1,
            "Square wave has form factor 1.0, so 4 × 1.0 = 4.0 instead of 4.44."
        ),
        topicMcq(
            "xfmr_p1_q05", "ee_05_machines",
            "The rating of a power transformer is always expressed in:",
            "kW", "kVAR", "kVA", "HP", 2,
            "Copper loss depends on current and core loss on voltage, independent of load PF (kVA)."
        ),
        topicMcq(
            "xfmr_p1_q06", "ee_05_machines",
            "Transformer cores are laminated using thin silicon-steel sheets primarily to reduce:",
            "Hysteresis loss", "Eddy-current loss", "Copper loss", "Dielectric loss", 1,
            "Laminations increase resistance to circulating eddy currents (Pe ∝ t²)."
        ),
        topicMcq(
            "xfmr_p1_q07", "ee_05_machines",
            "In a transformer core, eddy-current loss (Pe) is directly proportional to:",
            "f · Bm^1.6", "f² · Bm² · t²", "f · Bm² · t", "f² · Bm", 1,
            "Eddy-current loss varies as f² Bm² t²."
        ),
        topicMcq(
            "xfmr_p1_q08", "ee_05_machines",
            "The mutual flux in the core of a transformer from no-load to full-load:",
            "Increases sharply with load",
            "Drops to zero at full load",
            "Remains practically constant",
            "Reverses direction once per minute", 2,
            "At fixed V/f, mutual flux remains nearly constant from no-load to full-load."
        ),
        topicMcq(
            "xfmr_p1_q09", "ee_05_machines",
            "Which loss in a transformer is considered constant from no-load to full-load?",
            "Primary copper loss", "Secondary copper loss", "Core (iron) loss", "Total stray load loss", 2,
            "Core (iron) loss depends on voltage/flux, so it is essentially constant."
        ),
        topicMcq(
            "xfmr_p1_q10", "ee_05_machines",
            "Silicon steel (CRGO) is used for transformer cores because it has:",
            "Low permeability and high hysteresis loss",
            "High permeability and low hysteresis loss",
            "Zero electrical resistivity",
            "High coercivity and low flux density", 1,
            "CRGO silicon steel offers high permeability and very low hysteresis loss."
        ),
        topicMcq(
            "xfmr_p1_q11", "ee_05_machines",
            "In a single-phase transformer, the no-load current I0 is typically what percentage of full-load rated current?",
            "2% to 5%", "15% to 25%", "40% to 50%", "75% to 85%", 0,
            "Small air-free closed core keeps no-load current around 2%–5% of rated current."
        ),
        topicMcq(
            "xfmr_p1_q12", "ee_05_machines",
            "The magnetizing component (Iμ) of no-load current lags the applied voltage by:",
            "0°", "30°", "60°", "90°", 3,
            "Magnetizing component Iμ lags applied voltage by 90° (in phase with flux)."
        ),
        topicMcq(
            "xfmr_p1_q13", "ee_05_machines",
            "The working (core-loss) component (Iw) of no-load current is:",
            "In phase with applied voltage", "Lagging voltage by 90°", "Leading voltage by 90°", "Equal to full-load current", 0,
            "Working component Iw supplies core losses and is in phase with voltage."
        ),
        topicMcq(
            "xfmr_p1_q14", "ee_05_machines",
            "The Open-Circuit (OC) test on a transformer is performed to determine:",
            "Full-load copper loss",
            "Core (iron) loss and no-load parameters",
            "Equivalent impedance only",
            "Insulation resistance", 1,
            "OC test at rated voltage measures core (iron) loss and no-load branch parameters."
        ),
        topicMcq(
            "xfmr_p1_q15", "ee_05_machines",
            "For convenience and safety, the Open-Circuit (OC) test is usually conducted on which side of the transformer?",
            "HV side at rated voltage, with LV open",
            "LV side at rated voltage, with HV open",
            "HV side at rated current, with LV shorted",
            "LV side at reduced voltage, with HV shorted", 1,
            "LV side requires lower test voltage, making meters and supply safer and easier."
        ),
        topicMcq(
            "xfmr_p1_q16", "ee_05_machines",
            "The Short-Circuit (SC) test on a transformer gives:",
            "Core loss at rated flux",
            "Full-load copper loss and equivalent impedance",
            "Magnetizing reactance only",
            "Eddy-current loss alone", 1,
            "SC test at rated current gives full-load copper loss and equivalent impedance."
        ),
        topicMcq(
            "xfmr_p1_q17", "ee_05_machines",
            "During a Short-Circuit (SC) test, the applied voltage is typically:",
            "100% of rated voltage", "50% of rated voltage", "5% to 10% of rated voltage", "200% of rated voltage", 2,
            "Only 5%–10% of rated voltage is needed to circulate rated current in a shorted winding."
        ),
        topicMcq(
            "xfmr_p1_q18", "ee_05_machines",
            "Why is core loss neglected during the Short-Circuit (SC) test?",
            "Because frequency becomes zero",
            "Because the applied voltage (and hence core flux) is very small",
            "Because the core is removed during the test",
            "Because copper loss is always zero", 1,
            "Tiny test voltage means negligible flux and negligible core loss."
        ),
        topicMcq(
            "xfmr_p1_q19", "ee_05_machines",
            "The condition for maximum efficiency of a transformer at a given load fraction x is:",
            "Pi = x · Pcu,fl", "Pi = x² · Pcu,fl", "Pi = 2 Pcu,fl", "Pcu,fl = 0", 1,
            "Max efficiency occurs when variable copper loss equals constant iron loss: x² Pcu,fl = Pi."
        ),
        topicMcq(
            "xfmr_p1_q20", "ee_05_machines",
            "A transformer has core loss Pi = 400 W and full-load copper loss Pcu,fl = 1600 W. At what fraction of full load does maximum efficiency occur?",
            "0.25 (25%)", "0.50 (50%)", "0.75 (75%)", "1.00 (100%)", 1,
            "x = √(Pi / Pcu,fl) = √(400 / 1600) = √0.25 = 0.50 (50% load)."
        ),
        topicMcq(
            "xfmr_p1_q21", "ee_05_machines",
            "For a given load kVA, a transformer attains maximum efficiency at what power factor?",
            "0.5 lagging", "0.8 lagging", "Unity (1.0)", "0.8 leading", 2,
            "For constant kVA and fixed losses, output kW is highest at unity PF (cos φ = 1)."
        ),
        topicMcq(
            "xfmr_p1_q22", "ee_05_machines",
            "Zero or negative voltage regulation in a transformer is possible when supplying a:",
            "Purely resistive load", "Heavily inductive (lagging) load", "Capacitive (leading) load", "Open-circuit load", 2,
            "Leading (capacitive) loads can cause secondary terminal voltage to rise above no-load."
        ),
        topicMcq(
            "xfmr_p1_q23", "ee_05_machines",
            "The voltage regulation of a transformer is maximum (positive) when the load power factor is:",
            "Leading", "Unity", "Lagging with cos φ = Req / Zeq", "Zero leading", 2,
            "Maximum positive regulation occurs at lagging PF where cos φ = Req / Zeq."
        ),
        topicMcq(
            "xfmr_p1_q24", "ee_05_machines",
            "Copper loss in a transformer at half full-load (x = 0.5) compared to full-load copper loss is:",
            "Half (1/2)", "One-fourth (1/4)", "Double (2)", "Unchanged", 1,
            "Copper loss varies as x²: (0.5)² = 1/4 of full-load copper loss."
        ),
        topicMcq(
            "xfmr_p1_q25", "ee_05_machines",
            "Which of the following losses does NOT occur in a transformer?",
            "Hysteresis loss", "Eddy-current loss", "Copper loss", "Friction and windage loss", 3,
            "A transformer has no rotating parts, so friction and windage losses are zero."
        ),
        topicMcq(
            "xfmr_p1_q26", "ee_05_machines",
            "If the supply frequency to a transformer increases while keeping applied voltage constant, the maximum core flux Φm will:",
            "Increase", "Decrease", "Remain unchanged", "Double", 1,
            "Since V ∝ f Φm, at constant V an increase in f decreases Φm."
        ),
        topicMcq(
            "xfmr_p1_q27", "ee_05_machines",
            "In a step-up transformer, the turns ratio K = N2 / N1 is:",
            "Equal to 1", "Less than 1", "Greater than 1", "Equal to 0", 2,
            "Step-up means N2 > N1, so turns ratio K = N2 / N1 > 1."
        ),
        topicMcq(
            "xfmr_p1_q28", "ee_05_machines",
            "A transformer operates at a full-load efficiency of 98% and 100 kVA at unity PF. The total losses at full load are approximately:",
            "0.5 kW", "1.0 kW", "2.04 kW", "4.0 kW", 2,
            "Input = 100 / 0.98 ≈ 102.04 kW; Losses = 102.04 − 100 ≈ 2.04 kW."
        ),
        topicMcq(
            "xfmr_p1_q29", "ee_05_machines",
            "A power transformer is generally designed to have maximum efficiency near:",
            "20% of full load", "50% of full load", "Near full load (80%–100%)", "No load", 2,
            "Power transformers operate near full load most of the day, so peak η is set near full load."
        ),
        topicMcq(
            "xfmr_p1_q30", "ee_05_machines",
            "The Buchholz relay is used in oil-immersed transformers to protect against:",
            "External line-to-line short circuits only",
            "All internal incipient faults (gas evolution and oil surges)",
            "High ambient humidity outside the tank",
            "Over-frequency conditions on the grid", 1,
            "Gas-actuated relay mounted between tank and conservator detects internal incipient faults."
        )
    )

    // Exact 30 MCQs from uploaded PDF: "BHEL ST Electrical - Transformers Practice Paper 2 (30 MCQs).pdf"
    val paper2Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "xfmr_p2_q01", "ee_05_machines",
            "An auto-transformer differs from a conventional two-winding transformer because it has:",
            "Two electrically isolated windings",
            "A single common winding with part of the power transferred conductively",
            "No magnetic core",
            "Only DC excitation capability", 1,
            "Single common winding; part of power transfers conductively, saving copper."
        ),
        topicMcq(
            "xfmr_p2_q02", "ee_05_machines",
            "The saving in copper of an auto-transformer over a two-winding transformer is maximum when the transformation ratio K is:",
            "Very small (close to 0)", "Very large (K >> 1)", "Close to unity (K ≈ 1)", "Equal to 0.5", 2,
            "Copper saving factor equals K (for K ≤ 1), which is maximum when K ≈ 1."
        ),
        topicMcq(
            "xfmr_p2_q03", "ee_05_machines",
            "The major disadvantage of an auto-transformer compared to a two-winding transformer is:",
            "Higher core loss",
            "Lack of electrical isolation between primary and secondary",
            "Higher copper requirement",
            "Inability to work on AC", 1,
            "No electrical isolation between HV and LV sides poses safety risks on high ratios."
        ),
        topicMcq(
            "xfmr_p2_q04", "ee_05_machines",
            "A 3-phase transformer connection commonly used at distribution substations to provide a 3-phase, 4-wire supply for domestic consumers is:",
            "Y–Y", "Δ–Δ", "Δ–Y", "Open-delta", 2,
            "Δ–Y provides a neutral on the secondary side for 3-phase, 4-wire domestic loads."
        ),
        topicMcq(
            "xfmr_p2_q05", "ee_05_machines",
            "Which 3-phase transformer connection is typically used at the receiving end of a high-voltage transmission substation (step-down) with neutral available on the HV side?",
            "Y–Δ", "Δ–Y", "Open-delta", "Scott-T", 0,
            "Y–Δ is standard for HV step-down substations with HV neutral available for grounding."
        ),
        topicMcq(
            "xfmr_p2_q06", "ee_05_machines",
            "If one transformer in a 3-unit Δ–Δ bank fails and is removed, the remaining two units run in open-delta (V–V) and supply what percentage of the original 3-unit bank’s kVA capacity?",
            "50.0%", "57.7%", "66.7%", "86.6%", 1,
            "Open-delta bank capacity is 1 / √3 ≈ 57.7% of the original 3-unit Δ–Δ bank."
        ),
        topicMcq(
            "xfmr_p2_q07", "ee_05_machines",
            "Two transformers connected in open-delta (V–V) have a combined nameplate rating of 200 kVA (100 kVA each). What maximum 3-phase load can they supply?",
            "100 kVA", "115.4 kVA", "173.2 kVA", "200 kVA", 2,
            "(√3 / 2) × 200 kVA ≈ 0.866 × 200 = 173.2 kVA maximum 3-phase load."
        ),
        topicMcq(
            "xfmr_p2_q08", "ee_05_machines",
            "The Scott-T connection is used to convert:",
            "AC to DC", "3-phase to 2-phase (or vice versa)", "50 Hz to 60 Hz", "Single-phase to three-phase", 1,
            "Scott-T converts 3-phase supply to 2-phase (or vice versa) using two transformers."
        ),
        topicMcq(
            "xfmr_p2_q09", "ee_05_machines",
            "In a Scott-T transformer connection, the two single-phase units are called:",
            "Primary and Secondary", "Main and Teaser", "Series and Shunt", "Step-up and Step-down", 1,
            "Scott-T uses a center-tapped Main transformer and an 86.6%-tapped Teaser transformer."
        ),
        topicMcq(
            "xfmr_p2_q10", "ee_05_machines",
            "Which condition is NOT strictly mandatory to prevent dangerous circulating currents during parallel operation, though desirable for proportional load sharing?",
            "Same polarity",
            "Same phase sequence",
            "Same per-unit impedance and X/R ratio",
            "Same frequency", 2,
            "Per-unit impedance & X/R ratio are desirable for load sharing, not mandatory to avoid faults."
        ),
        topicMcq(
            "xfmr_p2_q11", "ee_05_machines",
            "What happens when two single-phase transformers with unequal voltage ratios are connected in parallel?",
            "Zero current flows at no load",
            "Circulating current flows even at no load, reducing available load capacity",
            "Core loss becomes zero",
            "Only the smaller unit carries load", 1,
            "Voltage difference drives circulating current even at no load, wasting capacity."
        ),
        topicMcq(
            "xfmr_p2_q12", "ee_05_machines",
            "Connecting two transformers in parallel with opposite polarity results in:",
            "Improved power factor", "A dead short circuit", "Halved copper losses", "Normal load sharing", 1,
            "Opposite polarity adds voltages around the loop, creating a dead short circuit."
        ),
        topicMcq(
            "xfmr_p2_q13", "ee_05_machines",
            "If two transformers in parallel have equal kVA ratings but different per-unit impedances, the transformer with the smaller per-unit impedance will:",
            "Carry a larger share of the load",
            "Carry a smaller share of the load",
            "Carry zero load",
            "Operate at leading power factor", 0,
            "Load sharing is inversely proportional to per-unit impedance (smaller Z takes more load)."
        ),
        topicMcq(
            "xfmr_p2_q14", "ee_05_machines",
            "All-day efficiency of a transformer is defined as the ratio of:",
            "Full-load output kW to input kW",
            "Total kWh output in 24 hours to total kWh input in 24 hours",
            "Core loss to copper loss",
            "Apparent power output to rated kVA", 1,
            "All-day efficiency = 24-hour kWh output / 24-hour kWh input."
        ),
        topicMcq(
            "xfmr_p2_q15", "ee_05_machines",
            "All-day efficiency is especially important for distribution transformers because:",
            "Their copper loss stays constant for 24 hours",
            "Their core loss remains active continuously for 24 hours even at light/no load",
            "They never operate on AC",
            "They have no windings", 1,
            "Distribution units stay energized 24/7, so core loss runs continuously even at light load."
        ),
        topicMcq(
            "xfmr_p2_q16", "ee_05_machines",
            "Distribution transformers are generally designed to have maximum efficiency around:",
            "10%–20% of full load", "50%–70% of full load", "100% of full load", "125% overload", 1,
            "Lower core loss puts max efficiency around 50%–70% load for daily energy savings."
        ),
        topicMcq(
            "xfmr_p2_q17", "ee_05_machines",
            "Sumpner’s (back-to-back) test on transformers requires:",
            "One transformer only",
            "Two identical transformers",
            "Three identical transformers",
            "A DC motor coupled to the core", 1,
            "Sumpner’s test needs two identical transformers connected back-to-back."
        ),
        topicMcq(
            "xfmr_p2_q18", "ee_05_machines",
            "What is the primary advantage of Sumpner’s (back-to-back) test?",
            "It measures only winding DC resistance",
            "Full-load heat-run and efficiency testing while drawing only total losses from the mains",
            "It eliminates the need for wattmeters",
            "It tests transformers without any voltage source", 1,
            "Opposing secondaries allow full-load heat run while drawing only total losses from mains."
        ),
        topicMcq(
            "xfmr_p2_q19", "ee_05_machines",
            "In transformer cooling designations, the code ONAN stands for:",
            "Oil Natural, Air Natural", "Oil Neutral, Air Neutral", "Oil Natural, Air Forced", "Oil Directed, Air Natural", 0,
            "Read left to right: ON = Oil Natural, AN = Air Natural."
        ),
        topicMcq(
            "xfmr_p2_q20", "ee_05_machines",
            "Which cooling code represents Oil Natural, Air Forced (fans mounted on radiators)?",
            "ONAN", "ONAF", "OFAF", "ODAF", 1,
            "ON = Oil Natural, AF = Air Forced (cooling fans on radiators)."
        ),
        topicMcq(
            "xfmr_p2_q21", "ee_05_machines",
            "In OFAF cooling, both the transformer oil and the cooling air are circulated by:",
            "Natural convection only", "Forced circulation (pumps and fans)", "Water sprays", "Refrigerant gas", 1,
            "OF = Oil Forced (pumps), AF = Air Forced (fans)."
        ),
        topicMcq(
            "xfmr_p2_q22", "ee_05_machines",
            "Tap changers are installed on the HV winding of a transformer primarily because:",
            "HV current is smaller (less arcing/smaller contacts) and it has more turns for finer voltage steps",
            "HV winding has no insulation requirement",
            "LV winding cannot carry alternating flux",
            "It reduces frequency variations", 0,
            "Lower HV current means less arcing/smaller contacts; more turns give finer voltage steps."
        ),
        topicMcq(
            "xfmr_p2_q23", "ee_05_machines",
            "Which type of tap changer allows voltage adjustment while the transformer stays energized and supplying load?",
            "Off-circuit tap changer", "On-load tap changer (OLTC)", "Breather tap", "Static fuse tap", 1,
            "OLTC changes taps under load; off-circuit tap changers require de-energizing first."
        ),
        topicMcq(
            "xfmr_p2_q24", "ee_05_machines",
            "Silica gel used inside a transformer breather changes color when it absorbs moisture from:",
            "Blue to pink", "Pink to black", "Red to green", "White to blue", 0,
            "Dry silica gel is blue and turns pink as it absorbs moisture from incoming air."
        ),
        topicMcq(
            "xfmr_p2_q25", "ee_05_machines",
            "The main purpose of the conservator tank on an oil-immersed transformer is to:",
            "Increase the turns ratio automatically",
            "Accommodate oil expansion and contraction with temperature changes",
            "Step down the secondary current",
            "Reduce eddy-current loss in the core", 1,
            "Conservator gives room for thermal expansion/contraction of transformer oil."
        ),
        topicMcq(
            "xfmr_p2_q26", "ee_05_machines",
            "In a transformer, the humming noise produced during normal operation is mainly due to:",
            "Magnetostriction of the core laminations",
            "Friction in bearings",
            "Oil boiling at normal load",
            "Sparking at the tap changer", 0,
            "Periodic expansion/contraction of laminations under AC flux (magnetostriction) causes hum."
        ),
        topicMcq(
            "xfmr_p2_q27", "ee_05_machines",
            "Where is the Buchholz relay physically mounted?",
            "Inside the secondary terminal box",
            "In the connecting pipe between the main tank and the conservator tank",
            "Directly on the HV bushing tip",
            "Inside the breather cylinder", 1,
            "Mounted in the inclined pipe between the main oil tank and conservator tank."
        ),
        topicMcq(
            "xfmr_p2_q28", "ee_05_machines",
            "A 1-phase transformer has a transformation ratio K = 0.8 used as an auto-transformer. The approximate percentage of copper saved compared to a 2-winding transformer is:",
            "20%", "50%", "80%", "95%", 2,
            "Copper saved ≈ K × 100% = 0.8 × 100% = 80%."
        ),
        topicMcq(
            "xfmr_p2_q29", "ee_05_machines",
            "Which of the following is a dry-type or oil-directed cooling code commonly used on very large power transformers?",
            "ODAF", "ONAN", "AN", "OFWF", 0,
            "ODAF (Oil Directed, Air Forced) directs forced oil through winding ducts on large units."
        ),
        topicMcq(
            "xfmr_p2_q30", "ee_05_machines",
            "The primary function of transformer oil inside an oil-immersed power transformer is:",
            "Insulation only", "Cooling only", "Both insulation and cooling", "Increasing magnetic permeability", 2,
            "Transformer oil provides both electrical insulation and heat dissipation (cooling)."
        )
    )
}
