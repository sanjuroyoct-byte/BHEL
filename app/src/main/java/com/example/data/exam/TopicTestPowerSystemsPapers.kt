package com.example.data.exam

import com.example.data.model.PracticeQuestion

internal object TopicTestPowerSystemsPapers {

    val paper1Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "ps_p1_q01", "ee_07_power_plant",
            "The Load Factor of a power station is defined as the ratio of:",
            "Maximum demand to connected load",
            "Average load to maximum demand",
            "Connected load to average load",
            "Plant capacity to maximum demand", 1,
            "Load Factor = Average Load / Maximum Demand (always ≤ 1)."
        ),
        topicMcq(
            "ps_p1_q02", "ee_07_power_plant",
            "A high diversity factor in a distribution system indicates:",
            "Higher cost of generation per unit",
            "Higher maximum demand on the station",
            "Lower maximum demand and lower capital cost per kW",
            "Poor load factor", 2,
            "Diversity factor (> 1) = Sum of individual max demands / Coincident max demand; higher diversity lowers station peak demand and cost."
        ),
        topicMcq(
            "ps_p1_q03", "ee_07_power_plant",
            "Two-part tariff charges the consumer on the basis of:",
            "Maximum demand (kW or kVA) and energy consumed (kWh)",
            "Connected load and power factor",
            "Fixed monthly rent only",
            "Energy consumed (kWh) only", 0,
            "Two-part tariff = (A × Maximum demand) + (B × kWh consumed)."
        ),
        topicMcq(
            "ps_p1_q04", "ee_07_power_plant",
            "In a thermal power plant, which component recovers heat from flue gases to preheat feed water before entering the boiler?",
            "Superheater", "Air preheater", "Economiser", "Condenser", 2,
            "An economiser uses waste flue-gas heat to preheat boiler feed water, improving thermal efficiency."
        ),
        topicMcq(
            "ps_p1_q05", "ee_07_power_plant",
            "Which power plant is best suited as a peak-load plant due to its fast start-up?",
            "Nuclear power plant",
            "Run-of-river hydro or gas turbine / pumped storage plant",
            "Large pulverized-coal base-load thermal plant",
            "Geothermal base plant", 1,
            "Gas turbines and pumped-storage hydro plants start in minutes, making them ideal for peak loads."
        ),
        topicMcq(
            "ps_p1_q06", "ee_07_power_plant",
            "In a nuclear reactor, the function of a moderator (such as heavy water or graphite) is to:",
            "Absorb excess neutrons to shut down the reactor",
            "Slow down fast neutrons to thermal energies",
            "Transfer heat from core to steam generator",
            "Shield radiation from operators", 1,
            "Moderators slow fast fission neutrons to thermal speeds to sustain U-235 fission; control rods absorb neutrons."
        ),
        topicMcq(
            "ps_p1_q07", "ee_07_power_plant",
            "A hydro-electric station operates under a high head (> 300 m) and low discharge. Which turbine is used?",
            "Kaplan turbine", "Francis turbine", "Pelton wheel", "Propeller turbine", 2,
            "Pelton wheel (impulse turbine) is used for high heads; Francis for medium; Kaplan for low heads & high discharge."
        ),
        topicMcq(
            "ps_p1_q08", "ee_07_power_plant",
            "If the load power factor improves from 0.8 lag to unity at constant kW load, the current drawn by the load:",
            "Increases by 25%", "Decreases by 20%", "Remains unchanged", "Doubles", 1,
            "I ∝ 1 / cos φ. New current = 0.8 × old current → 20% reduction."
        ),
        topicMcq(
            "ps_p1_q09", "ee_07_power_plant",
            "A consumer has a maximum demand of 40 kW and consumes 28,800 kWh in a 30-day month. What is the monthly load factor?",
            "50%", "75%", "80%", "100%", 3,
            "Average load = 28,800 / (30 × 24) = 28,800 / 720 = 40 kW; Load Factor = 40 / 40 = 1.00 = 100%."
        ),
        topicMcq(
            "ps_p1_q10", "ee_07_power_plant",
            "Power factor improvement capacitors are rated in:",
            "kW", "kVAR", "kWh", "Ohm", 1,
            "Shunt capacitor banks supply reactive power and are rated in kVAR."
        ),
        topicMcq(
            "ps_p1_q11", "ee_08_trans_dist",
            "ACSR conductors used in overhead transmission lines consist of:",
            "Aluminium core surrounded by steel strands",
            "Steel core surrounded by aluminium strands",
            "Copper core surrounded by aluminium strands",
            "Solid aluminium alloy without reinforcement", 1,
            "ACSR = Aluminium Conductor Steel Reinforced: central steel strands give tensile strength; outer Al carries current."
        ),
        topicMcq(
            "ps_p1_q12", "ee_08_trans_dist",
            "The skin effect in an AC transmission conductor increases when:",
            "Frequency decreases and conductor diameter decreases",
            "Frequency increases and conductor diameter increases",
            "Resistivity increases greatly",
            "DC supply is used", 1,
            "Skin effect forces AC current toward the surface; it increases with frequency, conductor diameter, and permeability."
        ),
        topicMcq(
            "ps_p1_q13", "ee_08_trans_dist",
            "Why are high-voltage overhead transmission lines transposed at regular intervals?",
            "To reduce corona loss",
            "To equalize inductance and capacitance per phase and balance phase voltages",
            "To reduce sag in the middle of the span",
            "To prevent lightning strikes", 1,
            "Transposition swaps conductor positions along the route so each phase has equal average inductance and capacitance."
        ),
        topicMcq(
            "ps_p1_q14", "ee_08_trans_dist",
            "The Ferranti effect occurs on long overhead lines under:",
            "Heavy lagging inductive load",
            "No-load or very light load",
            "Dead short-circuit at the receiving end",
            "Unity power factor full load", 1,
            "At no-load or light load, line charging current through series inductance makes receiving-end voltage > sending-end voltage."
        ),
        topicMcq(
            "ps_p1_q15", "ee_08_trans_dist",
            "How is the Ferranti effect compensated in EHV transmission lines?",
            "Series capacitors at midpoint",
            "Shunt inductors (reactors) connected at the receiving end",
            "Shunt capacitors at the receiving end",
            "Increasing conductor spacing", 1,
            "Shunt reactors absorb excess lagging/capacitive VARs during light load to keep receiving-end voltage within limits."
        ),
        topicMcq(
            "ps_p1_q16", "ee_08_trans_dist",
            "If the span length L of an overhead transmission line is doubled while tension T and weight per unit length w remain constant, the sag S becomes:",
            "Half", "Double", "Four times", "Eight times", 2,
            "Sag S = w L² / (8 T); therefore sag is proportional to L², becoming 2² = 4 times."
        ),
        topicMcq(
            "ps_p1_q17", "ee_08_trans_dist",
            "In a string of 4 suspension insulator discs, why is the voltage across the disc nearest the conductor highest?",
            "Lower insulation resistance of the bottom disc",
            "Shunt capacitance between each metal pin and the grounded tower",
            "Mutual inductance with earth wire",
            "Higher temperature near the conductor", 1,
            "Shunt (stray) pin-to-tower capacitances carry unequal charging currents, placing maximum voltage stress on the unit closest to the line conductor."
        ),
        topicMcq(
            "ps_p1_q18", "ee_08_trans_dist",
            "A guard ring (static shield) is used with suspension insulators primarily to:",
            "Increase tower height",
            "Equalize potential distribution across discs and improve string efficiency",
            "Reduce sag during wind",
            "Eliminate skin effect", 1,
            "A guard ring adds capacitance between the line and lower insulator metal parts, compensating shunt capacitance and raising string efficiency."
        ),
        topicMcq(
            "ps_p1_q19", "ee_08_trans_dist",
            "Bundled conductors in EHV transmission lines (400 kV / 765 kV) are primarily used to:",
            "Reduce line capacitance",
            "Increase GMR, reduce inductance, and raise critical disruptive voltage (reduce corona)",
            "Increase skin effect",
            "Eliminate the need for insulators", 1,
            "Bundling increases effective GMR, lowering surface voltage gradient (reducing corona) and reducing inductive reactance."
        ),
        topicMcq(
            "ps_p1_q20", "ee_08_trans_dist",
            "Corona loss in a 50 Hz overhead line is reduced when:",
            "Air density decreases (high altitude)",
            "Conductor spacing increases or conductor radius increases",
            "Supply frequency increases",
            "Line voltage increases far above disruptive critical voltage", 1,
            "Larger conductor radius or wider spacing lowers electric field intensity at the surface, raising critical disruptive voltage."
        ),
        topicMcq(
            "ps_p1_q21", "ee_08_trans_dist",
            "For a lossless transmission line with inductance L and capacitance C per unit length, the surge impedance Z_0 is:",
            "√(L × C)", "√(L / C)", "√(C / L)", "L / C", 1,
            "Surge (characteristic) impedance Z_0 = √(L / C), typically ~400 Ω for overhead lines and ~40–60 Ω for underground cables."
        ),
        topicMcq(
            "ps_p1_q22", "ee_08_trans_dist",
            "What is the Surge Impedance Loading (SIL) of a 400 kV line if its surge impedance Z_0 = 400 Ω?",
            "100 MW", "200 MW", "400 MW", "1600 MW", 2,
            "SIL = V_L² / Z_0 = (400 kV)² / 400 Ω = 160,000 / 400 = 400 MW."
        ),
        topicMcq(
            "ps_p1_q23", "ee_08_trans_dist",
            "For a short transmission line represented by series impedance Z and shunt admittance Y ≈ 0, the ABCD constants satisfy:",
            "A = 1, B = Z, C = 0, D = 1",
            "A = 0, B = Z, C = Y, D = 0",
            "A = 1, B = Y, C = Z, D = 1",
            "A = Z, B = 1, C = 0, D = Z", 0,
            "Short line matrix: [A B; C D] = [1 Z; 0 1], giving AD − BC = 1."
        ),
        topicMcq(
            "ps_p1_q24", "ee_08_trans_dist",
            "According to Kelvin's Law, the most economical cross-sectional area of a conductor is one for which:",
            "Annual cost of energy wasted equals annual interest and depreciation on the variable part of capital cost",
            "Conductor resistance is zero",
            "Initial capital cost equals annual revenue",
            "Power loss equals 10% of load", 0,
            "Kelvin's Law balances annual capital charges proportional to area with annual I²R loss cost inversely proportional to area."
        ),
        topicMcq(
            "ps_p1_q25", "ee_08_trans_dist",
            "For the same power transmitted over a given distance at a fixed percentage power loss, increasing the transmission voltage by n times reduces conductor copper volume by a factor of:",
            "n", "n²", "√n", "2n", 1,
            "Current I ∝ 1/V, so loss I²R ∝ R/V²; keeping loss constant allows R ∝ V², so area A ∝ 1/V² (n² reduction)."
        ),
        topicMcq(
            "ps_p1_q26", "ee_08_trans_dist",
            "Which distribution topology offers highest reliability because consumers are fed from two directions?",
            "Radial system",
            "Tree-branch system",
            "Ring main system",
            "Unidirectional spur line", 2,
            "Ring main feeds every load point from two sides; isolating a faulted section preserves supply to healthy sections."
        ),
        topicMcq(
            "ps_p1_q27", "ee_08_trans_dist",
            "Pin-type porcelain insulators are normally economical and used up to a maximum system voltage of:",
            "11 kV", "33 kV", "132 kV", "400 kV", 1,
            "Pin insulators become bulky and costly above 33 kV; suspension insulators are used above 33 kV."
        ),
        topicMcq(
            "ps_p1_q28", "ee_08_trans_dist",
            "Which of the following statements is NOT true regarding a DC distribution system compared to an AC system?",
            "No skin effect in DC conductors",
            "Voltage level is easily stepped up or down using a simple static transformer",
            "No inductive reactance voltage drop in steady state",
            "Less insulation stress for the same working RMS voltage", 1,
            "Transformers cannot step DC voltage up or down — that requires power-electronic converters."
        ),
        topicMcq(
            "ps_p1_q29", "ee_08_trans_dist",
            "A 3-unit suspension insulator string has unit voltages V₁ = 6 kV (top), V₂ = 8 kV (middle), and V₃ = 10 kV (bottom). What is its string efficiency?",
            "60%", "75%", "80%", "90%", 2,
            "Total voltage = 6 + 8 + 10 = 24 kV. String efficiency = 24 / (3 × 10) × 100 = 80%."
        ),
        topicMcq(
            "ps_p1_q30", "ee_08_trans_dist",
            "Steady-state stability limit of a lossless short line (sending voltage E, receiving voltage V, reactance X) is approximately:",
            "E V / X", "E² / X", "(E − V) / X", "E V X", 0,
            "Real power transferred P = (E V / X) sin δ, which reaches maximum steady-state limit E V / X at δ = 90°."
        )
    )

    val paper2Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "ps_p2_q01", "ee_08_trans_dist",
            "In an underground cable, where does the maximum dielectric (electrostatic) stress occur?",
            "At the outer lead sheath",
            "At the surface of the conductor",
            "Midway between conductor and sheath",
            "In the outer armouring", 1,
            "Electric stress g = V / (r ln(R/r)) is inversely proportional to radius r, hence maximum at conductor surface r = r_c."
        ),
        topicMcq(
            "ps_p2_q02", "ee_08_trans_dist",
            "For most economical design of a single-core underground cable (uniform dielectric), the ratio of sheath inner radius R to conductor radius r should be:",
            "2.0", "e (≈ 2.718)", "3.14", "1.414", 1,
            "Minimising R for a given g_max gives ln(R/r) = 1 → R / r = e ≈ 2.718."
        ),
        topicMcq(
            "ps_p2_q03", "ee_08_trans_dist",
            "Capacitance grading and intersheath grading in HV underground cables are used to:",
            "Reduce conductor copper loss",
            "Achieve a more uniform radial electrostatic stress distribution",
            "Increase surge impedance",
            "Prevent mechanical damage during laying", 1,
            "Grading equalizes dielectric stress across insulation layers so outer insulation is better utilised."
        ),
        topicMcq(
            "ps_p2_q04", "ee_08_trans_dist",
            "If the per-unit impedance of a component on base S_old, V_old is Z_pu(old), its new per-unit impedance on base S_new, V_new is:",
            "Z_pu(old) × (S_new / S_old) × (V_old / V_new)²",
            "Z_pu(old) × (S_old / S_new) × (V_new / V_old)²",
            "Z_pu(old) × (S_new / S_old) × (V_new / V_old)",
            "Z_pu(old) × (S_old / S_new)", 0,
            "Change of base formula: Z_pu(new) = Z_pu(old) × (S_new / S_old) × (V_old / V_new)²."
        ),
        topicMcq(
            "ps_p2_q05", "ee_08_trans_dist",
            "Which sequence networks are connected in SERIES for a Single Line-to-Ground (L-G) fault at a bus?",
            "Positive, negative, and zero-sequence networks in parallel",
            "Positive, negative, and zero-sequence networks in series",
            "Positive and negative networks in parallel (zero excluded)",
            "Only positive-sequence network", 1,
            "For an L-G fault, I_a1 = I_a2 = I_a0, so all three sequence networks are connected in series."
        ),
        topicMcq(
            "ps_p2_q06", "ee_08_trans_dist",
            "For a Line-to-Line (L-L) fault without ground involvement, the zero-sequence current I_a0 is:",
            "Equal to I_a1", "Zero", "Three times I_a1", "Infinite", 1,
            "In a phase-to-phase (L-L) fault not involving ground, zero-sequence current cannot flow (I_a0 = 0)."
        ),
        topicMcq(
            "ps_p2_q07", "ee_08_trans_dist",
            "The most severe fault (highest fault current on the same bus) is usually:",
            "Single line-to-ground fault on an ungrounded system",
            "Symmetrical 3-phase (L-L-L) dead short circuit (or L-G very close to solidly grounded alternator)",
            "Open conductor fault",
            "High-resistance earth fault", 1,
            "Though L-G faults are most frequent (~70%), the symmetrical 3-phase fault is standard worst-case rating basis for breakers (except solidly grounded alternator terminals)."
        ),
        topicMcq(
            "ps_p2_q08", "ee_08_trans_dist",
            "Why are current-limiting reactors installed in bus-bars and feeders of large power stations?",
            "To improve power factor",
            "To limit short-circuit fault currents within circuit-breaker interrupting capacity",
            "To increase system frequency",
            "To reduce corona on bus-bars", 1,
            "Series reactors add reactance during faults, keeping short-circuit MVA within breaker ratings."
        ),
        topicMcq(
            "ps_p2_q09", "ee_08_trans_dist",
            "For a 3-phase circuit breaker rated 1500 MVA at 33 kV, the rated symmetrical breaking current is approximately:",
            "1500 / (√3 × 33) kA ≈ 26.2 kA",
            "1500 / 33 kA ≈ 45.5 kA",
            "1500 × √3 / 33 kA",
            "33 / 1500 kA", 0,
            "Breaking MVA = √3 × V_L(kV) × I_b(kA) → I_b = 1500 / (1.732 × 33) ≈ 26.24 kA."
        ),
        topicMcq(
            "ps_p2_q10", "ee_08_trans_dist",
            "The making capacity of a circuit breaker compared to its symmetrical breaking capacity is roughly:",
            "0.5 times", "1.0 times", "2.55 times", "5.0 times", 2,
            "Making capacity = 2.55 × symmetrical breaking capacity (factor 1.8 × √2 accounts for peak asymmetric DC offset)."
        ),
        topicMcq(
            "ps_p2_q11", "ee_08_trans_dist",
            "Restriking voltage in a circuit breaker appears across the contacts:",
            "Just before a fault occurs",
            "Transiently immediately after arc extinction at current zero",
            "Only during normal steady-state load",
            "Only in DC circuits", 1,
            "Restriking voltage is the high-frequency transient voltage across breaker contacts right after arc interruption at current zero."
        ),
        topicMcq(
            "ps_p2_q12", "ee_08_trans_dist",
            "Resistance switching in high-voltage circuit breakers is used mainly to:",
            "Increase making current",
            "Damp out high-frequency restriking voltage transients and prevent current chopping",
            "Eliminate the need for relays",
            "Boost load voltage", 1,
            "A shunt resistor across contacts damps LC oscillations, reducing RRRV and overvoltages during small inductive current interruption."
        ),
        topicMcq(
            "ps_p2_q13", "ee_08_trans_dist",
            "Which dielectric gas used in modern EHV circuit breakers has high electronegativity, non-flammability, and ~2.5× the dielectric strength of air?",
            "Nitrogen (N₂)", "Sulfur hexafluoride (SF₆)", "Carbon dioxide (CO₂)", "Helium", 1,
            "SF₆ absorbs free electrons rapidly and recovers dielectric strength almost instantaneously after current zero."
        ),
        topicMcq(
            "ps_p2_q14", "ee_08_trans_dist",
            "Vacuum circuit breakers (VCBs) are widely preferred in medium-voltage switchgear (11 kV – 33 kV) because:",
            "They require external compressed air compressors",
            "They have compact contact travel, zero fire risk, and very long maintenance-free life",
            "Vacuum conducts arc plasma well",
            "They are used exclusively for 765 kV lines", 1,
            "VCBs extinguish arcs at the first current zero in a tiny gap with no oil/gas refill and negligible maintenance."
        ),
        topicMcq(
            "ps_p2_q15", "ee_08_trans_dist",
            "In a fuse, the fusing factor is defined as:",
            "Rated current / Minimum fusing current",
            "Minimum fusing current / Rated current (always > 1)",
            "Prospective fault current / Rated current",
            "Pre-arcing time / Total operating time", 1,
            "Fusing factor = Minimum fusing current / Current rating (> 1; ~1.25 for HRC fuses, ~1.4–1.7 for rewirable fuses)."
        ),
        topicMcq(
            "ps_p2_q16", "ee_08_trans_dist",
            "Buchholz relay is installed on oil-immersed power transformers between:",
            "HV and LV bushings",
            "Main tank and conservator tank",
            "Radiator fins and earth",
            "Tap changer and core yoke", 1,
            "Buchholz relay sits in the pipe sloping from the main tank to the conservator to sense gas bubbles and oil surge during internal faults."
        ),
        topicMcq(
            "ps_p2_q17", "ee_08_trans_dist",
            "In a Buchholz relay, slow incipient faults (such as core-bolt heating or minor winding insulation breakdown) operate:",
            "The lower baffle float, tripping the circuit breaker immediately",
            "The upper float (mercury switch), sounding an alarm",
            "The earth-fault CT",
            "Only the explosion vent", 1,
            "Slow gas accumulation collects at the top and tilts the upper alarm float; severe faults create oil surge that trips the lower flap."
        ),
        topicMcq(
            "ps_p2_q18", "ee_08_trans_dist",
            "Which protective relay is used for primary unit protection of large power transformers and alternators against internal phase/ground faults?",
            "Overcurrent relay",
            "Merz-Price percentage differential relay",
            "Under-frequency relay",
            "Buchholz relay on dry-type units", 1,
            "Merz-Price differential protection compares currents entering and leaving the protected zone with restraint against external through-faults."
        ),
        topicMcq(
            "ps_p2_q19", "ee_08_trans_dist",
            "To eliminate the 30° phase shift in differential protection of a Y-Δ (star-delta) power transformer, the CTs are connected in:",
            "Star on star side and Star on delta side",
            "Delta on star side and Star on delta side",
            "Delta on delta side and Star on star side",
            "Open-delta on both sides", 1,
            "CTs are connected opposite to main transformer windings: Delta on the Star side, and Star on the Delta side."
        ),
        topicMcq(
            "ps_p2_q20", "ee_08_trans_dist",
            "Which distance relay is inherently directional and least affected by power swings, making it preferred for long EHV transmission lines?",
            "Plain impedance relay",
            "Reactance relay",
            "Mho (admittance) relay",
            "IDMT overcurrent relay", 2,
            "The Mho relay characteristic circle passes through the origin on the R-X plane, making it inherently directional and narrow against power swings."
        ),
        topicMcq(
            "ps_p2_q21", "ee_08_trans_dist",
            "For protection of very short transmission lines where arc resistance at the fault point can be significant, which distance relay is most suitable?",
            "Reactance relay", "Mho relay", "Overvoltage relay", "Thermal relay", 0,
            "Reactance relay responds only to X (X < X_set), ignoring fault arc resistance R_arc, which can be large relative to short-line impedance."
        ),
        topicMcq(
            "ps_p2_q22", "ee_08_trans_dist",
            "For an overcurrent relay with CT ratio 400/5 A and Plug Setting (PS) = 125%, the primary pickup current is:",
            "100 A", "400 A", "500 A", "625 A", 2,
            "Secondary pickup = 1.25 × 5 A = 6.25 A; Primary pickup = 6.25 × (400 / 5) = 500 A."
        ),
        topicMcq(
            "ps_p2_q23", "ee_08_trans_dist",
            "The Time Multiplier Setting (TMS) of an IDMT relay adjusts:",
            "The minimum pickup current",
            "The operating time for a given Plug Setting Multiplier (PSM)",
            "The CT turns ratio",
            "The DC auxiliary battery voltage", 1,
            "TMS scales the relay time-current curve vertically (t_actual = TMS × t_curve) to achieve time-graded discrimination."
        ),
        topicMcq(
            "ps_p2_q24", "ee_08_trans_dist",
            "In a 3-zone distance protection scheme, Zone 1 is normally set to cover:",
            "100% of the protected line instantaneously",
            "80% – 85% of the protected line instantaneously (no intentional delay)",
            "50% of the next adjacent line instantaneously",
            "200% of the line with 0.3 s delay", 1,
            "Zone 1 covers ~80–85% instantaneously to leave a safety margin against CT/PT errors overreaching onto the next section."
        ),
        topicMcq(
            "ps_p2_q25", "ee_08_trans_dist",
            "Which component is connected at substation entrances and transformer terminals to divert lightning surges safely to earth?",
            "Wave trap",
            "Surge arrester (Zinc Oxide / ZnO gapless arrester)",
            "Isolator",
            "Earth switch", 1,
            "ZnO metal-oxide surge arresters conduct heavily above clamping voltage to divert lightning/switching surges to ground with negligible follow current."
        ),
        topicMcq(
            "ps_p2_q26", "ee_08_trans_dist",
            "An isolator (disconnecting switch) in a substation must be operated ONLY under:",
            "Full-load rated current",
            "No-load / zero current condition (after circuit breaker opens)",
            "Short-circuit fault",
            "Capacitive charging current of 500 A", 1,
            "Isolators have no arc-quenching mechanism and must open/close only when the circuit breaker has already interrupted current."
        ),
        topicMcq(
            "ps_p2_q27", "ee_08_trans_dist",
            "What is the purpose of a Petersen coil (arc suppression coil) in neutral earthing?",
            "Increase line-to-ground fault current",
            "Neutralize capacitive earth-fault current during a transient single-line-to-ground fault",
            "Reduce line resistance",
            "Measure zero-sequence power", 1,
            "A tuned inductor from neutral to ground cancels the capacitive fault current from healthy phases, extinguishing arcing grounds."
        ),
        topicMcq(
            "ps_p2_q28", "ee_08_trans_dist",
            "Magnetizing inrush current in a power transformer during energisation contains a large:",
            "Second harmonic component",
            "Fifth harmonic component",
            "Seventh harmonic component",
            "Negative-sequence fundamental component only", 0,
            "Inrush current is highly asymmetrical and rich in 2nd harmonic; harmonic-restraint differential relays block tripping on 2nd harmonic."
        ),
        topicMcq(
            "ps_p2_q29", "ee_08_trans_dist",
            "Which of the following is NOT true about HVDC transmission compared to EHVAC transmission?",
            "No charging current or Ferranti effect on DC lines",
            "Only 2 conductors required for bipolar HVDC instead of 3",
            "Very cheap and simple DC circuit breakers are used at every substation",
            "Asynchronously links grids of different frequencies (e.g., 50 Hz and 60 Hz)", 2,
            "DC has no natural current zero, making HVDC circuit breakers complex and expensive; terminal converter stations are also costly."
        ),
        topicMcq(
            "ps_p2_q30", "ee_08_trans_dist",
            "In Power Line Carrier Communication (PLCC), the line trap (wave trap) is tuned to:",
            "Block 50 Hz power and pass carrier frequency",
            "Pass 50 Hz power freely and block high-frequency carrier signals from entering substation buses",
            "Step down 400 kV to 110 V",
            "Measure lightning current", 1,
            "A parallel LC wave trap offers negligible impedance at 50 Hz and high impedance to high-frequency (50–500 kHz) PLCC signals."
        )
    )
}
