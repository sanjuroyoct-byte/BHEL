package com.example.data.exam

import com.example.data.model.PracticeQuestion

internal object TopicTestSyncMachinesPapers {

    val paper1Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "sync_p1_q01", "ee_05_machines",
            "What speed must a 2-pole, 50 Hz steam-turbine alternator run at?",
            "750 rpm", "1500 rpm", "3000 rpm", "3600 rpm", 2,
            "N_s = 120f / P = (120 × 50) / 2 = 3000 rpm (non-salient cylindrical rotor)."
        ),
        topicMcq(
            "sync_p1_q02", "ee_05_machines",
            "Hydro-electric alternators driven by slow-speed water turbines use which rotor construction?",
            "2-pole cylindrical (non-salient) rotor", "Large-diameter, short-axial-length salient-pole rotor with many poles", "Squirrel-cage rotor", "Commutator armature rotor", 1,
            "Low water-turbine speeds require many poles (12–60 poles); large diameter with short axial length suits salient poles."
        ),
        topicMcq(
            "sync_p1_q03", "ee_05_machines",
            "Why is the armature placed on the STATIONARY stator rather than the rotor in high-voltage alternators?",
            "To reduce core volume", "Easier high-voltage insulation, better cooling, and only 2 low-power slip rings needed for DC field", "To eliminate armature reaction", "To avoid 3-phase output", 1,
            "Stationary HV armature avoids centrifugal insulation stress and heavy high-voltage sliding contacts."
        ),
        topicMcq(
            "sync_p1_q04", "ee_05_machines",
            "Short-pitching (chording) an alternator stator coil by 60° electrical (2/3 full pitch) completely eliminates which harmonic?",
            "2nd harmonic", "3rd harmonic", "5th harmonic", "7th harmonic", 1,
            "Pitch factor k_pn = cos(n × α/2). For α = 60°, k_p3 = cos(3 × 30°) = cos 90° = 0 (3rd harmonic eliminated)."
        ),
        topicMcq(
            "sync_p1_q05", "ee_05_machines",
            "To completely eliminate the 5th harmonic from an alternator's phase EMF, the coil should be short-pitched by:",
            "60° electrical (2/3 pitch)", "36° electrical (4/5 pitch)", "18° electrical", "90° electrical", 1,
            "k_p5 = cos(5 × α/2) = 0 → 5 α/2 = 90° → α = 36° electrical (coil span = 144° = 4/5 pole pitch)."
        ),
        topicMcq(
            "sync_p1_q06", "ee_05_machines",
            "For an alternator supplying a purely ZERO POWER FACTOR LAGGING load, armature reaction is:",
            "Purely cross-magnetizing", "Purely demagnetizing", "Purely magnetizing", "Zero", 1,
            "At ZPF lagging (current lags E_0 by 90°), armature MMF directly opposes main field poles (purely demagnetizing)."
        ),
        topicMcq(
            "sync_p1_q07", "ee_05_machines",
            "For an alternator supplying a purely ZERO POWER FACTOR LEADING load, armature reaction is:",
            "Purely demagnetizing", "Purely magnetizing (aids main flux)", "Purely cross-magnetizing", "Always zero", 1,
            "At ZPF leading in a generator, armature MMF reinforces the main field flux, causing terminal voltage to rise on load."
        ),
        topicMcq(
            "sync_p1_q08", "ee_05_machines",
            "At UNITY power factor load, armature reaction in an alternator is:",
            "Purely demagnetizing", "Purely magnetizing", "Cross-magnetizing (distorting)", "Zero", 2,
            "At UPF, armature MMF is 90° displaced from the main field axis—cross-magnetizing (wave-shape distorting)."
        ),
        topicMcq(
            "sync_p1_q09", "ee_05_machines",
            "Which method of finding alternator voltage regulation is known as the 'pessimistic' method because it gives higher regulation than actual?",
            "MMF (ampere-turn) method", "Synchronous impedance (EMF) method", "Potier triangle (ZPF) method", "ASA method", 1,
            "The EMF method uses unsaturated/saturated Z_s and overestimates armature reaction, giving pessimistically high regulation."
        ),
        topicMcq(
            "sync_p1_q10", "ee_05_machines",
            "Which method of alternator voltage regulation is the most accurate because it separates leakage reactance X_l from armature reaction MMF?",
            "EMF method", "MMF method", "ZPF (Potier triangle) method", "Brake test", 2,
            "Potier ZPF test accurately separates armature leakage reactance drop (Potier reactance X_p) from demagnetizing MMF."
        ),
        topicMcq(
            "sync_p1_q11", "ee_05_machines",
            "Short-Circuit Ratio (SCR) of a synchronous generator is defined as:",
            "I_sc / I_rated", "Field current for rated OC voltage / Field current for rated SC current", "1 / X_d(pu) approx (reciprocal of direct-axis synchronous reactance)", "Both (B) and (C)", 3,
            "SCR = I_f(rated V_oc) / I_f(rated I_sc) = 1 / X_d(sat, pu)."
        ),
        topicMcq(
            "sync_p1_q12", "ee_05_machines",
            "Which of the following is NOT an essential condition for synchronizing an incoming alternator to infinite busbars?",
            "Same terminal voltage magnitude", "Same frequency", "Same phase sequence and zero phase angle difference", "Same kVA rating as the bus generators", 3,
            "Identical kVA rating is NOT required for synchronization; voltage, frequency, phase sequence, and phase alignment are essential."
        ),
        topicMcq(
            "sync_p1_q13", "ee_05_machines",
            "Two identical alternators operate in parallel. Changing the DC field excitation of one alternator primarily changes its:",
            "Active power (MW) output", "Frequency", "Reactive power (MVAR) sharing and power factor", "Mechanical turbine torque", 2,
            "Excitation controls reactive power (kVAR) and power factor; prime-mover governor/steam input controls active power (kW)."
        ),
        topicMcq(
            "sync_p1_q14", "ee_05_machines",
            "To increase the ACTIVE power (kW) delivered by an alternator connected to an infinite bus, you must:",
            "Increase its DC field current", "Increase prime-mover mechanical torque input (open throttle/steam valve)", "Decrease terminal voltage", "Open damper bars", 1,
            "On an infinite bus (fixed V and f), real power P depends directly on prime-mover input via torque angle δ."
        ),
        topicMcq(
            "sync_p1_q15", "ee_05_machines",
            "For a cylindrical-rotor synchronous machine, maximum steady-state power (pull-out power) occurs at torque angle δ equal to:",
            "0°", "45°", "90°", "180°", 2,
            "P = (E_f V / X_s) sin δ, reaching maximum when sin δ = 1 → δ = 90°."
        ),
        topicMcq(
            "sync_p1_q16", "ee_05_machines",
            "A synchronous motor operates at a LEADING power factor when it is:",
            "Under-excited", "Normally excited", "Over-excited (E_b cos δ > V)", "Unexcited", 2,
            "Over-excitation raises back EMF E_b so the motor draws leading reactive current, acting as a synchronous condenser."
        ),
        topicMcq(
            "sync_p1_q17", "ee_05_machines",
            "What happens to armature current I_a of a synchronous motor at constant shaft load as DC field excitation I_f is varied from under- to over-excited?",
            "It increases continuously", "It drops to a minimum at unity p.f., then rises again (V-curve)", "It decreases to zero", "It stays constant", 1,
            "Plotting I_a versus I_f yields the V-curve, with minimum armature current at unity power factor."
        ),
        topicMcq(
            "sync_p1_q18", "ee_05_machines",
            "What do the 'inverted V-curves' of a synchronous motor plot?",
            "Speed vs load", "Power factor (cos φ) vs DC field current I_f", "Efficiency vs voltage", "Torque vs slip", 1,
            "Inverted V-curves plot power factor vs field current, peaking at 1.0 (UPF) at normal excitation."
        ),
        topicMcq(
            "sync_p1_q19", "ee_05_machines",
            "Damper windings placed in the pole shoes of a synchronous motor serve to:",
            "Increase field losses", "Damp out rotor oscillations (hunting) AND provide squirrel-cage starting torque", "Eliminate slip rings", "Increase synchronous reactance", 1,
            "Damper bars produce induction torque during speed swings (suppressing hunting) and allow self-starting as an IM."
        ),
        topicMcq(
            "sync_p1_q20", "ee_05_machines",
            "Why is an unexcited 3-phase synchronous motor NOT self-starting?",
            "Alternating stator poles swap every half cycle faster than rotor inertia can follow", "Zero air-gap exists", "Brush friction is infinite", "Stator winding is open", 0,
            "Stator RMF sweeps past stationary rotor poles before heavy rotor inertia can accelerate, giving zero average torque."
        ),
        topicMcq(
            "sync_p1_q21", "ee_05_machines",
            "What is a 'synchronous condenser'?",
            "A high-voltage capacitor bank", "An over-excited synchronous motor running at no mechanical load to supply leading kVAR", "An under-excited alternator", "A DC shunt motor", 1,
            "Running uncoupled and over-excited on the grid, it acts like a controllable shunt capacitor improving system p.f."
        ),
        topicMcq(
            "sync_p1_q22", "ee_05_machines",
            "In a 3-dark-lamp / 2-bright-1-dark synchronizing panel, all lamps flickering rapidly indicates:",
            "Wrong voltage magnitude", "Frequency difference between incoming alternator and bus", "Correct phase match", "Damper winding failure", 1,
            "Beat frequency of lamp flickering equals Δf = |f_gen − f_bus|; slow flickering or stationary dark/bright signals matching speed."
        ),
        topicMcq(
            "sync_p1_q23", "ee_05_machines",
            "If an alternator armature resistance is negligible and synchronous reactance X_s = 10 Ω/phase, what is the induced EMF equation factor per phase at zero load?",
            "V_t + I_a X_s (phasor sum)", "V_t − I_a X_s", "I_a R_a only", "0", 0,
            "E_f = V_t + j I_a X_s phasorially for a synchronous generator."
        ),
        topicMcq(
            "sync_p1_q24", "ee_05_machines",
            "Negative voltage regulation in an alternator occurs when the load power factor is sufficiently:",
            "Lagging", "Unity", "Leading", "Zero", 2,
            "At leading p.f., armature reaction is magnetizing, making full-load terminal voltage V > no-load EMF E_0 → negative regulation."
        ),
        topicMcq(
            "sync_p1_q25", "ee_05_machines",
            "Which parameter increases when Short-Circuit Ratio (SCR) of an alternator is HIGH?",
            "Voltage regulation increases (worsens)", "Stability increases and physical machine size increases", "Armature reaction increases", "Efficiency drops to zero", 1,
            "High SCR means low X_s, smaller voltage drop, and higher synchronizing power / steady-state stability (larger air-gap, costlier)."
        ),
        topicMcq(
            "sync_p1_q26", "ee_05_machines",
            "During starting of a synchronous motor using damper windings (induction mode), how must the DC field winding be connected initially?",
            "Open-circuited completely", "Shorted through a field discharge resistor to prevent dangerous high induced voltage", "Connected immediately to max DC excitation", "Shorted across the 3-phase mains", 1,
            "At high starting slip, rotating stator flux induces huge AC voltage in high-turns field coils; a discharge resistor protects insulation."
        ),
        topicMcq(
            "sync_p1_q27", "ee_05_machines",
            "In a salient-pole synchronous machine, even with ZERO DC field excitation (I_f = 0), a small torque still exists if power is non-zero due to:",
            "Reluctance torque (proportional to sin 2δ)", "Brush drop", "Eddy currents only", "Hysteresis loss", 0,
            "Salient poles have X_d > X_q, producing reluctance torque proportional to (1/X_q − 1/X_d) sin(2δ)."
        ),
        topicMcq(
            "sync_p1_q28", "ee_05_machines",
            "What causes 'hunting' (phase swinging) in a synchronous machine?",
            "Sudden changes in mechanical load or prime-mover torque", "Excessive oil temperature", "Using 50 Hz instead of 60 Hz", "Opening voltmeter circuit", 0,
            "Sudden torque/load steps cause rotor torque angle δ to oscillate around its new equilibrium value (hunting)."
        ),
        topicMcq(
            "sync_p1_q29", "ee_05_machines",
            "What is the distribution (breadth) factor k_d for a uniformly distributed 3-phase stator winding with 60° phase spread (m → ∞)?",
            "1.000", "0.955 (3/π)", "0.866", "0.707", 1,
            "For 60° spread (π/3 rad) and m → ∞, k_d = sin(π/6) / (π/6) = 0.5 / (π/6) = 3/π = 0.955."
        ),
        topicMcq(
            "sync_p1_q30", "ee_05_machines",
            "A synchronous motor running at constant frequency 50 Hz is loaded from no-load to full-load. Its average steady-state speed:",
            "Drops by 5%", "Increases by 2%", "Remains strictly constant at synchronous speed N_s", "Varies inversely with excitation", 2,
            "Only torque angle δ increases with load; average shaft speed stays strictly locked at N_s = 120f/P."
        )
    )

    val paper2Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "sync_p2_q01", "ee_05_machines",
            "Calculate the frequency of voltage generated by an 8-pole alternator running at 750 rpm.",
            "25 Hz", "50 Hz", "60 Hz", "100 Hz", 1,
            "f = P N / 120 = (8 × 750) / 120 = 6000 / 120 = 50 Hz."
        ),
        topicMcq(
            "sync_p2_q02", "ee_05_machines",
            "Distribution factor (k_d) of an alternator winding is ALWAYS:",
            "Greater than 1", "Equal to 2", "Less than or equal to 1", "Zero", 2,
            "Distributed coil EMFs add vectorially rather than arithmetically, so k_d <= 1 (reduces harmonics & improves cooling)."
        ),
        topicMcq(
            "sync_p2_q03", "ee_05_machines",
            "Which harmonic cannot be eliminated by 3-phase star or delta line-to-line connection?",
            "3rd harmonic", "9th harmonic", "5th and 7th harmonics", "15th harmonic", 2,
            "Triplen harmonics (3rd, 9th, 15th) are in phase across all 3 phases and cancel in line-to-line voltages; 5th & 7th do not cancel."
        ),
        topicMcq(
            "sync_p2_q04", "ee_05_machines",
            "Why is an alternator's stator core built with fractional-slot windings or skewed slots?",
            "To increase 3rd harmonics", "To minimize tooth/slot harmonics in voltage waveform", "To reduce mechanical strength", "To double the frequency", 1,
            "Fractional-slot windings and slot skewing reduce high-frequency tooth ripple harmonics."
        ),
        topicMcq(
            "sync_p2_q05", "ee_05_machines",
            "For a synchronous generator, armature reaction at 0.8 power factor LAGGING is:",
            "Purely cross-magnetizing", "Partly demagnetizing and partly cross-magnetizing", "Partly magnetizing and partly cross-magnetizing", "Purely magnetizing", 1,
            "Lagging current has an in-phase component (cross-magnetizing) and a quadrature lagging component (demagnetizing)."
        ),
        topicMcq(
            "sync_p2_q06", "ee_05_machines",
            "Which voltage regulation method for alternators is known as the 'optimistic' method because it gives lower regulation than actual?",
            "EMF (synchronous impedance) method", "MMF (ampere-turn) method", "Potier ZPF method", "Blondel two-reaction method", 1,
            "MMF method uses saturated air-gap slope rather than actual leakage reactance, giving optimistically lower regulation."
        ),
        topicMcq(
            "sync_p2_q07", "ee_05_machines",
            "In a salient-pole synchronous machine, how does direct-axis reactance X_d compare with quadrature-axis reactance X_q?",
            "X_d < X_q", "X_d > X_q", "X_d = X_q", "X_d = 0", 1,
            "Direct axis aligns with the pole face (small air-gap, low reluctance → higher inductance X_d) vs interpolar space (X_q)."
        ),
        topicMcq(
            "sync_p2_q08", "ee_05_machines",
            "The Slip Test on a salient-pole synchronous machine is used to measure:",
            "Core loss and friction loss", "Direct-axis (X_d) and quadrature-axis (X_q) synchronous reactances", "Coil pitch factor", "Oil dielectric strength", 1,
            "Driving the unexcited rotor just below N_s with low AC on stator gives V_max/I_min = X_d and V_min/I_max = X_q."
        ),
        topicMcq(
            "sync_p2_q09", "ee_05_machines",
            "A synchronous generator delivers rated output at 0.8 lagging p.f. If the prime-mover governor trips (steam input goes to zero) while DC excitation stays on, the machine runs as:",
            "An induction generator", "An unloaded synchronous motor drawing small losses from the grid", "A dead short-circuit", "Stops immediately", 1,
            "Without mechanical input, the machine smoothly transitions to synchronous motoring at zero shaft load (protected by reverse-power relay)."
        ),
        topicMcq(
            "sync_p2_q10", "ee_05_machines",
            "An under-excited synchronous motor running on no-load draws current at:",
            "Unity power factor", "Leading power factor", "Lagging power factor", "Zero current", 2,
            "When under-excited (E_b < V), the grid supplies extra magnetizing reactive power, so the motor runs at lagging p.f."
        ),
        topicMcq(
            "sync_p2_q11", "ee_05_machines",
            "In the 'three dark lamps' method of alternator synchronization, if all 3 lamps become dark and bright SIMULTANEOUSLY, it indicates:",
            "Phase sequence of the incoming machine MATCHES the busbar", "Wrong phase sequence", "Exciter failure", "Dead short-circuit", 0,
            "Simultaneous darkening/brightening of all 3 straight-connected lamps confirms identical phase sequence; close breaker when all 3 are dark."
        ),
        topicMcq(
            "sync_p2_q12", "ee_05_machines",
            "If two lamps go bright and one goes dark simultaneously in the 'two-bright, one-dark' synchronizing method at the instant of closing, what does it indicate?",
            "Wrong phase sequence", "Correct phase sequence and exact phase match (ready to close)", "180° phase error", "Voltage is zero", 1,
            "With crossed connection on 2 phases, correct phase alignment makes 1 lamp dark (matching phase) and 2 equally bright."
        ),
        topicMcq(
            "sync_p2_q13", "ee_05_machines",
            "A synchroscope pointer rotating slowly clockwise indicates that the incoming alternator is running:",
            "At exact bus frequency", "Slightly FASTER than the busbar frequency", "Slightly SLOWER than the busbar frequency", "In reverse phase sequence", 1,
            "Standard synchroscopes mark clockwise rotation as 'FAST' and anticlockwise as 'SLOW'; close at 12 o'clock."
        ),
        topicMcq(
            "sync_p2_q14", "ee_05_machines",
            "Why is cylindrical-rotor construction preferred for 2-pole turbo-alternators?",
            "Lower windage loss, uniform high-speed mechanical strength, and distributed field slots", "More poles fit easily", "It avoids slip rings", "Eliminates cooling fans", 0,
            "At 3000 rpm, projecting salient poles suffer immense centrifugal stress and excessive windage noise."
        ),
        topicMcq(
            "sync_p2_q15", "ee_05_machines",
            "Hydrogen cooling is used in large turbo-alternators (>100 MVA) instead of air mainly because hydrogen has:",
            "Lower thermal conductivity", "Higher thermal conductivity (~7× air), lower density (~1/14 windage loss), and prevents corona oxidation", "Higher viscosity", "Magnetic permeability > 100", 1,
            "Hydrogen cuts windage loss drastically (1/14th density of air) and improves heat transfer without oxygen-assisted insulation aging."
        ),
        topicMcq(
            "sync_p2_q16", "ee_05_machines",
            "If a 3-phase alternator is loaded with a capacitive load (leading power factor), its open-circuit EMF E_0 compared to terminal voltage V is generally:",
            "E_0 > V", "E_0 < V (negative voltage regulation)", "E_0 = 2V", "E_0 = 0", 1,
            "Leading current creates magnetizing armature reaction that boosts terminal voltage above E_0."
        ),
        topicMcq(
            "sync_p2_q17", "ee_05_machines",
            "What happens to the V-curve of a synchronous motor when the mechanical shaft load is INCREASED?",
            "It shifts UPWARD and slightly to the right", "It shifts downward to zero", "It becomes a horizontal straight line", "Minimum current occurs at 0.2 lagging p.f.", 0,
            "Higher shaft load requires larger in-phase armature current across all excitations, shifting the V-curve upward."
        ),
        topicMcq(
            "sync_p2_q18", "ee_05_machines",
            "A synchronous motor operates at unity power factor for a given load. If DC field excitation is now INCREASED without changing shaft load:",
            "Speed increases above N_s", "Motor power factor becomes LEADING and armature current increases", "Motor stalls immediately", "Power factor becomes lagging", 1,
            "Above normal (UPF) excitation, the over-excited motor draws leading reactive current, raising total I_a."
        ),
        topicMcq(
            "sync_p2_q19", "ee_05_machines",
            "Zero-power-factor characteristic (ZPFC) of an alternator is obtained by running it at rated speed and rated armature current with:",
            "A purely resistive load", "A purely inductive reactor (or under-excited synchronous motor) load", "Shorted terminals", "Open terminals", 1,
            "Purely inductive load keeps armature current at ~0 p.f. lagging while holding constant rated I_a."
        ),
        topicMcq(
            "sync_p2_q20", "ee_05_machines",
            "Sub-transient reactance X''_d is smaller than transient reactance X'_d and steady-state X_d because during the initial cycles:",
            "Armature resistance becomes zero", "Eddy/damper currents screen the flux out of the pole body and field circuit", "Frequency doubles", "Turbine accelerates infinitely", 1,
            "Just after a fault, induced currents in damper bars and field winding restrict flux paths, giving lowest reactance X''_d (highest initial fault current)."
        ),
        topicMcq(
            "sync_p2_q21", "ee_05_machines",
            "In a 3-phase synchronous motor, when the mechanical load exceeds maximum pull-out torque (δ > 90°):",
            "It runs smoothly at 50% speed", "It loses synchronism and stalls", "It turns into a DC shunt motor", "It improves system p.f. automatically", 1,
            "Beyond δ = 90°, electromagnetic torque falls below load torque, causing pole slipping and motor stalling."
        ),
        topicMcq(
            "sync_p2_q22", "ee_05_machines",
            "A 100 kVA, 50 Hz alternator has armature resistance R_a = 0.5 Ω and synchronous reactance X_s = 5 Ω per phase. Its synchronous impedance Z_s is approx:",
            "5.5 Ω", "5.02 Ω (√(0.5² + 5²))", "4.5 Ω", "10 Ω", 1,
            "Z_s = √(R_a² + X_s²) = √(0.25 + 25) = √25.25 ≈ 5.025 Ω."
        ),
        topicMcq(
            "sync_p2_q23", "ee_05_machines",
            "In a brushless excitation system for modern large alternators, DC field current is fed to the main rotor via:",
            "Carbon brushes and copper slip rings", "A shaft-mounted AC exciter and rotating diode rectifier (zero brushes)", "Mercury slip rings", "Capacitive coupling", 1,
            "Rotating armature of an inverted pilot exciter feeds rotating diodes mounted on the same shaft directly into the main field."
        ),
        topicMcq(
            "sync_p2_q24", "ee_05_machines",
            "During parallel operation of two alternators, synchronizing power coefficient P_s = dP/dδ is proportional to:",
            "1 / X_s", "X_s²", "Armature resistance R_a", "Zero at all angles", 0,
            "Since P = (EV/X_s) sin δ, differentiating gives dP/dδ = (EV/X_s) cos δ, proportional to 1/X_s (higher SCR = stronger synchronism)."
        ),
        topicMcq(
            "sync_p2_q25", "ee_05_machines",
            "For an alternator supplying a rated load, the angle between generated EMF E_f and terminal voltage V is called:",
            "Power factor angle φ", "Load / torque angle δ", "Brush lead angle", "Hysteresis angle", 1,
            "δ is the electrical torque/power angle between internal excitation phasor E_f and terminal voltage V."
        ),
        topicMcq(
            "sync_p2_q26", "ee_05_machines",
            "What is the relation between electrical angle θ_e and mechanical angle θ_m for a P-pole synchronous machine?",
            "θ_e = θ_m / P", "θ_e = (P / 2) × θ_m", "θ_e = 2 P × θ_m", "θ_e = θ_m", 1,
            "One pole pair corresponds to 360° electrical, so θ_e = (P / 2) × θ_m."
        ),
        topicMcq(
            "sync_p2_q27", "ee_05_machines",
            "How many slots per pole per phase (m) are present in a 3-phase, 4-pole alternator having 36 stator slots?",
            "2", "3", "4", "6", 1,
            "m = Slots / (Poles × Phases) = 36 / (4 × 3) = 36 / 12 = 3."
        ),
        topicMcq(
            "sync_p2_q28", "ee_05_machines",
            "In a 3-phase synchronous motor, why must DC field excitation be applied ONLY AFTER the motor reaches near synchronous speed (via damper starting)?",
            "Otherwise DC field would create alternating braking torque that opposes acceleration", "Because the grid voltage is DC", "To prevent core saturation", "To save power", 0,
            "Applying DC before reaching ~95% N_s produces pulsating zero-average torque and noisy vibration."
        ),
        topicMcq(
            "sync_p2_q29", "ee_05_machines",
            "Which type of synchronous motor uses a smooth chrome-steel rotor and develops torque due to magnetic hysteresis lag without DC excitation?",
            "Salient-pole motor", "Hysteresis motor", "Turbo-alternator", "Schrage motor", 1,
            "A hysteresis motor starts smoothly on eddy+hysteresis torque and locks noiselessly at synchronous speed."
        ),
        topicMcq(
            "sync_p2_q30", "ee_05_machines",
            "Which of the following is NOT true about an alternator's Open-Circuit Characteristic (OCC)?",
            "It plots open-circuit armature voltage vs DC field current at rated speed", "The lower straight portion is called the air-gap line", "Above the knee point, magnetic core saturation causes the curve to bend", "It is plotted with armature terminals short-circuited", 3,
            "OCC is recorded with armature terminals strictly open-circuited; short-circuit test produces the linear SCC."
        )
    )
}
