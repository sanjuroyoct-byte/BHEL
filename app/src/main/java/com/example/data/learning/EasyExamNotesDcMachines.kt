package com.example.data.learning

/**
 * BHEL Supervisor Trainee (Diploma MCQ Level) filtered Easy Exam Notes
 * from uploaded Chapters 1, 2, and 3 (EMEC, DC Generator, DC Motor & BLDC).
 *
 * Strictly filtered to BHEL ST level: removes B.Tech/GATE partial-derivative coenergy proofs,
 * complex graphical O.C.C. interpolation, simultaneous parallel load-sharing algebra, and essays.
 */
object EasyExamNotesDcMachines {

    private val sub1Emec = EasyExamNoteSheet(
        chapterLabel = "Topic 5.1 • Machine Basics & EMEC (ST Filtered)",
        title = "Classification of Electrical Machines & Energy Conversion",
        easyMeaning = "An electrical machine converts energy using a magnetic field as the bridge between electrical energy and mechanical energy. Rotating machines (DC, Induction, Synchronous) have moving parts; transformers are static (no moving parts).",
        memoryTrick = "GRE & MLF: Generator = Right-hand rule = EMF | Motor = Left-hand rule = Force. Magnetic field stores ~10,000× more energy per unit volume than electric field, so almost all machines use magnetic coupling.",
        sections = listOf(
            EasyNoteSection(
                heading = "1. Why Magnetic Field Is Used as Coupling Medium",
                bullets = listOf(
                    EasyBullet("Energy density advantage", "Magnetic field energy density (B² / 2μ0) is about 10⁴ times higher than electric field energy density (½ ε0 E²) in air, making magnetic machines compact and practical."),
                    EasyBullet("Core energy balance", "Electrical input = Mechanical output + Change in magnetic field energy + Losses (copper, iron, friction & windage)."),
                    EasyBullet("Reluctance force rule", "In any singly excited magnetic system (relay, contactor, solenoid), linear stored energy is Wf = ½ L i², and electromagnetic force always pulls the moving part to REDUCE air-gap (increase inductance L).")
                )
            ),
            EasyNoteSection(
                heading = "2. Four Laws Behind Every Electrical Machine",
                isFormulaSection = true,
                bullets = listOf(
                    EasyBullet("Faraday's Law of Induction", "e = −N (dΦ / dt)  [V]  (EMF induced whenever magnetic flux linkage changes)"),
                    EasyBullet("Dynamically Induced EMF (Generators)", "e = B · l · v · sin θ  [V]  (Max when conductor cuts flux at 90°; zero when moving parallel)"),
                    EasyBullet("Lorentz Force (Motors)", "F = B · I · l · sin θ  [N]  (Force on current-carrying conductor in a magnetic field)"),
                    EasyBullet("Lenz's Law", "Direction of induced EMF / current always opposes the cause producing it (energy conservation).")
                )
            ),
            EasyNoteSection(
                heading = "3. Dynamically vs Statically Induced EMF",
                bullets = listOf(
                    EasyBullet("Dynamically induced EMF", "Produced by relative physical motion between conductor and magnetic field (DC generators, alternators)."),
                    EasyBullet("Statically induced EMF", "Produced by time-varying AC flux with stationary coils — self-induction (inductor) and mutual induction (transformer).")
                )
            )
        ),
        tables = listOf(
            EasyNoteTable(
                title = "Classification of Electrical Machines (Must-Know Table)",
                headers = listOf("Machine Type", "Motion", "Energy Conversion", "Examples"),
                rows = listOf(
                    listOf("Generator", "Rotating", "Mechanical → Electrical", "DC generator, Alternator"),
                    listOf("Motor", "Rotating", "Electrical → Mechanical", "DC motor, Induction, Synchronous"),
                    listOf("Transformer", "Static (none)", "AC Electrical → AC Electrical (same f)", "Power, Distribution, Auto-transformer"),
                    listOf("Converter", "Rotating / Static", "AC ↔ DC or frequency change", "Rotary converter, Rectifier, Inverter")
                )
            )
        ),
        examTraps = listOf(
            "Transformer is a STATIC device — it has NO friction or windage loss, so its efficiency is highest (95–99.5%).",
            "Fleming's RIGHT-hand rule = Generator (induced EMF direction). Fleming's LEFT-hand rule = Motor (force/motion direction). Never swap them!",
            "A conductor moving PARALLEL to magnetic flux lines (θ = 0°) induces ZERO EMF (sin 0° = 0)."
        ),
        quickChecks = listOf(
            EasyQuickCheck("1. A 0.5 m conductor moves at 10 m/s perpendicular to B = 0.8 T. Find induced EMF.", "e = B·l·v = 0.8 × 0.5 × 10 = 4 V"),
            EasyQuickCheck("2. Which coupling medium is used in practical power machines and why?", "Magnetic field — because its energy density in air is ~10,000× greater than electric field."),
            EasyQuickCheck("3. What kind of EMF is induced in a transformer winding?", "Statically (mutually) induced EMF — no moving parts.")
        ),
        practiceMcqs = listOf(
            LessonMcq(
                id = "st_emec_1",
                question = "Fleming's Right-Hand Rule is used to find the direction of:",
                options = listOf("Force on a motor conductor", "Induced EMF in a generator", "Magnetic flux around a wire", "Torque in an induction motor"),
                correctIndex = 1,
                explanation = "Memory trick GRE: Generator → Right-hand rule → EMF. Motor uses Left-hand rule for Force (MLF)."
            ),
            LessonMcq(
                id = "st_emec_2",
                question = "A 0.4 m conductor carries 15 A perpendicular to a 0.5 T magnetic field. The electromagnetic force is:",
                options = listOf("1.5 N", "3.0 N", "6.0 N", "30 N"),
                correctIndex = 1,
                explanation = "F = B·I·l·sin 90° = 0.5 × 15 × 0.4 × 1 = 3.0 N."
            ),
            LessonMcq(
                id = "st_emec_3",
                question = "In an electromagnetic relay, the armature is always pulled in the direction that:",
                options = listOf("Increases air-gap reluctance", "Reduces inductance", "Reduces air-gap and increases inductance", "Keeps flux constant at zero"),
                correctIndex = 2,
                explanation = "Magnetic force always acts to minimize reluctance (close the air-gap) and maximize inductance L."
            ),
            LessonMcq(
                id = "st_emec_4",
                question = "Which of the following is a static electrical machine with no friction or windage losses?",
                options = listOf("DC shunt generator", "Synchronous motor", "Transformer", "Squirrel-cage induction motor"),
                correctIndex = 2,
                explanation = "A transformer has no rotating parts, so mechanical (friction + windage) losses are zero."
            )
        )
    )

