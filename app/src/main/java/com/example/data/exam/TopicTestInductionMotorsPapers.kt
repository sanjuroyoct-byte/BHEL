package com.example.data.exam

import com.example.data.model.PracticeQuestion

internal object TopicTestInductionMotorsPapers {

    val paper1Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "im_p1_q01", "ee_05_machines",
            "The synchronous speed (N_s) of a 4-pole, 50 Hz 3-phase induction motor is:",
            "750 rpm", "1000 rpm", "1500 rpm", "3000 rpm", 2,
            "N_s = 120f / P = (120 × 50) / 4 = 1500 rpm."
        ),
        topicMcq(
            "im_p1_q02", "ee_05_machines",
            "A 4-pole, 50 Hz 3-phase induction motor runs at 1440 rpm. Its percentage slip is:",
            "2%", "4%", "5%", "6%", 1,
            "N_s = 1500 rpm; s = (1500 − 1440) / 1500 = 60 / 1500 = 0.04 = 4%."
        ),
        topicMcq(
            "im_p1_q03", "ee_05_machines",
            "In the above motor (50 Hz supply, 4% slip), the frequency of rotor EMF is:",
            "50 Hz", "2 Hz", "4 Hz", "25 Hz", 1,
            "Rotor frequency f_r = s × f = 0.04 × 50 = 2 Hz."
        ),
        topicMcq(
            "im_p1_q04", "ee_05_machines",
            "At the instant of starting a 3-phase induction motor (standstill), the slip s is:",
            "0", "0.05", "1", "Infinity", 2,
            "At standstill rotor speed N = 0, so s = (N_s − 0) / N_s = 1."
        ),
        topicMcq(
            "im_p1_q05", "ee_05_machines",
            "If any two stator supply phases of a running 3-phase induction motor are interchanged, the motor:",
            "Stops and stays stationary", "Reverses its direction of rotation", "Runs at double synchronous speed", "Draws zero current", 1,
            "Swapping any two phases reverses the phase sequence and direction of the rotating magnetic field (RMF)."
        ),
        topicMcq(
            "im_p1_q06", "ee_05_machines",
            "Condition for maximum starting torque in a 3-phase induction motor is:",
            "R_2 = X_20 / 2", "R_2 = X_20 (rotor resistance equals standstill rotor reactance)", "R_2 = 0", "X_20 = 0", 1,
            "Maximum torque occurs when s_m = R_2 / X_20. At starting s = 1, hence R_2 = X_20."
        ),
        topicMcq(
            "im_p1_q07", "ee_05_machines",
            "The maximum (breakdown) torque T_max of a 3-phase induction motor is:",
            "Directly proportional to rotor resistance R_2", "Independent of rotor resistance R_2", "Inversely proportional to R_2", "Proportional to supply voltage V (linear)", 1,
            "T_max ∝ V² / (2 X_20); changing R_2 shifts the slip s_m at which T_max occurs, NOT the magnitude of T_max."
        ),
        topicMcq(
            "im_p1_q08", "ee_05_machines",
            "If supply voltage to a 3-phase induction motor drops by 10% (to 0.9 V), the torque developed drops roughly by:",
            "10%", "19% (approx 20%)", "5%", "30%", 1,
            "Torque T ∝ V²; at 0.9 V, T becomes 0.9² = 0.81 of rated (a 19% reduction)."
        ),
        topicMcq(
            "im_p1_q09", "ee_05_machines",
            "For an induction motor running at slip s, the ratio Rotor Copper Loss : Air-Gap Power (P_cu : P_g) equals:",
            "1 : s", "s : 1", "(1 − s) : 1", "s : (1 − s)", 1,
            "Standard power ratio: P_g : P_cu : P_m = 1 : s : (1 − s), so P_cu / P_g = s."
        ),
        topicMcq(
            "im_p1_q10", "ee_05_machines",
            "If air-gap power P_g transferred to the rotor is 20 kW at a slip of 5%, the rotor copper loss is:",
            "500 W", "1000 W (1 kW)", "19 kW", "4 kW", 1,
            "P_cu = s × P_g = 0.05 × 20,000 W = 1000 W."
        ),
        topicMcq(
            "im_p1_q11", "ee_05_machines",
            "In the normal operating region (very small slip s), the torque-slip curve of a 3-phase induction motor is approximately:",
            "A straight line (T ∝ s)", "A rectangular hyperbola (T ∝ 1/s)", "Independent of slip", "Zero", 0,
            "At low slip (s X_20 << R_2), T ∝ (s R_2) / R_2² = s / R_2, i.e., linear with slip."
        ),
        topicMcq(
            "im_p1_q12", "ee_05_machines",
            "A star-delta starter reduces the starting line current drawn from the supply to what fraction of direct-on-line (DOL) current?",
            "1 / √3", "1 / 3", "1 / 2", "1 / 9", 1,
            "In star starting, phase voltage is V/√3 so phase current drops by 1/√3, and I_L(Y) = I_ph = I_L(Δ) / 3."
        ),
        topicMcq(
            "im_p1_q13", "ee_05_machines",
            "With a star-delta starter, the starting torque becomes:",
            "3 times DOL torque", "1/√3 times DOL torque", "1/3 times DOL torque", "Equal to DOL torque", 2,
            "Since T_st ∝ V_ph², reducing phase voltage by 1/√3 drops starting torque to (1/√3)² = 1/3 of DOL torque."
        ),
        topicMcq(
            "im_p1_q14", "ee_05_machines",
            "With an autotransformer starter set at tapping factor x (e.g. 60% tap, x = 0.6), the supply starting line current is:",
            "x × I_DOL", "x² × I_DOL", "I_DOL / x", "√x × I_DOL", 1,
            "Both starting torque and supply line current scale as x² compared to DOL."
        ),
        topicMcq(
            "im_p1_q15", "ee_05_machines",
            "Which starter allows adding external resistance in the rotor circuit to increase starting torque while reducing starting current?",
            "DOL starter", "Star-delta starter", "Rotor resistance starter (for slip-ring IM)", "Autotransformer starter", 2,
            "Only wound-rotor (slip-ring) induction motors permit external rotor resistance for high starting torque + low I_st."
        ),
        topicMcq(
            "im_p1_q16", "ee_05_machines",
            "Crawling in a squirrel-cage induction motor (tending to lock near 1/7th synchronous speed) is primarily caused by:",
            "7th space harmonic torque", "Over-voltage", "Missing neutral earthing", "Open rotor bar", 0,
            "Odd space harmonics (5th backward, 7th forward) cause a dip around N_s / 7; if load torque sits above the dip, the motor crawls."
        ),
        topicMcq(
            "im_p1_q17", "ee_05_machines",
            "Cogging (magnetic locking) in a squirrel-cage motor occurs when:",
            "Rotor slots equal or are an integral multiple of stator slots", "Voltage drops by 5%", "Stator is delta connected", "Frequency is 60 Hz", 0,
            "When S_1 = S_2, minimum reluctance alignment locks stator and rotor teeth; prevented by skewing rotor bars."
        ),
        topicMcq(
            "im_p1_q18", "ee_05_machines",
            "Skewing the rotor slots in a squirrel-cage induction motor helps to:",
            "Prevent cogging, reduce magnetic hum, and smoothen torque", "Increase slip to 50%", "Eliminate stator copper loss", "Convert AC to DC", 0,
            "Skewing breaks direct slot-to-slot tooth alignment, reducing cogging and slot harmonic noise."
        ),
        topicMcq(
            "im_p1_q19", "ee_05_machines",
            "Which of the following tests on a 3-phase induction motor determines fixed (core + friction & windage) losses?",
            "Blocked-rotor test", "No-load test", "Swinburne's test", "Polarization index test", 1,
            "No-load test runs the motor free at rated voltage to separate rotational + core losses and magnetizing branch."
        ),
        topicMcq(
            "im_p1_q20", "ee_05_machines",
            "Why are single-phase induction motors NOT inherently self-starting?",
            "Single-phase supply creates only a pulsating (not rotating) magnetic field at standstill", "Rotor bars are open-circuited", "Slip is negative at starting", "Stator winding has infinite resistance", 0,
            "By double-revolving field theory, two equal opposite fields produce equal opposing torques at standstill (net torque = 0)."
        ),
        topicMcq(
            "im_p1_q21", "ee_05_machines",
            "In a split-phase single-phase induction motor, the phase shift between main and auxiliary winding currents is created by:",
            "Making the auxiliary winding have high resistance and low reactance (thinner wire)", "Using a DC exciter", "Connecting a transformer in rotor", "Doubling pole count", 0,
            "High R / low X in the starting winding shifts I_aux closer to V, producing a phase angle ~25°–30° ahead of I_main."
        ),
        topicMcq(
            "im_p1_q22", "ee_05_machines",
            "Which single-phase motor offers the HIGHEST starting torque and is widely used in compressors and refrigerators?",
            "Shaded-pole motor", "Resistance split-phase motor", "Capacitor-start capacitor-run (or capacitor-start) motor", "Reluctance motor", 2,
            "Adding a capacitor gives nearly 90° phase displacement between I_m and I_a, producing high starting torque."
        ),
        topicMcq(
            "im_p1_q23", "ee_05_machines",
            "In a capacitor-start 1-phase induction motor, the centrifugal switch disconnects the starting winding and capacitor at around:",
            "10% of synchronous speed", "75% to 80% of synchronous speed", "120% of synchronous speed", "Only when turned off", 1,
            "Once accelerated to ~75–80% speed, the centrifugal switch opens to protect the intermittent-duty start capacitor."
        ),
        topicMcq(
            "im_p1_q24", "ee_05_machines",
            "In a shaded-pole single-phase motor, the direction of rotor rotation is always from:",
            "Shaded portion of the pole to the unshaded portion", "Unshaded portion of the pole toward the shaded portion", "Either direction via reversing switch", "Against the copper shading ring", 1,
            "Flux in the shaded band lags the unshaded flux, sweeping from unshaded to shaded part of each pole."
        ),
        topicMcq(
            "im_p1_q25", "ee_05_machines",
            "Which motor can operate satisfactorily on both AC and DC supplies (used in mixers, drills, vacuum cleaners)?",
            "Shaded-pole motor", "Universal motor (AC series commutator motor)", "Hysteresis motor", "3-phase squirrel-cage motor", 1,
            "Laminated-core series-wound commutator (universal) motors produce unidirectional torque on both AC and DC."
        ),
        topicMcq(
            "im_p1_q26", "ee_05_machines",
            "To keep maximum torque constant when controlling the speed of a 3-phase induction motor below base speed via frequency control, one must maintain constant:",
            "V × f", "V / f ratio", "I / f ratio", "V² / f", 1,
            "Since peak air-gap flux Φ_m ∝ V / f, maintaining constant V/f avoids core saturation and keeps T_max constant."
        ),
        topicMcq(
            "im_p1_q27", "ee_05_machines",
            "A double-cage squirrel-cage induction motor uses two cages mainly to:",
            "Double synchronous speed", "Achieve high starting torque (outer high-R cage) AND good running efficiency (inner low-R cage)", "Operate on single-phase supply", "Eliminate slip completely", 1,
            "At starting (50 Hz), high reactance forces current into the high-resistance outer cage; while running (2 Hz), current shifts to the low-resistance inner cage."
        ),
        topicMcq(
            "im_p1_q28", "ee_05_machines",
            "Plugging (reverse-current braking) of a 3-phase induction motor gives a slip at the instant of reversal equal to:",
            "s = 0", "s = 1", "s = 2 − s_old (approx 2)", "s < 0", 2,
            "Reversing the RMF relative to the forward-spinning rotor makes relative speed N_s + N → slip = (N_s − (−N))/N_s = 2 − s."
        ),
        topicMcq(
            "im_p1_q29", "ee_05_machines",
            "If an induction motor is driven by a prime mover ABOVE synchronous speed (N > N_s) while connected to the grid, it operates as:",
            "An induction brake", "An induction generator (negative slip)", "A synchronous condenser", "A stalled motor", 1,
            "At N > N_s, slip is negative and active electrical power flows back into the AC supply (induction generator)."
        ),
        topicMcq(
            "im_p1_q30", "ee_05_machines",
            "A ceiling fan normally uses which type of single-phase motor?",
            "Shaded-pole motor", "Permanent-split capacitor (capacitor-run) motor", "Repulsion motor", "Universal motor", 1,
            "Ceiling fans use permanent-split capacitor (PSC) motors for quiet, smooth running and high power factor without a centrifugal switch."
        )
    )

    val paper2Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "im_p2_q01", "ee_05_machines",
            "A 6-pole, 50 Hz 3-phase induction motor runs with a slip of 3%. Its rotor speed is:",
            "970 rpm", "1000 rpm", "950 rpm", "1455 rpm", 0,
            "N_s = 120×50 / 6 = 1000 rpm. N = N_s (1 − s) = 1000 × (1 − 0.03) = 970 rpm."
        ),
        topicMcq(
            "im_p2_q02", "ee_05_machines",
            "The air-gap length of a 3-phase induction motor is kept as small as mechanically possible primarily to:",
            "Increase rotor speed", "Minimize magnetizing current and improve power factor", "Increase leakage reactance", "Avoid use of a starter", 1,
            "Smaller air-gap lowers magnetic reluctance, reducing no-load magnetizing current and improving power factor."
        ),
        topicMcq(
            "im_p2_q03", "ee_05_machines",
            "In a 3-phase induction motor, the speed of the rotor magnetic field with respect to the STATOR is:",
            "s × N_s", "N_s − N", "Equal to N_s (synchronous speed)", "Zero", 2,
            "Rotor current at frequency s f produces a field rotating at s N_s relative to rotor, plus rotor speed (1−s)N_s = N_s relative to stator."
        ),
        topicMcq(
            "im_p2_q04", "ee_05_machines",
            "Which parameter is NOT true about a wound-rotor (slip-ring) induction motor compared to a squirrel-cage motor?",
            "Can start heavy loads with external rotor resistance", "Allows rotor-resistance speed control", "Has higher starting torque per ampere", "Costs less and requires zero brush maintenance", 3,
            "Slip-ring motors have rotor windings, slip rings, and brushes—costing more and needing brush maintenance."
        ),
        topicMcq(
            "im_p2_q05", "ee_05_machines",
            "The gross mechanical power developed by the rotor of an induction motor is 24 kW at 4% slip. What is the rotor copper loss?",
            "0.96 kW", "1.00 kW", "1.20 kW", "2.40 kW", 1,
            "P_cu / P_m = s / (1 − s) → P_cu = 24 × (0.04 / 0.96) = 24 / 24 = 1.00 kW."
        ),
        topicMcq(
            "im_p2_q06", "ee_05_machines",
            "In the blocked-rotor test of an induction motor, the rotor is held stationary and low voltage is applied to pass rated current. This test mirrors which transformer test?",
            "Open-circuit test", "Short-circuit test", "Back-to-back test", "Insulation test", 1,
            "With rotor locked (s = 1) and shorted, the test yields equivalent winding impedance and full-load I²R loss, like a transformer SC test."
        ),
        topicMcq(
            "im_p2_q07", "ee_05_machines",
            "If one supply fuse blows while a 3-phase induction motor is running on heavy load (single-phasing):",
            "The motor speeds up to 2 N_s", "Remaining two phases draw excessive overcurrent and can burn out if unprotected", "Power factor becomes 1.0", "Rotor frequency becomes 0 Hz", 1,
            "Under single-phasing, the motor tries to maintain torque on two lines, drawing ~√3 times higher current and overheating."
        ),
        topicMcq(
            "im_p2_q08", "ee_05_machines",
            "If the DOL starting current of a motor is 6 times full-load current (6 I_fl), what is the supply starting current when started with a star-delta starter?",
            "1.5 I_fl", "2.0 I_fl", "3.0 I_fl", "6.0 I_fl", 1,
            "Star-delta cuts line starting current to 1/3 of DOL: (1/3) × 6 I_fl = 2.0 I_fl."
        ),
        topicMcq(
            "im_p2_q09", "ee_05_machines",
            "A 3-phase motor takes a starting current of 6 I_fl at DOL with full-load slip s_fl = 4%. Its DOL starting torque ratio (T_st / T_fl) is:",
            "0.24", "1.44", "2.40", "6.00", 1,
            "T_st / T_fl = (I_st / I_fl)² × s_fl = 6² × 0.04 = 36 × 0.04 = 1.44."
        ),
        topicMcq(
            "im_p2_q10", "ee_05_machines",
            "Adding external resistance to the rotor of a slip-ring induction motor at fixed load torque will:",
            "Increase the running speed", "Decrease the running speed (increase slip)", "Increase maximum torque", "Reverse rotation", 1,
            "For constant torque, higher R_2 requires proportionally larger slip (s ∝ R_2), reducing speed."
        ),
        topicMcq(
            "im_p2_q11", "ee_05_machines",
            "Which induction motor speed-control method works ONLY above the synchronous speed on a constant-torque/constant-power drive?",
            "Rotor rheostatic control", "Stator voltage control", "Frequency control above base frequency", "Pole changing to MORE poles", 2,
            "Increasing supply frequency above rated raises synchronous speed N_s = 120f/P above base speed."
        ),
        topicMcq(
            "im_p2_q12", "ee_05_machines",
            "In regenerative braking of an induction motor driven by a Variable Frequency Drive (VFD), how is regeneration achieved?",
            "By opening the stator circuit", "By reducing VFD output frequency so synchronous speed drops below current rotor speed", "By inserting high rotor resistance", "By swapping two phases at full speed", 1,
            "Lowering f makes N_s < N, making slip negative and returning kinetic energy to the DC link."
        ),
        topicMcq(
            "im_p2_q13", "ee_05_machines",
            "The circle diagram of a 3-phase induction motor is constructed using data from:",
            "No-load test and blocked-rotor test (plus stator resistance)", "No-load test only", "Ward-Leonard test", "Hopkinson's test", 0,
            "No-load current (I_0, φ_0) and blocked-rotor current (I_sc, φ_sc) define the diameter and coordinates of the circle diagram."
        ),
        topicMcq(
            "im_p2_q14", "ee_05_machines",
            "What is the typical full-load power factor of a standard 3-phase induction motor?",
            "0.2 to 0.3 lagging", "0.8 to 0.9 lagging", "0.9 leading", "Exactly 1.0", 1,
            "Due to air-gap magnetizing current, IM power factor is low at no-load (~0.2) and rises to 0.8–0.9 lagging at full load."
        ),
        topicMcq(
            "im_p2_q15", "ee_05_machines",
            "No-load power factor of a 3-phase induction motor is very low because:",
            "Core losses are infinite", "No-load current is mostly reactive magnetizing current", "Rotor copper loss is maximum", "Slip is 1.0", 1,
            "At no-load active power is tiny while air-gap flux still requires significant reactive magnetizing current I_m."
        ),
        topicMcq(
            "im_p2_q16", "ee_05_machines",
            "In double-revolving field theory for a 1-phase induction motor running at slip s, the slip with respect to the BACKWARD rotating field is:",
            "s", "1 − s", "2 − s", "2s", 2,
            "With rotor spinning forward at (1−s)N_s and backward field at −N_s, backward slip s_b = (N_s + (1−s)N_s)/N_s = 2 − s."
        ),
        topicMcq(
            "im_p2_q17", "ee_05_machines",
            "Which single-phase motor operates at exact synchronous speed without DC excitation and is used in timers/record players?",
            "Shaded-pole motor", "Hysteresis motor (or unexcited reluctance motor)", "Split-phase motor", "Universal motor", 1,
            "Hysteresis and reluctance single-phase motors pull into synchronism and run quietly at synchronous speed N_s."
        ),
        topicMcq(
            "im_p2_q18", "ee_05_machines",
            "In a 1-phase induction motor, if the centrifugal switch fails to OPEN after starting:",
            "The motor doubles its power", "The starting winding/capacitor overheats and burns out quickly", "The motor immediately reverses", "Synchronous speed increases", 1,
            "Auxiliary windings and electrolytic start capacitors are rated for short starting duty only."
        ),
        topicMcq(
            "im_p2_q19", "ee_05_machines",
            "How is the direction of rotation of a split-phase or capacitor-start single-phase motor reversed?",
            "Swap the two AC supply terminals", "Reverse connections of EITHER the starting winding OR the main winding (not both)", "Remove the capacitor", "Short the centrifugal switch", 1,
            "Reversing AC mains flips both windings simultaneously, keeping the same relative phase; flip only one winding."
        ),
        topicMcq(
            "im_p2_q20", "ee_05_machines",
            "A repulsion-start induction-run motor starts with high torque and low current using:",
            "Shaded poles", "Brush-shifted commutator shorted on itself (converting to squirrel-cage at ~75% speed)", "Centrifugal DC exciter", "Auto-transformer", 1,
            "Shorted commutator brushes set at ~20°–30° give strong starting torque, then a centrifugal ring shorts all commutator bars."
        ),
        topicMcq(
            "im_p2_q21", "ee_05_machines",
            "Why does a 2-value capacitor (capacitor-start capacitor-run) motor use TWO capacitors in parallel during starting?",
            "To double the supply frequency", "A large electrolytic cap maximizes starting torque, then switches out leaving a smaller oil/paper run cap for good p.f.", "To provide DC braking", "To eliminate main winding", 1,
            "C_start + C_run gives high starting torque; C_run alone optimizes running efficiency and power factor."
        ),
        topicMcq(
            "im_p2_q22", "ee_05_machines",
            "For pole-changing speed control using a single Dahlander winding, how many discrete speeds are typically obtained?",
            "Any continuous speed", "2 discrete speeds in 2:1 pole ratio (e.g. 4-pole / 8-pole)", "5 speeds", "3 speeds in 3:2:1", 1,
            "Consequent-pole Dahlander reconnection yields a 2:1 speed ratio (e.g. 1500 rpm and 750 rpm at 50 Hz)."
        ),
        topicMcq(
            "im_p2_q23", "ee_05_machines",
            "At what slip is the gross rotor efficiency (1 − s) of a 3-phase induction motor equal to 96%?",
            "4%", "8%", "24%", "96%", 0,
            "Approximate rotor efficiency η_r = P_m / P_g = (1 − s) = 0.96 → slip s = 0.04 = 4%."
        ),
        topicMcq(
            "im_p2_q24", "ee_05_machines",
            "Which component is present inside a 3-phase squirrel-cage rotor?",
            "Insulated 3-phase coils and 3 slip rings", "Uninsulated copper or die-cast aluminium bars shorted by end rings", "Commutator and carbon brushes", "Permanent magnets only", 1,
            "Squirrel-cage rotors use robust uninsulated conductive bars permanently brazed/cast to end rings on both ends."
        ),
        topicMcq(
            "im_p2_q25", "ee_05_machines",
            "If a 3-phase induction motor is running at 1440 rpm (N_s = 1500 rpm), what is the speed of the rotor magnetic field with respect to the ROTOR itself?",
            "0 rpm", "60 rpm", "1440 rpm", "1500 rpm", 1,
            "Relative to the rotor, rotor field rotates at s N_s = 0.04 × 1500 = 60 rpm."
        ),
        topicMcq(
            "im_p2_q26", "ee_05_machines",
            "Static Kramer drive recovers slip power from a wound-rotor induction motor for speed control:",
            "Only above synchronous speed", "Below synchronous speed", "At zero frequency", "Only at standstill", 1,
            "Static Kramer rectifies rotor slip power and feeds it back to the AC supply via an inverter for sub-synchronous speed control."
        ),
        topicMcq(
            "im_p2_q27", "ee_05_machines",
            "For an induction motor to pull a high-inertia load cleanly, deep-bar rotors use skin effect at starting so:",
            "Effective rotor resistance increases at 50 Hz starting frequency", "Rotor reactance drops to zero", "Supply voltage doubles", "End rings open up", 0,
            "At 50 Hz standstill, deep-bar leakage concentrates current at the bar top, raising effective R_2 for better starting torque."
        ),
        topicMcq(
            "im_p2_q28", "ee_05_machines",
            "What is the maximum slip at which an induction motor develops maximum torque if R_2 = 0.2 Ω and standstill reactance X_20 = 1.0 Ω?",
            "0.05", "0.20 (20%)", "0.50", "5.00", 1,
            "s_m = R_2 / X_20 = 0.2 / 1.0 = 0.20 (20% slip)."
        ),
        topicMcq(
            "im_p2_q29", "ee_05_machines",
            "During DC dynamic braking of a 3-phase induction motor, the stator is disconnected from AC mains and connected to:",
            "A capacitor bank", "A low-voltage DC supply to create a stationary magnetic field", "Double-voltage AC", "Infinite resistance", 1,
            "Stationary DC field induces eddy/rotor currents in the spinning rotor, dissipating kinetic energy as rotor heat."
        ),
        topicMcq(
            "im_p2_q30", "ee_05_machines",
            "Shaded-pole single-phase motors are rated only in small sizes (typically < 40 W) because:",
            "They produce huge starting torque", "Shading copper ring losses keep efficiency very low (~5–35%) and starting torque weak", "They require 3-phase supply", "They need large electrolytic capacitors", 1,
            "Continuous I²R loss in the shorted shading band limits shaded-pole motors to tiny fans and toys."
        )
    )
}
