package com.example.data.exam

import com.example.data.model.PracticeQuestion

internal object TopicTestUtilisationMaterialsPapers {

    val paper1Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "util_p1_q01", "ee_10_traction",
            "The SI unit of luminous flux and illuminance are respectively:",
            "Candela and Lumen", "Lumen and Lux (lumen/m²)", "Lux and Candela", "Steradian and Lux", 1,
            "Luminous intensity = Candela (cd); Luminous flux = Lumen (lm); Illuminance = Lux (lm/m²)."
        ),
        topicMcq(
            "util_p1_q02", "ee_10_traction",
            "According to the Inverse Square Law and Lambert's Cosine Law, illuminance E on a surface tilted at angle θ to the light ray from a point source of intensity I at distance d is:",
            "E = I / d", "E = (I cos θ) / d²", "E = (I sin θ) / d²", "E = I d² cos θ", 1,
            "Combined law of illumination: E = (I cos θ) / d² lux, where θ is angle between ray and surface normal."
        ),
        topicMcq(
            "util_p1_q03", "ee_10_traction",
            "A point light source of 200 candela is hung 2 m directly above a horizontal work table. What is the illuminance directly beneath the lamp?",
            "25 lux", "50 lux", "100 lux", "400 lux", 1,
            "Directly beneath: θ = 0° (cos 0° = 1), E = I / d² = 200 / 2² = 50 lux."
        ),
        topicMcq(
            "util_p1_q04", "ee_10_traction",
            "A total luminous flux of 1256 lumens falls uniformly onto a 10 m² classroom surface. What is the average illuminance?",
            "12.56 lux", "125.6 lux", "1256 lux", "0.1256 lux", 1,
            "E = Φ / A = 1256 / 10 = 125.6 lux."
        ),
        topicMcq(
            "util_p1_q05", "ee_10_traction",
            "Which lamp emits monochromatic yellow-orange light (~589 nm) and has high luminous efficacy for highway and fog lighting?",
            "Incandescent tungsten lamp",
            "Low-pressure / High-pressure Sodium vapour lamp",
            "Carbon arc lamp",
            "Neon indicator lamp", 1,
            "Sodium vapour lamps give monochromatic yellow (~589 nm) light with high lm/W efficacy and good fog penetration."
        ),
        topicMcq(
            "util_p1_q06", "ee_10_traction",
            "In a conventional fluorescent tube light circuit, what are the functions of the ballast (choke) and starter?",
            "Choke provides continuous resistance; starter steps down voltage to 12 V",
            "Starter opens to trigger a high-voltage inductive kick from the choke to strike the arc; choke then limits lamp current",
            "Starter heats the room; choke improves power factor to unity",
            "Choke converts AC to DC", 1,
            "Opening of starter contacts produces L(di/dt) surge to ionize mercury vapour; afterward the choke limits current safely."
        ),
        topicMcq(
            "util_p1_q07", "ee_10_traction",
            "Why are LED lamps replacing incandescent and CFL lamps in modern lighting?",
            "Lower luminous efficacy (~10 lm/W)",
            "Very high luminous efficacy (90–140+ lm/W), long life (> 25,000 hrs), instant turn-on, and zero mercury",
            "Higher heat radiation toward the floor",
            "Requires 5 kV ignition starter", 1,
            "LEDs deliver maximum lm/W, instant brightness, rugged solid-state construction, and contain no hazardous mercury."
        ),
        topicMcq(
            "util_p1_q08", "ee_10_traction",
            "In lighting design, the Utilization Factor (Coefficient of Utilization) is defined as:",
            "Lumens reaching the working plane / Total lumens emitted by the lamps",
            "Total lumens emitted / Power consumed in Watts",
            "Illuminance under clean condition / Dirty condition",
            "Space-to-mounting height ratio", 0,
            "Utilization Factor (< 1) accounts for light lost on walls/ceiling and fittings before reaching the useful work plane."
        ),
        topicMcq(
            "util_p1_q09", "ee_10_traction",
            "In indirect resistance heating (such as electric ovens), which heating element alloy is most widely used up to ~1150 °C?",
            "Pure Copper", "Nichrome (80% Ni, 20% Cr)", "Aluminium", "Tin-Lead solder", 1,
            "Nichrome has high resistivity, high melting point, and forms a protective chromium-oxide skin resisting oxidation."
        ),
        topicMcq(
            "util_p1_q10", "ee_10_traction",
            "High-frequency Induction Heating (eddy-current heating) is suitable ONLY for:",
            "Plastics and dry wood",
            "Electrically conducting materials (metals/steels)",
            "Distilled water and glass",
            "Ceramic insulators", 1,
            "Induction heating induces eddy currents inside conducting metals via an alternating magnetic field; insulators require dielectric heating."
        ),
        topicMcq(
            "util_p1_q11", "ee_10_traction",
            "Which heating method is used to heat non-conducting (insulating) materials like wood gluing, plastics, and food uniformly using high-frequency electric fields (1–50 MHz)?",
            "Resistance heating", "Dielectric heating", "Direct arc furnace", "Core-type induction furnace", 1,
            "Dielectric loss power P = 2π f C V² tan δ heats insulating dielectrics uniformly from within."
        ),
        topicMcq(
            "util_p1_q12", "ee_10_traction",
            "Why does a DC or AC arc-welding power source require a DROOPING (steeply falling) V-I characteristic?",
            "To blow the main substation fuse",
            "To maintain roughly constant welding current despite arc-length variations and limit short-circuit current when the electrode touches the job",
            "To double open-circuit voltage on short circuit",
            "To increase supply frequency", 1,
            "A drooping characteristic limits short-circuit current when touching the workpiece and keeps arc current stable as hand-held arc length fluctuates."
        ),
        topicMcq(
            "util_p1_q13", "ee_10_traction",
            "Which welding process joins overlapping sheet metals without external filler rod by passing high current at low voltage through copper electrodes under pressure?",
            "Carbon arc welding", "Spot / Seam resistance welding", "TIG welding", "Submerged arc welding", 1,
            "Resistance spot/seam welding generates localized I²Rt heat at the faying metal interface under electrode clamping pressure."
        ),
        topicMcq(
            "util_p1_q14", "ee_10_traction",
            "What is the standard overhead catenary electrification system used on Indian Railways mainlines?",
            "600 V DC third rail", "1500 V DC overhead", "25 kV, 50 Hz single-phase AC", "11 kV, 16.67 Hz AC", 2,
            "Indian Railways mainline traction uses 25 kV, 50 Hz single-phase AC overhead catenary."
        ),
        topicMcq(
            "util_p1_q15", "ee_10_traction",
            "On a typical suburban train speed-time curve, which segment gives highest acceleration and which segment determines maximum tractive effort?",
            "Coasting period", "Notching / accelerating period (rheostatic/chopper acceleration)", "Free-running period", "Braking period", 1,
            "During acceleration, tractive effort overcomes train resistance, gradient, AND accelerates rotational/translational mass."
        ),
        topicMcq(
            "util_p1_q16", "ee_10_traction",
            "In electric traction, 'Coasting' refers to the phase when:",
            "Full power is applied uphill",
            "Supply is switched OFF and the train runs freely using its kinetic momentum before braking",
            "Mechanical brakes are applied fully",
            "Regenerative braking returns power to grid", 1,
            "Coasting cuts energy consumption drastically by letting the train glide before applying brakes."
        ),
        topicMcq(
            "util_p1_q17", "ee_10_traction",
            "For two identical traction motors starting a locomotive in series-parallel control, why are they started in series and later switched to parallel?",
            "To double starting current drawn from supply",
            "Series cuts starting rheostatic energy loss and halves voltage per motor during low-speed acceleration",
            "To eliminate the need for brakes",
            "Parallel gives lower maximum speed", 1,
            "Series-parallel starting reduces starting resistor I²R loss to roughly half compared to plain parallel rheostatic starting."
        ),
        topicMcq(
            "util_p1_q18", "ee_10_traction",
            "Which electric braking method returns kinetic energy back to the supply line on downhill gradients or slowing trains?",
            "Plugging (reverse-current braking)",
            "Rheostatic / Dynamic braking",
            "Regenerative braking",
            "Eddy-current brake on rails", 2,
            "In regenerative braking, the traction motor acts as a generator and feeds electricity back into the overhead catenary / 3-phase grid."
        ),
        topicMcq(
            "util_p1_q19", "ee_10_traction",
            "In electroplating / electro-deposition, Faraday's First Law of Electrolysis states that mass m deposited is:",
            "m = Z I t (proportional to charge Q = I t)",
            "m = Z / (I t)",
            "m = Z I² t",
            "Independent of current", 0,
            "m = Z × I × t, where Z is electrochemical equivalent (kg/C) and I t is charge in coulombs."
        ),
        topicMcq(
            "util_p1_q20", "ee_10_traction",
            "In a DC electrolytic process such as battery charging or electroplating, what type of power supply is required?",
            "High-voltage 3-phase AC", "Low-voltage, high-current regulated DC supply", "25 kV AC", "High-frequency square wave AC", 1,
            "Electrolysis and electroplating strictly require smooth low-voltage high-current DC."
        ),
        topicMcq(
            "util_p1_q21", "ee_10_traction",
            "The specific energy consumption of an electric train (in Wh/tonne-km) decreases when:",
            "Distance between stops increases and schedule speed is moderate",
            "Gradient increases steeply uphill",
            "Train stops every 200 m",
            "Acceleration is very slow with long rheostatic losses", 0,
            "Longer distance between stops gives more coasting time and fewer braking energy losses per km."
        ),
        topicMcq(
            "util_p1_q22", "ee_10_traction",
            "Dead weight vs accelerating weight in traction differs because accelerating weight includes:",
            "Passenger luggage only",
            "Additional ~8–12% allowance for the rotational inertia of wheels, axles, gears, and armatures",
            "Weight of overhead catenary",
            "Half of locomotive mass", 1,
            "Accelerating weight W_e > Dead weight W because rotating parts must be accelerated angularly as well as linearly."
        ),
        topicMcq(
            "util_p1_q23", "ee_10_traction",
            "Stroboscopic effect (moving machinery appearing stationary or moving backward under AC discharge lighting) is minimized by:",
            "Using a single mercury vapour lamp on 50 Hz",
            "Connecting adjacent fluorescent lamps across different phases of a 3-phase supply or using high-frequency electronic ballasts",
            "Removing the choke",
            "Lowering supply voltage", 1,
            "Phase splitting across 3 phases or high-frequency (> 20 kHz) electronic ballasts removes the 100 Hz light flicker."
        ),
        topicMcq(
            "util_p1_q24", "ee_10_traction",
            "Power-factor correction capacitor in a fluorescent tube ballast assembly is connected:",
            "In series with the starter",
            "Across the AC mains supply terminals of the fixture",
            "Across the tube filament",
            "In series with the neutral wire", 1,
            "An AC capacitor across the fixture input compensates the lagging reactive current drawn by the inductive choke."
        ),
        topicMcq(
            "util_p1_q25", "ee_10_traction",
            "For an electric iron or domestic water geyser, heat energy generated in kWh by a 2 kW heater running for 30 minutes is:",
            "0.5 kWh", "1.0 kWh", "2.0 kWh", "60 kWh", 1,
            "Energy = 2 kW × 0.5 hr = 1.0 kWh."
        ),
        topicMcq(
            "util_p1_q26", "ee_10_traction",
            "Why is Ajax-Wyatt (vertical core-type) induction furnace kept continuously energized with molten metal heel?",
            "To prevent core saturation",
            "Because the molten metal forms the single short-circuited secondary turn; freezing breaks the secondary circuit",
            "To cool the transformer oil",
            "To avoid dielectric loss", 1,
            "The molten channel is the secondary loop of a vertical transformer; solidifying would break or crack the channel."
        ),
        topicMcq(
            "util_p1_q27", "ee_10_traction",
            "In refrigeration & air-conditioning (HVAC) systems, the compressor motor used in sealed domestic refrigerators is typically a:",
            "DC series motor", "Capacitor-start / RSIR single-phase induction motor (hermetic)", "Slip-ring 3-phase motor", "Universal motor", 1,
            "Hermetically sealed compressors use single-phase squirrel-cage motors with thermal overload relays."
        ),
        topicMcq(
            "util_p1_q28", "ee_10_traction",
            "Coefficient of Performance (COP) of a refrigerator is defined as:",
            "Work input / Heat extracted from cold space",
            "Heat extracted from cold space / Electrical work input (normally > 1)",
            "Heat rejected / Heat extracted",
            "Always less than 1.0", 1,
            "COP = Q_L / W_in; for heat pumps and refrigerators, COP is usually 2.5 to 5 (> 1)."
        ),
        topicMcq(
            "util_p1_q29", "ee_10_traction",
            "Which braking method produces the highest braking torque and can even reverse the motor if power is not cut off at zero speed?",
            "Regenerative braking", "Plugging (reverse-current braking)", "Mechanical shoe brake", "Coasting", 1,
            "Plugging reverses supply/armature polarity to force strong reverse torque; a zero-speed switch must disconnect supply at N = 0."
        ),
        topicMcq(
            "util_p1_q30", "ee_10_traction",
            "In modern 3-phase VFD locomotives (like WAP-7 / WAG-9), which traction motor is used instead of traditional DC series motors?",
            "Single-phase repulsion motor",
            "Three-phase squirrel-cage induction motor fed by PWM VSI",
            "Shaded-pole motor",
            "Universal AC/DC motor", 1,
            "Modern high-power electric locomotives use rugged, commutator-less 3-phase squirrel-cage induction motors driven by IGBT VFDs with regenerative braking."
        )
    )

    val paper2Questions: List<PracticeQuestion> = listOf(
        topicMcq(
            "mat_p2_q01", "ee_02_materials",
            "Which material has the LOWEST electrical resistivity among industrial metals (after silver)?",
            "Aluminium", "Annealed Copper", "Tungsten", "Soft Iron", 1,
            "Resistivity order (lowest first): Silver (1.59×10⁻⁸) < Copper (1.72×10⁻⁸) < Gold < Aluminium (2.82×10⁻⁸ Ω·m)."
        ),
        topicMcq(
            "mat_p2_q02", "ee_02_materials",
            "Compared to Copper of the same resistance and length, an Aluminium conductor requires:",
            "Smaller cross-section and heavier weight",
            "~1.6× larger cross-sectional area, but only ~48% of the weight of copper",
            "Same cross-sectional area and double the weight",
            "Same diameter and half the conductivity", 1,
            "Al has ~61% conductivity of Cu (needs ~1.6× area) but density ~0.30× Cu, making an equal-resistance Al wire half as heavy."
        ),
        topicMcq(
            "mat_p2_q03", "ee_02_materials",
            "Which alloy is used for making high-wattage heating elements, furnace resistors, and motor starting grids?",
            "Manganin", "Constantan", "Nichrome", "Brass", 2,
            "Nichrome (Ni-Cr) is used for heating elements; Manganin and Constantan are used for precision resistors/thermocouples."
        ),
        topicMcq(
            "mat_p2_q04", "ee_02_materials",
            "Why is Tungsten used as the filament of incandescent lamps and high-voltage arc contacts?",
            "Low melting point (~327 °C)",
            "Highest melting point among metals (~3410 °C) and high tensile strength when drawn thin",
            "Negative temperature coefficient",
            "Low work function and soft ductility", 1,
            "Tungsten operates white-hot (~2500–3000 K) without melting because its melting point is ~3410 °C."
        ),
        topicMcq(
            "mat_p2_q05", "ee_02_materials",
            "An ideal fuse element material should have:",
            "High melting point and high resistivity",
            "Low melting point, low ohmic loss (high conductivity), and no oxidation/deterioration",
            "Very high specific heat and infinite density",
            "Ferromagnetic properties", 1,
            "Silver, copper, or tin-lead eutectic alloys are used: low melting point + low normal I²R loss + resistance to oxidation."
        ),
        topicMcq(
            "mat_p2_q06", "ee_02_materials",
            "As per IEC/IS thermal classification of insulating materials, what is the maximum safe operating temperature for Class B and Class F insulation respectively?",
            "90 °C and 105 °C",
            "130 °C (Class B) and 155 °C (Class F)",
            "120 °C and 180 °C",
            "180 °C and > 180 °C", 1,
            "Standard classes: Y(90 °C), A(105 °C), E(120 °C), B(130 °C), F(155 °C), H(180 °C), C(>180 °C)."
        ),
        topicMcq(
            "mat_p2_q07", "ee_02_materials",
            "Which insulating material class allows the HIGHEST operating temperature (180 °C) in heavy-duty traction motors and dry-type transformers?",
            "Class A (cotton/paper in oil)", "Class E", "Class H (silicone elastomers / polyimide)", "Class Y", 2,
            "Class H insulation withstands 180 °C continuously; Class C exceeds 180 °C (mica/porcelain/quartz)."
        ),
        topicMcq(
            "mat_p2_q08", "ee_02_materials",
            "Which solid insulating material has very high dielectric strength (~40–100 kV/mm), high thermal stability, and is used as commutator segment insulation?",
            "Dry wood", "Mica (and Micanite)", "PVC tape", "Vulcanized rubber", 1,
            "Mica withstands high heat and dielectric stress, making it standard for DC commutator segment separation and slot liners."
        ),
        topicMcq(
            "mat_p2_q09", "ee_02_materials",
            "Insulating mineral oil in transformers loses dielectric strength MOST rapidly due to:",
            "Presence of nitrogen gas",
            "Presence of even trace dissolved moisture and suspended fibers",
            "Low temperature (~20 °C)",
            "Contact with copper coils", 1,
            "Even 50 ppm of water + cellulose fibers slashes transformer oil breakdown voltage sharply; silica-gel breathers keep moisture out."
        ),
        topicMcq(
            "mat_p2_q10", "ee_02_materials",
            "Dielectric loss (tan δ) in an insulating material under AC voltage V and frequency f is given by:",
            "P_d = V² / R", "P_d = 2π f C V² tan δ", "P_d = I² R", "P_d = ½ C V²", 1,
            "In a leaky capacitor, dielectric power loss P_d = V I_c tan δ = 2π f C V² tan δ."
        ),
        topicMcq(
            "mat_p2_q11", "ee_02_materials",
            "Materials with relative permeability μ_r slightly LESS than 1 (negative susceptibility, weakly repelled by magnetic fields) are called:",
            "Ferromagnetic", "Paramagnetic", "Diamagnetic (e.g., Copper, Bismuth, Silver)", "Ferrimagnetic", 2,
            "Diamagnetic materials have χ < 0, μ_r < 1; paramagnetic have small χ > 0, μ_r > 1; ferromagnetic have huge μ_r (10²–10⁵)."
        ),
        topicMcq(
            "mat_p2_q12", "ee_02_materials",
            "What happens to a ferromagnetic material when heated above its Curie Temperature?",
            "It becomes a superconductor",
            "It loses spontaneous magnetization and turns paramagnetic",
            "Its permeability becomes infinite",
            "Its hysteresis area doubles", 1,
            "Above Curie temperature (~770 °C for iron), thermal agitation destroys magnetic domains, making it paramagnetic."
        ),
        topicMcq(
            "mat_p2_q13", "ee_02_materials",
            "Why is a SOFT magnetic material (narrow, tall B-H hysteresis loop) essential for transformer and motor cores?",
            "To hold permanent magnetism strongly",
            "To have low coercivity, high permeability, and minimal hysteresis loss per cycle",
            "To increase eddy current loss",
            "To act as a permanent magnet", 1,
            "Soft magnetic materials (CRGO steel, silicon iron, permalloy) have small B-H loop area → very low hysteresis loss."
        ),
        topicMcq(
            "mat_p2_q14", "ee_02_materials",
            "Adding 3% to 4% silicon to electrical core steel achieves which key benefit?",
            "Increases hysteresis loop area",
            "Increases electrical resistivity (reducing eddy-current loss) and lowers hysteresis loss",
            "Makes steel permanently magnetic",
            "Doubles mechanical ductility so it bends easily", 1,
            "Silicon raises resistivity (~4×) to slash eddy losses and narrows the B-H loop; > 4.5% silicon makes steel too brittle."
        ),
        topicMcq(
            "mat_p2_q15", "ee_02_materials",
            "HARD magnetic materials used for permanent magnets (like Alnico or NdFeB) are characterized by:",
            "Low retentivity and low coercivity",
            "High retentivity (B_r), high coercivity (H_c), and large (B·H)_max energy product",
            "Zero hysteresis loop area",
            "Very low resistivity only", 1,
            "Permanent magnets need high B_r (strong residual flux) and high H_c (resistance to demagnetization)."
        ),
        topicMcq(
            "mat_p2_q16", "ee_02_materials",
            "Why are Ferrites (ceramic oxides like Mn-Zn or Ni-Zn ferrite) used in high-frequency SMPS transformers (50 kHz – 1 MHz) instead of CRGO silicon steel?",
            "Ferrites have higher saturation flux density (2.5 T)",
            "Ferrites have extremely high electrical resistivity, suppressing high-frequency eddy-current losses",
            "Ferrites conduct DC well",
            "CRGO steel melts at 100 °C", 1,
            "Ferrites are insulating ferrimagnetic ceramics with near-zero eddy-current loss at kHz–MHz frequencies (though lower saturation B_sat ~0.3–0.4 T)."
        ),
        topicMcq(
            "mat_p2_q17", "ee_02_materials",
            "Which property describes the magnetostriction effect in transformer core laminations?",
            "Change in resistance under temperature",
            "Slight periodic expansion/contraction of ferromagnetic core under alternating flux, producing the 100 Hz transformer hum",
            "Voltage induced across a Hall crystal",
            "Breakdown of transformer oil", 1,
            "Magnetostriction causes core dimensions to vibrate at 2× supply frequency (100 Hz), creating characteristic transformer humming noise."
        ),
        topicMcq(
            "mat_p2_q18", "ee_02_materials",
            "In a metallic conductor, the temperature coefficient of resistance α is ____, whereas in an intrinsic semiconductor it is ____.",
            "Negative; Positive", "Positive; Negative", "Zero; Positive", "Positive; Zero", 1,
            "Metals increase resistance with heat (positive α due to lattice scattering); semiconductors generate more charge carriers (negative α)."
        ),
        topicMcq(
            "mat_p2_q19", "ee_02_materials",
            "What is the forbidden energy band gap E_g of pure Silicon (Si) and Germanium (Ge) at room temperature (300 K)?",
            "Si ≈ 0.7 eV, Ge ≈ 1.1 eV",
            "Si ≈ 1.1 eV, Ge ≈ 0.7 eV",
            "Si ≈ 5.5 eV, Ge ≈ 1.1 eV",
            "Si ≈ 0 eV, Ge ≈ 0.3 eV", 1,
            "Band gaps at 300 K: Ge ≈ 0.67–0.72 eV, Si ≈ 1.1–1.12 eV, Diamond/Insulators > 5 eV."
        ),
        topicMcq(
            "mat_p2_q20", "ee_02_materials",
            "Doping pure Silicon with a pentavalent impurity (like Phosphorus, Arsenic, or Antimony) forms:",
            "P-type semiconductor (majority holes)",
            "N-type semiconductor (majority electrons)",
            "An electrical insulator",
            "A superconductor", 1,
            "Pentavalent donor atoms donate extra free electrons → N-type semiconductor; trivalent (Boron/Indium) → P-type."
        ),
        topicMcq(
            "mat_p2_q21", "ee_02_materials",
            "Which phenomenon characterizes a Superconductor cooled below its critical temperature T_c?",
            "High resistivity and paramagnetic attraction",
            "Zero DC electrical resistance AND complete expulsion of magnetic flux (Meissner effect)",
            "Infinite hysteresis loss",
            "Conversion into an insulator", 1,
            "Superconductors exhibit zero DC resistivity and perfect diamagnetism (Meissner effect, B = 0 inside bulk)."
        ),
        topicMcq(
            "mat_p2_q22", "ee_02_materials",
            "Which polymer insulation is widely preferred for modern 11 kV – 132 kV underground power cables because of its high thermal rating (90 °C) and low dielectric loss?",
            "Cotton-braided bitumen", "XLPE (Cross-Linked Polyethylene)", "Raw natural rubber", "Waxed paper", 1,
            "XLPE handles 90 °C continuous (250 °C short-circuit), resists moisture well, and has much lower dielectric loss than PVC or PILC."
        ),
        topicMcq(
            "mat_p2_q23", "ee_02_materials",
            "Solder alloys (traditionally Tin-Lead, or Lead-free Sn-Ag-Cu) are designed to have:",
            "Melting point above 900 °C",
            "Melting point well below the copper conductors being joined (~183–220 °C)",
            "Zero conductivity",
            "Brittle porcelain texture", 1,
            "Eutectic Sn63/Pb37 melts cleanly at 183 °C without softening copper wires."
        ),
        topicMcq(
            "mat_p2_q24", "ee_02_materials",
            "Why are brushes in DC machines and slip-ring motors made of Carbon / Electro-graphite instead of pure Copper?",
            "Carbon has lower melting point than copper",
            "Carbon is self-lubricating, has negative temperature coefficient, doesn't weld under sparks, and aids commutation via higher contact resistance",
            "Carbon has zero contact drop",
            "Copper is non-magnetic", 1,
            "Carbon/graphite brushes polish rather than score the copper commutator, resist welding, and improve commutation."
        ),
        topicMcq(
            "mat_p2_q25", "ee_02_materials",
            "Bimetallic strips used in miniature circuit breakers (MCBs) and thermal overload relays bend when heated because the two bonded metals have different:",
            "Electrical resistivities only",
            "Coefficients of linear thermal expansion",
            "Magnetic permeabilities",
            "Melting points above 3000 °C", 1,
            "Unequal thermal expansion coefficients (e.g., Invar + Brass/Steel) cause differential elongation and predictable bending under overcurrent heat."
        ),
        topicMcq(
            "mat_p2_q26", "ee_02_materials",
            "Porcelain and toughened glass are widely used for high-voltage outdoor line insulators primarily because they possess:",
            "High ductility and conductivity",
            "High compressive strength, imperviousness to moisture (glazed), and resistance to tracking/weathering",
            "Negative breakdown voltage",
            "Very low mechanical strength under compression", 1,
            "Glazed porcelain resists rain tracking, UV degradation, and heavy compressive loads."
        ),
        topicMcq(
            "mat_p2_q27", "ee_02_materials",
            "Which alloy is best known for 'near-zero thermal expansion' and is used in precision bimetals and measuring instruments?",
            "Nichrome", "Invar (64% Fe, 36% Ni)", "Brass", "Bronze", 1,
            "Invar has a near-zero thermal expansion coefficient; Brass expands strongly, making Invar+Brass ideal for bimetallic strips."
        ),
        topicMcq(
            "mat_p2_q28", "ee_02_materials",
            "If an insulating material absorbs moisture into its pores, what happens to its permittivity (ε_r), dissipation factor (tan δ), and breakdown strength?",
            "ε_r decreases, tan δ decreases, breakdown rises",
            "ε_r increases, tan δ increases (higher heating), and dielectric breakdown strength drops sharply",
            "All three stay unchanged",
            "It turns superconducting", 1,
            "Water (ε_r ≈ 80) raises permittivity and leakage losses while severely degrading dielectric breakdown strength."
        ),
        topicMcq(
            "mat_p2_q29", "ee_02_materials",
            "Which of the following statements is NOT true regarding Soft Magnetic vs Hard Magnetic materials?",
            "Soft magnetic materials have narrow hysteresis loops",
            "CRGO silicon steel is a soft magnetic material",
            "Alnico and Neodymium magnets are hard magnetic materials",
            "Hard magnetic materials are used in AC transformer cores to minimize hysteresis loss", 3,
            "Hard magnetic materials have wide B-H loops (huge hysteresis loss) and are strictly for permanent magnets, never AC transformer cores."
        ),
        topicMcq(
            "mat_p2_q30", "ee_02_materials",
            "Amorphous metallic glass (Fe-B-Si ribbon) transformer cores reduce no-load core losses by ~60–70% compared to CRGO steel because:",
            "They are 5 mm thick blocks",
            "Their non-crystalline random atomic structure lacks grain boundaries and uses ultra-thin ~0.025 mm ribbons",
            "They have saturation flux density of 3.0 T",
            "They are wound with aluminium foil", 1,
            "Ultra-thin 0.025 mm amorphous ribbons minimize eddy losses and zero crystal anisotropy minimizes hysteresis loss."
        )
    )
}