    private val sub2MotorVsGenerator = EasyExamNoteSheet(
        chapterLabel = "Topic 5.2 • Motor vs Generator Action (ST Filtered)",
        title = "Motor & Generator Action, Reversibility & Power Flow",
        easyMeaning = "Every rotating electrical machine is reversible: drive the shaft with a prime mover and it works as a Generator; feed it electrical power and it runs as a Motor. Both EMF and torque exist simultaneously inside the machine!",
        memoryTrick = "Generator pushes voltage OUT (Eg > V, Eg = V + IaRa). Motor pulls voltage IN (V > Eb, V = Eb + IaRa). Same machine — only the sign of IaRa flips!",
        sections = listOf(
            EasyNoteSection(
                heading = "1. Reversibility & Significance of Back EMF (Eb)",
                bullets = listOf(
                    EasyBullet("Reversible operation", "In a generator, induced EMF Eg drives load current while electromagnetic torque opposes the prime mover (braking torque). In a motor, electromagnetic torque drives the load while rotation induces Back EMF Eb opposing supply voltage V."),
                    EasyBullet("Self-regulating governor", "Back EMF Eb = V − IaRa makes a DC motor self-regulating: when load increases, speed dips slightly → Eb drops → (V − Eb) rises → Ia rises automatically to supply extra torque."),
                    EasyBullet("Why starter is needed", "At standstill N = 0 so Eb = 0. Since Ra is very small, direct starting current V/Ra would be 10–20× full-load current and burn the armature.")
                )
            ),
            EasyNoteSection(
                heading = "2. Essential Equations for Both Generator & Motor",
                isFormulaSection = true,
                bullets = listOf(
                    EasyBullet("EMF Equation (both)", "E = (P · Φ · Z · N) / (60 · A)  [V]   (Lap: A = P, Wave: A = 2)"),
                    EasyBullet("Armature Torque (both)", "Ta = (P · Z · Φ · Ia) / (2π · A) = 0.159 · (P · Z · Φ · Ia) / A  [N·m]"),
                    EasyBullet("Converted Power", "P_conv = E · Ia = Ta · ω   where ω = 2πN / 60  ⇒  Ta = 9.55 · (E · Ia) / N"),
                    EasyBullet("Efficiency & Max Efficiency", "η = P_out / (P_out + Losses).  Maximum efficiency occurs when Variable Loss (I²R) = Constant Loss (Iron + Mechanical).")
                )
            ),
            EasyNoteSection(
                heading = "3. Commutator Role (Classic Exam Question)",
                bullets = listOf(
                    EasyBullet("In DC Generator", "Armature coils ALWAYS generate AC internally. The commutator acts as a MECHANICAL RECTIFIER to convert internal AC into external DC."),
                    EasyBullet("In DC Motor", "External DC is converted by the commutator (acting as a MECHANICAL INVERTER) into alternating current inside armature coils so torque stays in one direction.")
                )
            )
        ),
        tables = listOf(
            EasyNoteTable(
                title = "DC Generator vs DC Motor (Exam Comparison)",
                headers = listOf("Feature", "DC Generator", "DC Motor"),
                rows = listOf(
                    listOf("Energy conversion", "Mechanical → Electrical", "Electrical → Mechanical"),
                    listOf("Voltage relation", "Eg = V + Ia·Ra  (Eg > V)", "V = Eb + Ia·Ra  (Eb < V)"),
                    listOf("Rule for direction", "Fleming's Right-Hand Rule", "Fleming's Left-Hand Rule"),
                    listOf("Electromagnetic torque", "Opposes rotation (braking)", "Aids rotation (driving)"),
                    listOf("Commutator role", "Mechanical rectifier (AC → DC)", "Mechanical inverter (DC → AC)"),
                    listOf("MNA shift on load", "WITH direction of rotation", "AGAINST direction of rotation")
                )
            )
        ),
        examTraps = listOf(
            "Internal EMF generated in a DC generator armature is ALWAYS alternating (AC), never DC — the commutator rectifies it.",
            "In a DC machine, if Eg > V it generates; if Eb < V it motors; if E = V it floats (zero armature current).",
            "At the instant of starting a DC motor, Back EMF is ZERO — never substitute rated Eb at start."
        ),
        quickChecks = listOf(
            EasyQuickCheck("1. A 220 V DC motor has Ra = 0.5 Ω and draws Ia = 20 A. Find Back EMF Eb.", "Eb = V − Ia·Ra = 220 − (20 × 0.5) = 210 V"),
            EasyQuickCheck("2. Same machine delivers 20 A as a 220 V generator (Ra = 0.5 Ω). Find Eg.", "Eg = V + Ia·Ra = 220 + (20 × 0.5) = 230 V"),
            EasyQuickCheck("3. Condition for maximum efficiency of any rotating machine?", "Variable (copper) loss = Constant (iron + mechanical) loss.")
        ),
        practiceMcqs = listOf(
            LessonMcq(
                id = "st_mg_1",
                question = "In a DC generator, the EMF induced in the armature conductors is:",
                options = listOf("Pure DC", "Alternating (AC)", "Pulsating DC", "Zero at rated speed"),
                correctIndex = 1,
                explanation = "Armature conductors always see alternating N and S poles, so induced EMF is AC; the commutator rectifies it to external DC."
            ),
            LessonMcq(
                id = "st_mg_2",
                question = "A 240 V DC motor has armature resistance 0.4 Ω and takes 25 A. What is its back EMF?",
                options = listOf("250 V", "240 V", "230 V", "220 V"),
                correctIndex = 2,
                explanation = "Eb = V − Ia·Ra = 240 − (25 × 0.4) = 240 − 10 = 230 V."
            ),
            LessonMcq(
                id = "st_mg_3",
                question = "If a DC motor is running at 1000 rpm and develops 10 kW mechanical power in the armature, armature torque is approximately:",
                options = listOf("9.55 N·m", "95.5 N·m", "191 N·m", "47.7 N·m"),
                correctIndex = 1,
                explanation = "Ta = 9.55 × P / N = 9.55 × 10000 / 1000 = 95.5 N·m."
            ),
            LessonMcq(
                id = "st_mg_4",
                question = "The commutator in a DC motor acts as a:",
                options = listOf("Mechanical rectifier", "Mechanical inverter", "Voltage transformer", "Speed governor"),
                correctIndex = 1,
                explanation = "In a motor, the commutator reverses DC supply current in each coil as it passes the brushes (mechanical inverter)."
            )
        )
    )

