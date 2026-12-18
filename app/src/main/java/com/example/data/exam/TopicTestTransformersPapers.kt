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

    val paper1Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "xfmr_p1_q01", "ee_05_machines",
            "The RMS value of EMF induced per turn in a 50 Hz transformer with maximum core flux Φ_m = 0.02 Wb is:",
            "2.22 V", "4.44 V", "8.88 V", "1.11 V", 1,
            "E_turn = 4.44 × f × Φ_m = 4.44 × 50 × 0.02 = 4.44 V."
        ),
        topicMcq(
            "xfmr_p1_q02", "ee_05_machines",
            "In a transformer, electrical energy is transferred from primary to secondary without change in:",
            "Voltage", "Current", "Frequency", "Impedance", 2,
            "A transformer is a constant-frequency static device transferring power via mutual induction."
        ),
        topicMcq(
            "xfmr_p1_q03", "ee_05_machines",
            "Why is CRGO silicon steel used for transformer cores?",
            "To reduce copper loss", "To reduce hysteresis and eddy current losses", "To increase leakage reactance", "To reduce winding resistance", 1,
            "Silicon increases resistivity (lowering eddy current loss) and grain orientation lowers hysteresis loss."
        ),
        topicMcq(
            "xfmr_p1_q04", "ee_05_machines",
            "Typical lamination thickness of a 50 Hz CRGO silicon steel transformer core is:",
            "0.23 mm to 0.35 mm", "2.0 mm to 3.5 mm", "5.0 mm to 8.0 mm", "0.001 mm", 0,
            "50 Hz power/distribution transformer laminations are 0.23–0.35 mm thick to limit eddy currents."
        ),
        topicMcq(
            "xfmr_p1_q05", "ee_05_machines",
            "In a core-type transformer, why is the LV winding placed closer to the iron core than the HV winding?",
            "To increase leakage flux", "To reduce insulation requirement between core and winding", "To improve cooling of HV winding only", "To increase core loss", 1,
            "LV winding requires much less insulation against the earthed core; HV winding sits outside over LV."
        ),
        topicMcq(
            "xfmr_p1_q06", "ee_05_machines",
            "The open-circuit (no-load) test on a single-phase transformer is usually performed on the:",
            "HV side with LV open", "LV side with HV open", "HV side with LV shorted", "LV side with HV shorted", 1,
            "OC test applies rated voltage to the LV side (safe, available in lab) with HV kept open to measure core loss."
        ),
        topicMcq(
            "xfmr_p1_q07", "ee_05_machines",
            "The short-circuit test on a transformer directly determines:",
            "Core loss and magnetizing branch parameters", "Full-load copper loss and equivalent impedance", "Dielectric strength of oil", "All-day efficiency", 1,
            "SC test is done at rated current on the HV side (LV shorted) and measures I²R copper loss and Z_eq."
        ),
        topicMcq(
            "xfmr_p1_q08", "ee_05_machines",
            "A transformer has iron loss of 400 W and full-load copper loss of 1600 W. At what fraction of full load does maximum efficiency occur?",
            "0.25", "0.50", "0.75", "1.00", 1,
            "Load fraction x = √(P_i / P_cu_fl) = √(400 / 1600) = √0.25 = 0.50 (50% load)."
        ),
        topicMcq(
            "xfmr_p1_q09", "ee_05_machines",
            "Zero voltage regulation of a transformer can occur only when the load power factor is:",
            "Unity", "Zero lagging", "Leading", "Lagging 0.8", 2,
            "Zero voltage regulation requires R_eq cosφ − X_eq sinφ = 0, possible only at a leading power factor."
        ),
        topicMcq(
            "xfmr_p1_q10", "ee_05_machines",
            "Condition for maximum voltage regulation (worst drop) at a lagging load is:",
            "tan φ = R_eq / X_eq", "tan φ = X_eq / R_eq", "cos φ = 1", "sin φ = 0", 1,
            "Voltage regulation dV/dφ = 0 gives tan φ = X_eq / R_eq (lagging)."
        ),
        topicMcq(
            "xfmr_p1_q11", "ee_05_machines",
            "All-day efficiency of a distribution transformer is defined over 24 hours as the ratio of:",
            "Output kW / Input kW", "Output kWh / Input kWh", "Iron loss / Copper loss", "Full-load kVA / Peak kVA", 1,
            "Distribution transformers stay energized 24 hours under varying loads, so all-day efficiency uses energy (kWh)."
        ),
        topicMcq(
            "xfmr_p1_q12", "ee_05_machines",
            "A 200/100 V autotransformer delivers 10 kVA to a load. How much kVA is transferred by conduction directly?",
            "2.5 kVA", "5.0 kVA", "7.5 kVA", "10.0 kVA", 1,
            "Here K = V_2 / V_1 = 100/200 = 0.5. Conducted power = K × S = 0.5 × 10 = 5.0 kVA."
        ),
        topicMcq(
            "xfmr_p1_q13", "ee_05_machines",
            "Compared to a two-winding transformer of the same kVA rating and voltage ratio K = 0.8, the copper saved in an autotransformer is:",
            "20%", "50%", "64%", "80%", 3,
            "Weight of copper saved = K × (two-winding copper) = 0.8 = 80%."
        ),
        topicMcq(
            "xfmr_p1_q14", "ee_05_machines",
            "In a Buchholz relay protecting an oil-immersed transformer, the upper float operates on:",
            "Severe short circuit inside the tank", "Slow accumulation of gas due to minor incipient faults", "External line-to-line fault", "Over-frequency", 1,
            "Minor slow faults release gas bubbles that accumulate at the top, tilting the upper mercury float to sound an alarm."
        ),
        topicMcq(
            "xfmr_p1_q15", "ee_05_machines",
            "Healthy (dry) silica gel used in a transformer breather is typically:",
            "Pink", "Deep blue (turns pink/white when moist)", "Black", "Bright red", 1,
            "Cobalt-chloride indicator silica gel is blue when dry and turns pink/pale as it absorbs moisture."
        ),
        topicMcq(
            "xfmr_p1_q16", "ee_05_machines",
            "The conservator tank mounted above the main transformer tank serves primarily to:",
            "House the tap changer", "Allow expansion and contraction of oil while minimizing oil surface contact with air", "Act as a lightning arrester", "Increase magnetic coupling", 1,
            "The conservator accommodates thermal oil expansion/contraction and limits oxidation/moisture entry."
        ),
        topicMcq(
            "xfmr_p1_q17", "ee_05_machines",
            "Under the Dyn11 vector group (IS:2026), the LV line voltage relative to HV line voltage:",
            "Lags by 30°", "Leads by 30°", "Is in phase (0°)", "Is 180° out of phase", 1,
            "11 o'clock relative to 12 o'clock is +30°, meaning LV leads HV by 30°."
        ),
        topicMcq(
            "xfmr_p1_q18", "ee_05_machines",
            "If one unit of a closed Δ-Δ bank fails, the remaining two transformers run in Open Delta (V-V) at what percentage of the closed-delta kVA rating?",
            "86.6%", "66.7%", "57.7%", "50.0%", 2,
            "Open delta capacity = √3 S_t, closed delta = 3 S_t → ratio = √3 / 3 = 1/√3 = 57.7%."
        ),
        topicMcq(
            "xfmr_p1_q19", "ee_05_machines",
            "In a Scott-connected transformer converting 3-phase to 2-phase, the number of turns on the teaser primary is:",
            "0.577 times main primary turns", "0.866 times main primary turns", "1.414 times main primary turns", "Equal to main primary turns", 1,
            "Teaser voltage = (√3/2) V_L = 0.866 V_L, so teaser turns = 0.866 × N_main for equal flux."
        ),
        topicMcq(
            "xfmr_p1_q20", "ee_05_machines",
            "Which condition is ESSENTIAL (not merely desirable) for parallel operation of two 3-phase transformers?",
            "Equal kVA ratings", "Same polarity, voltage ratio, phase sequence, and vector group", "Equal percentage impedance", "Equal X/R ratio", 1,
            "Different polarities, phase sequence, or vector groups create dead short-circuits or heavy circulating currents."
        ),
        topicMcq(
            "xfmr_p1_q21", "ee_05_machines",
            "If two transformers of equal kVA rating have different per-unit impedances (z_A < z_B), when paralleled they share load such that:",
            "Both carry exact half load", "Transformer A (lower p.u. impedance) carries a larger share", "Transformer B (higher p.u. impedance) carries a larger share", "Circulating current becomes infinite", 1,
            "Load sharing is inversely proportional to per-unit impedance; lower impedance draws more load."
        ),
        topicMcq(
            "xfmr_p1_q22", "ee_05_machines",
            "In the cooling code ONAF for a power transformer, what does the third letter 'A' stand for?",
            "Amorphous core", "Air (external cooling medium)", "Aluminium winding", "Auxiliary tank", 1,
            "ONAF = Oil Natural, Air Forced (external cooling medium is Air blown by fans over radiators)."
        ),
        topicMcq(
            "xfmr_p1_q23", "ee_05_machines",
            "A 100 kVA, 11000/400 V, 50 Hz transformer has primary winding resistance 2 Ω. Referred to the secondary side (LV), this resistance becomes:",
            "2 × (11000/400)² Ω", "2 × (400/11000)² Ω", "2 × (400/11000) Ω", "2 / (400/11000) Ω", 1,
            "R'_1 = R_1 × (V_2 / V_1)² = 2 × (400 / 11000)² Ω."
        ),
        topicMcq(
            "xfmr_p1_q24", "ee_05_machines",
            "The primary purpose of a delta-connected tertiary winding in a Star-Star (Y-Y) transformer is to:",
            "Step up the line voltage by √3", "Provide a circulating path for 3rd harmonic currents and stabilize neutral", "Eliminate eddy current loss", "Replace the Buchholz relay", 1,
            "A closed delta tertiary traps triple-frequency magnetizing harmonics and prevents neutral floating."
        ),
        topicMcq(
            "xfmr_p1_q25", "ee_05_machines",
            "Why is transformer rating specified in kVA rather than kW?",
            "Power factor is always zero", "Core loss depends on voltage and copper loss depends on current, independent of load p.f.", "It avoids reactance drop", "Transformers operate only at DC", 1,
            "Heating limits depend on V (iron loss) and I (copper loss), so total apparent power kVA dictates rating."
        ),
        topicMcq(
            "xfmr_p1_q26", "ee_05_machines",
            "If supply voltage and frequency to a transformer are BOTH doubled while keeping flux density roughly constant:",
            "Core loss drops to half", "Hysteresis loss doubles and eddy current loss increases 4 times", "Both losses remain constant", "Copper loss becomes 4 times", 1,
            "With B_m constant (since V/f constant), P_h ∝ f (2×) and P_e ∝ f² (4×)."
        ),
        topicMcq(
            "xfmr_p1_q27", "ee_05_machines",
            "Which winding configuration is used to create an artificial neutral for earthing a 3-phase delta system?",
            "Open delta", "Zig-zag (interconnected star)", "T-T (Scott)", "V-V", 1,
            "A zig-zag earthing transformer offers high impedance to positive/negative sequences and very low impedance to zero-sequence fault currents."
        ),
        topicMcq(
            "xfmr_p1_q28", "ee_05_machines",
            "What happens if a 50 Hz transformer is mistakenly connected to a rated-voltage DC supply?",
            "High secondary DC voltage is induced", "No back EMF is induced and primary winding draws huge current and burns out", "Core saturates safely at zero current", "Efficiency reaches 100%", 1,
            "With DC (f = 0), dΦ/dt = 0 so inductive reactance X_L = 0 and no opposing EMF builds up; current is limited only by tiny R_1."
        ),
        topicMcq(
            "xfmr_p1_q29", "ee_05_machines",
            "In a three-phase 400 V / 11 kV transformer, if full-load primary current is I_L, which test verifies polarity and vector group before paralleling?",
            "Sumpner's test", "Phasing out test", "Hopkinson's test", "Brake test", 1,
            "Phasing out test checks matching phase terminals, sequence, and vector group displacement prior to paralleling."
        ),
        topicMcq(
            "xfmr_p1_q30", "ee_05_machines",
            "Compared to CRGO silicon steel, an amorphous-core distribution transformer reduces no-load (core) loss by roughly:",
            "5–10%", "15–20%", "60–70%", "99%", 2,
            "Metallic glass (amorphous ribbon ~0.025 mm) cuts core losses by ~60–70%, ideal for 24/7 lightly loaded distribution units."
        )
    )

    val paper2Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "xfmr_p2_q01", "ee_05_machines",
            "If the number of primary turns N_1 = 400, secondary turns N_2 = 100, and primary voltage V_1 = 2000 V, the secondary voltage V_2 is:",
            "8000 V", "500 V", "250 V", "1000 V", 1,
            "V_2 = V_1 × (N_2 / N_1) = 2000 × (100 / 400) = 500 V."
        ),
        topicMcq(
            "xfmr_p2_q02", "ee_05_machines",
            "The no-load current I_0 of a practical transformer typically lags the applied voltage by an angle of:",
            "0°", "15° to 30°", "75° to 85°", "180°", 2,
            "No-load current is mostly reactive magnetizing component I_m plus a small core-loss component I_w, lagging by 75°–85°."
        ),
        topicMcq(
            "xfmr_p2_q03", "ee_05_machines",
            "The minimum dielectric strength of fresh transformer mineral oil over a 2.5 mm standard test gap (IS:335) is around:",
            "3 kV", "10 kV", "30 kV (or higher)", "132 kV", 2,
            "Clean dry transformer oil typically withstands >= 30 kV across a 2.5 mm standard sphere/mushroom gap."
        ),
        topicMcq(
            "xfmr_p2_q04", "ee_05_machines",
            "A 50 kVA transformer has iron loss = 500 W and full-load copper loss = 800 W. Its copper loss at half load (0.5 p.u.) is:",
            "400 W", "200 W", "100 W", "800 W", 1,
            "Copper loss varies as square of load fraction: P_cu(0.5) = (0.5)² × 800 = 0.25 × 800 = 200 W."
        ),
        topicMcq(
            "xfmr_p2_q05", "ee_05_machines",
            "In a 100 kVA, 50 Hz transformer, iron loss is 1 kW and full-load copper loss is 1 kW. What is the maximum efficiency at 0.8 power factor lagging?",
            "96.5%", "97.56%", "98.0%", "99.0%", 1,
            "Max eff occurs at full load (P_i = P_cu = 1 kW → total loss = 2 kW). Output = 100 × 0.8 = 80 kW. η = 80 / (80 + 2) = 80/82 = 97.56%."
        ),
        topicMcq(
            "xfmr_p2_q06", "ee_05_machines",
            "Sumpner's (back-to-back) test on two identical transformers gives:",
            "No-load loss only", "Short-circuit impedance only", "Both core loss, copper loss, and full-load temperature rise simultaneously", "Polarity check only", 2,
            "Sumpner's regenerative test excites the cores at rated voltage and circulates rated current using very low supply power."
        ),
        topicMcq(
            "xfmr_p2_q07", "ee_05_machines",
            "Where is an On-Load Tap Changer (OLTC) normally connected on a power transformer?",
            "On the LV winding because current is higher", "On the HV winding because current is lower and turns are more", "Inside the Buchholz relay", "Across the silica gel breather", 1,
            "HV side carries smaller current (easier switching/arc quenching) and has finer turn steps for tapping."
        ),
        topicMcq(
            "xfmr_p2_q08", "ee_05_machines",
            "The main purpose of the explosion vent (or pressure relief device) on a large oil-filled transformer is to:",
            "Cool the core during summer", "Release sudden dangerous internal gas/oil pressure during a severe fault", "Filter carbon particles from oil", "Measure winding temperature", 1,
            "If a heavy internal arc vaporizes oil rapidly, the vent/PRD ruptures safely to prevent tank explosion."
        ),
        topicMcq(
            "xfmr_p2_q09", "ee_05_machines",
            "Which transformer winding arrangement is most common on the HV side of large power transformers (>33 kV) for high mechanical strength?",
            "Foil winding", "Disc / continuous disc winding", "Single-layer helical winding", "Concentric spiral", 1,
            "Disc and continuous-disc windings withstand high voltages and radial/axial short-circuit forces."
        ),
        topicMcq(
            "xfmr_p2_q10", "ee_05_machines",
            "What is the phase displacement between primary and secondary line voltages for a Yy0 or Dd0 connection?",
            "0°", "30°", "60°", "180°", 0,
            "Clock numeral '0' (Group I) indicates 0° phase displacement between HV and LV line voltages."
        ),
        topicMcq(
            "xfmr_p2_q11", "ee_05_machines",
            "Can a Yd1 transformer (Group III) be directly paralleled with a Dy11 transformer (Group IV) without changing connections?",
            "Yes, both have 30° shift", "No, because Yd1 lags by 30° while Dy11 leads by 30° (60° difference unless phase leads are interchanged)", "Yes, if kVA ratings are equal", "Only at no-load", 1,
            "Yd1 (-30°) and Dy11 (+30°) differ by 60° directly; they can be paralleled only by swapping two external phase leads on one unit."
        ),
        topicMcq(
            "xfmr_p2_q12", "ee_05_machines",
            "For an Open Delta (V-V) bank of two identical transformers each rated S_t, what is the utilisation factor of the two units?",
            "0.577", "0.707", "0.866", "1.000", 2,
            "Total V-V output = √3 S_t; total installed capacity of two units = 2 S_t → utilisation = √3 / 2 = 0.866 (86.6%)."
        ),
        topicMcq(
            "xfmr_p2_q13", "ee_05_machines",
            "Which transformer is specifically designed for maximum efficiency around 50% of full load and low iron loss?",
            "Power transformer", "Distribution transformer", "Current transformer", "Autotransformer", 1,
            "Distribution transformers run 24/7 with low average load factor, so core loss is minimized to peak η near 50%."
        ),
        topicMcq(
            "xfmr_p2_q14", "ee_05_machines",
            "What is the major disadvantage of an autotransformer compared to a two-winding transformer?",
            "Higher copper weight", "Poor voltage regulation", "Lack of electrical isolation between HV and LV circuits", "Higher magnetizing current", 2,
            "Primary and secondary share a common winding; an open-circuit in the common winding exposes the LV load to HV."
        ),
        topicMcq(
            "xfmr_p2_q15", "ee_05_machines",
            "In a 1-phase transformer, magnetizing current is rich in which harmonic due to core B-H non-linearity?",
            "2nd harmonic", "3rd harmonic", "4th harmonic", "6th harmonic", 1,
            "Symmetrical saturation of iron produces odd harmonics, predominantly the 3rd harmonic."
        ),
        topicMcq(
            "xfmr_p2_q16", "ee_05_machines",
            "A 50 Hz transformer is operated at 60 Hz with the same primary applied voltage. What happens to maximum flux Φ_m?",
            "Increases by 20%", "Decreases (becomes 5/6 of original)", "Remains unchanged", "Doubles", 1,
            "Φ_m ∝ V / f. Since V is fixed and f rises from 50 to 60 Hz, Φ_m drops to 50/60 = 5/6."
        ),
        topicMcq(
            "xfmr_p2_q17", "ee_05_machines",
            "The primary purpose of a Buchholz relay is to protect against:",
            "External busbar faults", "Internal oil/winding incipient and major faults inside the transformer tank", "Lightning surges on overhead lines", "Overload in secondary feeder cables", 1,
            "Gas-actuated Buchholz relay detects internal tank faults (insulation breakdown, turn-to-turn shorts, oil drop)."
        ),
        topicMcq(
            "xfmr_p2_q18", "ee_05_machines",
            "If two transformers A (400 kVA, 4% impedance) and B (400 kVA, 6% impedance) operate in parallel sharing a 500 kVA load, transformer A carries:",
            "200 kVA", "250 kVA", "300 kVA", "400 kVA", 2,
            "Equal ratings → S_A = 500 × (6 / (4 + 6)) = 500 × 0.6 = 300 kVA."
        ),
        topicMcq(
            "xfmr_p2_q19", "ee_05_machines",
            "Mitred (45°) and step-lap joints between transformer core limbs and yokes are used to:",
            "Save copper", "Reduce core reluctance and noise at joints", "Increase eddy current loss", "Support bushings", 1,
            "45° mitred step-lap joints guide flux smoothly around corners, cutting magnetizing current and core loss."
        ),
        topicMcq(
            "xfmr_p2_q20", "ee_05_machines",
            "According to IS:1180 (Part I), standard distribution transformers up to 2500 kVA commonly use which vector group?",
            "Yy0", "Dd0", "Dyn11", "Yz1", 2,
            "Dyn11 provides a 3-phase 4-wire LV neutral (240/415 V), blocks 3rd harmonics via delta HV, and handles unbalanced loads."
        ),
        topicMcq(
            "xfmr_p2_q21", "ee_05_machines",
            "For a 5-limb 3-phase core-type transformer, why are the two outer limbs added?",
            "To carry LV windings", "To reduce tank height and provide a return path for zero-sequence flux", "To eliminate bushings", "To store silica gel", 1,
            "Outer limbs reduce yoke height for rail transport of large EHV transformers and offer a return path for 3rd harmonic / zero-sequence flux."
        ),
        topicMcq(
            "xfmr_p2_q22", "ee_05_machines",
            "If an ideal transformer has turns ratio N_1 : N_2 = 10 : 1 and a secondary load resistor R_L = 5 Ω is connected, the reflected resistance seen from primary is:",
            "0.05 Ω", "50 Ω", "500 Ω", "5000 Ω", 2,
            "R'_L = R_L × (N_1 / N_2)² = 5 × 10² = 500 Ω."
        ),
        topicMcq(
            "xfmr_p2_q23", "ee_05_machines",
            "At the instant of switching on a transformer onto an AC supply, magnetizing inrush current can be large if switching occurs at:",
            "Voltage peak", "Voltage zero-crossing (especially with residual flux)", "Zero power factor", "No-load disconnection", 1,
            "Switching at V = 0 requires peak flux Φ = Φ_r + 2Φ_m, driving core deep into saturation and causing huge inrush."
        ),
        topicMcq(
            "xfmr_p2_q24", "ee_05_machines",
            "A 100/200 V step-up autotransformer is rated 20 kVA. What is the power transferred inductively by transformer action?",
            "5 kVA", "10 kVA", "15 kVA", "20 kVA", 1,
            "Here V_H = 200 V, V_L = 100 V → K_stepdown = 100/200 = 0.5. Inductive power = (1 − 0.5) × 20 = 10 kVA."
        ),
        topicMcq(
            "xfmr_p2_q25", "ee_05_machines",
            "A potential transformer (PT) secondary must NEVER be:",
            "Open-circuited", "Short-circuited", "Earthed at one terminal", "Connected to a voltmeter", 1,
            "Unlike a CT, a PT has negligible primary series impedance; shorting its secondary causes excessive fault current."
        ),
        topicMcq(
            "xfmr_p2_q26", "ee_05_machines",
            "When a load is connected to a transformer secondary, why does the main core flux remain nearly constant from no-load to full-load?",
            "Secondary current produces core loss", "Primary draws extra load component current I'_2 whose MMF balances I_2", "Eddy currents clamp the flux", "Frequency rises with load", 1,
            "Primary load current I'_2 creates counter-MMF equal and opposite to N_2 I_2, keeping resultant core MMF and Φ constant."
        ),
        topicMcq(
            "xfmr_p2_q27", "ee_05_machines",
            "In a 3-phase Y-d step-down transformer with per-phase turns ratio N_1 / N_2 = a, the line-to-line voltage ratio V_L1 / V_L2 is:",
            "a", "√3 a", "a / √3", "3 a", 1,
            "Primary V_L1 = √3 V_ph1; secondary V_L2 = V_ph2. Thus V_L1 / V_L2 = √3 (V_ph1/V_ph2) = √3 a."
        ),
        topicMcq(
            "xfmr_p2_q28", "ee_05_machines",
            "Every 6–8 °C rise in transformer winding hot-spot temperature above the rated continuous limit roughly:",
            "Doubles insulation life", "Halves insulation life (Montsinger's rule)", "Reduces copper loss by 50%", "Triples dielectric strength", 1,
            "By Montsinger's thermal aging law, every 6–8 °C temperature rise above rated halves transformer insulation life."
        ),
        topicMcq(
            "xfmr_p2_q29", "ee_05_machines",
            "Which component is absent in a hermetically sealed, corrugated-tank distribution transformer?",
            "HV bushings", "Conservator tank and breather", "Magnetic core", "LV winding", 1,
            "Hermetically sealed transformers flex with corrugated tank walls and omit the external conservator and breather."
        ),
        topicMcq(
            "xfmr_p2_q30", "ee_05_machines",
            "During short-circuit test on a transformer, core losses are negligible because:",
            "Frequency is reduced to zero", "Applied voltage is only 5–10% of rated voltage, so core flux is tiny", "Silicon steel loses hysteresis when shorted", "Power factor is unity", 1,
            "Core loss P_i ∝ B_m² ∝ V². At ~5–10% applied voltage during SC test, iron loss is < 1% of rated."
        )
    )
}
