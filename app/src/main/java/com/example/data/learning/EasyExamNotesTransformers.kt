package com.example.data.learning

/**
 * BHEL Supervisor Trainee (Diploma MCQ Level) filtered Easy Exam Notes
 * from uploaded Chapters 4, 5, and 6:
 * - Single-Phase Transformer (Lesson 5.4)
 * - Three-Phase Transformer & Special Purpose Transformers (Lesson 5.5)
 *
 * Strictly filtered to BHEL ST level: removes heavy phasor constructions, complex-number phasor
 * arithmetic, IEEE C57.110 derating derivations, volt-second core design proofs, and essays.
 */
object EasyExamNotesTransformers {

    private val sub4SinglePhaseTransformer = EasyExamNoteSheet(
        chapterLabel = "Topic 5.4 • Single-Phase Transformer (Ch. 4 ST Filtered)",
        title = "Single-Phase Transformer — Working, Tests, Efficiency & Auto-Transformer",
        easyMeaning = "A transformer is a static AC machine that steps voltage up or down at the SAME frequency using mutual induction. It has no moving parts (95–99.5% efficient) and NEVER works on DC. (Note: AC Generator / Alternator is covered in Lesson 5.7.)",
        memoryTrick = "OC Test = LV side energized, HV open = Iron loss (Core). SC Test = HV side energized at 5–10% V, LV shorted = Full-load Copper loss. Tap changer is ALWAYS on HV side (low current, easy outer access)!",
        sections = listOf(
            EasyNoteSection(
                heading = "1. Working Principle, Core Materials & Transformer Parts",
                bullets = listOf(
                    EasyBullet("Mutual induction & No DC", "Alternating flux links primary and secondary coils on a laminated iron core. On DC, flux is constant → dΦ/dt = 0 → no back EMF → primary draws huge current and burns!"),
                    EasyBullet("Why rated in kVA (not kW)", "Copper loss depends on current (I) and iron loss depends on voltage (V); total loss depends on VA (kVA), independent of load power factor."),
                    EasyBullet("Core material (CRGO)", "0.23–0.35 mm Cold Rolled Grain Oriented (CRGO) silicon steel (3–4% Si) laminations — grain orientation cuts hysteresis loss, thin insulated laminations cut eddy-current loss. (Rotating machines use CRNGO.)"),
                    EasyBullet("Oil, Conservator & Breather", "Mineral oil insulates (≥30 kV for 2.5 mm gap) and cools. Conservator allows thermal oil expansion. Breather contains SILICA GEL to absorb air moisture (BLUE when dry → PINK when wet)."),
                    EasyBullet("Buchholz Relay", "Gas-operated relay fitted in the pipe between main tank and conservator (>500 kVA oil transformers). Detects INTERNAL faults: slow gas → Alarm; violent oil surge → Trip."),
                    EasyBullet("Explosion Vent & Bushings", "Explosion vent relieves sudden internal pressure during severe faults. Porcelain bushings insulate HV/LV leads coming out of the tank.")
                )
            ),
            EasyNoteSection(
                heading = "2. Must-Remember Formulas (Single-Phase Transformer)",
                isFormulaSection = true,
                bullets = listOf(
                    EasyBullet("EMF Equation", "E = 4.44 · f · N · Φm = 4.44 · f · N · Bm · Ai  [V]   (Volts/turn is SAME on primary & secondary)"),
                    EasyBullet("Transformation Ratio (K)", "K = V2 / V1 = E2 / E1 = N2 / N1 = I1 / I2   (K > 1 step-up, K < 1 step-down, K = 1 isolation)"),
                    EasyBullet("No-Load Current Components", "I0 = 2–5% of FL current (low lag pf 0.1–0.3).  Core loss: Iw = I0 cos φ0  |  Magnetising: Iμ = I0 sin φ0"),
                    EasyBullet("Referring Impedances (High-Freq MCQ!)", "Secondary → Primary: R2' = R2 / K², X2' = X2 / K²   |   Primary → Secondary: R1' = K²·R1, R02 = R2 + K²·R1"),
                    EasyBullet("Voltage Regulation (%VR)", "%VR = [I2(R02 cos φ ± X02 sin φ) / E2] × 100   (+ for lagging pf, − for leading pf)"),
                    EasyBullet("Losses & Maximum Efficiency", "Total loss = Pi (constant) + x²·Pcu,FL.  Max η when Pi = x²·Pcu,FL  ⇒  x = √(Pi / Pcu,FL)  (independent of pf; highest at unity pf)"),
                    EasyBullet("All-Day (Energy) Efficiency", "η_all-day = (24-hr kWh Output) / (24-hr kWh Output + 24·Pi + Σ x²·Pcu,FL·t)  (Always < commercial η; used for distribution transformers)"),
                    EasyBullet("Auto-Transformer Saving & Power", "Conduction power = K · S  |  Induction power = (1 − K) · S  |  Copper saving = K × (2-winding copper)   [for K < 1]")
                )
            ),
            EasyNoteSection(
                heading = "3. Regulation, Polarity, Parallel Operation & Tap Changers",
                bullets = listOf(
                    EasyBullet("Zero & Negative Voltage Regulation", "Possible ONLY for LEADING (capacitive) power factor loads! Zero VR occurs at leading tan φ = R02 / X02; maximum VR occurs at lagging tan φ = X02 / R02."),
                    EasyBullet("Per-Unit Impedance Fact", "Per-unit impedance Zpu is IDENTICAL whether referred to primary or secondary (typical value 0.04–0.10). Rpu equals full-load copper loss fraction."),
                    EasyBullet("Polarity Test", "Subtractive polarity: voltmeter reads V1 − V2 (standard for HV/large units). Additive polarity: voltmeter reads V1 + V2. Essential before parallel operation!"),
                    EasyBullet("Parallel Operation Conditions", "ESSENTIAL: Same polarity (else dead short!), same voltage ratio (else no-load circulating current), same frequency. DESIRABLE: Same %Z (lower %Z takes MORE load share relative to rating!) and same X/R ratio."),
                    EasyBullet("Tap Changers (Always on HV Side)", "Placed on HV winding because HV current is smaller (less arcing), more turns give finer steps, and HV is the outer accessible winding. Off-circuit = de-energised (distribution); OLTC = on-load with transition resistor/reactor (power transformers)."),
                    EasyBullet("Auto-Transformer Key Points", "Single shared winding → NO electrical isolation (fault on HV transfers HV to LV!). Best economy when K is close to 1 (e.g., K = 0.8 saves 80% copper). Used in motor starters, variacs, and 400/220 kV grid interconnection.")
                )
            )
        ),
        tables = listOf(
            EasyNoteTable(
                title = "Core-Type vs Shell-Type Transformer",
                headers = listOf("Feature", "Core-Type", "Shell-Type"),
                rows = listOf(
                    listOf("Layout", "Windings surround core (2 limbs)", "Core surrounds windings (3 limbs; central limb 2× area)"),
                    listOf("Magnetic paths", "1 series path (longer)", "2 parallel paths (shorter)"),
                    listOf("Laminations & Coils", "L or U-I; cylindrical (LV inner, HV outer)", "E-I; sandwich (interleaved) coils"),
                    listOf("Best suited for", "High voltage, low current; easy repair", "Low voltage, high current; high short-circuit strength")
                )
            ),
            EasyNoteTable(
                title = "Open-Circuit (OC) Test vs Short-Circuit (SC) Test (Most Asked!)",
                headers = listOf("Parameter", "Open-Circuit (OC) Test", "Short-Circuit (SC) Test"),
                rows = listOf(
                    listOf("Energised side", "LV side at 100% RATED voltage", "HV side at 2–10% REDUCED voltage"),
                    listOf("Other side", "HV side left OPEN", "LV side SHORT-CIRCUITED"),
                    listOf("Current & Loss found", "No-load current I0 → IRON (Core) loss Pi", "Rated full-load current → FL COPPER loss Pcu"),
                    listOf("Parameters obtained", "Shunt branch: R0 and X0 (use low-pf wattmeter)", "Series branch: R0e, X0e, Z0e (neglect core loss)")
                )
            )
        ),
        examTraps = listOf(
            "Never run a 50 Hz transformer on a lower frequency (e.g., 25 Hz) at rated voltage: Φm ∝ V/f doubles → core saturates → excessive magnetising current & overheating!",
            "Load fraction for max efficiency x = √(Pi / Pcu,FL) does NOT depend on power factor (though the maximum efficiency value is highest at unity pf).",
            "During OC test, LV side is energised only for safety and convenient lab voltage — NEVER say iron loss occurs only in LV!",
            "Two-winding transformer has electrical isolation; an auto-transformer does NOT (conduction + induction)."
        ),
        quickChecks = listOf(
            EasyQuickCheck("1. Transformer has Pi = 400 W and full-load copper loss Pcu,FL = 1600 W. At what % load is efficiency max?", "x = √(400 / 1600) = √0.25 = 0.50 ⇒ 50% of full load!"),
            EasyQuickCheck("2. At half full-load (x = 0.5), what is the copper loss if full-load copper loss is 1600 W?", "Pcu = x² × Pcu,FL = (0.5)² × 1600 = 0.25 × 1600 = 400 W."),
            EasyQuickCheck("3. A 20 kVA step-down auto-transformer has K = 0.75. How much power goes by conduction vs induction?", "Conduction = 0.75 × 20 = 15 kVA; Induction = (1 − 0.75) × 20 = 5 kVA (saves 75% copper!)."),
            EasyQuickCheck("4. Colour of silica gel in transformer breather when dry vs when saturated with moisture?", "Dry = Blue; Wet/Saturated = Pink (needs heating/reactivation).")
        ),
        practiceMcqs = listOf(
            LessonMcq(
                id = "st_tx1_1",
                question = "In the Open-Circuit (OC) test on a transformer, which loss is mainly measured and on which side is the supply normally connected?",
                options = listOf("Copper loss, HV side", "Iron loss, LV side", "Iron loss, HV side", "Copper loss, LV side"),
                correctIndex = 1,
                explanation = "OC test applies rated voltage to the LV side (for safety) with HV open, measuring constant core (iron) loss Pi."
            ),
            LessonMcq(
                id = "st_tx1_2",
                question = "A transformer has iron loss of 900 W and full-load copper loss of 1600 W. Maximum efficiency occurs at what load fraction?",
                options = listOf("56.25%", "75%", "80%", "100%"),
                correctIndex = 1,
                explanation = "x = √(Pi / Pcu,FL) = √(900 / 1600) = 3/4 = 0.75 (75% of full load)."
            ),
            LessonMcq(
                id = "st_tx1_3",
                question = "Voltage regulation of a transformer can be zero or negative ONLY when the load power factor is:",
                options = listOf("Lagging", "Unity", "Leading", "Zero lagging"),
                correctIndex = 2,
                explanation = "For leading pf, the minus sign in (R cos φ − X sin φ) can make regulation zero (at tan φ = R/X) or negative."
            ),
            LessonMcq(
                id = "st_tx1_4",
                question = "Tap changers on power and distribution transformers are ALWAYS provided on the HV winding because:",
                options = listOf("HV winding has fewer turns", "HV current is lower and HV is on the outside", "HV insulation is cheaper", "LV winding cannot be tapped electrically"),
                correctIndex = 1,
                explanation = "Lower HV current reduces contact arcing, more turns allow finer voltage steps, and the outer HV coil is easily accessible."
            ),
            LessonMcq(
                id = "st_tx1_5",
                question = "A Buchholz relay is installed on oil-immersed transformers above 500 kVA to protect against:",
                options = listOf("External line-to-ground faults", "Internal incipient and severe faults inside the tank", "Over-frequency operation", "Lightning surges on bushings"),
                correctIndex = 1,
                explanation = "Placed between tank and conservator, Buchholz relay detects gas bubbles from slow internal faults (alarm) and oil surge from severe internal faults (trip)."
            )
        )
    )