    private val sub3DcGenerator = EasyExamNoteSheet(
        chapterLabel = "Topic 5.3 • D.C. Generator (Ch. 2 ST Filtered)",
        title = "D.C. Generator — Construction, Windings, Characteristics & Operation",
        easyMeaning = "A DC generator turns mechanical shaft rotation into DC power via Faraday's law and a copper commutator. For BHEL ST, focus on part materials, Lap vs Wave winding, EMF formula, voltage build-up conditions, armature reaction/interpoles, and generator applications.",
        memoryTrick = "Lap = A = P = Low V, High I (remember: L-A-P = Low voltage, Amps high, Poles = A). Wave = A = 2 = High V, Low I. Arc welding ALWAYS uses Differential Compound generator!",
        sections = listOf(
            EasyNoteSection(
                heading = "1. Construction & Exact Material Questions (High-Frequency MCQs)",
                bullets = listOf(
                    EasyBullet("Yoke (Outer Frame)", "Cast iron (small machines) or cast steel / rolled steel (large machines). Gives mechanical support and carries half the pole flux (Φ/2)."),
                    EasyBullet("Pole Core & Pole Shoe", "Laminated steel (reduces eddy currents at pole face). Pole shoe spreads flux uniformly in air-gap and supports field coils."),
                    EasyBullet("Armature Core", "0.35–0.5 mm laminated SILICON STEEL stampings insulated by varnish — silicon reduces hysteresis loss; laminations reduce eddy-current loss."),
                    EasyBullet("Commutator", "Hard-drawn copper segments separated by thin undercut MICA insulation. Converts internal AC to external DC."),
                    EasyBullet("Brushes", "Carbon or electro-graphite (copper-graphite for very low V, high I). Carbon is self-lubricating, won't scratch copper, and its high contact resistance aids sparkless commutation.")
                )
            ),
            EasyNoteSection(
                heading = "2. Types & Core Equations (ST Must-Know)",
                isFormulaSection = true,
                bullets = listOf(
                    EasyBullet("Generated EMF", "Eg = (Φ · Z · N · P) / (60 · A)  [V]   |  Lap (A=P): ΦZN/60   |  Wave (A=2): ΦZNP/120"),
                    EasyBullet("Shunt Generator", "Ish = V / Rsh,   Ia = IL + Ish,   Eg = V + Ia·Ra + V_brush  (Field has many turns of thin wire, high Rsh)"),
                    EasyBullet("Series Generator", "Ia = Ise = IL,   Eg = V + Ia(Ra + Rse) + V_brush  (Field has few turns of thick wire, very low Rse)"),
                    EasyBullet("Compound Generator", "Has both shunt & series fields. Cumulative (fluxes add: over / flat / under-compound) vs Differential (fluxes oppose: sharp voltage drop)."),
                    EasyBullet("Critical Speed & Resistance", "Rc = slope of O.C.C. air-gap line (max Rsh for build-up; Rc ∝ N).  Critical speed Nc = N1 × (Rsh / Rc1) (min speed for build-up).")
                )
            ),
            EasyNoteSection(
                heading = "3. O.C.C., Self-Excitation & Failure to Build Up",
                bullets = listOf(
                    EasyBullet("O.C.C. (No-load curve)", "Plot of no-load EMF E0 vs field current If at constant speed. Starts slightly above zero due to RESIDUAL MAGNETISM (2–3% of rated V), then bends due to saturation."),
                    EasyBullet("4 Conditions for Shunt Build-Up", "(1) Residual magnetism must exist; (2) Field must be connected so field flux AIDS residual flux; (3) Rsh < Critical Resistance Rc; (4) Speed N > Critical Speed Nc (and load not shorted)."),
                    EasyBullet("Remedies if voltage fails", "Lost residual magnetism → 'Flash the field' briefly with a DC battery. Reversed field → reverse field leads (or reverse rotation). High Rsh → reduce field rheostat resistance.")
                )
            ),
            EasyNoteSection(
                heading = "4. Armature Reaction, Commutation & Parallel Operation",
                bullets = listOf(
                    EasyBullet("GNA vs MNA", "At no load, MNA coincides with GNA. On load, armature flux shifts MNA WITH direction of rotation in a generator (and AGAINST rotation in a motor)."),
                    EasyBullet("Armature reaction effects", "Cross-magnetising (distorts main flux, shifts MNA, causes sparking) + Demagnetising (weakens main flux, lowers terminal voltage)."),
                    EasyBullet("Interpoles (Compoles)", "Small poles between main poles, wound in SERIES with armature. Polarity in a generator = same as MAIN POLE AHEAD in direction of rotation (in a motor = main pole BEHIND). Neutralise reactance voltage & cross-flux in commutating zone."),
                    EasyBullet("Compensating winding", "Embedded in pole-face slots, connected in SERIES with armature — cancels armature distortion completely under heavy/fluctuating loads (rolling mills)."),
                    EasyBullet("Commutation & Reactance voltage", "Current reversal in coil takes time Tc; self-inductance produces reactance voltage er = L · (2Ic / Tc), delaying reversal (under-commutation → sparking at trailing brush edge). Improved by carbon brushes + interpoles."),
                    EasyBullet("Parallel Operation & Equalizer Bar", "Conditions: same polarity, same terminal V, similar drooping characteristics. EQUALIZER BAR (low-R busbar joining series-field ends) is ESSENTIAL for parallel Series & Over-compound generators (NOT needed for Shunt generators).")
                )
            )
        ),
        tables = listOf(
            EasyNoteTable(
                title = "Lap Winding vs Wave Winding (Guaranteed MCQ Table)",
                headers = listOf("Property", "Lap Winding", "Wave Winding"),
                rows = listOf(
                    listOf("Parallel paths (A)", "A = P (simplex)", "A = 2 (always, simplex)"),
                    listOf("Best suited for", "Low voltage, HIGH current", "HIGH voltage, low current"),
                    listOf("Brush sets needed", "Equal to poles (P)", "Only 2 sufficient (up to P)"),
                    listOf("Commutator pitch Yc", "±1", "Y_av = (Z ± 2) / P"),
                    listOf("Special accessory", "Equalizer rings (balance currents)", "Dummy coils (mechanical balance only)")
                )
            ),
            EasyNoteTable(
                title = "DC Generator Applications (Direct Match Questions)",
                headers = listOf("Generator Type", "Voltage Behaviour", "Main Industrial Use"),
                rows = listOf(
                    listOf("Shunt", "Nearly constant (slight droop)", "Battery charging, exciters, electroplating"),
                    listOf("Series", "Rising V with load", "DC series boosters on feeders, arc lighting"),
                    listOf("Over-compound", "V rises slightly at full load", "Long DC feeders (compensates line drop)"),
                    listOf("Flat-compound", "Constant V (V_FL = V_NL)", "Local lighting, factories, workshops"),
                    listOf("Differential compound", "Sharp V drop on short circuit", "DC ARC WELDING (limits short-circuit current)"),
                    listOf("Separately excited", "Wide smooth V control (0–100%)", "Ward-Leonard speed control, testing labs")
                )
            )
        ),
        examTraps = listOf(
            "Dummy coils in wave winding are NEVER electrically connected — they exist ONLY for mechanical rotor balance.",
            "Interpole polarity trap: Generator = main pole AHEAD; Motor = main pole BEHIND.",
            "Equalizer bar is required for parallel compound/series generators; shunt generators share load stably WITHOUT an equalizer bar.",
            "Differential compound generator is safe under dead short circuit — that is why it is used for arc welding."
        ),
        quickChecks = listOf(
            EasyQuickCheck("1. 4-pole, wave-wound DC generator, 400 conductors, 20 mWb/pole, 1200 rpm. Find Eg.", "A = 2 ⇒ Eg = (0.02 × 400 × 1200 × 4) / (60 × 2) = 320 V"),
            EasyQuickCheck("2. Same 4-pole generator rewound as Lap winding. What is the new Eg?", "A = P = 4 ⇒ Eg halves to 160 V (while current capacity doubles!)"),
            EasyQuickCheck("3. Shunt generator has Rc = 100 Ω at 1000 rpm. If Rsh = 80 Ω, find critical speed Nc.", "Nc = N1 × (Rsh / Rc1) = 1000 × (80 / 100) = 800 rpm"),
            EasyQuickCheck("4. Which DC generator is best for battery charging and why?", "DC Shunt generator — gives nearly constant terminal voltage and won't reverse polarity if battery feeds back.")
        ),
        practiceMcqs = listOf(
            LessonMcq(
                id = "st_dcg_1",
                question = "The armature core of a DC machine is laminated with silicon steel mainly to reduce:",
                options = listOf("Copper loss", "Eddy-current and hysteresis losses", "Friction and windage loss", "Brush contact drop"),
                correctIndex = 1,
                explanation = "Thin laminations (0.35–0.5 mm) cut eddy-current loss and silicon content reduces hysteresis loss."
            ),
            LessonMcq(
                id = "st_dcg_2",
                question = "A 6-pole simplex wave-wound DC generator has how many parallel paths?",
                options = listOf("2", "3", "6", "12"),
                correctIndex = 0,
                explanation = "Simplex wave winding ALWAYS has A = 2 parallel paths regardless of pole count (Lap has A = P = 6)."
            ),
            LessonMcq(
                id = "st_dcg_3",
                question = "Which DC generator is preferred for DC arc welding?",
                options = listOf("Shunt generator", "Over-compound generator", "Differential compound generator", "Series generator"),
                correctIndex = 2,
                explanation = "Differential compound generator has a steep drooping characteristic that gives high open-circuit voltage to strike the arc and limits short-circuit current."
            ),
            LessonMcq(
                id = "st_dcg_4",
                question = "In a DC generator, the polarity of an interpole must be the same as the:",
                options = listOf("Main pole behind it", "Main pole ahead of it in direction of rotation", "Opposite of both adjacent poles", "Residual pole only"),
                correctIndex = 1,
                explanation = "In a DC generator, interpole polarity equals the main pole AHEAD in the direction of rotation (in a motor, the main pole BEHIND)."
            ),
            LessonMcq(
                id = "st_dcg_5",
                question = "If a self-excited DC shunt generator fails to build up voltage because residual magnetism is lost, the remedy is to:",
                options = listOf("Increase field resistance", "Flash the field with an external DC source", "Reduce prime-mover speed", "Add an equalizer bar"),
                correctIndex = 1,
                explanation = "Briefly connecting a battery/DC supply across the shunt field ('flashing the field') restores residual magnetism."
            )
        )
    )

