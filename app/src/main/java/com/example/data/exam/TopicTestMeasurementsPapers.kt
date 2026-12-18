package com.example.data.exam

import com.example.data.model.PracticeQuestion

internal object TopicTestMeasurementsPapers {

    val paper1Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "meas_p1_q01", "ee_04_instruments",
            "The closeness with which an instrument reading approaches the true value of the quantity being measured is called:",
            "Precision", "Accuracy", "Resolution", "Sensitivity", 1,
            "Accuracy is closeness to true value; precision is repeatability/reproducibility of successive readings."
        ),
        topicMcq(
            "meas_p1_q02", "ee_04_instruments",
            "A 0–300 V voltmeter has a guaranteed accuracy of ±2% of full-scale deflection (FSD). What is the maximum percentage error when reading 60 V?",
            "±2%", "±5%", "±10%", "±12%", 2,
            "Limiting error at FSD = ±0.02 × 300 = ±6 V. At 60 V, % error = (6 / 60) × 100 = ±10%."
        ),
        topicMcq(
            "meas_p1_q03", "ee_04_instruments",
            "Systematic (instrumental, environmental, or observational) errors differ from random errors because systematic errors:",
            "Follow a Gaussian distribution only",
            "Have a definite direction/magnitude and can be minimized by calibration or correction",
            "Cannot ever be reduced",
            "Are caused solely by thermal noise", 1,
            "Systematic errors are deterministic and correctable via calibration; random errors require statistical averaging."
        ),
        topicMcq(
            "meas_p1_q04", "ee_04_instruments",
            "In analog indicating instruments, the three essential torques required for accurate, stable pointer reading are:",
            "Starting, running, and braking torques",
            "Deflecting, controlling (restoring), and damping torques",
            "Magnetic, electrostatic, and thermal torques",
            "Eddy, hysteresis, and friction torques", 1,
            "Deflecting torque moves the pointer, controlling torque opposes deflection to fix steady position, and damping torque kills oscillations."
        ),
        topicMcq(
            "meas_p1_q05", "ee_04_instruments",
            "A PMMC (Permanent Magnet Moving Coil) ammeter connected to a pure 50 Hz AC supply will indicate:",
            "RMS value of AC", "Peak value of AC", "Zero (pointer may vibrate slightly around zero)", "Average of positive half-cycle", 2,
            "PMMC deflecting torque T_d ∝ average current; average of a symmetric AC sine wave over a full cycle is zero."
        ),
        topicMcq(
            "meas_p1_q06", "ee_04_instruments",
            "Which analog instrument has a UNIFORM (linear) scale and uses eddy-current damping provided by its aluminium former?",
            "Moving Iron (MI) repulsion type",
            "PMMC instrument",
            "Electrodynamometer ammeter",
            "Hot-wire instrument", 1,
            "In PMMC, T_d = N B A I and T_c = k θ → θ ∝ I (linear scale), while current induced in the Al former moving in the PM field gives eddy-current damping."
        ),
        topicMcq(
            "meas_p1_q07", "ee_04_instruments",
            "A Moving Iron (MI) instrument can measure both AC and DC because its deflecting torque is proportional to:",
            "I", "I² (or ½ I² dL/dθ)", "1 / I", "√I", 1,
            "In an MI instrument, T_d = ½ I² dL/dθ, so torque direction is independent of current polarity and reads RMS value on AC/DC."
        ),
        topicMcq(
            "meas_p1_q08", "ee_04_instruments",
            "Which damping method is used in Moving Iron (MI) and Electrodynamometer instruments (since they lack strong permanent magnets)?",
            "Eddy-current damping only",
            "Air-friction damping (vane inside a closed chamber)",
            "Spring control damping",
            "Hysteresis damping", 1,
            "Air-friction damping is used in MI and dynamometer instruments because strong permanent-magnet eddy-current damping would distort their weak operating field."
        ),
        topicMcq(
            "meas_p1_q09", "ee_04_instruments",
            "A PMMC milliammeter has internal resistance R_m = 20 Ω and full-scale deflection current I_m = 5 mA. What shunt resistance R_sh is required to extend its range to 0–1 A?",
            "0.05 Ω", "0.1005 Ω", "1.0 Ω", "19.9 Ω", 1,
            "m = I / I_m = 1000 / 5 = 200; R_sh = R_m / (m − 1) = 20 / 199 ≈ 0.1005 Ω."
        ),
        topicMcq(
            "meas_p1_q10", "ee_04_instruments",
            "What series multiplier resistance R_se is needed to convert a 100 Ω, 1 mA meter movement into a 0–50 V voltmeter?",
            "49.9 kΩ", "50 kΩ", "5.0 kΩ", "4.9 kΩ", 0,
            "V_total = 50 V, R_total = V / I_m = 50 / 0.001 = 50,000 Ω; R_se = 50,000 − 100 = 49,900 Ω = 49.9 kΩ."
        ),
        topicMcq(
            "meas_p1_q11", "ee_04_instruments",
            "Why is Manganin used for ammeter shunts and precision standard resistors?",
            "High temperature coefficient of resistance and high thermal EMF",
            "Negligible temperature coefficient of resistance and very low thermal EMF with copper",
            "Zero electrical resistivity",
            "Strong ferromagnetism", 1,
            "Manganin (Cu-Mn-Ni) has near-zero temperature coefficient (~0.000015 /°C) and tiny thermal EMF against copper, keeping shunts accurate over temperature changes."
        ),
        topicMcq(
            "meas_p1_q12", "ee_04_instruments",
            "An electrodynamometer wattmeter measures:",
            "Apparent power (VA)",
            "True / Average real power (V I cos φ)",
            "Reactive power (VAR)",
            "DC power only", 1,
            "In an electrodynamometer wattmeter, current coil carries I, pressure coil carries I_p ∝ V, and average torque ∝ V I cos φ = True Power."
        ),
        topicMcq(
            "meas_p1_q13", "ee_04_instruments",
            "In a Low Power Factor (LPF) wattmeter, why is a compensating coil or pressure-coil inductance compensation critical?",
            "At low cos φ, even a tiny phase-angle error in the pressure coil causes a large percentage error in power reading",
            "LPF wattmeters have no current coil",
            "To double the voltage range",
            "To measure frequency simultaneously", 0,
            "Error factor ∝ tan φ × Δβ; at low power factor (large φ), tan φ is huge, so pressure coil inductance error causes large % error unless compensated."
        ),
        topicMcq(
            "meas_p1_q14", "ee_04_instruments",
            "In the two-wattmeter method of 3-phase balanced power measurement (W₁ + W₂), if one wattmeter reads ZERO and the other reads total power, the load power factor is:",
            "Unity (1.0)", "0.866", "0.5 lagging or leading", "0 (purely reactive)", 2,
            "tan φ = √3(W₁ − W₂)/(W₁ + W₂). When W₂ = 0, tan φ = √3 → φ = 60° → cos φ = 0.5."
        ),
        topicMcq(
            "meas_p1_q15", "ee_04_instruments",
            "In the two-wattmeter method on a balanced 3-phase load, if W₁ = +2000 W and W₂ = −500 W (reading reversed), then the load power factor is:",
            "Greater than 0.5", "Exactly 0.5", "Less than 0.5 (cos φ < 0.5)", "Unity", 2,
            "When one wattmeter reads negative (φ > 60°), power factor cos φ < 0.5. Total power = 2000 − 500 = 1500 W."
        ),
        topicMcq(
            "meas_p1_q16", "ee_04_instruments",
            "In a 1-phase induction-type energy meter, to obtain true energy registration, the phase angle between shunt-magnet flux Φ_sh and applied voltage V must be exactly:",
            "0°", "45°", "90° (quadrature)", "180°", 2,
            "The copper shading bands on the central limb of the shunt magnet adjust Φ_sh to lag V by exactly 90° so torque ∝ V I cos φ."
        ),
        topicMcq(
            "meas_p1_q17", "ee_04_instruments",
            "'Creeping' in a single-phase induction energy meter is prevented by:",
            "Increasing pressure coil current",
            "Drilling two diametrically opposite holes in the aluminium disc",
            "Removing the braking magnet",
            "Using a bigger series coil", 1,
            "Two opposite holes in the disc stop slow no-load rotation (creeping) caused by over-friction compensation or overvoltage when the hole reaches the shunt pole."
        ),
        topicMcq(
            "meas_p1_q18", "ee_04_instruments",
            "An energy meter has a constant of 600 rev/kWh. It makes 40 revolutions in 1 minute. What is the load power?",
            "2.0 kW", "4.0 kW", "6.0 kW", "24.0 kW", 1,
            "40 rev in 1 min = 40 × 60 = 2400 rev/hr; Power = (2400 rev/hr) / (600 rev/kWh) = 4.0 kW."
        ),
        topicMcq(
            "meas_p1_q19", "ee_04_instruments",
            "A Megger (insulation tester) consists of a hand-driven or electronic DC generator (typically 500 V – 5000 V) coupled with a:",
            "PMMC ammeter",
            "Crossed-coil ratiometer (moving-coil ohmmeter) without controlling springs",
            "Induction disc",
            "Wheatstone bridge", 1,
            "Megger uses a crossed-coil moving-coil ratiometer (deflecting + controlling coils with no springs) to read insulation resistance in MΩ directly regardless of crank speed."
        ),
        topicMcq(
            "meas_p1_q20", "ee_04_instruments",
            "The 'swamping resistance' (high-value Manganin resistor connected in series with the copper moving coil of a PMMC meter) is used to:",
            "Increase damping",
            "Minimize temperature error caused by the high temperature coefficient of copper",
            "Convert AC to DC",
            "Protect against lightning", 1,
            "Copper has a high temp coefficient (+0.004/°C); series Manganin (zero temp coeff) swamps copper resistance changes to stabilize temperature accuracy."
        ),
        topicMcq(
            "meas_p1_q21", "ee_04_instruments",
            "Which of the following instruments has the HIGHEST power consumption and lowest input impedance if used as a voltmeter?",
            "Electrostatic voltmeter", "Moving-iron voltmeter", "Digital voltmeter (DVM)", "CRO", 1,
            "Moving-iron voltmeters require substantial operating current (low Ω/V sensitivity), whereas electrostatic, DVM, and CRO draw near-zero current."
        ),
        topicMcq(
            "meas_p1_q22", "ee_04_instruments",
            "Which instrument works purely on the electrostatic force between charged plates and draws practically zero DC current?",
            "PMMC voltmeter",
            "Electrostatic voltmeter (used directly up to high kV)",
            "Hot-wire voltmeter",
            "Rectifier-type voltmeter", 1,
            "Electrostatic voltmeters have near-infinite DC input impedance and can measure high AC/DC voltages directly with zero loading."
        ),
        topicMcq(
            "meas_p1_q23", "ee_04_instruments",
            "When an ammeter is connected across a voltage source in error instead of in series with the load:",
            "It reads zero safely",
            "Its very low internal resistance creates a short circuit, blowing its fuse or burning the coil",
            "It measures voltage accurately",
            "It acts as a capacitor", 1,
            "An ideal ammeter has near-zero resistance, so placing it in parallel across a voltage source causes destructive short-circuit current."
        ),
        topicMcq(
            "meas_p1_q24", "ee_04_instruments",
            "What is the internal resistance of a 0–100 V voltmeter whose sensitivity is specified as 20 kΩ/V?",
            "20 kΩ", "200 kΩ", "2 MΩ", "5 MΩ", 2,
            "R_v = Sensitivity × Full-Scale Voltage = 20 kΩ/V × 100 V = 2000 kΩ = 2 MΩ."
        ),
        topicMcq(
            "meas_p1_q25", "ee_04_instruments",
            "A full-wave rectifier-type AC voltmeter calibrated for sinusoidal RMS measures a symmetric square wave of ±10 V peak. What voltage does it indicate?",
            "10 V", "11.1 V (1.11 × 10 V)", "7.07 V", "9.0 V", 1,
            "A full-wave rectifier meter responds to average value (10 V for a ±10 V square wave) and scales by sinusoidal Form Factor 1.11 → reads 11.1 V."
        ),
        topicMcq(
            "meas_p1_q26", "ee_04_instruments",
            "In a 1-phase induction energy meter, the braking torque proportional to disc speed is provided by:",
            "Air vane",
            "A permanent C-shaped magnet inducing eddy currents in the spinning aluminium disc",
            "Spiral hairspring",
            "Shading ring on series magnet", 1,
            "As the disc spins through the permanent brake magnet flux, eddy currents produce braking torque T_b ∝ speed, making disc speed proportional to true power."
        ),
        topicMcq(
            "meas_p1_q27", "ee_04_instruments",
            "An Earth Tester measures earth electrode resistance using:",
            "Pure DC from a battery",
            "AC (generated via commutator/reverser) to avoid electrolytic polarization error in soil",
            "A Kelvin bridge with 100 A DC",
            "A frequency counter", 1,
            "Soil moisture acts as an electrolyte under DC, creating polarization back-EMF; AC (reversed DC) eliminates polarization error."
        ),
        topicMcq(
            "meas_p1_q28", "ee_04_instruments",
            "Which of the following is NOT true about PMMC instruments?",
            "High torque-to-weight ratio",
            "Uniform linear scale",
            "Measures true RMS value of distorted AC waveforms directly",
            "Low power consumption", 2,
            "PMMC cannot measure AC directly (only DC or average of rectified signal); MI or true-RMS thermal/digital meters read true RMS of distorted AC."
        ),
        topicMcq(
            "meas_p1_q29", "ee_04_instruments",
            "Resolution of an indicating instrument refers to:",
            "Zero drift over 24 hours",
            "The smallest change in measured input to which the instrument responds noticeably",
            "Maximum overload capacity",
            "Ratio of FSD to coil resistance", 1,
            "Resolution is the smallest detectable increment in input value."
        ),
        topicMcq(
            "meas_p1_q30", "ee_04_instruments",
            "For critical damping of an indicating instrument (fastest response with zero overshoot), the damping factor ζ equals:",
            "0", "0.5", "1.0", "2.0", 2,
            "ζ < 1 is underdamped (oscillatory), ζ = 1 is critically damped, and ζ > 1 is overdamped (sluggish)."
        )
    )

    val paper2Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "meas_p2_q01", "ee_04_instruments",
            "Kelvin's Double Bridge is specifically designed to measure:",
            "High insulation resistance (> 10 MΩ)",
            "Very low resistances (< 1 Ω) by eliminating lead and contact resistance errors",
            "Dielectric loss angle tan δ",
            "Supply frequency", 1,
            "Kelvin's Double Bridge uses four-terminal connections and double ratio arms to cancel lead/contact resistance when measuring < 1 Ω."
        ),
        topicMcq(
            "meas_p2_q02", "ee_04_instruments",
            "In a balanced Wheatstone bridge with ratio arms P = 100 Ω, Q = 1000 Ω, and standard arm S = 450 Ω, the unknown resistance R is:",
            "45 Ω", "4500 Ω", "4.5 Ω", "1450 Ω", 0,
            "At balance P/Q = R/S → R = (100 / 1000) × 450 = 45 Ω."
        ),
        topicMcq(
            "meas_p2_q03", "ee_04_instruments",
            "Which AC bridge is best suited for measuring inductance of coils having a HIGH Q-factor (Q > 10)?",
            "Maxwell's inductance-capacitance bridge",
            "Hay's bridge",
            "Schering bridge",
            "Wien's bridge", 1,
            "Hay's bridge uses a series RC arm suited for high-Q coils (Q > 10); Maxwell's L-C bridge suits medium-Q coils (1 < Q < 10)."
        ),
        topicMcq(
            "meas_p2_q04", "ee_04_instruments",
            "Anderson's bridge is a modified Maxwell bridge used for the precision measurement of:",
            "High capacitance and dielectric loss",
            "Self-inductance over a wide range (especially low-Q coils, Q < 1)",
            "Audio frequency",
            "Mutual inductance only", 1,
            "Anderson's bridge measures self-inductance down to low Q-factors (< 1) using a fixed standard capacitor."
        ),
        topicMcq(
            "meas_p2_q05", "ee_04_instruments",
            "Which AC bridge is widely used to measure capacitance, relative permittivity, and dielectric dissipation factor (tan δ) of HV insulation and cables?",
            "Maxwell's bridge", "Hay's bridge", "Schering bridge", "Kelvin double bridge", 2,
            "Schering bridge measures unknown capacitance C_x and dissipation factor tan δ = ω C_4 R_4 accurately even at high voltage."
        ),
        topicMcq(
            "meas_p2_q06", "ee_04_instruments",
            "Wien's bridge is primarily used as a frequency-selective network and to measure:",
            "Low resistance", "High inductance", "Audio frequency (f = 1 / 2πRC for identical arms)", "Earth resistance", 2,
            "Wien's bridge is frequency-dependent and balances at f = 1 / (2π √(R₁ R₂ C₁ C₂)), ideal for measuring unknown frequency."
        ),
        topicMcq(
            "meas_p2_q07", "ee_04_instruments",
            "In AC bridges, Wagner earth device is connected to eliminate errors caused by:",
            "Supply frequency drift",
            "Stray capacitance between bridge arms/detector and earth",
            "Core hysteresis",
            "Lead contact resistance", 1,
            "Wagner earthing brings the detector terminals to ground potential without directly earthing the bridge, removing stray earth capacitance effects."
        ),
        topicMcq(
            "meas_p2_q08", "ee_04_instruments",
            "Why must the secondary winding of a Current Transformer (CT) NEVER be kept open-circuited while the primary carries load current?",
            "Secondary current becomes zero and core demagnetizes",
            "All primary current acts as magnetizing current, saturating the core and inducing dangerously high secondary peak voltages and overheating",
            "Primary circuit immediately opens",
            "Frequency doubles in the secondary", 1,
            "With secondary open, there is no opposing secondary MMF; huge primary MMF saturates the core, producing hazardous peak secondary voltages and core heating."
        ),
        topicMcq(
            "meas_p2_q09", "ee_04_instruments",
            "What is the standard rated secondary current of industrial Current Transformers (CTs) and rated secondary voltage of Potential Transformers (PTs) in India?",
            "10 A (CT), 230 V (PT)",
            "5 A or 1 A (CT), 110 V line-to-line (PT)",
            "0.5 A (CT), 415 V (PT)",
            "100 A (CT), 11 V (PT)", 1,
            "Standard CT secondaries are 5 A or 1 A; standard PT line-to-line secondary is 110 V (63.5 V phase)."
        ),
        topicMcq(
            "meas_p2_q10", "ee_04_instruments",
            "In a Current Transformer (CT), the ratio error is primarily caused by which component of no-load exciting current I_o?",
            "Core-loss component I_w (in-phase)",
            "Magnetizing component I_m (quadrature)",
            "Secondary load current",
            "Eddy current in copper", 0,
            "In a CT with nearly resistive burden, core-loss component I_w mainly causes ratio error, whereas magnetizing component I_m mainly causes phase-angle error."
        ),
        topicMcq(
            "meas_p2_q11", "ee_04_instruments",
            "In a Cathode Ray Oscilloscope (CRO), which component accelerates and focuses the electron beam onto the phosphor screen?",
            "Deflection plates", "Electron gun (cathode, grid, pre-accelerating, focusing & accelerating anodes)", "Time-base sawtooth generator", "Aquadag coating", 1,
            "The electron gun emits, controls intensity (grid), and electrostatically focuses/accelerates the electron beam."
        ),
        topicMcq(
            "meas_p2_q12", "ee_04_instruments",
            "To observe a stationary waveform on a CRO screen, what waveform is applied internally to the horizontal (X) deflection plates?",
            "Sinusoidal wave", "Square wave", "Sawtooth (ramp) sweep voltage", "Triangular wave", 2,
            "A linear sawtooth sweep moves the spot across X at constant speed and flies back rapidly during blanking."
        ),
        topicMcq(
            "meas_p2_q13", "ee_04_instruments",
            "In CRO Lissajous pattern measurement, two equal-frequency sine waves applied to X and Y plates produce a straight line tilted at 45°. What is the phase difference between them?",
            "0°", "45°", "90°", "180°", 0,
            "A straight line from Q3 to Q1 indicates 0° phase difference; 90° gives a circle/ellipse; 180° gives a negative-slope straight line."
        ),
        topicMcq(
            "meas_p2_q14", "ee_04_instruments",
            "When two equal-amplitude sine waves of equal frequency produce an ellipse on a CRO screen with vertical Y-intercept y₁ = 4 cm and peak vertical height y₂ = 8 cm (center at origin), the phase angle φ satisfies:",
            "sin φ = y₁ / y₂ = 4 / 8 = 0.5 → φ = 30° (or 150°)",
            "cos φ = 4 / 8 → φ = 60°",
            "tan φ = 0.5 → φ = 26.6°",
            "φ = 90°", 0,
            "From Lissajous phase formula: sin φ = Y-intercept / Y_max = 4 / 8 = 0.5 → φ = 30° or 150°."
        ),
        topicMcq(
            "meas_p2_q15", "ee_04_instruments",
            "A Lissajous pattern on a CRO has 3 horizontal tangencies (loops touching top horizontal tangent) and 2 vertical tangencies (touching right vertical tangent). If f_H = 100 Hz, what is f_V?",
            "66.7 Hz", "150 Hz", "200 Hz", "300 Hz", 1,
            "f_V / f_H = (Number of horizontal tangencies) / (Number of vertical tangencies) = 3 / 2 → f_V = 1.5 × 100 = 150 Hz."
        ),
        topicMcq(
            "meas_p2_q16", "ee_04_instruments",
            "An LVDT (Linear Variable Differential Transformer) is an inductive transducer used to measure:",
            "Temperature", "Linear displacement", "Fluid pH", "Light intensity", 1,
            "LVDT converts linear core displacement (mm range) into differential AC output voltage proportional to displacement."
        ),
        topicMcq(
            "meas_p2_q17", "ee_04_instruments",
            "When the movable iron core of an LVDT is at the exact null (center) position, the ideal differential secondary output voltage is:",
            "Maximum", "Zero (practically a tiny residual voltage)", "Equal to primary voltage", "Half of primary voltage", 1,
            "At the null center, equal and opposite voltages induced in the two identical secondary windings cancel out (V_o = V_S1 − V_S2 = 0)."
        ),
        topicMcq(
            "meas_p2_q18", "ee_04_instruments",
            "A thermocouple (e.g., Chromel-Alumel or Platinum-Rhodium) operates on which physical effect to measure temperature?",
            "Peltier effect", "Seebeck effect", "Hall effect", "Piezoelectric effect", 1,
            "Seebeck effect produces an EMF proportional to the temperature difference between the hot measuring junction and cold reference junction."
        ),
        topicMcq(
            "meas_p2_q19", "ee_04_instruments",
            "Piezoelectric transducers (using quartz or PZT crystals) can measure dynamic pressure, vibration, and acceleration, but CANNOT measure:",
            "High-frequency impacts", "Static (constant DC) forces over a long duration", "Ultrasonic pulses", "Dynamic strain", 1,
            "Charge generated by a static force leaks away through crystal/amplifier resistance, so piezoelectric sensors work only for dynamic (varying) forces."
        ),
        topicMcq(
            "meas_p2_q20", "ee_04_instruments",
            "In a metallic bonded resistance strain gauge, the Gauge Factor (G_f) is defined as:",
            "(ΔR / R) / (ΔL / L)", "(ΔL / L) / (ΔR / R)", "R × Strain", "Stress / Strain", 0,
            "Gauge Factor G_f = fractional change in resistance / mechanical strain = (ΔR/R) / ε (~2 for metallic gauges, ~100+ for semiconductor)."
        ),
        topicMcq(
            "meas_p2_q21", "ee_04_instruments",
            "A Thermistor differs from a Platinum RTD (Pt100) because most NTC thermistors have:",
            "Positive linear temperature coefficient",
            "Large negative temperature coefficient (NTC) and nonlinear R–T curve",
            "Zero resistance change with temperature",
            "Capability up to 2000 °C", 1,
            "NTC semiconductor thermistors have high sensitivity and a nonlinear negative temperature coefficient (resistance falls rapidly as T rises)."
        ),
        topicMcq(
            "meas_p2_q22", "ee_04_instruments",
            "Which type of Digital Voltmeter (DVM) integrates the input signal over a fixed period (multiple of 20 ms for 50 Hz) to give outstanding 50 Hz mains noise rejection?",
            "Ramp-type DVM", "Successive-approximation DVM", "Dual-slope integrating DVM", "Flash ADC", 2,
            "Dual-slope DVM integrates over 1/f_line (20 ms), averaging out 50 Hz AC hum/noise completely."
        ),
        topicMcq(
            "meas_p2_q23", "ee_04_instruments",
            "A 3½-digit Digital Multimeter can display a maximum count of:",
            "999", "1999", "3999", "9999", 1,
            "3 full digits (0–9) plus 1 half-digit (0 or 1) → maximum reading 1999 (counts 0000 to 1999)."
        ),
        topicMcq(
            "meas_p2_q24", "ee_04_instruments",
            "For measuring a high resistance (such as cable insulation resistance ~100 MΩ) using Loss-of-Charge or Megohm bridge, a 'guard terminal' is used to:",
            "Amplify voltage",
            "Bypass surface leakage currents around the measuring galvanometer",
            "Reduce battery voltage",
            "Short the earth electrode", 1,
            "Guard ring/terminal diverts surface moisture leakage current directly back to the supply so only true volume insulation resistance is measured."
        ),
        topicMcq(
            "meas_p2_q25", "ee_04_instruments",
            "Which instrument is used to measure high AC voltage peaks accurately using the breakdown of an air gap between two polished spheres?",
            "Hot-wire meter", "Sphere gap voltmeter", "Hay bridge", "Synchroscope", 1,
            "Standard IEEE/IEC sphere gaps accurately measure high peak AC and impulse breakdown voltages based on gap spacing and air density."
        ),
        topicMcq(
            "meas_p2_q26", "ee_04_instruments",
            "A Q-meter operates on the principle of:",
            "Parallel resonance", "Series RLC resonance (V_C = Q × V_input)", "Maxwell bridge null", "Hall effect", 1,
            "At series resonance, capacitor voltage V_C = Q × E_osc, allowing direct readout of coil quality factor Q."
        ),
        topicMcq(
            "meas_p2_q27", "ee_04_instruments",
            "Which bridge is used to measure very high resistance in the mega-ohm range with high accuracy?",
            "Kelvin double bridge", "Megohm bridge / High-voltage Schering", "Wien bridge", "Owen bridge", 1,
            "Megohm bridges use high-stability standards and guard circuits; Kelvin double bridge is strictly for low resistances (< 1 Ω)."
        ),
        topicMcq(
            "meas_p2_q28", "ee_04_instruments",
            "A 10× passive oscilloscope probe attenuates the voltage by 10 times primarily in order to:",
            "Reduce oscilloscope input impedance",
            "Increase probe input impedance (typically 10 MΩ // small pF) and minimize circuit loading",
            "Convert AC into DC",
            "Eliminate ground reference", 1,
            "A 10× probe boosts input resistance 10× (to 10 MΩ) and slashes capacitive loading on sensitive high-frequency circuits."
        ),
        topicMcq(
            "meas_p2_q29", "ee_04_instruments",
            "A Hall-effect sensor is commonly used in clamp-on DC/AC ammeters because it produces an output voltage proportional to:",
            "Magnetic flux density B (and hence DC or AC current)",
            "Rate of change dΦ/dt only",
            "Temperature difference",
            "Square of frequency", 0,
            "Hall voltage V_H ∝ B × I_control, allowing non-contact measurement of steady DC as well as AC magnetic fields."
        ),
        topicMcq(
            "meas_p2_q30", "ee_04_instruments",
            "In a 1-phase dynamometer power-factor meter, there is NO controlling spring because:",
            "It rotates continuously at 1500 rpm",
            "Two crossed pressure coils provide opposing torques whose equilibrium angle depends purely on phase angle φ",
            "Eddy currents provide restoring force",
            "Air friction holds the pointer", 1,
            "In crossed-coil power factor meters, controlling springs are omitted so the pointer settles at an angle equal to power-factor angle φ even after supply is turned off."
        )
    )
}
