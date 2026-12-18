package com.example.data.exam

import com.example.data.model.PracticeQuestion

internal object TopicTestCircuitsPapers {

    val paper1Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "ckt_p1_q01", "ee_01_basic_ee",
            "Kirchhoff's Current Law (KCL) is based on the fundamental law of conservation of:",
            "Energy", "Momentum", "Electric charge", "Magnetic flux", 2,
            "KCL (ΣI = 0 at a node) reflects conservation of charge; KVL (ΣV = 0 in a loop) reflects conservation of energy."
        ),
        topicMcq(
            "ckt_p1_q02", "ee_01_basic_ee",
            "Three resistors of 6 Ω each are connected in a DELTA (Δ). The equivalent resistance per phase of the equivalent STAR (Y) is:",
            "2 Ω", "3 Ω", "6 Ω", "18 Ω", 0,
            "For equal resistors, R_Y = R_Δ / 3 = 6 / 3 = 2 Ω."
        ),
        topicMcq(
            "ckt_p1_q03", "ee_01_basic_ee",
            "While finding Thevenin's equivalent resistance (R_th) across load terminals of a linear DC network with independent sources:",
            "Open all voltage sources and short all current sources", "Short all ideal voltage sources and open all ideal current sources", "Double all source magnitudes", "Keep all sources active", 1,
            "Zeroing independent sources means V → 0 (short circuit) and I → 0 (open circuit)."
        ),
        topicMcq(
            "ckt_p1_q04", "ee_01_basic_ee",
            "Under Maximum Power Transfer Theorem for a DC network (V_th = 24 V, R_th = 6 Ω), what is the maximum power delivered to a variable R_L?",
            "12 W", "24 W", "48 W", "96 W", 1,
            "P_max happens at R_L = R_th = 6 Ω: P_max = V_th² / (4 R_th) = 24² / (4 × 6) = 576 / 24 = 24 W."
        ),
        topicMcq(
            "ckt_p1_q05", "ee_01_basic_ee",
            "At the condition of maximum power transfer to a matched resistive load (R_L = R_th), the efficiency of power transfer from the Thevenin source is:",
            "25%", "50%", "75%", "100%", 1,
            "Half the power is dissipated in internal R_th and half in R_L → efficiency = 50%."
        ),
        topicMcq(
            "ckt_p1_q06", "ee_01_basic_ee",
            "Superposition theorem is NOT applicable for calculating:",
            "Branch currents in a linear circuit", "Node voltages in a linear circuit", "Electrical power (I²R) directly by summing component powers", "Voltage across an inductor in linear AC circuit", 2,
            "Power is nonlinear (∝ I² or V²), so Superposition applies only to linear responses (voltage & current), not power."
        ),
        topicMcq(
            "ckt_p1_q07", "ee_01_basic_ee",
            "What is the time constant (τ) of a series RC circuit with R = 10 kΩ and C = 50 μF?",
            "0.05 s", "0.5 s", "5.0 s", "50 ms", 1,
            "τ = R × C = 10,000 × 50 × 10⁻⁶ = 0.5 s."
        ),
        topicMcq(
            "ckt_p1_q08", "ee_01_basic_ee",
            "In a DC-excited series RL circuit, after 1 time constant (t = L/R), the current reaches what percentage of its final steady-state value (V/R)?",
            "36.8%", "50.0%", "63.2%", "99.3%", 2,
            "i(t) = I_max (1 − e^(-t/τ)); at t = τ, 1 − e⁻¹ = 1 − 0.368 = 0.632 = 63.2%."
        ),
        topicMcq(
            "ckt_p1_q09", "ee_01_basic_ee",
            "An inductor opposes any sudden change in ______, whereas a capacitor opposes any sudden change in ______:",
            "Voltage; current", "Current; voltage", "Power; energy", "Charge; flux", 1,
            "v = L di/dt prevents instantaneous jump in inductor current; i = C dv/dt prevents instantaneous jump in capacitor voltage."
        ),
        topicMcq(
            "ckt_p1_q10", "ee_01_basic_ee",
            "What is the Form Factor (RMS value / Average value) of a pure sinusoidal alternating current?",
            "0.707", "1.11", "1.414", "1.57", 1,
            "Form factor = (I_m / √2) / (2 I_m / π) = π / (2√2) ≈ 1.11."
        ),
        topicMcq(
            "ckt_p1_q11", "ee_01_basic_ee",
            "A sinusoidal voltage has an RMS value of 230 V. Its peak-to-peak value is approximately:",
            "230 V", "325 V", "460 V", "650 V", 3,
            "V_m = √2 × 230 ≈ 325.27 V → V_p-p = 2 V_m ≈ 650.5 V."
        ),
        topicMcq(
            "ckt_p1_q12", "ee_01_basic_ee",
            "In a purely INDUCTIVE AC circuit, the alternating current:",
            "Leads the applied voltage by 90°", "Lags the applied voltage by 90°", "Is in phase with voltage", "Lags by 180°", 1,
            "ELI the ICE man: in inductor L, voltage E leads current I by 90° (current lags by 90°)."
        ),
        topicMcq(
            "ckt_p1_q13", "ee_01_basic_ee",
            "At series resonance in an RLC circuit (X_L = X_C), the total circuit impedance is:",
            "Maximum and infinite", "Minimum and purely resistive (Z = R)", "Equal to X_L + X_C", "Purely capacitive", 1,
            "At series resonance, X_L cancels X_C, leaving Z = R (minimum impedance, maximum current, unity power factor)."
        ),
        topicMcq(
            "ckt_p1_q14", "ee_01_basic_ee",
            "Calculate the resonant frequency of a series RLC circuit with L = 1 mH and C = 10 μF.",
            "500 Hz", "1592 Hz (approx 1.59 kHz)", "3183 Hz", "10 kHz", 1,
            "f_r = 1 / (2π √(LC)) = 1 / (2π √(10⁻³ × 10⁻⁵)) = 1 / (2π × 10⁻⁴) = 10,000 / 6.283 ≈ 1591.5 Hz."
        ),
        topicMcq(
            "ckt_p1_q15", "ee_01_basic_ee",
            "At series resonance, if the Quality factor (Q) is 25 and supply voltage is 20 V, the voltage across the capacitor (or inductor) is:",
            "0.8 V", "20 V", "500 V", "250 V", 2,
            "Series resonance acts as a voltage magnifier: V_C = V_L = Q × V_supply = 25 × 20 = 500 V."
        ),
        topicMcq(
            "ckt_p1_q16", "ee_01_basic_ee",
            "Bandwidth (BW) of a resonant RLC circuit with resonant frequency f_r = 1000 Hz and Q = 20 is:",
            "20 Hz", "50 Hz", "200 Hz", "20,000 Hz", 1,
            "BW = f_r / Q = 1000 / 20 = 50 Hz."
        ),
        topicMcq(
            "ckt_p1_q17", "ee_01_basic_ee",
            "A parallel RLC circuit (tank circuit) at resonance offers:",
            "Minimum impedance and maximum line current", "Maximum (dynamic) impedance and minimum line current at unity p.f.", "Zero impedance", "Infinite line current", 1,
            "Parallel resonance is a current rejector circuit: Z_d = L / (C R) is maximum and line current is minimum."
        ),
        topicMcq(
            "ckt_p1_q18", "ee_01_basic_ee",
            "An AC load draws 10 A at 230 V, 0.8 p.f. lagging. The active power (P) consumed is:",
            "2300 W", "1840 W", "1380 W", "920 W", 1,
            "P = V I cos φ = 230 × 10 × 0.8 = 1840 W."
        ),
        topicMcq(
            "ckt_p1_q19", "ee_01_basic_ee",
            "In a balanced 3-phase STAR (Y) connected load, the relation between line voltage V_L and phase voltage V_ph is:",
            "V_L = V_ph", "V_L = √3 V_ph", "V_L = V_ph / √3", "V_L = 3 V_ph", 1,
            "In Star: V_L = √3 V_ph (and I_L = I_ph). In Delta: V_L = V_ph (and I_L = √3 I_ph)."
        ),
        topicMcq(
            "ckt_p1_q20", "ee_01_basic_ee",
            "A balanced 3-phase delta load consumes 30 kW power. If the same three impedances are reconnected in STAR across the same 3-phase supply, total power consumed becomes:",
            "90 kW", "30 kW", "10 kW", "17.32 kW", 2,
            "P_star = P_delta / 3 = 30 / 3 = 10 kW (since V_ph drops by √3, phase power drops by 1/3)."
        ),
        topicMcq(
            "ckt_p1_q21", "ee_01_basic_ee",
            "In the Two-Wattmeter method of 3-phase balanced power measurement, when the load power factor is 0.5 lagging (φ = 60°):",
            "Both wattmeters read equal positive values", "One wattmeter reads ZERO while the other reads total power", "One wattmeter reads negative", "Both wattmeters read zero", 1,
            "W_1 = V_L I_L cos(30°−60°), W_2 = V_L I_L cos(30°+60°) = V_L I_L cos 90° = 0."
        ),
        topicMcq(
            "ckt_p1_q22", "ee_01_basic_ee",
            "In the Two-Wattmeter method, if W_1 = +1000 W and W_2 = +1000 W, the load power factor is:",
            "0.5 lagging", "0.866 lagging", "1.0 (Unity)", "0 (purely inductive)", 2,
            "tan φ = √3 (W_1 − W_2) / (W_1 + W_2) = 0 → φ = 0° → cos φ = 1.0."
        ),
        topicMcq(
            "ckt_p1_q23", "ee_01_basic_ee",
            "If two coils of self-inductance L_1 = 4 H and L_2 = 9 H have mutual inductance M = 3 H, the coefficient of coupling k is:",
            "0.25", "0.50", "0.75", "1.00", 1,
            "k = M / √(L_1 L_2) = 3 / √(4 × 9) = 3 / 6 = 0.50."
        ),
        topicMcq(
            "ckt_p1_q24", "ee_01_basic_ee",
            "Two inductors L_1 and L_2 connected in series-aiding have total inductance:",
            "L_1 + L_2 − 2M", "L_1 + L_2 + 2M", "L_1 + L_2 + M", "(L_1 L_2 − M²) / (L_1 + L_2)", 1,
            "Series-aiding: L_eq = L_1 + L_2 + 2M; series-opposing: L_eq = L_1 + L_2 − 2M."
        ),
        topicMcq(
            "ckt_p1_q25", "ee_01_basic_ee",
            "For a linear bilateral network, Maximum Power Transfer to a variable general complex load Z_L from source impedance Z_th = R_th + j X_th occurs when:",
            "Z_L = Z_th", "Z_L = Z_th* = R_th − j X_th (complex conjugate)", "Z_L = 0", "X_L = X_th", 1,
            "For complex Z_L, load must be the complex conjugate Z_th* so reactances cancel and R_L = R_th."
        ),
        topicMcq(
            "ckt_p1_q26", "ee_01_basic_ee",
            "A wire of resistance 10 Ω is stretched uniformly to DOUBLE its original length (keeping volume constant). Its new resistance is:",
            "10 Ω", "20 Ω", "40 Ω", "5 Ω", 2,
            "Since volume V = A × l is constant, doubling length halves area → R' = ρ(2l)/(A/2) = 4 R = 40 Ω."
        ),
        topicMcq(
            "ckt_p1_q27", "ee_01_basic_ee",
            "Norton's equivalent circuit consists of:",
            "A voltage source in series with R_N", "A current source I_N in parallel with R_N", "Two resistors in delta", "An open-circuited ideal battery", 1,
            "Norton equivalent = I_sc (Norton current source) in parallel with R_th."
        ),
        topicMcq(
            "ckt_p1_q28", "ee_01_basic_ee",
            "Which theorem states that in a linear bilateral single-source network, the ratio of excitation voltage to current at two ports remains unchanged if source and ammeter positions are swapped?",
            "Millman's theorem", "Reciprocity theorem", "Compensation theorem", "Tellegen's theorem", 1,
            "Reciprocity theorem holds for linear, passive, bilateral single-source networks."
        ),
        topicMcq(
            "ckt_p1_q29", "ee_01_basic_ee",
            "How many independent KVL mesh equations are required to analyze a planar circuit having b = 7 branches and n = 5 nodes?",
            "2", "3", "4", "5", 1,
            "Number of independent loops/meshes m = b − n + 1 = 7 − 5 + 1 = 3."
        ),
        topicMcq(
            "ckt_p1_q30", "ee_01_basic_ee",
            "What is the total apparent power (S) of a balanced 3-phase load drawing 20 A at 400 V line voltage?",
            "8.0 kVA", "13.86 kVA", "16.0 kVA", "24.0 kVA", 1,
            "S = √3 × V_L × I_L = 1.732 × 400 × 20 = 13,856 VA ≈ 13.86 kVA."
        )
    )

    val paper2Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "ckt_p2_q01", "ee_01_basic_ee",
            "Which of the following elements is ACTIVE and NON-LINEAR?",
            "Pure resistor", "Ideal inductor", "Diode / Transistor amplifier", "Air-core capacitor", 2,
            "R, L, C are linear passive elements; semiconductors/sources are nonlinear/active."
        ),
        topicMcq(
            "ckt_p2_q02", "ee_01_basic_ee",
            "Three resistors of 3 Ω each are connected in STAR (Y). Each equivalent DELTA (Δ) resistor is:",
            "1 Ω", "3 Ω", "6 Ω", "9 Ω", 3,
            "R_Δ = 3 × R_Y = 3 × 3 = 9 Ω."
        ),
        topicMcq(
            "ckt_p2_q03", "ee_01_basic_ee",
            "A 12 V battery with 2 Ω internal resistance is converted into its equivalent Norton current source. Its I_N and R_N are:",
            "6 A, 2 Ω", "24 A, 2 Ω", "6 A, 0.5 Ω", "12 A, 6 Ω", 0,
            "I_N = V / R = 12 / 2 = 6 A in parallel with R_N = 2 Ω."
        ),
        topicMcq(
            "ckt_p2_q04", "ee_01_basic_ee",
            "Tellegen's theorem states that for any lumped network at any instant, the sum of instantaneous powers Σ (v_k · i_k) over all branches is:",
            "Equal to total reactive power", "Always ZERO (regardless of whether elements are linear or nonlinear)", "Equal to V²/R", "Always positive", 1,
            "Tellegen's theorem holds universally for any lumped network obeying KCL and KVL."
        ),
        topicMcq(
            "ckt_p2_q05", "ee_01_basic_ee",
            "Two capacitors of 6 μF and 3 μF are connected in SERIES across 120 V DC. The equivalent capacitance and voltage across the 3 μF capacitor are:",
            "9 μF, 40 V", "2 μF, 80 V", "2 μF, 40 V", "4.5 μF, 60 V", 1,
            "C_eq = (6×3)/(6+3) = 2 μF. Series charge Q = 240 μC → V_3μF = Q / 3μF = 80 V."
        ),
        topicMcq(
            "ckt_p2_q06", "ee_01_basic_ee",
            "In a series RC circuit initially uncharged, at t = 0+ just after closing the DC switch, an uncharged capacitor behaves as a:",
            "Open circuit (zero current)", "Short circuit (maximum initial current V/R)", "Constant current source", "Inductor", 1,
            "Because voltage across uncharged capacitor is 0 V initially and cannot jump, at t = 0+ it acts like a short circuit."
        ),
        topicMcq(
            "ckt_p2_q07", "ee_01_basic_ee",
            "An inductor of 2 H carries a steady DC current of 5 A. The magnetic energy stored in it is:",
            "5 J", "10 J", "25 J", "50 J", 2,
            "Energy W = ½ L I² = ½ × 2 × 5² = 25 J."
        ),
        topicMcq(
            "ckt_p2_q08", "ee_01_basic_ee",
            "For a series RL circuit with R = 20 Ω and L = 0.4 H, the time constant τ is:",
            "0.02 s (20 ms)", "8 s", "50 s", "0.08 s", 0,
            "τ = L / R = 0.4 / 20 = 0.02 s = 20 ms."
        ),
        topicMcq(
            "ckt_p2_q09", "ee_01_basic_ee",
            "The RMS value of a full-wave rectified sine wave of peak value V_m is:",
            "V_m / 2", "V_m / √2", "2 V_m / π", "V_m", 1,
            "Squaring flips negative half positive, so RMS of full-wave rectified sine equals original sine RMS = V_m / √2."
        ),
        topicMcq(
            "ckt_p2_q10", "ee_01_basic_ee",
            "What is the Peak Factor (Crest Factor) of a pure sine wave?",
            "1.00", "1.11", "1.414 (√2)", "1.732", 2,
            "Peak factor = V_max / V_rms = √2 ≈ 1.414."
        ),
        topicMcq(
            "ckt_p2_q11", "ee_01_basic_ee",
            "An AC impedance is Z = (6 + j 8) Ω. Its magnitude and phase angle are:",
            "14 Ω at 45°", "10 Ω at +53.1° (lagging current)", "10 Ω at −53.1°", "2 Ω at 90°", 1,
            "|Z| = √(6² + 8²) = 10 Ω; θ = tan⁻¹(8/6) ≈ +53.13° (inductive)."
        ),
        topicMcq(
            "ckt_p2_q12", "ee_01_basic_ee",
            "Below the series resonant frequency (f < f_r), a series RLC circuit behaves as:",
            "Purely resistive", "Inductive (current lags voltage)", "Capacitive (X_C > X_L, current leads voltage)", "Open circuit", 2,
            "Below f_r, X_C = 1/(2πfC) is larger than X_L = 2πfL, so net reactance is capacitive (leading p.f.)."
        ),
        topicMcq(
            "ckt_p2_q13", "ee_01_basic_ee",
            "If inductance L is quadrupled (4L) and capacitance C is kept constant, the resonant frequency f_r becomes:",
            "4 times", "2 times", "Half (1/2)", "One-fourth (1/4)", 2,
            "f_r ∝ 1 / √(LC). Multiplying L by 4 scales f_r by 1/√4 = 1/2."
        ),
        topicMcq(
            "ckt_p2_q14", "ee_01_basic_ee",
            "Quality factor (Q) of a series RLC circuit at resonance equals:",
            "(1 / R) √(L / C)", "R √(C / L)", "L / (R C)", "√(L C) / R", 0,
            "Q = ω_r L / R = (1/R) √(L / C)."
        ),
        topicMcq(
            "ckt_p2_q15", "ee_01_basic_ee",
            "A 230 V, 50 Hz AC load consumes 4 kW active power and 3 kVAR lagging reactive power. Its apparent power and power factor are:",
            "7 kVA, 0.57", "5 kVA, 0.80 lagging", "5 kVA, 0.60 lagging", "1 kVA, 0.80 leading", 1,
            "S = √(P² + Q²) = √(4² + 3²) = 5 kVA; p.f. = P / S = 4 / 5 = 0.80 lagging."
        ),
        topicMcq(
            "ckt_p2_q16", "ee_01_basic_ee",
            "In a 3-phase balanced 4-wire STAR system carrying identical sinusoidal loads, what is the current flowing in the neutral wire?",
            "Equal to line current", "√3 × line current", "Zero", "3 × phase current", 2,
            "Balanced phasors 120° apart sum to I_R + I_Y + I_B = 0 in the neutral."
        ),
        topicMcq(
            "ckt_p2_q17", "ee_01_basic_ee",
            "If a 3-phase balanced load has ONLY triplen harmonic (3rd harmonic) currents flowing, what current flows in the neutral wire of a 4-wire Y system?",
            "Zero", "3 × I_ph(3rd harmonic) (sum in phase!)", "I_ph / √3", "Cancelled completely", 1,
            "3rd harmonic currents (3×120° = 360°) are IN PHASE across R, Y, B, adding arithmetically to 3 I_3rd in neutral!"
        ),
        topicMcq(
            "ckt_p2_q18", "ee_01_basic_ee",
            "In the Two-Wattmeter method, one wattmeter reads +2000 W and the other reads −500 W (after reversing pressure coil). Total 3-phase power is:",
            "2500 W", "1500 W", "2000 W", "1000 W", 1,
            "Total power P = W_1 + W_2 = 2000 + (−500) = 1500 W."
        ),
        topicMcq(
            "ckt_p2_q19", "ee_01_basic_ee",
            "When one of the wattmeters in the Two-Wattmeter method reads NEGATIVE (before reversing potential coil), the load power factor is:",
            "Greater than 0.5", "Exactly 0.5", "Less than 0.5 (φ > 60°)", "Unity (1.0)", 2,
            "W_2 = V_L I_L cos(30° + φ) turns negative when 30° + φ > 90° → φ > 60° → cos φ < 0.5."
        ),
        topicMcq(
            "ckt_p2_q20", "ee_01_basic_ee",
            "Which theorem is the exact DUAL of Thevenin's theorem?",
            "Superposition theorem", "Norton's theorem", "Reciprocity theorem", "Millman's theorem", 1,
            "Thevenin (voltage source + series R) and Norton (current source + parallel G) are electrical duals."
        ),
        topicMcq(
            "ckt_p2_q21", "ee_01_basic_ee",
            "In a Wheatstone bridge, if all four arms have identical resistance R = 100 Ω, the total equivalent resistance between supply terminals is:",
            "50 Ω", "100 Ω", "200 Ω", "400 Ω", 1,
            "At balance, galvanometer branch carries 0 current → (100+100) || (100+100) = 200 || 200 = 100 Ω."
        ),
        topicMcq(
            "ckt_p2_q22", "ee_01_basic_ee",
            "A 200 W, 200 V bulb and a 100 W, 200 V bulb are connected in SERIES across 200 V supply. Which glows brighter?",
            "200 W bulb (lower resistance)", "100 W bulb (higher resistance takes larger I²R drop in series)", "Both glow equally", "Neither glows", 1,
            "R = V²/P → 100 W bulb has 2× resistance (400 Ω vs 200 Ω); in series (same I), P = I²R makes higher-R 100 W bulb dissipate 2× power!"
        ),
        topicMcq(
            "ckt_p2_q23", "ee_01_basic_ee",
            "The power factor of an incandescent lamp load is approximately:",
            "0.2 lagging", "0.8 lagging", "1.0 (unity)", "0.5 leading", 2,
            "Incandescent filaments are purely resistive, operating at unity power factor."
        ),
        topicMcq(
            "ckt_p2_q24", "ee_01_basic_ee",
            "How many kWh does a 2 kW electric heater consume in 5 hours?",
            "2.5 units", "10 units (kWh)", "0.4 units", "7 units", 1,
            "Energy = kW × hours = 2 × 5 = 10 kWh = 10 units."
        ),
        topicMcq(
            "ckt_p2_q25", "ee_01_basic_ee",
            "Millman's theorem is especially useful for simplifying:",
            "Several voltage/current sources connected in parallel across two nodes", "Nonlinear diode bridges", "3-phase transformers", "Magnetic reluctance loops", 0,
            "Millman's theorem combines parallel branches with voltage sources directly into a single equivalent source."
        ),
        topicMcq(
            "ckt_p2_q26", "ee_01_basic_ee",
            "In a balanced Δ-connected 3-phase load, if each phase impedance is 30 Ω across 400 V line voltage, phase current I_ph and line current I_L are approx:",
            "I_ph = 13.3 A, I_L = 23.1 A", "I_ph = 7.7 A, I_L = 7.7 A", "I_ph = 23.1 A, I_L = 13.3 A", "I_ph = 13.3 A, I_L = 13.3 A", 0,
            "In Delta: V_ph = V_L = 400 V → I_ph = 400/30 = 13.33 A; I_L = √3 × 13.33 = 23.09 A."
        ),
        topicMcq(
            "ckt_p2_q27", "ee_01_basic_ee",
            "The dual of inductance L and resistance R in network duality are:",
            "Capacitance C and Conductance G", "Resistance R and Reactance X", "Current and Voltage", "Charge and Flux linkage", 0,
            "Dual pairs: L ↔ C, R ↔ G, series ↔ parallel, loop ↔ node, KVL ↔ KCL."
        ),
        topicMcq(
            "ckt_p2_q28", "ee_01_basic_ee",
            "If an AC circuit has impedance Z = 5 Ω and resistance R = 4 Ω, its power factor is:",
            "0.40", "0.60", "0.80", "1.25", 2,
            "cos φ = R / Z = 4 / 5 = 0.80."
        ),
        topicMcq(
            "ckt_p2_q29", "ee_01_basic_ee",
            "For two parallel AC branches with admittances Y_1 and Y_2, total admittance Y is:",
            "Y_1 Y_2 / (Y_1 + Y_2)", "Y_1 + Y_2", "1/Y_1 + 1/Y_2", "Y_1 − Y_2", 1,
            "Admittances in parallel add directly: Y_total = Y_1 + Y_2."
        ),
        topicMcq(
            "ckt_p2_q30", "ee_01_basic_ee",
            "When two 12 V batteries with internal resistances 1 Ω and 1 Ω are connected in PARALLEL to aid each other, the equivalent EMF and internal resistance are:",
            "24 V, 2 Ω", "12 V, 0.5 Ω", "12 V, 2 Ω", "6 V, 0.5 Ω", 1,
            "Identical batteries in parallel keep voltage = 12 V and halve internal resistance to 1 || 1 = 0.5 Ω."
        )
    )
}