    private val sub6DcMotorAndBldc = EasyExamNoteSheet(
        chapterLabel = "Topic 5.6 • D.C. Motor, Starters, Braking & BLDC (Ch. 3 ST Filtered)",
        title = "D.C. Motor Characteristics, Speed Control, Starters, Braking & BLDC",
        easyMeaning = "A DC motor turns electrical DC power into rotation via Lorentz force (F = BIl). For BHEL ST, master the torque/speed proportionalities (Shunt vs Series), maximum power condition (Eb = V/2), speed control ranges, 3-point vs 4-point starters, Swinburne's test, 3 braking methods, and BLDC basics.",
        memoryTrick = "Speed control range: Field flux control = ABOVE base speed (weak flux → fast speed). Armature resistance = BELOW base speed. Series motor: T ∝ Ia² at start (HUGE torque) and N ∝ 1/Ia (NEVER run at no load!).",
        sections = listOf(
            EasyNoteSection(
                heading = "1. Core Motor Formulas (Most Frequently Tested)",
                isFormulaSection = true,
                bullets = listOf(
                    EasyBullet("Voltage & Current", "V = Eb + Ia·Ra   ⇒   Ia = (V − Eb) / Ra"),
                    EasyBullet("Max Mechanical Power Condition", "Pm = Eb · Ia is MAXIMUM when Eb = V / 2  (efficiency at max power is ≤ 50%, so motors never run there continuously)"),
                    EasyBullet("Torque Relations", "Ta ∝ Φ · Ia   |  Shunt: Ta ∝ Ia  |  Series (unsaturated): Ta ∝ Ia²   |  Shaft torque Tsh = 9.55 · P_out / N"),
                    EasyBullet("Speed Relation", "N ∝ Eb / Φ   ⇒   N2 / N1 = (Eb2 / Eb1) × (Φ1 / Φ2)"),
                    EasyBullet("Starting Resistance", "At start Eb = 0 ⇒ I_start = V / (Ra + Rs)  ⇒  Rs = (V / I_max) − Ra")
                )
            ),
            EasyNoteSection(
                heading = "2. Speed Control & Starters (2-Point, 3-Point, 4-Point)",
                bullets = listOf(
                    EasyBullet("Field (Flux) Control", "Rheostat in series with shunt field weakens Φ → speeds ABOVE rated speed. Economical (low I²R loss), constant-power drive. Limited by commutation & mechanical stress."),
                    EasyBullet("Armature Resistance Control", "External resistor in series with armature lowers Eb → speeds BELOW rated speed. Poor efficiency (heavy I²R heat loss), constant-torque drive."),
                    EasyBullet("Ward-Leonard / Chopper Control", "Varies armature voltage smoothly from ZERO to rated speed in both directions with regenerative braking. High initial cost; modern systems use SCR/chopper drives."),
                    EasyBullet("Series Motor Speed Control", "Field diverter (above rated), tapped field, series-parallel control (electric traction — 2 motors in series at start, parallel at high speed)."),
                    EasyBullet("3-Point Starter (L, A, F)", "NVC (No-Volt Coil) is in SERIES with shunt field. Protects against supply failure & open field, BUT trips falsely if field current is weakened for high-speed control."),
                    EasyBullet("4-Point Starter (L, A, F, N)", "NVC is connected directly across supply via protective resistor Rp (independent of field rheostat). Ideal for wide field-weakening speed control! Drawback: does NOT trip if field opens."),
                    EasyBullet("2-Point Starter", "Used for DC SERIES motors (provides starting resistance + no-load/overload release).")
                )
            ),
            EasyNoteSection(
                heading = "3. Losses, Efficiency & Swinburne's Test",
                bullets = listOf(
                    EasyBullet("Constant vs Variable Losses", "Constant losses Wc = Iron + Friction & Windage + Shunt field loss. Variable loss = Ia²Ra. Maximum efficiency occurs when Ia²Ra = Wc."),
                    EasyBullet("Swinburne's Test", "Indirect NO-LOAD test for DC SHUNT motors. Run motor at no load at rated V & N to measure Wc = V·I0 − I0²Ra, then pre-calculate efficiency at any load. Economical & fast, BUT CANNOT be used on DC series motor (dangerous runaway at no load!) and gives no temperature-rise check.")
                )
            ),
            EasyNoteSection(
                heading = "4. Brushless DC (BLDC) Motor (Modern ST Syllabus)",
                bullets = listOf(
                    EasyBullet("Construction", "PERMANENT MAGNET rotor + 3-phase wound stator (inside-out DC motor!). NO brushes, NO commutator."),
                    EasyBullet("Electronic Commutation", "Three Hall-effect sensors (120° apart) detect rotor position and drive a 6-switch MOSFET/IGBT inverter in six-step trapezoidal sequence."),
                    EasyBullet("Why BLDC beats brushed DC", "No sparking, no brush wear, zero rotor copper loss, higher efficiency, higher speed, smooth PWM speed control. Used in EVs, ceiling fans, drones, CNC, appliances.")
                )
            )
        ),
        tables = listOf(
            EasyNoteTable(
                title = "DC Motor Types — Characteristics & Applications",
                headers = listOf("Motor Type", "Torque & Speed", "Key Safety Rule", "Applications"),
                rows = listOf(
                    listOf("Shunt", "T ∝ Ia; nearly constant speed (2–5% drop)", "NEVER open shunt field while running!", "Lathes, fans, pumps, blowers, conveyors"),
                    listOf("Series", "T ∝ Ia² (huge start torque); N ∝ 1/Ia", "NEVER start at no load or via belt!", "Electric traction, cranes, hoists, car starters"),
                    listOf("Cumulative Compound", "High starting torque + limited no-load speed", "Safe at no load", "Rolling mills, shears, punches, heavy presses"),
                    listOf("Differential Compound", "Speed rises with load (unstable)", "Rarely used in practice", "Special laboratory use only")
                )
            ),
            EasyNoteTable(
                title = "Electrical Braking Methods Comparison",
                headers = listOf("Method", "How It Works", "Energy & Stopping"),
                rows = listOf(
                    listOf("Regenerative", "Eb > V (overhauling load / downhill traction); motor acts as generator", "Returns power to supply; CANNOT bring motor to full stop"),
                    listOf("Plugging (Counter-current)", "Reverse armature (or field) terminals; I = (V + Eb)/(Ra + R)", "Fastest stop; highest heat loss; MUST cut supply at zero speed"),
                    listOf("Dynamic (Rheostatic)", "Disconnect armature from supply & connect across braking resistor Rb", "Smooth braking; kinetic energy wasted as heat in Rb")
                )
            )
        ),
        examTraps = listOf(
            "DC Series motor MUST NEVER be started without load (and never belt-driven) because Ia → 0 makes Φ → 0 and N = Eb/Φ → dangerously infinite speed!",
            "If the shunt field circuit of a running DC shunt motor accidentally opens, Φ drops to residual flux and the motor races to dangerous overspeed.",
            "Condition for MAX mechanical power in a DC motor is Eb = V/2 — NOT Eb = V!",
            "To reverse rotation of a DC motor, reverse EITHER armature OR field terminals — reversing BOTH keeps the SAME direction!"
        ),
        quickChecks = listOf(
            EasyQuickCheck("1. In a DC series motor (unsaturated), if load current doubles, how much does torque increase?", "T ∝ Ia² ⇒ Torque becomes 2² = 4 times!"),
            EasyQuickCheck("2. A 220 V DC motor (Ra = 0.5 Ω) must limit starting current to 40 A. Find starter resistance Rs.", "Rs = (V / I_max) − Ra = (220 / 40) − 0.5 = 5.5 − 0.5 = 5.0 Ω"),
            EasyQuickCheck("3. Why can Swinburne's test NOT be performed on a DC series motor?", "It is a no-load test, and a DC series motor runs at dangerously high speed at no load."),
            EasyQuickCheck("4. Which starter is preferred when field-weakening speed control is used on a shunt motor?", "4-point starter (its NVC is connected independently across supply, so weakening field won't trip it).")
        ),
        practiceMcqs = listOf(
            LessonMcq(
                id = "st_dcm_1",
                question = "A DC motor develops maximum gross mechanical power when its back EMF Eb equals:",
                options = listOf("V", "V / 2", "V / 4", "Zero"),
                correctIndex = 1,
                explanation = "Pm = Eb(V − Eb)/Ra is maximum when dPm/dEb = 0, giving Eb = V/2 (at ≤ 50% efficiency)."
            ),
            LessonMcq(
                id = "st_dcm_2",
                question = "Which DC motor must NEVER be started at no load?",
                options = listOf("Shunt motor", "Series motor", "Cumulative compound motor", "Separately excited motor"),
                correctIndex = 1,
                explanation = "At no load, Ia and Φ become very small in a series motor, causing N ∝ 1/Φ to shoot up dangerously."
            ),
            LessonMcq(
                id = "st_dcm_3",
                question = "Field flux control of a DC shunt motor provides speeds:",
                options = listOf("Below rated speed only", "Above rated speed only", "From zero to half rated speed", "Only at synchronous speed"),
                correctIndex = 1,
                explanation = "Adding resistance in the shunt field weakens flux Φ; since N ∝ 1/Φ, speed rises ABOVE base (rated) speed."
            ),
            LessonMcq(
                id = "st_dcm_4",
                question = "In a 4-point DC starter, the No-Volt Coil (NVC) is connected:",
                options = listOf("In series with the shunt field", "In series with the armature", "Across the supply via a protective resistor", "Across the overload coil"),
                correctIndex = 2,
                explanation = "Connecting NVC across supply via Rp makes its holding current independent of field rheostat adjustments."
            ),
            LessonMcq(
                id = "st_dcm_5",
                question = "In a Brushless DC (BLDC) motor, mechanical commutation is replaced by:",
                options = listOf("Slip rings and carbon brushes", "Rotor position sensors (Hall sensors) and electronic inverter", "Centrifugal switch and capacitor", "Interpoles and compensating winding"),
                correctIndex = 1,
                explanation = "BLDC uses permanent magnets on the rotor, 3 Hall sensors, and a 6-switch electronic inverter for sparkless commutation."
            )
        )
    )

    fun getNoteForSubtopic(subtopicId: String): EasyExamNoteSheet? = when (subtopicId) {
        "ee_05_machines_sub_1" -> sub1Emec
        "ee_05_machines_sub_2" -> sub2MotorVsGenerator
        "ee_05_machines_sub_3" -> sub3DcGenerator
        "ee_05_machines_sub_6" -> sub6DcMotorAndBldc
        else -> null
    }
}
