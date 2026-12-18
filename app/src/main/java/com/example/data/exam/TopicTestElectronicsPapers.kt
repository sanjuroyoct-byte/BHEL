package com.example.data.exam

import com.example.data.model.PracticeQuestion

internal object TopicTestElectronicsPapers {

    val paper1Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "elec_p1_q01", "ee_03_electronics",
            "At room temperature, the barrier potential (knee voltage) of a standard Silicon PN junction diode is approximately:",
            "0.1 V", "0.3 V", "0.7 V", "1.4 V", 2,
            "Silicon diode barrier potential ≈ 0.7 V (Germanium ≈ 0.3 V)."
        ),
        topicMcq(
            "elec_p1_q02", "ee_03_electronics",
            "A Zener diode is primarily operated in which region when used as a DC voltage regulator?",
            "Forward active region", "Reverse breakdown region", "Forward cutoff region", "Saturation region", 1,
            "Zener diodes maintain a nearly constant voltage across their terminals in reverse breakdown."
        ),
        topicMcq(
            "elec_p1_q03", "ee_03_electronics",
            "What is the ripple frequency of a full-wave bridge rectifier fed from a 50 Hz AC mains supply?",
            "25 Hz", "50 Hz", "100 Hz", "200 Hz", 2,
            "Full-wave rectification produces 2 output pulses per cycle: f_ripple = 2 × 50 = 100 Hz."
        ),
        topicMcq(
            "elec_p1_q04", "ee_03_electronics",
            "The maximum theoretical rectification efficiency of a center-tapped or bridge FULL-wave rectifier is:",
            "40.6%", "50.0%", "81.2%", "100%", 2,
            "Full-wave maximum efficiency = 81.2% (half-wave = 40.6%)."
        ),
        topicMcq(
            "elec_p1_q05", "ee_03_electronics",
            "For an RMS secondary voltage of V_rms on a full-wave BRIDGE rectifier, the Peak Inverse Voltage (PIV) across each non-conducting diode is:",
            "V_m", "2 V_m", "V_m / 2", "√2 V_m / 2", 0,
            "Bridge rectifier PIV = V_m (whereas center-tapped full-wave PIV = 2 V_m)."
        ),
        topicMcq(
            "elec_p1_q06", "ee_03_electronics",
            "If a BJT has DC common-base current gain α = 0.98, what is its common-emitter current gain β?",
            "20", "49", "50", "98", 1,
            "β = α / (1 − α) = 0.98 / (1 − 0.98) = 0.98 / 0.02 = 49."
        ),
        topicMcq(
            "elec_p1_q07", "ee_03_electronics",
            "Which BJT amplifier configuration provides a 180° phase shift between input and output signals?",
            "Common Base (CB)", "Common Collector (Emitter Follower)", "Common Emitter (CE)", "Darlington pair", 2,
            "Only Common Emitter (CE) introduces a 180° phase inversion between input base and output collector."
        ),
        topicMcq(
            "elec_p1_q08", "ee_03_electronics",
            "Why is the Common Collector (CC / Emitter Follower) configuration widely used as an impedance-matching buffer?",
            "Very high voltage gain", "High input impedance and low output impedance (unity voltage gain)", "Zero input impedance", "Infinite current gain = 1", 1,
            "Emitter follower has A_v ≈ 1, high R_in, and low R_out, making it ideal for driving low-impedance loads."
        ),
        topicMcq(
            "elec_p1_q09", "ee_03_electronics",
            "To operate a BJT cleanly as a linear Class-A amplifier, its two junctions must be biased:",
            "Both forward-biased", "Both reverse-biased", "Emitter-Base forward-biased and Collector-Base reverse-biased (Active region)", "Emitter-Base reverse and Collector-Base forward", 2,
            "Active region biasing: E-B forward, C-B reverse."
        ),
        topicMcq(
            "elec_p1_q10", "ee_03_electronics",
            "Compared to a BJT, a JFET/MOSFET is classified as a:",
            "Bipolar current-controlled device", "Unipolar voltage-controlled device with very high input impedance", "Low input-impedance current amplifier", "Light-controlled resistor only", 1,
            "FETs conduct via majority carriers only (unipolar) and gate current is ~0 (voltage-controlled, high R_in)."
        ),
        topicMcq(
            "elec_p1_q11", "ee_03_electronics",
            "Which of the following is NOT an ideal Op-Amp characteristic?",
            "Infinite open-loop voltage gain", "Infinite input impedance", "Zero output impedance", "Low Common-Mode Rejection Ratio (CMRR)", 3,
            "An ideal Op-Amp has INFINITE CMRR, infinite bandwidth, infinite R_in, and zero R_out."
        ),
        topicMcq(
            "elec_p1_q12", "ee_03_electronics",
            "An inverting Op-Amp has input resistor R_1 = 10 kΩ and feedback resistor R_f = 50 kΩ. If V_in = +0.5 V, the output V_out is:",
            "+2.5 V", "−2.5 V", "−3.0 V", "+3.0 V", 1,
            "V_out = −(R_f / R_1) × V_in = −(50 / 10) × 0.5 = −2.5 V."
        ),
        topicMcq(
            "elec_p1_q13", "ee_03_electronics",
            "A non-inverting Op-Amp uses R_1 = 10 kΩ and R_f = 40 kΩ. Its closed-loop voltage gain is:",
            "4", "5", "−4", "0.25", 1,
            "A_v = 1 + (R_f / R_1) = 1 + (40 / 10) = 5."
        ),
        topicMcq(
            "elec_p1_q14", "ee_03_electronics",
            "According to the Barkhausen criterion for sustained sinusoidal oscillation, total loop gain Aβ around a positive-feedback loop must equal:",
            "0 at 0°", "1 at 0° (or 360° integer multiple phase shift)", "Less than 1 at 180°", "Infinity", 1,
            "Sustained oscillation requires |Aβ| = 1 and net loop phase shift = 0° or 360°n."
        ),
        topicMcq(
            "elec_p1_q15", "ee_03_electronics",
            "Which oscillator offers the HIGHEST frequency stability using the piezoelectric effect?",
            "RC phase-shift oscillator", "Wien bridge oscillator", "Hartley oscillator", "Quartz crystal oscillator", 3,
            "Crystal oscillators achieve ultra-high Q factor and frequency stability."
        ),
        topicMcq(
            "elec_p1_q16", "ee_03_electronics",
            "Negative feedback in an electronic amplifier does ALL of the following EXCEPT:",
            "Increase bandwidth", "Reduce nonlinear distortion", "Stabilize voltage gain", "Increase closed-loop voltage gain above open-loop gain", 3,
            "Negative feedback REDUCES closed-loop gain (by 1 + Aβ) in exchange for stability, wider bandwidth, and lower distortion."
        ),
        topicMcq(
            "elec_p1_q17", "ee_03_electronics",
            "Convert the binary number (101101)₂ into its decimal equivalent:",
            "43", "45", "47", "53", 1,
            "32 + 0 + 8 + 4 + 0 + 1 = 45."
        ),
        topicMcq(
            "elec_p1_q18", "ee_03_electronics",
            "What is the 2's complement representation of decimal −12 in 8-bit signed binary?",
            "11110100", "11110011", "00001100", "10001100", 0,
            "+12 = 00001100; 1's comp = 11110011; add 1 → 11110100."
        ),
        topicMcq(
            "elec_p1_q19", "ee_03_electronics",
            "Which pair of logic gates are known as UNIVERSAL gates because any Boolean function can be built solely from either one?",
            "AND and OR", "XOR and XNOR", "NAND and NOR", "NOT and Buffer", 2,
            "NAND and NOR are both functionally complete universal gates."
        ),
        topicMcq(
            "elec_p1_q20", "ee_03_electronics",
            "According to De Morgan's theorem, (A + B)' equals:",
            "A' + B'", "A' · B'", "(A · B)'", "A + B'", 1,
            "Complement of a sum equals product of complements: (A + B)' = A' · B'."
        ),
        topicMcq(
            "elec_p1_q21", "ee_03_electronics",
            "Simplify the Boolean expression Y = A + A'B:",
            "A' + B", "A + B", "AB", "A", 1,
            "Distributive law: A + A'B = (A + A')(A + B) = 1 · (A + B) = A + B."
        ),
        topicMcq(
            "elec_p1_q22", "ee_03_electronics",
            "How many cells are in a 4-variable Karnaugh Map (K-map)?",
            "8", "12", "16", "32", 2,
            "An n-variable K-map has 2ⁿ cells → 2⁴ = 16 cells."
        ),
        topicMcq(
            "elec_p1_q23", "ee_03_electronics",
            "How many select lines are required for a 16 : 1 Multiplexer (MUX)?",
            "2", "3", "4", "8", 2,
            "A 2ⁿ : 1 MUX needs n select lines → 16 = 2⁴ → 4 select lines."
        ),
        topicMcq(
            "elec_p1_q24", "ee_03_electronics",
            "A Half Adder adds two 1-bit binary numbers A and B. Its Sum and Carry outputs are:",
            "Sum = A·B, Carry = A⊕B", "Sum = A⊕B, Carry = A·B", "Sum = A+B, Carry = A'B'", "Sum = A⊙B, Carry = A+B", 1,
            "Half adder: Sum = A XOR B; Carry = A AND B."
        ),
        topicMcq(
            "elec_p1_q25", "ee_03_electronics",
            "In a JK flip-flop, when BOTH J = 1 and K = 1 on an active clock edge, the output Q:",
            "Stays unchanged", "Resets to 0", "Sets to 1", "Toggles (changes to Q')", 3,
            "J=1, K=1 resolves the SR invalid state by toggling the previous output."
        ),
        topicMcq(
            "elec_p1_q26", "ee_03_electronics",
            "What is the 'race-around condition' in a level-triggered JK flip-flop?",
            "Output stuck at 0", "When J=K=1 and clock pulse width > propagation delay, output toggles repeatedly uncontrollably", "Inputs J=K=0 cause oscillation", "Supply voltage drops to zero", 1,
            "Solved by using edge-triggered JK flip-flops or Master-Slave JK configuration."
        ),
        topicMcq(
            "elec_p1_q27", "ee_03_electronics",
            "Minimum number of flip-flops required to construct a MOD-10 (decade) ripple counter is:",
            "3", "4", "5", "10", 1,
            "2ⁿ >= N → 2³ = 8 < 10, 2⁴ = 16 >= 10, so 4 flip-flops are needed."
        ),
        topicMcq(
            "elec_p1_q28", "ee_03_electronics",
            "The output frequency of a 4-stage binary ripple counter fed with a 160 kHz clock is:",
            "40 kHz", "20 kHz", "10 kHz", "5 kHz", 2,
            "A 4-bit counter divides input clock by 2⁴ = 16 → 160 kHz / 16 = 10 kHz."
        ),
        topicMcq(
            "elec_p1_q29", "ee_03_electronics",
            "Which logic family has the LOWEST static power dissipation among standard digital ICs?",
            "TTL", "ECL", "CMOS", "RTL", 2,
            "CMOS draws almost zero static current except during logic transitions (lowest quiescent power)."
        ),
        topicMcq(
            "elec_p1_q30", "ee_03_electronics",
            "Slew rate of an Op-Amp is defined as:",
            "Input bias current per degree", "Maximum rate of change of output voltage (dV_out/dt) in V/μs", "Ratio of differential gain to common-mode gain", "Supply rejection ratio", 1,
            "Slew rate = (dV_out / dt)_max measured in V/μs."
        )
    )

    val paper2Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "elec_p2_q01", "ee_03_electronics",
            "Adding pentavalent impurities (e.g., Phosphorus, Arsenic) to pure Silicon produces:",
            "P-type semiconductor with holes as majority carriers", "N-type semiconductor with electrons as majority carriers", "An insulator", "A superconductor", 1,
            "Pentavalent donor atoms contribute free electrons (N-type)."
        ),
        topicMcq(
            "elec_p2_q02", "ee_03_electronics",
            "The ripple factor (γ = V_ac / V_dc) of a bridge full-wave rectifier without filter is:",
            "1.21", "0.482", "0.10", "0.05", 1,
            "Bridge/center-tapped full-wave ripple factor = 0.482 (half-wave = 1.21)."
        ),
        topicMcq(
            "elec_p2_q03", "ee_03_electronics",
            "A 20 V peak sinusoidal voltage is applied to a half-wave rectifier with a silicon diode (0.7 V drop). Peak output voltage is:",
            "20.0 V", "19.3 V", "10.0 V", "38.6 V", 1,
            "V_out(peak) = V_m − 0.7 = 20 − 0.7 = 19.3 V."
        ),
        topicMcq(
            "elec_p2_q04", "ee_03_electronics",
            "A clamper circuit (using diode + capacitor + resistor) is used to:",
            "Clip off peaks above a reference level", "Add a DC level shift to an AC signal without changing its peak-to-peak shape", "Rectify AC into pure DC", "Amplify current 100 times", 1,
            "Clippers slice amplitude; clampers shift the entire waveform's DC baseline."
        ),
        topicMcq(
            "elec_p2_q05", "ee_03_electronics",
            "Which biasing circuit offers the BEST Q-point stability against β variation and temperature in BJT amplifiers?",
            "Fixed base bias", "Voltage-divider (self) bias with emitter resistor R_E", "Collector-to-base bias without R_E", "Zero bias", 1,
            "Voltage-divider bias with emitter degeneration resistor R_E provides low stability factor S and strong thermal stability."
        ),
        topicMcq(
            "elec_p2_q06", "ee_03_electronics",
            "Which power amplifier class conducts for the FULL 360° of the input cycle and has the lowest distortion (lowest efficiency ~25–50%)?",
            "Class A", "Class B", "Class AB", "Class C", 0,
            "Class A conducts 360° (linear, high fidelity); Class B conducts 180° (max η = 78.5%); Class C < 180° (RF tuned)."
        ),
        topicMcq(
            "elec_p2_q07", "ee_03_electronics",
            "Crossover distortion is characteristic of which power amplifier configuration?",
            "Single-ended Class A", "Class B push-pull amplifier", "Class C tuned amplifier", "Common-base preamplifier", 1,
            "Due to ~0.7 V dead-band around zero crossing, pure Class B push-pull exhibits crossover distortion (cured by Class AB)."
        ),
        topicMcq(
            "elec_p2_q08", "ee_03_electronics",
            "In a Wien bridge oscillator using equal R and C in the lead-lag feedback network, the frequency of oscillation is:",
            "1 / (2π R C)", "1 / (2π √6 R C)", "1 / (2π √(LC))", "√6 / (2π R C)", 0,
            "Wien bridge oscillates at f = 1 / (2π R C) with non-inverting amplifier gain required >= 3."
        ),
        topicMcq(
            "elec_p2_q09", "ee_03_electronics",
            "What minimum amplifier gain is required for an RC phase-shift oscillator using 3 identical RC stages?",
            "1", "3", "29", "100", 2,
            "Three RC sections introduce 180° phase shift at attenuation 1/29, so inverting gain |A_v| must be >= 29."
        ),
        topicMcq(
            "elec_p2_q10", "ee_03_electronics",
            "A Colpitts oscillator uses a tank circuit consisting of:",
            "Two tapped inductors and one capacitor", "Two split capacitors (C_1, C_2) and one inductor L", "Quartz crystal and resistor", "Three RC ladder networks", 1,
            "Colpitts = capacitive voltage divider (2 capacitors + 1 inductor); Hartley = tapped/2 inductors + 1 capacitor."
        ),
        topicMcq(
            "elec_p2_q11", "ee_03_electronics",
            "The 'virtual ground' concept in an inverting Op-Amp circuit holds because:",
            "Non-inverting terminal is connected to V_cc", "Very high open-loop gain forces differential input voltage V_+ − V_- ≈ 0 when V_+ is grounded", "Feedback resistor is 0 Ω", "Output is shorted to earth", 1,
            "Infinite A_OL ensures V_- ≈ V_+ = 0 V (virtual ground) with negative feedback active."
        ),
        topicMcq(
            "elec_p2_q12", "ee_03_electronics",
            "If an Op-Amp has a differential voltage gain A_d = 10,000 and common-mode gain A_cm = 0.5, its CMRR in dB is:",
            "40 dB", "66 dB", "86 dB", "100 dB", 2,
            "CMRR = A_d / A_cm = 20,000. In dB: 20 log₁₀(20,000) = 20 × 4.301 ≈ 86 dB."
        ),
        topicMcq(
            "elec_p2_q13", "ee_03_electronics",
            "Which Op-Amp circuit converts a square wave input cleanly into a triangular wave output?",
            "Voltage follower", "Op-Amp integrator (capacitor in feedback path)", "Op-Amp differentiator", "Schmitt trigger", 1,
            "Integrating a constant ±V square wave produces linear positive and negative ramps (triangular wave)."
        ),
        topicMcq(
            "elec_p2_q14", "ee_03_electronics",
            "A Schmitt trigger uses what type of feedback to exhibit hysteresis?",
            "Negative feedback", "Positive (regenerative) feedback", "Zero feedback", "Current shunt negative feedback", 1,
            "Comparator with positive feedback creates distinct UTP and LTP thresholds (hysteresis) for noise-immune squaring."
        ),
        topicMcq(
            "elec_p2_q15", "ee_03_electronics",
            "Convert the hexadecimal number (2F)₁₆ into decimal:",
            "35", "45", "47", "52", 2,
            "2 × 16¹ + 15 × 16⁰ = 32 + 15 = 47."
        ),
        topicMcq(
            "elec_p2_q16", "ee_03_electronics",
            "Which 4-bit code changes ONLY ONE bit between any two consecutive numbers (used in K-maps and shaft encoders)?",
            "BCD (8421) code", "Excess-3 code", "Gray code", "ASCII code", 2,
            "Gray code is a unit-distance code reducing transition glitches in encoders and K-map ordering."
        ),
        topicMcq(
            "elec_p2_q17", "ee_03_electronics",
            "Which logic gate outputs HIGH (1) ONLY when an ODD number of its inputs are HIGH (for 2 inputs, when A ≠ B)?",
            "AND gate", "NAND gate", "XOR gate", "XNOR gate", 2,
            "XOR acts as an inequality detector / odd-ones parity detector."
        ),
        topicMcq(
            "elec_p2_q18", "ee_03_electronics",
            "What is the octal equivalent of binary (110101011)₂?",
            "(653)₈", "(563)₈", "(356)₈", "(651)₈", 0,
            "Group in 3s from right: 110 (6) | 101 (5) | 011 (3) → (653)₈."
        ),
        topicMcq(
            "elec_p2_q19", "ee_03_electronics",
            "In a 4-variable K-map, looping a group of 8 adjacent 1s (an octet) eliminates how many variables?",
            "1 variable", "2 variables", "3 variables", "4 variables", 2,
            "Looping 2ᵏ cells eliminates k variables → 8 = 2³ eliminates 3 variables (leaving 1 variable)."
        ),
        topicMcq(
            "elec_p2_q20", "ee_03_electronics",
            "How many NAND gates are needed at minimum to realize a 2-input OR gate?",
            "1", "2", "3", "4", 2,
            "Using De Morgan: A + B = ((A')·(B'))' → two NAND inverters + one output NAND = 3 NAND gates."
        ),
        topicMcq(
            "elec_p2_q21", "ee_03_electronics",
            "A D flip-flop is obtained from a JK flip-flop by:",
            "Shorting J and K together directly", "Connecting D directly to J and D' (via NOT gate) to K", "Ground K permanently", "Connecting clock to J", 1,
            "D-type latch/FF forces J = D and K = D', so Q(next) = D."
        ),
        topicMcq(
            "elec_p2_q22", "ee_03_electronics",
            "How many flip-flops are required to build a 4-bit Serial-In Serial-Out (SISO) shift register?",
            "2", "4", "8", "16", 1,
            "An n-bit shift register stores n bits and needs n flip-flops (1 bit per D flip-flop)."
        ),
        topicMcq(
            "elec_p2_q23", "ee_03_electronics",
            "What is the modulus (MOD number) of a 4-bit Ring Counter?",
            "4", "8", "15", "16", 0,
            "An n-bit Ring Counter circulates a single bit across n stages → MOD = n = 4 (Johnson twisted-ring is MOD = 2n = 8)."
        ),
        topicMcq(
            "elec_p2_q24", "ee_03_electronics",
            "Compared to an asynchronous (ripple) counter, a synchronous counter is faster because:",
            "It uses no flip-flops", "All flip-flops receive the common clock pulse simultaneously (no cumulative ripple delay)", "It runs without power supply", "It uses only 1 flip-flop", 1,
            "Parallel clocking eliminates cumulative propagation delay across flip-flop stages."
        ),
        topicMcq(
            "elec_p2_q25", "ee_03_electronics",
            "In a 555 Timer IC configured as an astable multivibrator, it produces:",
            "A single triggered pulse", "Continuous free-running square/rectangular pulses without external trigger", "Pure sine wave", "DC regulated output", 1,
            "Astable mode continuously switches between two unstable states, generating a clock/square wave."
        ),
        topicMcq(
            "elec_p2_q26", "ee_03_electronics",
            "In a BJT switching transistor, the two states used for digital logic 'ON' and 'OFF' are:",
            "Active and Breakdown", "Saturation (ON) and Cut-off (OFF)", "Inverse active and saturation", "Ohmic and pinch-off", 1,
            "Digital switches drive transistors deep into Saturation (closed) and Cut-off (open)."
        ),
        topicMcq(
            "elec_p2_q27", "ee_03_electronics",
            "Which logic family has the FASTEST switching speed (lowest propagation delay ~1–2 ns) among classic bipolar families?",
            "Standard TTL", "CMOS (4000 series)", "ECL (Emitter-Coupled Logic)", "DTL", 2,
            "ECL avoids transistor saturation (non-saturated differential switching), making it the fastest bipolar family."
        ),
        topicMcq(
            "elec_p2_q28", "ee_03_electronics",
            "An ideal current source has internal parallel resistance equal to:",
            "Zero", "Infinity", "1 Ω", "50 Ω", 1,
            "Ideal current source = infinite internal parallel resistance; ideal voltage source = zero internal series resistance."
        ),
        topicMcq(
            "elec_p2_q29", "ee_03_electronics",
            "A decoder with 3 input lines and an enable pin has how many output lines?",
            "3", "6", "8", "9", 2,
            "An n-to-2ⁿ binary decoder has 2³ = 8 output lines (3-to-8 decoder)."
        ),
        topicMcq(
            "elec_p2_q30", "ee_03_electronics",
            "The Early effect (base-width modulation) in a BJT occurs when:",
            "Emitter-base reverse voltage increases", "Collector-base reverse bias increases, narrowing the effective base width", "Temperature drops to 0 K", "Emitter current drops to zero", 1,
            "Higher V_CB widens the collector-base depletion layer into the base, narrowing effective base width and slightly increasing α/β."
        )
    )
}
