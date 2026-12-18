package com.example.data.exam

import com.example.data.model.PracticeQuestion

internal object TopicTestPowerElectronicsPapers {

    val paper1Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "pe_p1_q01", "ee_09_power_elec",
            "An SCR (Silicon Controlled Rectifier) has how many semiconductor layers and PN junctions?",
            "3 layers, 2 junctions", "4 layers (PNPN), 3 junctions", "2 layers, 1 junction", "4 layers, 4 junctions", 1,
            "An SCR is a 4-layer (P-N-P-N), 3-junction (J1, J2, J3), 3-terminal (Anode, Cathode, Gate) thyristor."
        ),
        topicMcq(
            "pe_p1_q02", "ee_09_power_elec",
            "In forward blocking mode of an SCR with positive anode-to-cathode voltage and zero gate current, which junction(s) are reverse-biased?",
            "J1 and J3", "Only middle junction J2", "All three junctions J1, J2, J3", "Only J3", 1,
            "In forward blocking, outer junctions J1 and J3 are forward-biased while the middle junction J2 is reverse-biased."
        ),
        topicMcq(
            "pe_p1_q03", "ee_09_power_elec",
            "Latching current (I_L) and holding current (I_H) of an SCR satisfy which relation?",
            "I_L is associated with turn-off and I_L < I_H",
            "I_L is associated with turn-on and I_L > I_H (typically I_L ≈ 2 to 3 × I_H)",
            "I_L = I_H always",
            "I_H > I_L always", 1,
            "Latching current (turn-on threshold after gate removal) is always greater than holding current (minimum current to keep SCR ON during turn-off)."
        ),
        topicMcq(
            "pe_p1_q04", "ee_09_power_elec",
            "In the two-transistor analogy of an SCR, regenerative turn-on occurs when the sum of common-base current gains (α₁ + α₂) approaches:",
            "0", "0.5", "1.0", "2.0", 2,
            "I_A = I_CBO / [1 − (α₁ + α₂)]; when α₁ + α₂ → 1, anode current rises regeneratively and latches ON."
        ),
        topicMcq(
            "pe_p1_q05", "ee_09_power_elec",
            "An RC snubber circuit (series R-C connected across anode and cathode of an SCR) protects the SCR against:",
            "High di/dt during turn-on",
            "High dv/dt false triggering during forward blocking",
            "Overcurrent in the load",
            "Reverse gate voltage", 1,
            "A parallel RC snubber limits the rate of rise of forward anode voltage (dv/dt); series inductor L limits di/dt."
        ),
        topicMcq(
            "pe_p1_q06", "ee_09_power_elec",
            "To protect an SCR from excessive rate of rise of anode current (di/dt) at turn-on, what is connected?",
            "Capacitor in parallel with SCR",
            "Small air-core inductor in series with the SCR",
            "Resistor across gate-cathode",
            "Zener diode across anode-cathode", 1,
            "A small series di/dt inductor opposes sudden current jump while gate turn-on spreads across the silicon wafer."
        ),
        topicMcq(
            "pe_p1_q07", "ee_09_power_elec",
            "Which device has a bidirectional V-I characteristic (conducts in both directions) and is commonly used in AC fan regulators and light dimmers?",
            "SCR", "GTO", "TRIAC", "Schottky diode", 2,
            "A TRIAC acts like two anti-parallel SCRs controlled by a single gate, conducting on both AC half-cycles."
        ),
        topicMcq(
            "pe_p1_q08", "ee_09_power_elec",
            "Among Power BJT, Power MOSFET, IGBT, and SCR, which device is voltage-controlled and capable of the highest switching frequency (> 100 kHz)?",
            "SCR", "Power BJT", "Power MOSFET", "GTO", 2,
            "Power MOSFET is a majority-carrier voltage-controlled device with zero minority-carrier storage delay, enabling > 100 kHz switching."
        ),
        topicMcq(
            "pe_p1_q09", "ee_09_power_elec",
            "An IGBT (Insulated Gate Bipolar Transistor) combines the best features of:",
            "SCR and TRIAC",
            "Power MOSFET (high-impedance voltage-controlled gate) and Power BJT (low on-state conduction drop)",
            "Zener diode and UJT",
            "DIAC and SCR", 1,
            "IGBT has MOSFET-like easy voltage gate drive and BJT-like low V_CE(sat) at high voltage/current ratings."
        ),
        topicMcq(
            "pe_p1_q10", "ee_09_power_elec",
            "In a UJT relaxation oscillator used to generate trigger pulses for an SCR, the UJT triggers when emitter voltage V_E reaches:",
            "0.7 V", "η V_BB + V_D (peak point voltage V_P)", "V_BB", "Zero", 1,
            "UJT enters negative-resistance conduction when emitter voltage reaches peak voltage V_P = η V_BB + V_D."
        ),
        topicMcq(
            "pe_p1_q11", "ee_09_power_elec",
            "Which SCR triggering method gives a firing angle range up to 180° (0° to 180°) cleanly, unlike simple R-triggering (limited to 0°–90°)?",
            "Pure resistive (R) triggering",
            "RC half-wave / full-wave phase-shift triggering",
            "Thermal triggering",
            "High-voltage breakdown triggering", 1,
            "Resistive triggering can only adjust α up to 90° because supply peaks at 90°; RC phase-shift triggering extends α smoothly up to 180°."
        ),
        topicMcq(
            "pe_p1_q12", "ee_09_power_elec",
            "What is the primary purpose of a pulse transformer in an SCR gate drive circuit?",
            "To rectify AC input",
            "To provide galvanic electrical isolation between low-power control electronics and high-voltage power circuit",
            "To act as a snubber capacitor",
            "To reduce SCR holding current", 1,
            "Pulse transformers isolate the control PCB from high-voltage mains while delivering sharp high-frequency gate pulse trains."
        ),
        topicMcq(
            "pe_p1_q13", "ee_09_power_elec",
            "In a single-phase full-wave controlled bridge rectifier (2-pulse) feeding an R load with peak AC voltage V_m and firing angle α, the average DC output voltage is:",
            "(V_m / π)(1 + cos α)",
            "(2 V_m / π) cos α",
            "(V_m / 2π)(1 + cos α)",
            "(V_m / π) sin α", 0,
            "For an R load (or RL with freewheeling diode), V_o = (V_m / π)(1 + cos α). For continuous current in RL load without FWD, V_o = (2V_m / π) cos α."
        ),
        topicMcq(
            "pe_p1_q14", "ee_09_power_elec",
            "For a single-phase fully controlled bridge rectifier feeding a highly inductive load (continuous current, no freewheeling diode), if firing angle α > 90°, the converter operates in:",
            "Rectifier mode",
            "Inversion mode (power fed back from DC side to AC mains)",
            "Discontinuous current mode",
            "Short-circuit mode", 1,
            "With V_o = (2 V_m / π) cos α, when α > 90°, cos α < 0 so V_o reverses sign while I_o > 0 → power flows back to AC source (line-commutated inverter)."
        ),
        topicMcq(
            "pe_p1_q15", "ee_09_power_elec",
            "Connecting a freewheeling diode (FWD) across a highly inductive load fed by a controlled rectifier:",
            "Decreases load current",
            "Prevents negative output voltage spikes, improves input power factor, and reduces load current ripple",
            "Causes immediate SCR damage",
            "Doubles the average output voltage at α = 0°", 1,
            "FWD provides a bypass path for inductive load current when supply polarity reverses, eliminating negative output voltage periods and improving PF."
        ),
        topicMcq(
            "pe_p1_q16", "ee_09_power_elec",
            "What is the effect of source inductance L_s (overlap angle μ) on a phase-controlled rectifier?",
            "Increases average DC output voltage",
            "Reduces average DC output voltage by an overlap drop",
            "Eliminates third harmonics",
            "Increases firing angle range past 180°", 1,
            "Source inductance prevents instantaneous current transfer (commutation overlap μ), causing an average DC voltage drop proportional to I_o × ωL_s."
        ),
        topicMcq(
            "pe_p1_q17", "ee_09_power_elec",
            "A 3-phase full-wave controlled bridge rectifier (6-pulse) has a ripple frequency equal to:",
            "f_s (50 Hz)", "2 f_s (100 Hz)", "3 f_s (150 Hz)", "6 f_s (300 Hz)", 3,
            "A 6-pulse 3-phase full converter produces 6 output pulses per AC cycle, giving ripple frequency 6 f_s = 300 Hz."
        ),
        topicMcq(
            "pe_p1_q18", "ee_09_power_elec",
            "For a 3-phase half-wave (3-pulse) controlled rectifier with resistive load, continuous output voltage is obtained for firing angle:",
            "0° ≤ α ≤ 30°", "0° ≤ α ≤ 90°", "0° ≤ α ≤ 150°", "90° ≤ α ≤ 180°", 0,
            "Each SCR conducts from 30° + α; output voltage drops to zero at 180°, so for α > 30° load current becomes discontinuous for R load."
        ),
        topicMcq(
            "pe_p1_q19", "ee_09_power_elec",
            "What does a single-phase semiconverter (half-controlled bridge: 2 SCRs + 2 diodes) achieve compared to a full converter?",
            "Allows 2-quadrant operation with negative output voltage",
            "Allows 1-quadrant operation only (V_o ≥ 0) because diodes provide automatic freewheeling",
            "Requires 4 pulse transformers",
            "Gives 6-pulse output", 1,
            "In a semiconverter, the diodes prevent V_o from going negative (no inversion mode), giving simpler 1-quadrant control with better PF than full converter without FWD."
        ),
        topicMcq(
            "pe_p1_q20", "ee_09_power_elec",
            "Natural (line) commutation is possible when the input supply is:",
            "Pure DC battery", "AC mains voltage", "Capacitor bank only", "High-resistance load", 1,
            "AC mains naturally reverses polarity every half-cycle, turning OFF conducting thyristors without external commutation circuits."
        ),
        topicMcq(
            "pe_p1_q21", "ee_09_power_elec",
            "Which forced commutation method turns OFF an SCR using a series resonant RLC load circuit (underdamped load current naturally drops to zero)?",
            "Class A (Self-commutation / Load commutation)",
            "Class B (Resonant pulse)",
            "Class C (Complementary commutation)",
            "Class F (Line commutation)", 0,
            "Class A commutation uses a series RLC underdamped load so the current swings naturally to zero after one half-cycle."
        ),
        topicMcq(
            "pe_p1_q22", "ee_09_power_elec",
            "Class C forced commutation is also known as:",
            "Line commutation",
            "Complementary commutation (turning ON one SCR turns OFF the other via a capacitor)",
            "Impulse commutation",
            "External pulse commutation", 1,
            "In Class C, two main SCRs complement each other: firing one places a charged capacitor across the other to force it off."
        ),
        topicMcq(
            "pe_p1_q23", "ee_09_power_elec",
            "When two SCRs are connected in series to handle high voltage, why are static equalizing resistors and dynamic RC networks connected across each SCR?",
            "To double current rating",
            "To ensure equal sharing of steady-state blocking voltage and transient recovery/dv/dt voltages",
            "To eliminate the gate terminal",
            "To reduce switching frequency", 1,
            "Because SCRs have unequal leakage currents and reverse-recovery charges, parallel resistors equalize static blocking voltage and RC networks balance dynamic voltage."
        ),
        topicMcq(
            "pe_p1_q24", "ee_09_power_elec",
            "A 1-phase full converter feeds an RLE load from a 230 V, 50 Hz AC supply with continuous load current at α = 60°. What is the average DC output voltage V_o?",
            "≈ 207 V", "≈ 103.5 V", "≈ 162.6 V", "≈ 0 V", 1,
            "V_o = (2 V_m / π) cos α = (2 × 230√2 / π) × cos 60° = 207.1 × 0.5 ≈ 103.5 V."
        ),
        topicMcq(
            "pe_p1_q25", "ee_09_power_elec",
            "If the firing angle of a 1-phase full-wave controlled rectifier with R load is α = 0°, the DC output voltage is:",
            "0.45 V_rms", "0.90 V_rms", "1.414 V_rms", "1.35 V_rms", 1,
            "V_o = (V_m / π)(1 + cos 0°) = 2 V_m / π = (2√2 / π) V_rms ≈ 0.90 V_rms."
        ),
        topicMcq(
            "pe_p1_q26", "ee_09_power_elec",
            "Which semiconductor switch can be turned OFF simply by applying a negative gate current pulse without needing external forced-commutation circuitry?",
            "Conventional SCR", "GTO (Gate Turn-Off Thyristor)", "DIAC", "Standard power diode", 1,
            "A GTO thyristor can be both turned ON with a positive gate pulse and turned OFF with a strong negative gate current pulse."
        ),
        topicMcq(
            "pe_p1_q27", "ee_09_power_elec",
            "What is the thermal limitation of a power semiconductor device measured against so the junction does not overheat?",
            "Latching current",
            "Maximum junction temperature T_j(max) via thermal resistance R_θJC + R_θCS + R_θSA",
            "Reverse breakdown voltage only",
            "Gate threshold voltage", 1,
            "Heat sinks reduce case-to-ambient thermal resistance R_θCA so junction temperature stays below T_j(max) (~125–150 °C)."
        ),
        topicMcq(
            "pe_p1_q28", "ee_09_power_elec",
            "A DIAC is essentially a:",
            "Unidirectional 3-terminal thyristor",
            "Bidirectional 2-terminal breakover trigger diode with no gate",
            "Voltage-controlled transistor",
            "Rectifier diode for high currents", 1,
            "A DIAC has no gate; it switches symmetrically once AC capacitor voltage reaches its breakover voltage (~30 V), triggering a TRIAC."
        ),
        topicMcq(
            "pe_p1_q29", "ee_09_power_elec",
            "Which statement is NOT true regarding a Dual Converter?",
            "It consists of two full converters connected in anti-parallel",
            "It provides 4-quadrant DC motor operation (forward/reverse motoring and braking)",
            "It converts DC to high-frequency AC only",
            "In circulating-current mode, a reactor is needed between the two converters", 2,
            "A dual converter is a 4-quadrant AC-to-DC reversible drive converter (both positive/negative voltage and current), not a DC-to-AC inverter."
        ),
        topicMcq(
            "pe_p1_q30", "ee_09_power_elec",
            "In a 1-phase full bridge rectifier with purely resistive load, what is the Form Factor at α = 0°?",
            "1.0", "1.11 (π / 2√2)", "1.414", "1.57", 1,
            "V_rms = V_m/√2, V_avg = 2V_m/π → Form Factor = V_rms / V_avg = π / (2√2) ≈ 1.11."
        )
    )

    val paper2Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "pe_p2_q01", "ee_09_power_elec",
            "A DC-to-DC step-down (Buck) chopper converts a fixed DC voltage V_s to an average output voltage V_o equal to:",
            "V_s / (1 − D)", "D × V_s", "V_s / D", "(1 − D) × V_s", 1,
            "In a buck chopper with duty cycle D = T_on / T (0 ≤ D ≤ 1), V_o = D × V_s ≤ V_s."
        ),
        topicMcq(
            "pe_p2_q02", "ee_09_power_elec",
            "A step-down chopper operates from a 200 V DC battery at 1 kHz with ON-time T_on = 0.3 ms. What is the average load voltage?",
            "30 V", "60 V", "140 V", "333 V", 1,
            "T = 1/1000 s = 1.0 ms; D = 0.3 / 1.0 = 0.3; V_o = 0.3 × 200 = 60 V."
        ),
        topicMcq(
            "pe_p2_q03", "ee_09_power_elec",
            "In an ideal step-up (Boost) chopper operating in continuous conduction mode with duty ratio D = 0.6 and input V_s = 40 V, the output voltage V_o is:",
            "24 V", "66.7 V", "100 V", "160 V", 2,
            "For Boost converter: V_o = V_s / (1 − D) = 40 / (1 − 0.6) = 40 / 0.4 = 100 V."
        ),
        topicMcq(
            "pe_p2_q04", "ee_09_power_elec",
            "Which chopper configuration can provide both step-up and step-down output voltage (with inverted polarity) from a single DC source?",
            "Type-A chopper", "Buck-Boost chopper", "Single-quadrant buck", "AC phase controller", 1,
            "Buck-Boost gives V_o = − V_s × D / (1 − D): steps down for D < 0.5 and steps up for D > 0.5."
        ),
        topicMcq(
            "pe_p2_q05", "ee_09_power_elec",
            "In DC chopper control, Time Ratio Control (TRC) can be achieved by:",
            "Only changing input battery voltage",
            "PWM (constant frequency, variable T_on) or FM (variable frequency, constant T_on/T_off)",
            "Changing the firing angle of diodes",
            "Inserting a series transformer", 1,
            "TRC regulates duty cycle D either by PWM (fixed T, vary T_on) or variable-frequency modulation."
        ),
        topicMcq(
            "pe_p2_q06", "ee_09_power_elec",
            "A Type-C (two-quadrant Type-A/B) chopper operates in which quadrants of the V_o – I_o plane?",
            "First quadrant only (V_o > 0, I_o > 0)",
            "First and Second quadrants (V_o > 0, I_o can reverse — motoring + regenerative braking)",
            "Third and Fourth quadrants only",
            "Second and Fourth quadrants", 1,
            "Class C chopper keeps V_o positive while allowing I_o positive (motoring, Q1) or negative (regenerative braking, Q2)."
        ),
        topicMcq(
            "pe_p2_q07", "ee_09_power_elec",
            "A Type-E chopper allows operation in:",
            "First quadrant only", "All four quadrants (forward & reverse motoring and braking)", "Second quadrant only", "Single AC half-cycle", 1,
            "A 4-switch H-bridge Type-E chopper provides full 4-quadrant control of DC motors."
        ),
        topicMcq(
            "pe_p2_q08", "ee_09_power_elec",
            "For a single-phase half-bridge voltage source inverter (VSI) with DC input V_s and square-wave output, the peak amplitude of the output square wave is:",
            "V_s", "V_s / 2", "2 V_s", "V_s / √2", 1,
            "In a half-bridge VSI using a split DC capacitor bank, output switches between +V_s/2 and −V_s/2."
        ),
        topicMcq(
            "pe_p2_q09", "ee_09_power_elec",
            "For a single-phase full-bridge VSI with DC supply V_s = 100 V (square wave output), what is the RMS value of the fundamental output voltage V_o1?",
            "45 V", "90 V (4 V_s / π√2 = 2√2 V_s / π)", "100 V", "141.4 V", 1,
            "Fourier fundamental RMS of a full-bridge ±V_s square wave is (4 V_s / π) / √2 ≈ 0.9003 × V_s ≈ 90 V."
        ),
        topicMcq(
            "pe_p2_q10", "ee_09_power_elec",
            "In a 3-phase 180° conduction mode Voltage Source Inverter, how many switches conduct at any given instant?",
            "1 switch", "2 switches", "3 switches (one from upper or lower group in each leg)", "6 switches", 2,
            "In 180° mode, 3 switches conduct at every instant (60° steps), creating a 6-step line-to-line quasi-square waveform."
        ),
        topicMcq(
            "pe_p2_q11", "ee_09_power_elec",
            "In a 3-phase 120° conduction mode VSI, how many switches conduct simultaneously and what is the primary advantage over 180° mode?",
            "3 switches; higher output voltage",
            "2 switches; provides a 60° dead-band preventing shoot-through faults in the same leg",
            "4 switches; eliminates all harmonics",
            "1 switch; zero switching loss", 1,
            "In 120° mode only 2 switches conduct at once, leaving 60° off-time between upper and lower devices of a leg to avoid short-circuiting the DC bus."
        ),
        topicMcq(
            "pe_p2_q12", "ee_09_power_elec",
            "What is the fundamental RMS line-to-line voltage of a 3-phase 180° mode VSI with DC link voltage V_s?",
            "0.78 V_s ((√6 / π) V_s)",
            "0.90 V_s",
            "0.50 V_s",
            "1.11 V_s", 0,
            "In 180° mode 3-phase VSI, V_L(rms) = √(2/3) V_s = 0.8165 V_s and fundamental V_L1(rms) = (√6 / π) V_s ≈ 0.78 V_s."
        ),
        topicMcq(
            "pe_p2_q13", "ee_09_power_elec",
            "Which harmonics are naturally absent in the 3-phase line-to-line output voltage of a balanced 6-step VSI?",
            "5th and 7th harmonics",
            "All triplen harmonics (3rd, 9th, 15th, etc.)",
            "11th and 13th harmonics",
            "Fundamental frequency", 1,
            "In a balanced 3-phase system, co-phasal triplen harmonics (3n) cancel out in line-to-line voltages."
        ),
        topicMcq(
            "pe_p2_q14", "ee_09_power_elec",
            "Sinusoidal Pulse Width Modulation (SPWM) in inverters is used primarily to:",
            "Increase 3rd harmonic distortion",
            "Control both output voltage magnitude (via modulation index) and push dominant harmonics to high frequencies easily filtered",
            "Eliminate DC link capacitors completely",
            "Convert AC to DC", 1,
            "SPWM compares a reference sine wave with a high-frequency triangle carrier to smoothly vary V/f and push harmonics near carrier frequency."
        ),
        topicMcq(
            "pe_p2_q15", "ee_09_power_elec",
            "In SPWM, the amplitude modulation index m_a is defined as:",
            "f_carrier / f_reference",
            "V_ref(peak) / V_carrier(peak)",
            "V_dc / V_ac",
            "T_on / T_off", 1,
            "Modulation index m_a = A_r / A_c; in the linear region (m_a ≤ 1), fundamental output voltage is directly proportional to m_a."
        ),
        topicMcq(
            "pe_p2_q16", "ee_09_power_elec",
            "A cycloconverter directly converts:",
            "Fixed DC to variable DC",
            "AC at one frequency to AC at a lower variable frequency in a single stage (without DC link)",
            "Fixed DC to variable AC",
            "Single-phase AC to high-voltage DC", 1,
            "A cycloconverter is a single-stage AC-to-AC frequency changer normally used for step-down frequency (e.g., 50 Hz → 0–16 Hz) in high-power slow-speed drives."
        ),
        topicMcq(
            "pe_p2_q17", "ee_09_power_elec",
            "For a 1-phase AC voltage controller (two anti-parallel SCRs) feeding a resistive load from supply V_rms with firing angle α, the output RMS voltage V_o(rms) is:",
            "V_rms √[ (1 / π)(π − α + (sin 2α) / 2) ]",
            "V_rms cos α",
            "(2√2 / π) V_rms cos α",
            "V_rms (1 − α/π)", 0,
            "Integrating v² over [α, π] gives V_o(rms) = V_rms √[(π − α + 0.5 sin 2α) / π]."
        ),
        topicMcq(
            "pe_p2_q18", "ee_09_power_elec",
            "In integral-cycle (on-off) AC power control used for industrial furnaces/heaters, compared to phase-angle control:",
            "Harmonics and RFI at switching instants are greatly reduced because thyristors turn ON at voltage zero-crossings",
            "Output power cannot be controlled",
            "Switching loss increases 10 times",
            "It only works on DC supply", 0,
            "Integral-cycle control switches whole AC cycles ON and OFF at zero-voltage crossings, eliminating severe dv/dt RFI harmonics in high-thermal-inertia loads."
        ),
        topicMcq(
            "pe_p2_q19", "ee_09_power_elec",
            "For speed control of a 3-phase squirrel-cage induction motor below base speed using a VSI (VFD), what must be kept constant to maintain rated air-gap flux and torque?",
            "V × f product", "V / f ratio", "f / V ratio", "V² / f ratio", 1,
            "Since induced stator EMF E ≈ 4.44 f N Φ_m, maintaining V / f = constant keeps magnetic flux Φ_m and breakdown torque constant below base speed."
        ),
        topicMcq(
            "pe_p2_q20", "ee_09_power_elec",
            "In V/f control of an induction motor at very low frequencies (< 5 Hz), why is a small 'voltage boost' applied?",
            "To reduce motor speed to zero",
            "To compensate for stator winding resistance drop (I_s R_s) which becomes significant relative to low V",
            "To weaken magnetic flux",
            "To prevent regenerative braking", 1,
            "At low frequency, V is small while I R_s drop remains significant, so extra voltage boost preserves nominal air-gap flux and starting torque."
        ),
        topicMcq(
            "pe_p2_q21", "ee_09_power_elec",
            "Static Kramer drive for speed control of a slip-ring induction motor works by:",
            "Inserting resistances in the stator",
            "Recovering slip power from the rotor via a diode bridge + inverter back to the AC mains (sub-synchronous speed control)",
            "Using a DC series motor coupled to rotor",
            "Changing the number of stator poles continuously", 1,
            "Static Kramer drive rectifies rotor slip power and feeds it back to AC supply through a line-commutated inverter, giving efficient sub-synchronous control."
        ),
        topicMcq(
            "pe_p2_q22", "ee_09_power_elec",
            "Static Scherbius drive differs from Static Kramer drive because it uses a cycloconverter or dual converter in the rotor circuit to permit:",
            "Sub-synchronous speed only",
            "Both sub-synchronous AND super-synchronous speed control (bidirectional slip power flow)",
            "No-load starting only",
            "DC motor braking", 1,
            "Static Scherbius allows bidirectional slip power flow in the rotor circuit, controlling speed both below and above synchronous speed."
        ),
        topicMcq(
            "pe_p2_q23", "ee_09_power_elec",
            "Which semiconductor power drive is used to vary the speed of a DC separately excited motor smoothly ABOVE base speed?",
            "Armature voltage control with full converter",
            "Field current weakening using a controlled converter in the field circuit",
            "Increasing armature series inductor",
            "Using a 120° VSI in the armature", 1,
            "Armature voltage control adjusts speed 0 → base speed (constant torque); field converter weakening gives speed > base speed (constant power)."
        ),
        topicMcq(
            "pe_p2_q24", "ee_09_power_elec",
            "In a 4-quadrant chopper feeding a DC motor, Quadrant II (V_o > 0, I_o < 0) corresponds to:",
            "Forward motoring",
            "Forward regenerative braking (motor acts as generator returning power to DC bus)",
            "Reverse motoring",
            "Reverse braking", 1,
            "Q1: Forward motoring (+V, +I); Q2: Forward regen braking (+V, −I); Q3: Reverse motoring (−V, −I); Q4: Reverse braking (−V, +I)."
        ),
        topicMcq(
            "pe_p2_q25", "ee_09_power_elec",
            "Which of the following is NOT true about a Current Source Inverter (CSI) compared to a Voltage Source Inverter (VSI)?",
            "CSI is fed from a constant current source (large DC link inductor)",
            "CSI is inherently short-circuit proof against load/leg faults",
            "CSI output current waveform is independent of load",
            "CSI needs no feedback diodes and works without a DC link inductor", 3,
            "A CSI MUST have a large DC link inductor to maintain a stiff current source and cannot run open-circuited."
        ),
        topicMcq(
            "pe_p2_q26", "ee_09_power_elec",
            "An Uninterruptible Power Supply (UPS) of the 'Online' (double-conversion) type continuously feeds the critical load from:",
            "The AC mains directly through a bypass switch",
            "Rectifier → DC bus / Battery → Inverter continuously (zero transfer time)",
            "A diesel generator running at idle",
            "A magnetic amplifier", 1,
            "Online UPS always powers the load via its inverter (rectifier + battery + inverter), giving 0 ms transfer time and complete surge isolation."
        ),
        topicMcq(
            "pe_p2_q27", "ee_09_power_elec",
            "When a 1-phase inverter feeds a lagging RL load, antiparallel feedback diodes connected across each switching device carry:",
            "Real power from DC source to load",
            "Reactive (stored inductive) load current back to the DC link when the main switch turns off",
            "Gate triggering pulses",
            "Third-harmonic neutral current", 1,
            "Feedback (antiparallel) diodes return inductive stored energy from the load back to the DC capacitor/source during polarity transitions."
        ),
        topicMcq(
            "pe_p2_q28", "ee_09_power_elec",
            "Selective Harmonic Elimination (SHE) PWM in an inverter eliminates specific low-order harmonics (like 3rd, 5th, 7th) by:",
            "Doubling the DC link voltage",
            "Inserting symmetry notches at pre-calculated switching angles α₁, α₂, ... per quarter cycle",
            "Using a 12-pulse phase-shifting transformer only",
            "Adding a shunt resistor across load", 1,
            "Notching each quarter-cycle at n solved switching angles eliminates n − 1 targeted harmonics while setting fundamental amplitude."
        ),
        topicMcq(
            "pe_p2_q29", "ee_09_power_elec",
            "For an SMPS (Switched Mode Power Supply) compared to a linear voltage regulator:",
            "SMPS has much lower efficiency and larger transformer size",
            "SMPS achieves high efficiency (75–90%) and compact size because switching operates at tens of kHz",
            "Linear regulator produces more EMI noise",
            "SMPS can only step voltage down, never up", 1,
            "High-frequency switching shrinks magnetic transformer size dramatically and minimizes switching-device dissipation."
        ),
        topicMcq(
            "pe_p2_q30", "ee_09_power_elec",
            "Total Harmonic Distortion (THD) of a waveform is defined as:",
            "Fundamental RMS / Total RMS",
            "√(V₂² + V₃² + V₄² + ...) / V₁",
            "Peak value / RMS value",
            "V_avg / V_1", 1,
            "THD = √(Σ_{n=2}^∞ V_n²) / V_1, measuring harmonic distortion relative to the fundamental component V₁."
        )
    )
}