    private val sub5ThreePhaseAndSpecial = EasyExamNoteSheet(
        chapterLabel = "Topic 5.5 • 3-Phase & Special Transformers (Ch. 5 & 6 ST Filtered)",
        title = "Three-Phase Transformer, Vector Groups, Cooling & Special Transformers",
        easyMeaning = "Three-phase transformers step power up for transmission and down to 415 V / 240 V for consumers (usually Dyn11). Special-purpose transformers (Isolation, Welding, Pulse, K-Factor) solve safety, arc-welding, gate-firing, and harmonic-load problems.",
        memoryTrick = "Clock rule (IS:2026): Capital = HV (fixed at 12 o'clock), small = LV, 1 hour = 30°. Dyn11 = HV Delta, LV Star+neutral, LV LEADS HV by 30°! Open Delta = 57.7% output, 86.6% utilisation. Scott Teaser = 86.6% turns!",
        sections = listOf(
            EasyNoteSection(
                heading = "1. Three-Phase Construction, Cores & Winding Types",
                bullets = listOf(
                    EasyBullet("3-Limb vs 5-Limb Core", "In a 3-limb core, sum of 3 fluxes = 0 at every instant (no return path for zero-sequence / 3rd harmonic flux). A 5-limb core has two extra outer limbs giving a return path for zero-sequence flux and reducing EHV unit height."),
                    EasyBullet("Winding Types (Direct Match)", "Concentric/Helical = LV of core-type; Cross-over = small HV (≤20 kVA); Disc / Continuous Disc = large HV (>33 kV); Sandwich = shell-type; Foil = dry-type LV."),
                    EasyBullet("IS:2026 Vector Groups", "Group I (0°): Yy0, Dd0, Dz0 | Group II (180°): Yy6, Dd6, Dz6 | Group III (−30°, LV lags HV): Dy1, Yd1, Yz1 | Group IV (+30°, LV leads HV): Dyn11, Yd11, Yz11."),
                    EasyBullet("Common Connection Uses", "Dyn11 = standard distribution (gives 3-Φ 4-wire 415/240 V neutral & circulates 3rd harmonics). Y-d = step-down receiving end. D-y = step-up at generating stations. Y-y needs earthed neutral or delta tertiary (else neutral shifts & 3rd harmonics distort voltage)."),
                    EasyBullet("Zig-Zag Earthing Transformer", "Creates an ARTIFICIAL NEUTRAL on ungrounded delta systems. Offers HIGH impedance to normal (positive/negative sequence) currents and VERY LOW impedance to zero-sequence earth-fault currents. Uses ~15% extra copper (Vph = √3 E)."),
                    EasyBullet("Delta Tertiary Winding", "Third winding (usually ~1/3 main kVA, connected in delta) in Y-Y / EHV auto-transformers (YNyn0d11). Circulates 3rd harmonic currents, stabilises neutral, and feeds station auxiliaries or shunt reactors/capacitors.")
                )
            ),
            EasyNoteSection(
                heading = "2. Cooling Codes (IS:2026), Scott, Open Delta & Parallel Operation",
                isFormulaSection = true,
                bullets = listOf(
                    EasyBullet("4-Letter Cooling Code", "1st: O=Oil, A=Air  |  2nd: N=Natural, F=Forced, D=Directed  |  3rd: A=Air, W=Water  |  4th: N=Natural, F=Forced"),
                    EasyBullet("Common Cooling Types", "AN/AF (dry indoor) → ONAN (distribution & up to ~30 MVA) → ONAF (fans add 25–60% rating) → OFAF / OFWF (pumps) → ODAF (EHV). Every 6–8 °C above limit HALVES insulation life!"),
                    EasyBullet("Scott-T Connection (3-Φ ↔ 2-Φ)", "Uses Main (centre-tapped) + Teaser transformer. Teaser primary turns = 86.6% (√3/2) of Main turns! Gives two equal voltages 90° apart (electric traction, arc furnaces)."),
                    EasyBullet("Open Delta (V-V) Connection", "2 single-phase units supply 3-Φ load if 1 unit of Δ-Δ bank fails. Capacity = √3·St = 57.7% of closed delta! Utilisation factor = √3/2 = 86.6%!"),
                    EasyBullet("3-Φ Parallel & Phasing-Out Test", "Essential: Same polarity, phase sequence, vector group (phase shift), voltage ratio, frequency. Phasing-out test links a1–a2 and checks voltmeter readings (0 V on b1–b2 & c1–c2 confirms right phasing before paralleling).")
                )
            ),
            EasyNoteSection(
                heading = "3. Amorphous Core & IS:1180 Distribution Standard",
                bullets = listOf(
                    EasyBullet("Amorphous Core (Metallic Glass)", "Rapidly cooled Fe-B-Si alloy ribbons (~0.025 mm thin, non-crystalline). Cuts NO-LOAD (core) loss by 60–70% compared to CRGO! Trade-offs: lower saturation (~1.5 T vs 1.9 T), lower stacking factor, very brittle, bigger size, higher initial cost."),
                    EasyBullet("IS:1180 (Part I) Standard", "Covers outdoor oil-immersed 3-Φ distribution transformers up to 2500 kVA, up to 33 kV, 50 Hz, Dyn11, ONAN, off-circuit HV tap changer (+5% to −10% in 2.5% steps), 415/240 V 4-wire output.")
                )
            ),
            EasyNoteSection(
                heading = "4. Special Purpose Transformers (Chapter 6 — High-Yield Short Notes)",
                bullets = listOf(
                    EasyBullet("Isolation Transformer", "1:1 voltage ratio with two completely separate windings and an EARTHED FARADAY (electrostatic) SHIELD between them (open overlap so it is NOT a shorted turn). Diverts HF common-mode noise to earth, breaks ground loops, prevents shock on single earth fault (hospitals, PLCs, electronics repair)."),
                    EasyBullet("Welding Transformer (1-Φ)", "Step-down transformer with HIGH open-circuit voltage (55–100 V to strike arc), LOW arc voltage (20–40 V), high adjustable current, and LARGE LEAKAGE REACTANCE giving a DROOPING V–I characteristic that limits short-circuit current. Low pf (0.4–0.6 lag). Duty cycle = % of 10-min cycle; I_x = I_rated × √(D_rated / D_x)."),
                    EasyBullet("Pulse Transformer", "Transmits rectangular pulses with isolation for SCR/TRIAC gate firing, MOSFET/IGBT gate drives, Ethernet & radar. Uses FERRITE core and BIFILAR / interleaved windings for low leakage inductance & capacitance (fast rise time) and high magnetising inductance (low pulse droop ≈ tp·RL / Lm)."),
                    EasyBullet("K-Factor Transformer", "Designed for NON-LINEAR harmonic loads (SMPS, computers, VFDs, UPS). Pure sine wave has K = 1; eddy losses scale as h² (K = Σ Ih²·h² / Σ Ih²). Triplen harmonics (3rd, 9th, 15th) add in neutral → uses 200% rated neutral, transposed conductors, lower Bm, delta primary (K-4, K-9, K-13, K-20).")
                )
            )
        ),
        tables = listOf(
            EasyNoteTable(
                title = "Bank of 3 Single-Phase Units vs Single 3-Phase Unit",
                headers = listOf("Point", "Bank of 3 Single-Phase", "Single 3-Phase Unit"),
                rows = listOf(
                    listOf("Cost, space & oil", "~15% higher cost & space", "Cheaper, compact, higher η"),
                    listOf("If 1 phase fails", "Other 2 can run Open Delta (57.7%)", "Entire unit goes out of service"),
                    listOf("Spare & Transport", "1 spare 1-Φ unit; easy EHV transport", "Full 3-Φ spare needed; bulky at EHV")
                )
            ),
            EasyNoteTable(
                title = "Power Transformer vs Distribution Transformer (Classic MCQ Table)",
                headers = listOf("Feature", "Power Transformer", "Distribution Transformer"),
                rows = listOf(
                    listOf("Location & Voltage", "Stations/substations (≥33 kV, >500 kVA)", "Near consumers (11/33 kV → 415 V, ≤2500 kVA)"),
                    listOf("Max efficiency point", "Near FULL LOAD (high load factor)", "At 50–60% load (low iron loss; ALL-DAY η)"),
                    listOf("Tap changer & Vector", "OLTC (on-load); YNyn0d11 / YNd1", "Off-circuit (±5%); Dyn11 (4-wire LV)"),
                    listOf("Cooling & Protection", "ONAF/OFAF/ODAF; Buchholz, diff relay", "Usually ONAN; HG fuse, breather")
                )
            )
        ),
        examTraps = listOf(
            "Open Delta (V-V) output is 57.7% of closed delta (1/√3) — NOT 66.7%! Its utilisation factor is 86.6% (√3/2).",
            "In Dyn11, capital D = HV Delta, small y = LV Star, n = LV neutral brought out, 11 = LV LEADS HV by 30° (1 = LV lags HV by 30°).",
            "Group I (0°) and Group II (180°) transformers can NEVER be paralleled together!",
            "Welding transformer intentionally has HIGH leakage reactance to produce a drooping V–I curve (normal power transformers keep leakage reactance low).",
            "K-Factor of a pure sinusoidal (linear) load is K = 1, NOT zero!"
        ),
        quickChecks = listOf(
            EasyQuickCheck("1. Three 100 kVA units form a closed delta (300 kVA). One fails — what is the Open Delta capacity?", "S_V-V = 0.577 × 300 = 173.2 kVA (or √3 × 100 = 173.2 kVA)."),
            EasyQuickCheck("2. What does Dyn11 stand for as per IS:2026?", "HV Delta, LV Star with neutral brought out, LV line voltage LEADS HV by 30°."),
            EasyQuickCheck("3. What impedance does a zig-zag earthing transformer offer to zero-sequence currents?", "VERY LOW impedance (fluxes of opposite half-windings on each limb cancel out)."),
            EasyQuickCheck("4. Why is a 200% rated neutral provided in K-factor transformers?", "Because triplen harmonics (3rd, 9th, 15th) are in phase and ADD UP in the neutral conductor instead of cancelling!")
        ),
        practiceMcqs = listOf(
            LessonMcq(
                id = "st_tx3_1",
                question = "The vector group symbol Dyn11 as per IS:2026 means:",
                options = listOf(
                    "HV star, LV delta, LV lags HV by 30°",
                    "HV delta, LV star with neutral, LV leads HV by 30°",
                    "HV delta, LV star, zero phase shift",
                    "HV star, LV zig-zag, 180° phase shift"
                ),
                correctIndex = 1,
                explanation = "Capital D = HV Delta, small yn = LV Star with neutral, clock number 11 = LV leads HV by 30°."
            ),
            LessonMcq(
                id = "st_tx3_2",
                question = "In a Scott-connected transformer (3-phase to 2-phase), the teaser primary has what percentage of the main primary turns?",
                options = listOf("50%", "57.7%", "86.6%", "100%"),
                correctIndex = 2,
                explanation = "Teaser voltage is (√3/2) VL = 0.866 VL, so teaser primary uses 86.6% of main primary turns for equal volts/turn."
            ),
            LessonMcq(
                id = "st_tx3_3",
                question = "The output capacity of an Open Delta (V-V) bank compared to a Closed Delta bank of identical transformers is:",
                options = listOf("57.7%", "66.7%", "86.6%", "50%"),
                correctIndex = 0,
                explanation = "Open delta delivers √3 St vs 3 St for closed delta → √3 / 3 = 1/√3 = 57.7% (utilisation of the 2 units is 86.6%)."
            ),
            LessonMcq(
                id = "st_tx3_4",
                question = "A single-phase AC arc welding transformer is designed to have:",
                options = listOf(
                    "Low leakage reactance and flat V–I characteristic",
                    "High leakage reactance and drooping V–I characteristic",
                    "High secondary voltage and low current",
                    "Unity power factor at short circuit"
                ),
                correctIndex = 1,
                explanation = "High leakage reactance creates a drooping V–I curve: high OCV (55–100 V) strikes the arc and drops to 20–40 V under load, limiting short-circuit current."
            ),
            LessonMcq(
                id = "st_tx3_5",
                question = "For a pure sinusoidal (linear) load current with no harmonics, the K-factor of a transformer is:",
                options = listOf("0", "1", "4", "13"),
                correctIndex = 1,
                explanation = "K = Σ(Ih² · h²) / Σ(Ih²). With only fundamental h = 1 present, K = 1² = 1."
            )
        )
    )

    fun getNoteForSubtopic(subtopicId: String): EasyExamNoteSheet? = when (subtopicId) {
        "ee_05_machines_sub_4" -> sub4SinglePhaseTransformer
        "ee_05_machines_sub_5" -> sub5ThreePhaseAndSpecial
        else -> null
    }
}
