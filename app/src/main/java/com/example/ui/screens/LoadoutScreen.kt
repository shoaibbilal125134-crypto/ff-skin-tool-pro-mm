package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.SkinCategory
import com.example.data.model.SkinItem
import com.example.ui.components.RarityBadge
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceElevated
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.FirePrimary
import com.example.ui.theme.FireSecondary
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun LoadoutScreen(
    allSkins: List<SkinItem>,
    equippedSlots: Map<String, String>,
    isHindi: Boolean,
    onSelectSkinToInspect: (SkinItem) -> Unit,
    onUnequipSlot: (String) -> Unit,
    onResetAll: () -> Unit,
    onNavigateToCatalogForSlot: (SkinCategory) -> Unit,
    onApplyBatchSkins: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bundleSkin = equippedSlots["BUNDLE"]?.let { id -> allSkins.find { it.id == id } }
    val mainWeaponSkin = equippedSlots["MAIN_WEAPON"]?.let { id -> allSkins.find { it.id == id } }
    val secWeaponSkin = equippedSlots["SECONDARY_WEAPON"]?.let { id -> allSkins.find { it.id == id } }
    val glooSkin = equippedSlots["GLOO_WALL"]?.let { id -> allSkins.find { it.id == id } }
    val emoteSkin = equippedSlots["EMOTE"]?.let { id -> allSkins.find { it.id == id } }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Vault Header
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurface),
            border = BorderStroke(1.2.dp, Brush.horizontalGradient(listOf(FirePrimary, FireSecondary)))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(FirePrimary.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.FlashOn,
                            contentDescription = "Vault",
                            tint = FireSecondary,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = if (isHindi) "सक्रिय स्किन वॉल्ट (Active Loadout)" else "Active Skin Loadout",
                            color = TextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isHindi) "${equippedSlots.size}/5 स्लॉट्स सक्रिय हैं" else "${equippedSlots.size}/5 Slots Active",
                            color = SuccessGreen,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                IconButton(
                    onClick = onResetAll,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(DarkSurfaceVariant)
                ) {
                    Icon(
                        imageVector = Icons.Default.RestartAlt,
                        contentDescription = "Reset All",
                        tint = ErrorRed,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        // Slot 1: Outfit Bundle
        LoadoutSlotCard(
            slotTitle = if (isHindi) "1. पोशाक / बंडल (Outfit Bundle)" else "1. Outfit Bundle Slot",
            slotKey = "BUNDLE",
            skin = bundleSkin,
            isHindi = isHindi,
            category = SkinCategory.RARE_BUNDLES,
            onInspect = { bundleSkin?.let(onSelectSkinToInspect) },
            onUnequip = { onUnequipSlot("BUNDLE") },
            onAdd = { onNavigateToCatalogForSlot(SkinCategory.RARE_BUNDLES) }
        )

        // Slot 2: Main Weapon (Evo Gun / Assault Rifle)
        LoadoutSlotCard(
            slotTitle = if (isHindi) "2. मुख्य हथियार / ईवो गन (Primary Weapon)" else "2. Primary Evo Weapon Slot",
            slotKey = "MAIN_WEAPON",
            skin = mainWeaponSkin,
            isHindi = isHindi,
            category = SkinCategory.WEAPONS,
            onInspect = { mainWeaponSkin?.let(onSelectSkinToInspect) },
            onUnequip = { onUnequipSlot("MAIN_WEAPON") },
            onAdd = { onNavigateToCatalogForSlot(SkinCategory.WEAPONS) }
        )

        // Slot 3: Secondary Weapon (Shotgun / SMG)
        LoadoutSlotCard(
            slotTitle = if (isHindi) "3. सेकेंडरी हथियार / शॉटगन (Secondary Gun)" else "3. Secondary / Shotgun Slot",
            slotKey = "SECONDARY_WEAPON",
            skin = secWeaponSkin,
            isHindi = isHindi,
            category = SkinCategory.WEAPONS,
            onInspect = { secWeaponSkin?.let(onSelectSkinToInspect) },
            onUnequip = { onUnequipSlot("SECONDARY_WEAPON") },
            onAdd = { onNavigateToCatalogForSlot(SkinCategory.WEAPONS) }
        )

        // Slot 4: Gloo Wall Shield
        LoadoutSlotCard(
            slotTitle = if (isHindi) "4. ग्लू वॉल शील्ड (Gloo Wall Skin)" else "4. Gloo Wall Shield Slot",
            slotKey = "GLOO_WALL",
            skin = glooSkin,
            isHindi = isHindi,
            category = SkinCategory.GLOO_WALLS,
            onInspect = { glooSkin?.let(onSelectSkinToInspect) },
            onUnequip = { onUnequipSlot("GLOO_WALL") },
            onAdd = { onNavigateToCatalogForSlot(SkinCategory.GLOO_WALLS) }
        )

        // Slot 5: Rare Emote
        LoadoutSlotCard(
            slotTitle = if (isHindi) "5. विक्ट्री इमोट (Victory Emote)" else "5. Rare Emote Slot",
            slotKey = "EMOTE",
            skin = emoteSkin,
            isHindi = isHindi,
            category = SkinCategory.EMOTES,
            onInspect = { emoteSkin?.let(onSelectSkinToInspect) },
            onUnequip = { onUnequipSlot("EMOTE") },
            onAdd = { onNavigateToCatalogForSlot(SkinCategory.EMOTES) }
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Action Buttons
        Button(
            onClick = onApplyBatchSkins,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("apply_all_loadout_btn"),
            colors = ButtonDefaults.buttonColors(containerColor = FirePrimary),
            shape = RoundedCornerShape(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.FlashOn,
                    contentDescription = null,
                    tint = DarkBackground,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isHindi) "सभी 5 स्लॉट एक साथ सक्रिय करें (Batch Apply)" else "Apply Entire 5-Slot Loadout Now",
                    color = DarkBackground,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black
                )
            }
        }
    }
}

@Composable
private fun LoadoutSlotCard(
    slotTitle: String,
    slotKey: String,
    skin: SkinItem?,
    isHindi: Boolean,
    category: SkinCategory,
    onInspect: () -> Unit,
    onUnequip: () -> Unit,
    onAdd: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
        border = BorderStroke(
            1.dp,
            if (skin != null) FirePrimary.copy(alpha = 0.5f) else Color(0x1AFFFFFF)
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = slotTitle,
                color = FireSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (skin != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onInspect() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(DarkBackground)
                    ) {
                        Image(
                            painter = painterResource(id = skin.imageRes),
                            contentDescription = skin.nameEn,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isHindi) skin.nameHi else skin.nameEn,
                            color = TextPrimary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            RarityBadge(rarity = skin.rarity, isHindi = isHindi)
                            if (skin.isEvo) {
                                Text(text = "• EVO LV.7", color = NeonCyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    IconButton(
                        onClick = onUnequip,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(DarkSurfaceElevated)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Unequip",
                            tint = TextMuted,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            } else {
                // Empty slot state
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(DarkSurfaceElevated)
                        .clickable { onAdd() }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0x1AFFFFFF)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Add",
                                tint = TextMuted,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = if (isHindi) "स्किन चुनें और इक्विप करें..." else "Empty slot • Select skin to equip",
                            color = TextMuted,
                            fontSize = 12.sp
                        )
                    }

                    Text(
                        text = if (isHindi) "जोड़ें +" else "ADD +",
                        color = FireSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
