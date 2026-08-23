package com.example.data.datasource

import com.example.R
import com.example.data.model.SkinAttribute
import com.example.data.model.SkinCategory
import com.example.data.model.SkinItem
import com.example.data.model.SkinRarity

object SkinDataSource {

    val allSkins: List<SkinItem> = listOf(
        // ================= RARE BUNDLES (रेयर बंडल) =================
        SkinItem(
            id = "sakura_bundle",
            nameEn = "Sakura Blossom Warrior",
            nameHi = "साकुरा ब्लॉसम वारियर (सीजन 1)",
            category = SkinCategory.RARE_BUNDLES,
            rarity = SkinRarity.MYTHIC,
            season = "Elite Pass Season 1 (OG)",
            seasonHi = "एलीट पास सीजन 1 (दुर्लभ)",
            descriptionEn = "The holy grail of Free Fire. Legendary traditional Japanese demon mask with cherry blossom aura.",
            descriptionHi = "फ्री फायर का सबसे प्रतिष्ठित बंडल। जापानी मुखौटा और साकुरा पंखुड़ियों का दिव्य प्रभाव।",
            imageRes = R.drawable.img_sakura_bundle,
            attributes = listOf(
                SkinAttribute("Movement Speed", "गति", "+15%", true),
                SkinAttribute("Intimidation Aura", "दहशत प्रभाव", "Max", true)
            ),
            tags = listOf("sakura", "साकुरा", "season 1", "og", "rare", "demon")
        ),
        SkinItem(
            id = "hip_hop_bundle",
            nameEn = "Hip Hop Street Royalty",
            nameHi = "हिप हॉप स्ट्रीट बंडल (सीजन 2)",
            category = SkinCategory.RARE_BUNDLES,
            rarity = SkinRarity.MYTHIC,
            season = "Elite Pass Season 2 (OG)",
            seasonHi = "एलीट पास सीजन 2",
            descriptionEn = "The ultra-rare pink streetwear bundle with classic cap, headphones, and street swagger.",
            descriptionHi = "पिंक स्ट्रीटवियर और क्लासिक कैप वाला अत्यधिक दुर्लभ और लोकप्रिय बंडल।",
            imageRes = R.drawable.img_criminal_bundle,
            attributes = listOf(
                SkinAttribute("Style Quotient", "स्वैग", "100%", true),
                SkinAttribute("Sprint Agility", "दौड़ गति", "+10%", true)
            ),
            tags = listOf("hip hop", "हिप हॉप", "season 2", "pink", "rare", "og")
        ),
        SkinItem(
            id = "red_criminal_bundle",
            nameEn = "Red Criminal Clown",
            nameHi = "टॉप रेड क्रिमिनल बंडल",
            category = SkinCategory.RARE_BUNDLES,
            rarity = SkinRarity.MYTHIC,
            season = "Incubator Exclusive",
            seasonHi = "इन्क्यूबेटर एक्सक्लूसिव",
            descriptionEn = "The most feared bundle in battle royale history. Fiery crimson suit with the sinister laughing clown mask.",
            descriptionHi = "गेम का सबसे खूंखार और डिमांडिंग बंडल। लाल जोकर मुखौटा और धुएं का डरावना ऑरा।",
            imageRes = R.drawable.img_criminal_bundle,
            attributes = listOf(
                SkinAttribute("Damage Aura", "डैमेज ऑरा", "+12%", true),
                SkinAttribute("Fear Factor", "भय प्रभाव", "Max", true)
            ),
            tags = listOf("criminal", "क्रिमिनल", "red", "लाल", "clown", "top criminal")
        ),
        SkinItem(
            id = "green_criminal_bundle",
            nameEn = "Toxic Green Criminal",
            nameHi = "ग्रीन क्रिमिनल बंडल",
            category = SkinCategory.RARE_BUNDLES,
            rarity = SkinRarity.LEGENDARY,
            season = "Special Raider Event",
            seasonHi = "रेयर इवेंट",
            descriptionEn = "The first and rarest of the Criminal squad with toxic green radioactive smoke effect.",
            descriptionHi = "क्रिमिनल सीरीज का सबसे पहला हरा बंडल। जहरीले हरे धुएं का विजुअल इफेक्ट।",
            imageRes = R.drawable.img_criminal_bundle,
            attributes = listOf(
                SkinAttribute("Radioactive Glow", "रेडियोएक्टिव चमक", "High", true)
            ),
            tags = listOf("criminal", "ग्रीन क्रिमिनल", "green", "og")
        ),
        SkinItem(
            id = "blue_criminal_bundle",
            nameEn = "Neon Blue Criminal",
            nameHi = "ब्लू क्रिमिनल बंडल",
            category = SkinCategory.RARE_BUNDLES,
            rarity = SkinRarity.LEGENDARY,
            season = "Top Criminal Incubator",
            seasonHi = "क्रिमिनल इन्क्यूबेटर",
            descriptionEn = "Ice-cold electric blue neon clown outfit with striking lightning particles.",
            descriptionHi = "इलेक्ट्रिक ब्लू नियॉन सूट और बिजली के कणों से सुसज्जित रेयर बंडल।",
            imageRes = R.drawable.img_criminal_bundle,
            attributes = listOf(
                SkinAttribute("Frost Shock", "शॉक इफेक्ट", "+8%", true)
            ),
            tags = listOf("criminal", "ब्लू क्रिमिनल", "blue")
        ),
        SkinItem(
            id = "arctic_blue_bundle",
            nameEn = "Arctic Blue Flaming Warrior",
            nameHi = "आर्कटिक ब्लू बंडल",
            category = SkinCategory.RARE_BUNDLES,
            rarity = SkinRarity.LEGENDARY,
            season = "Diamond Royale Rare",
            seasonHi = "डायमंड रॉयल ओल्ड",
            descriptionEn = "Crystal ice armor with blazing cyan flames erupting from the chest and arms.",
            descriptionHi = "बर्फ और नीली आग की लपटों वाला बेहद चमकदार और क्लासिक लेजेंडरी बंडल।",
            imageRes = R.drawable.img_cobra_bundle,
            attributes = listOf(
                SkinAttribute("Flame Aura", "नीली अग्नि", "Extreme", true)
            ),
            tags = listOf("arctic blue", "आर्कटिक", "ice", "flame")
        ),
        SkinItem(
            id = "cobra_rage_bundle",
            nameEn = "Cobra Rage Color-Shifter",
            nameHi = "कोबरा रेज ईवो बंडल",
            category = SkinCategory.RARE_BUNDLES,
            rarity = SkinRarity.MYTHIC,
            season = "Project Cobra Special",
            seasonHi = "प्रोजेक्ट कोबरा",
            descriptionEn = "Color-changing evo bundle (Red, Yellow, Blue, Purple) with summonable venomous motorcycle emote.",
            descriptionHi = "रंग बदलने वाला ईवो बंडल जिसमें 4 अलग-अलग कलर शेड्स और कोबरा बाइक इफेक्ट है।",
            imageRes = R.drawable.img_cobra_bundle,
            isEvo = true,
            evoMaxLevel = 7,
            attributes = listOf(
                SkinAttribute("Color Shifting", "रंग परिवर्तन", "4 Themes", true),
                SkinAttribute("Lead Emote", "स्पेशल इमोट", "Unlocked", true)
            ),
            tags = listOf("cobra", "कोबरा", "evo", "rage", "mythic")
        ),
        SkinItem(
            id = "galaxy_dino_bundle",
            nameEn = "Cosmic Galaxy Dino",
            nameHi = "गैलेक्सी डिनो बंडल",
            category = SkinCategory.RARE_BUNDLES,
            rarity = SkinRarity.LEGENDARY,
            season = "Dino Incubator",
            seasonHi = "डिनो इन्क्यूबेटर",
            descriptionEn = "The mystical starry cosmic dinosaur costume with floating stardust particles.",
            descriptionHi = "तारों और ब्रह्मांडीय चमक वाला अनोखा डिनो बंडल।",
            imageRes = R.drawable.img_hero_banner,
            attributes = listOf(
                SkinAttribute("Cosmic Particle", "गैलेक्सी चमक", "Ultra", true)
            ),
            tags = listOf("dino", "डिनो", "galaxy", "incubator")
        ),
        SkinItem(
            id = "zombie_samurai_bundle",
            nameEn = "Undead Zombie Samurai",
            nameHi = "ज़ॉम्बी समुराई बंडल",
            category = SkinCategory.RARE_BUNDLES,
            rarity = SkinRarity.MYTHIC,
            season = "Samurai Summon",
            seasonHi = "समुराई समन",
            descriptionEn = "Red glowing horns, demonic mask, and ghostly smoke radiating ancient warrior vengeance.",
            descriptionHi = "लाल चमकते सींग, भयानक मुखौटा और प्राचीन समुराई का खौफनाक रूप।",
            imageRes = R.drawable.img_sakura_bundle,
            attributes = listOf(
                SkinAttribute("Ghost Flame", "प्रेत ज्वाला", "High", true)
            ),
            tags = listOf("zombie samurai", "ज़ॉम्बी समुराई", "samurai", "horns")
        ),

        // ================= OLD & OG BUNDLES (ओल्ड / पुराने बंडल) =================
        SkinItem(
            id = "black_turtleneck",
            nameEn = "OG Black Turtleneck",
            nameHi = "ओल्ड ब्लैक टर्टलनेक (क्लासिक)",
            category = SkinCategory.OLD_BUNDLES,
            rarity = SkinRarity.OG_VINTAGE,
            season = "2018 Vintage Era",
            seasonHi = "2018 विंटेज एरा",
            descriptionEn = "The ultimate symbol of pro players and veteran streamers. Simple, clean, and terrifying in 1v1s.",
            descriptionHi = "प्रो प्लेयर्स और 1v1 क्लच मास्टर्स की असली पहचान। सरल और सबसे सम्मानित ओल्ड स्किन।",
            imageRes = R.drawable.img_hero_banner,
            attributes = listOf(
                SkinAttribute("Headshot Accuracy", "हेडशॉट फील", "+10%", true),
                SkinAttribute("Veteran Status", "ओल्ड प्लेयर", "2018", true)
            ),
            tags = listOf("black turtleneck", "ब्लैक टर्टलनेक", "og", "पुराने", "tshirt", "pro")
        ),
        SkinItem(
            id = "s1_steampunk",
            nameEn = "Steampunk Revolution OG",
            nameHi = "स्टीमपंक ओल्ड बंडल (सीजन 1)",
            category = SkinCategory.OLD_BUNDLES,
            rarity = SkinRarity.OG_VINTAGE,
            season = "Season 1 Vintage Drop",
            seasonHi = "सीजन 1 विंटेज",
            descriptionEn = "Victorian era brass goggles, copper gears, and trench coat from the game's earliest months.",
            descriptionHi = "गेम की शुरुआत का विंटेज चश्मा, पीतल के गियर्स और ऐतिहासिक कोट बंडल।",
            imageRes = R.drawable.img_hero_banner,
            attributes = listOf(
                SkinAttribute("Vintage Prestige", "विंटेज प्रतिष्ठा", "Max", true)
            ),
            tags = listOf("steampunk", "स्टीमपंक", "season 1", "old", "पुराने")
        ),
        SkinItem(
            id = "breakdancer_set",
            nameEn = "Breakdancer (Street Boy)",
            nameHi = "ब्रेकडांसर स्ट्रीट सेट",
            category = SkinCategory.OLD_BUNDLES,
            rarity = SkinRarity.OG_VINTAGE,
            season = "Old Gold Royale S1",
            seasonHi = "ओल्ड गोल्ड रॉयल 1",
            descriptionEn = "The classic street boy outfit with graffiti sneakers, hoodie, and hip hop groove.",
            descriptionHi = "ग्राफिटी स्नीकर्स और स्ट्रीट हुडी वाला अत्यंत लोकप्रिय पुराना ब्रेकडांस सेट।",
            imageRes = R.drawable.img_criminal_bundle,
            attributes = listOf(
                SkinAttribute("Movement Rhythm", "मूवमेंट स्पीड", "+8%", true)
            ),
            tags = listOf("breakdancer", "ब्रेकडांसर", "street boy", "gold royale")
        ),
        SkinItem(
            id = "bandit_outfit",
            nameEn = "The Wild Bandit OG",
            nameHi = "द वाइल्ड बैंडिट बंडल",
            category = SkinCategory.OLD_BUNDLES,
            rarity = SkinRarity.OG_VINTAGE,
            season = "Old Magic Cube Set",
            seasonHi = "मैजिक क्यूब विंटेज",
            descriptionEn = "Dark leather mask, studded shoulder pads, and mysterious outlaw western cape.",
            descriptionHi = "डार्क लेदर मास्क और डाकू लुक वाला विंटेज मैजिक क्यूब बंडल।",
            imageRes = R.drawable.img_sakura_bundle,
            tags = listOf("bandit", "बैंडिट", "magic cube", "outlaw")
        ),
        SkinItem(
            id = "skull_hunter",
            nameEn = "Skull Hunter Legendary",
            nameHi = "स्कल हंटर ओल्ड बंडल",
            category = SkinCategory.OLD_BUNDLES,
            rarity = SkinRarity.OG_VINTAGE,
            season = "First Ever Evo Outfit",
            seasonHi = "पहला इवॉल्विंग बंडल",
            descriptionEn = "Transforms into 3 levels as you get kills in a match, crowning the player with flaming skull horns.",
            descriptionHi = "मैच में किल्स के साथ 3 स्तरों में अपग्रेड होने वाला पहला ऐतिहासिक बंडल।",
            imageRes = R.drawable.img_cobra_bundle,
            isEvo = true,
            evoMaxLevel = 3,
            tags = listOf("skull hunter", "स्कल हंटर", "kill upgrade")
        ),

        // ================= NEW 2026/2025 BUNDLES (नए बंडल) =================
        SkinItem(
            id = "dragon_master_evo",
            nameEn = "Dragon Master Celestial",
            nameHi = "ड्रैगन मास्टर सेलेस्टियल बंडल (2026)",
            category = SkinCategory.NEW_BUNDLES,
            rarity = SkinRarity.MYTHIC,
            season = "2026 New Year Evolution",
            seasonHi = "2026 न्यू ईयर एडिशन",
            descriptionEn = "Next-gen dragon wings with animated breathing golden flames and celestial crown.",
            descriptionHi = "सोने के पंखों और मुंह से आग उगलने वाले ड्रैगन का 2026 का सबसे नया ईवो बंडल।",
            imageRes = R.drawable.img_cobra_bundle,
            isEvo = true,
            evoMaxLevel = 7,
            attributes = listOf(
                SkinAttribute("Dragon Wings Flight", "ड्रैगन विंग्स", "Animated", true),
                SkinAttribute("Special Entry", "एंट्री एनीमेशन", "VIP", true)
            ),
            tags = listOf("dragon master", "ड्रैगन", "2026", "new", "नए")
        ),
        SkinItem(
            id = "angelic_wings_bundle",
            nameEn = "Angelic Crimson Wings",
            nameHi = "एंजेलिक क्रिम्सन विंग्स बंडल",
            category = SkinCategory.NEW_BUNDLES,
            rarity = SkinRarity.MYTHIC,
            season = "Angelic Royale 2025/2026",
            seasonHi = "एंजेलिक रॉयल",
            descriptionEn = "The coveted Angelic pants combined with glowing crimson feather wings and halo.",
            descriptionHi = "प्रसिद्ध एंजेलिक पैंट और चमकते लाल पंखों व हेलो वाला न्यू जनरेशन बंडल।",
            imageRes = R.drawable.img_hero_banner,
            attributes = listOf(
                SkinAttribute("Feather Particle", "पंख चमक", "Divine", true),
                SkinAttribute("Angelic Glow", "एंजेलिक ऑरा", "Max", true)
            ),
            tags = listOf("angelic", "एंजेलिक", "wings", "pant", "new")
        ),
        SkinItem(
            id = "cyber_samurai_2026",
            nameEn = "Cyber Mecha Samurai 2.0",
            nameHi = "साइबर मेका समुराई 2.0",
            category = SkinCategory.NEW_BUNDLES,
            rarity = SkinRarity.LEGENDARY,
            season = "Neo-Tokyo Cyber Drop",
            seasonHi = "साइबर टोक्यो 2026",
            descriptionEn = "Futuristic titanium exoskeleton with neon cyan LED blade holster and holographic helmet.",
            descriptionHi = "नियॉन लाइट और टाइटेनियम आर्मर वाला नया अत्याधुनिक भविष्य का समुराई सूट।",
            imageRes = R.drawable.img_sakura_bundle,
            attributes = listOf(
                SkinAttribute("Mecha Shield", "मेका शील्ड", "+5%", true)
            ),
            tags = listOf("cyber samurai", "साइबर समुराई", "mecha", "neon", "2026")
        ),
        SkinItem(
            id = "booyah_phantom_emperor",
            nameEn = "Phantom Emperor Booyah",
            nameHi = "फैंटम एम्परर बंडल",
            category = SkinCategory.NEW_BUNDLES,
            rarity = SkinRarity.EPIC,
            season = "Booyah Pass Season 38",
            seasonHi = "बूयाह पास सीजन 38",
            descriptionEn = "Spectral dark purple cape with ghost mist trails and jewel-encrusted battle scepter.",
            descriptionHi = "बैंगनी भूतिया कोहरा और शाही सम्राट का आकर्षक नया बूयाह पास बंडल।",
            imageRes = R.drawable.img_hero_banner,
            tags = listOf("phantom", "booyah pass", "बूयाह पास", "new")
        ),

        // ================= WEAPON SKINS & EVO GUNS (ईवो गन और हथियार) =================
        SkinItem(
            id = "ak47_blue_flame",
            nameEn = "AK-47 Blue Flame Draco (Max)",
            nameHi = "AK-47 ब्लू फ्लेम ड्रेको (लेवल 7)",
            category = SkinCategory.WEAPONS,
            rarity = SkinRarity.MYTHIC,
            season = "Evo Gun Series 1",
            seasonHi = "ईवो गन सीरीज",
            descriptionEn = "The king of all weapon skins. Spits raging blue dragon fire with custom kill effect and reload wing-flap.",
            descriptionHi = "हथियारों का राजा। ड्रैगन के पंख, नीली आग का गोला और एक्सक्लूसिव इमोट इफेक्ट।",
            imageRes = R.drawable.img_cobra_bundle,
            isEvo = true,
            evoMaxLevel = 7,
            attributes = listOf(
                SkinAttribute("Damage", "डैमेज", "++ (High)", true),
                SkinAttribute("Rate of Fire", "रेट ऑफ फायर", "+ (Fast)", true),
                SkinAttribute("Movement Speed", "मूवमेंट स्पीड", "- (Balance)", false)
            ),
            tags = listOf("ak47", "blue flame", "draco", "ड्रेको", "gun", "हथियार", "evo")
        ),
        SkinItem(
            id = "mp40_cobra",
            nameEn = "MP40 Predatory Cobra (Max)",
            nameHi = "MP40 प्रीडेटरी कोबरा (लेवल 7)",
            category = SkinCategory.WEAPONS,
            rarity = SkinRarity.MYTHIC,
            season = "Evo Gun Series 2",
            seasonHi = "ईवो कोबरा सीरीज",
            descriptionEn = "Deadly close-range beast with glowing cobra fang muzzle and venomous red lightning.",
            descriptionHi = "क्लोज रेंज का काल। कोबरा फन और लाल बिजली के वार से दुश्मनों का सफाया।",
            imageRes = R.drawable.img_cobra_bundle,
            isEvo = true,
            evoMaxLevel = 7,
            attributes = listOf(
                SkinAttribute("Damage", "डैमेज", "++", true),
                SkinAttribute("Rate of Fire", "रेट ऑफ फायर", "+", true),
                SkinAttribute("Reload Speed", "रीलोड स्पीड", "-", false)
            ),
            tags = listOf("mp40", "cobra", "कोबरा", "smg", "evo", "rate of fire")
        ),
        SkinItem(
            id = "m1014_green_flame",
            nameEn = "M1014 Green Flame Draco (Max)",
            nameHi = "M1014 ग्रीन फ्लेम ड्रेको (शॉटगन)",
            category = SkinCategory.WEAPONS,
            rarity = SkinRarity.MYTHIC,
            season = "Evo Shotgun Series",
            seasonHi = "ईवो शॉटगन",
            descriptionEn = "One-shot devastation. Glowing toxic green dragon head with roaring sound effects.",
            descriptionHi = "वन-टैप शॉटगन का सबसे घातक रूप। हरे ड्रैगन का सिर और विध्वंसक डैमेज।",
            imageRes = R.drawable.img_hero_banner,
            isEvo = true,
            evoMaxLevel = 7,
            attributes = listOf(
                SkinAttribute("Damage", "डैमेज", "++", true),
                SkinAttribute("Rate of Fire", "रेट ऑफ फायर", "+", true),
                SkinAttribute("Reload Speed", "रीलोड स्पीड", "-", false)
            ),
            tags = listOf("m1014", "shotgun", "शॉटगन", "green flame", "one tap")
        ),
        SkinItem(
            id = "m1887_tropical_parrot",
            nameEn = "M1887 Tropical Parrot OG",
            nameHi = "M1887 ट्रॉपिकल पैरट (दो गोली शॉटगन)",
            category = SkinCategory.WEAPONS,
            rarity = SkinRarity.OG_VINTAGE,
            season = "Vintage Weapon Royale",
            seasonHi = "विंटेज वेपन",
            descriptionEn = "The first legendary skin for the double-barrel shotgun. High accuracy and iconic headshot snap.",
            descriptionHi = "2-गोली शॉटगन की सबसे पहली और लीजेंडरी स्किन। जबरदस्त एक्यूरेसी और हेडशॉट।",
            imageRes = R.drawable.img_hero_banner,
            attributes = listOf(
                SkinAttribute("Damage", "डैमेज", "+", true),
                SkinAttribute("Accuracy", "सटीकता (Accuracy)", "+", true),
                SkinAttribute("Range", "रेंज", "-", false)
            ),
            tags = listOf("m1887", "tropical parrot", "पैरट", "double barrel", "दो गोली")
        ),
        SkinItem(
            id = "scar_megalodon",
            nameEn = "SCAR Megalodon Alpha (Max)",
            nameHi = "SCAR मेगालोडन अल्फा (ईवो)",
            category = SkinCategory.WEAPONS,
            rarity = SkinRarity.LEGENDARY,
            season = "Evo Shark Edition",
            seasonHi = "ईवो शार्क",
            descriptionEn = "Deep ocean prehistoric shark design with water vortex bullets and biting kill splash.",
            descriptionHi = "गहरे समंदर की शार्क थीम पर आधारित ईवो स्कार राइफल।",
            imageRes = R.drawable.img_cobra_bundle,
            isEvo = true,
            evoMaxLevel = 7,
            attributes = listOf(
                SkinAttribute("Damage", "डैमेज", "+", true),
                SkinAttribute("Rate of Fire", "रेट ऑफ फायर", "++", true)
            ),
            tags = listOf("scar", "megalodon", "शार्क", "rifle")
        ),

        // ================= RARE EMOTES (रेयर इमोट्स) =================
        SkinItem(
            id = "emote_lol",
            nameEn = "Laughing LOL Emote",
            nameHi = "LOL लाफिंग इमोट (हंसने वाला)",
            category = SkinCategory.EMOTES,
            rarity = SkinRarity.LEGENDARY,
            season = "Vintage Shop Drop",
            seasonHi = "पॉपुलर क्लासिक",
            descriptionEn = "The most iconic BM emote in Free Fire. Point and laugh at knocked enemies to tilt the lobby.",
            descriptionHi = "गेम का सबसे ज्यादा इस्तेमाल होने वाला और चर्चित हंसने वाला ट्रोल इमोट।",
            imageRes = R.drawable.img_criminal_bundle,
            tags = listOf("lol", "laugh", "हंसने वाला", "emote", "इमोट", "toxic")
        ),
        SkinItem(
            id = "emote_pirate_flag",
            nameEn = "Pirate's Flag Plunge",
            nameHi = "पायरेट फ्लैग इमोट (झंडा गाड़ना)",
            category = SkinCategory.EMOTES,
            rarity = SkinRarity.MYTHIC,
            season = "Pirate Royale Event",
            seasonHi = "पायरेट एक्सक्लूसिव",
            descriptionEn = "Slam a giant skull pirate flag into the ground to declare total dominance over the kill zone.",
            descriptionHi = "जमीन पर लाल-काला समुद्री डाकू का झंडा गाड़कर जीत का ऐलान करने वाला इमोट।",
            imageRes = R.drawable.img_sakura_bundle,
            tags = listOf("pirate flag", "झंडा", "flag", "rare emote")
        ),
        SkinItem(
            id = "emote_tea_time",
            nameEn = "Tea Time Royal Seat",
            nameHi = "टी टाइम इमोट (चाय पीना)",
            category = SkinCategory.EMOTES,
            rarity = SkinRarity.MYTHIC,
            season = "Royal Emote Drop",
            seasonHi = "रॉयल इमोट",
            descriptionEn = "Sit comfortably on a golden table chair set and sip hot royal tea while watching enemies panic.",
            descriptionHi = "शाही सोने की कुर्सी पर बैठकर आराम से चाय की चुस्की लेने वाला वीआईपी इमोट।",
            imageRes = R.drawable.img_hero_banner,
            tags = listOf("tea time", "चाय", "royal", "seat")
        ),
        SkinItem(
            id = "emote_ffwc_throne",
            nameEn = "FFWC King Throne",
            nameHi = "FFWC किंग थ्रोन (सिंहासन)",
            category = SkinCategory.EMOTES,
            rarity = SkinRarity.MYTHIC,
            season = "World Cup 2019 OG",
            seasonHi = "वर्ल्ड कप 2019",
            descriptionEn = "Summon a flaming golden throne and sit like an emperor. The ultimate tournament badge.",
            descriptionHi = "भव्य स्वर्णिम सिंहासन पर राजा की तरह विराजमान होने वाला ऐतिहासिक इमोट।",
            imageRes = R.drawable.img_cobra_bundle,
            tags = listOf("throne", "ffwc", "सिंहासन", "king", "og")
        ),

        // ================= GLOO WALL SKINS (ग्लू वॉल) =================
        SkinItem(
            id = "deaths_eye_gloo",
            nameEn = "Death's Eye Gloo Wall",
            nameHi = "डेथ्स आई ग्लू वॉल (रेड आई)",
            category = SkinCategory.GLOO_WALLS,
            rarity = SkinRarity.MYTHIC,
            season = "Halloween Nightmare",
            seasonHi = "हैलोवीन स्पेशल",
            descriptionEn = "Massive crimson shield with a giant staring mechanical demon eye that glows in the dark.",
            descriptionHi = "विशाल लाल सुरक्षा दीवार जिसके बीच में चमकती हुई राक्षस की आंख है।",
            imageRes = R.drawable.img_hero_banner,
            attributes = listOf(
                SkinAttribute("Durability Look", "मजबूती", "+100%", true),
                SkinAttribute("Glow Visibility", "चमक", "Extreme", true)
            ),
            tags = listOf("gloo wall", "deaths eye", "ग्लू वॉल", "shield")
        ),
        SkinItem(
            id = "bunker_gloo_wall",
            nameEn = "The Nuclear Bunker Gloo",
            nameHi = "बंकर ग्लू वॉल (खिड़की वाली)",
            category = SkinCategory.GLOO_WALLS,
            rarity = SkinRarity.OG_VINTAGE,
            season = "Season 3 Elite Event",
            seasonHi = "सीजन 3 ओल्ड",
            descriptionEn = "Heavy fortified bunker wall with a central observation slit for peek shooting.",
            descriptionHi = "मजबूत बंकर दीवार जिसमें बीच में देखने का छेद (पीक स्लिट) है।",
            imageRes = R.drawable.img_hero_banner,
            tags = listOf("bunker", "बंकर", "slit", "og")
        ),
        SkinItem(
            id = "royal_flush_gloo",
            nameEn = "Royal Flush Poker Gloo",
            nameHi = "रॉयल फ्लश पोकर ग्लू वॉल",
            category = SkinCategory.GLOO_WALLS,
            rarity = SkinRarity.LEGENDARY,
            season = "Poker Incubator",
            seasonHi = "पोकर इन्क्यूबेटर",
            descriptionEn = "Gold and diamond trimmed shield displaying the royal spade ace card with glowing neon edges.",
            descriptionHi = "सोने और हीरे की नक्काशी वाली पोकर ताश थीम की लेजेंडरी दीवार।",
            imageRes = R.drawable.img_hero_banner,
            tags = listOf("royal flush", "poker", "ace", "gold")
        )
    )
}
