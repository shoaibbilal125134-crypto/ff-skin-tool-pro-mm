package com.example.data.model

import androidx.annotation.DrawableRes
import com.example.R

enum class SkinCategory(val id: String, val titleEn: String, val titleHi: String) {
    ALL("all", "All Items", "सभी आइटम"),
    RARE_BUNDLES("rare", "Rare Bundles", "रेयर बंडल"),
    OLD_BUNDLES("old", "Old OG Bundles", "पुराने OG बंडल"),
    NEW_BUNDLES("new", "New 2026 Bundles", "नए बंडल"),
    WEAPONS("weapons", "Evo Guns & Weapons", "ईवो गन और हथियार"),
    EMOTES("emotes", "Rare Emotes", "रेयर इमोट्स"),
    GLOO_WALLS("gloo", "Gloo Walls", "ग्लू वॉल")
}

enum class SkinRarity(val labelEn: String, val labelHi: String, val colorHex: Long) {
    MYTHIC("Mythic", "मिथिक", 0xFFFFD700),
    LEGENDARY("Legendary", "लेजेंडरी", 0xFFFF1744),
    OG_VINTAGE("OG Vintage", "ओल्ड OG", 0xFF00E676),
    EPIC("Epic", "एपिक", 0xFFAA00FF),
    RARE("Rare", "रेयर", 0xFF2979FF)
}

data class SkinAttribute(
    val nameEn: String,
    val nameHi: String,
    val value: String,
    val isBuff: Boolean = true
)

data class SkinItem(
    val id: String,
    val nameEn: String,
    val nameHi: String,
    val category: SkinCategory,
    val rarity: SkinRarity,
    val season: String,
    val seasonHi: String,
    val descriptionEn: String,
    val descriptionHi: String,
    @DrawableRes val imageRes: Int = R.drawable.img_hero_banner,
    val attributes: List<SkinAttribute> = emptyList(),
    val isEvo: Boolean = false,
    val evoMaxLevel: Int = 0,
    val tags: List<String> = emptyList()
)

data class PlayerProfile(
    val uid: String = "2849174021",
    val ign: String = "⚡NOOB_KING⚡",
    val region: GameRegion = GameRegion.INDIA,
    val gameEdition: GameEdition = GameEdition.FF_MAX,
    val level: Int = 78,
    val rank: String = "Grandmaster",
    val likes: Int = 14850,
    val isConnected: Boolean = true,
    val lastConnectedTime: Long = System.currentTimeMillis()
)

enum class GameEdition(val title: String, val packageId: String) {
    FF_MAX("Free Fire MAX", "com.dts.freefiremax"),
    FF_NORMAL("Free Fire Standard", "com.dts.freefireth")
}

enum class GameRegion(val code: String, val title: String, val serverHost: String) {
    INDIA("IND", "India (Mumbai)", "8.8.8.8"),
    INDONESIA("ID", "Indonesia (Jakarta)", "1.1.1.1"),
    BRAZIL("BR", "Brazil (Sao Paulo)", "1.0.0.1"),
    EUROPE("EU", "Europe (Frankfurt)", "9.9.9.9"),
    SINGAPORE("SG", "Singapore (Asia)", "8.8.4.4"),
    GLOBAL("GLOBAL", "Global / NA", "208.67.222.222")
}

data class EquippedLoadout(
    val outfitBundleId: String? = "sakura_bundle",
    val mainWeaponId: String? = "ak47_blue_flame",
    val secondaryWeaponId: String? = "mp40_cobra",
    val glooWallId: String? = "deaths_eye_gloo",
    val emoteId: String? = "emote_lol"
)

data class SensitivityConfig(
    val deviceName: String = "Standard Pro Gaming",
    val ramCategory: String = "6GB - 8GB RAM",
    val general: Int = 98,
    val redDot: Int = 94,
    val scope2x: Int = 88,
    val scope4x: Int = 85,
    val sniperScope: Int = 62,
    val freeLook: Int = 75,
    val recommendedDpi: Int = 460,
    val fireButtonSize: Int = 45
)

enum class CrosshairStyle(val title: String) {
    DOT("Classic Dot"),
    CROSS("Tactical Cross"),
    CIRCLE_DOT("Cyber Circle"),
    DIAMOND("Predator Diamond"),
    NEON_BURST("Neon Flare")
}
