package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Adjust
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeviceHub
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CrosshairStyle
import com.example.data.model.SensitivityConfig
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceElevated
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.FirePrimary
import com.example.ui.theme.FireSecondary
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.OgGreen
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun SensitivityScreen(
    config: SensitivityConfig,
    crosshairStyle: CrosshairStyle,
    crosshairColor: Color,
    crosshairSize: Float,
    isHindi: Boolean,
    onSelectRam: (String) -> Unit,
    onUpdateSlider: (field: String, value: Int) -> Unit,
    onSelectCrosshairStyle: (CrosshairStyle) -> Unit,
    onSelectCrosshairColor: (Color) -> Unit,
    onUpdateCrosshairSize: (Float) -> Unit,
    onCopyConfig: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ramOptions = listOf("2GB - 3GB RAM", "4GB RAM", "6GB - 8GB RAM", "12GB+ / ROG Phone")
    val crosshairColors = listOf(NeonCyan, Color(0xFFFF1744), OgGreen, FireSecondary, NeonPurple, Color.White)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top Header
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurface),
            border = BorderStroke(1.2.dp, Brush.horizontalGradient(listOf(NeonCyan, FirePrimary)))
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
                            .background(NeonCyan.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = "Tune",
                            tint = NeonCyan,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = if (isHindi) "वन-टैप हेडशॉट सेंसिटिविटी" else "One-Tap Headshot Config",
                            color = TextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${config.deviceName} (${config.ramCategory})",
                            color = FireSecondary,
                            fontSize = 12.sp
                        )
                    }
                }

                Button(
                    onClick = onCopyConfig,
                    colors = ButtonDefaults.buttonColors(containerColor = DarkSurfaceVariant),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = "Copy",
                            tint = NeonCyan,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isHindi) "कॉपी" else "Copy",
                            color = NeonCyan,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // RAM Preset Selector
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = if (isHindi) "डिवाइस RAM चुनें (Device RAM Preset)" else "Select Device RAM",
                color = TextSecondary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ramOptions) { ram ->
                    val isSel = config.ramCategory == ram
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isSel) FirePrimary.copy(alpha = 0.25f) else DarkSurfaceVariant)
                            .border(
                                BorderStroke(1.dp, if (isSel) FirePrimary else Color(0x1AFFFFFF)),
                                RoundedCornerShape(10.dp)
                            )
                            .clickable { onSelectRam(ram) }
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = ram,
                            color = if (isSel) FireSecondary else TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }

        // Recommended DPI & Fire Button Card
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0x1AFFFFFF))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = if (isHindi) "अनुशंसित DPI" else "Recommended DPI", color = TextMuted, fontSize = 11.sp)
                    Text(text = "${config.recommendedDpi} DPI", color = NeonCyan, fontSize = 18.sp, fontWeight = FontWeight.Black)
                    Text(text = if (isHindi) "स्मूथ ड्रैग" else "Ultra Smooth Drag", color = TextSecondary, fontSize = 10.sp)
                }
            }

            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0x1AFFFFFF))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = if (isHindi) "फायर बटन साइज" else "Fire Button Size", color = TextMuted, fontSize = 11.sp)
                    Text(text = "${config.fireButtonSize}%", color = FireSecondary, fontSize = 18.sp, fontWeight = FontWeight.Black)
                    Text(text = if (isHindi) "परफेक्ट पोजिशन" else "Optimal Position", color = TextSecondary, fontSize = 10.sp)
                }
            }
        }

        // Sensitivity Sliders Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
            border = BorderStroke(1.dp, Color(0x22FFFFFF))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = if (isHindi) "सेंसिटिविटी सेटिंग्स (Sensitivity Values)" else "In-Game Sensitivity Values",
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                SensitivitySliderItem(
                    label = if (isHindi) "जनरल (General Look)" else "General Sensitivity",
                    value = config.general,
                    onValueChange = { onUpdateSlider("general", it) }
                )

                SensitivitySliderItem(
                    label = if (isHindi) "रेड डॉट (Red Dot)" else "Red Dot Sight",
                    value = config.redDot,
                    onValueChange = { onUpdateSlider("redDot", it) }
                )

                SensitivitySliderItem(
                    label = if (isHindi) "2X स्कोप (2X Scope)" else "2X Scope",
                    value = config.scope2x,
                    onValueChange = { onUpdateSlider("scope2x", it) }
                )

                SensitivitySliderItem(
                    label = if (isHindi) "4X स्कोप (4X Scope)" else "4X Scope",
                    value = config.scope4x,
                    onValueChange = { onUpdateSlider("scope4x", it) }
                )

                SensitivitySliderItem(
                    label = if (isHindi) "स्नाइपर स्कोप (AWM / Sniper)" else "Sniper Scope",
                    value = config.sniperScope,
                    onValueChange = { onUpdateSlider("sniperScope", it) }
                )

                SensitivitySliderItem(
                    label = if (isHindi) "फ्री लुक (Free Look)" else "Free Look Camera",
                    value = config.freeLook,
                    onValueChange = { onUpdateSlider("freeLook", it) }
                )
            }
        }

        // Custom Crosshair HUD Tool
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurfaceVariant),
            border = BorderStroke(1.dp, Color(0x22FFFFFF))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = if (isHindi) "कस्टम प्रो क्रॉसहेयर (Crosshair HUD Overlay)" else "Custom Pro Crosshair Tool",
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                // Live Crosshair Target Canvas
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(DarkBackground)
                        .border(BorderStroke(1.dp, Color(0x1AFFFFFF)), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    // Target canvas
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val center = Offset(size.width / 2f, size.height / 2f)
                        // Background concentric circles
                        drawCircle(
                            color = Color(0x15FFFFFF),
                            radius = 45.dp.toPx(),
                            center = center,
                            style = Stroke(width = 1.dp.toPx())
                        )
                        drawCircle(
                            color = Color(0x10FFFFFF),
                            radius = 25.dp.toPx(),
                            center = center,
                            style = Stroke(width = 1.dp.toPx())
                        )

                        // Render Selected Crosshair
                        val pxSize = crosshairSize.dp.toPx()
                        when (crosshairStyle) {
                            CrosshairStyle.DOT -> {
                                drawCircle(color = crosshairColor, radius = pxSize / 3f, center = center)
                            }
                            CrosshairStyle.CROSS -> {
                                val half = pxSize / 2f
                                drawLine(color = crosshairColor, start = Offset(center.x - half, center.y), end = Offset(center.x + half, center.y), strokeWidth = 3.dp.toPx())
                                drawLine(color = crosshairColor, start = Offset(center.x, center.y - half), end = Offset(center.x, center.y + half), strokeWidth = 3.dp.toPx())
                            }
                            CrosshairStyle.CIRCLE_DOT -> {
                                drawCircle(color = crosshairColor, radius = pxSize / 2f, center = center, style = Stroke(width = 2.dp.toPx()))
                                drawCircle(color = crosshairColor, radius = 3.dp.toPx(), center = center)
                            }
                            CrosshairStyle.DIAMOND -> {
                                val half = pxSize / 2f
                                drawLine(color = crosshairColor, start = Offset(center.x, center.y - half), end = Offset(center.x + half, center.y), strokeWidth = 2.5.dp.toPx())
                                drawLine(color = crosshairColor, start = Offset(center.x + half, center.y), end = Offset(center.x, center.y + half), strokeWidth = 2.5.dp.toPx())
                                drawLine(color = crosshairColor, start = Offset(center.x, center.y + half), end = Offset(center.x - half, center.y), strokeWidth = 2.5.dp.toPx())
                                drawLine(color = crosshairColor, start = Offset(center.x - half, center.y), end = Offset(center.x, center.y - half), strokeWidth = 2.5.dp.toPx())
                            }
                            CrosshairStyle.NEON_BURST -> {
                                val half = pxSize / 2f
                                drawCircle(color = crosshairColor.copy(alpha = 0.3f), radius = half * 1.2f, center = center)
                                drawCircle(color = crosshairColor, radius = half, center = center, style = Stroke(width = 2.dp.toPx()))
                                drawCircle(color = Color.White, radius = 2.5.dp.toPx(), center = center)
                            }
                        }
                    }

                    Text(
                        text = if (isHindi) "लाइव एम प्रीव्यू" else "Live Aim Target",
                        color = TextMuted,
                        fontSize = 10.sp,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(8.dp)
                    )
                }

                // Crosshair Styles
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(CrosshairStyle.entries) { style ->
                        val isSel = crosshairStyle == style
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSel) NeonCyan.copy(alpha = 0.2f) else DarkSurfaceElevated)
                                .border(BorderStroke(1.dp, if (isSel) NeonCyan else Color(0x1AFFFFFF)), RoundedCornerShape(8.dp))
                                .clickable { onSelectCrosshairStyle(style) }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = style.title,
                                color = if (isSel) NeonCyan else TextSecondary,
                                fontSize = 11.sp,
                                fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }

                // Color choices
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = if (isHindi) "रंग:" else "Color:", color = TextSecondary, fontSize = 12.sp)
                    crosshairColors.forEach { color ->
                        val isSel = crosshairColor == color
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(color)
                                .border(
                                    BorderStroke(if (isSel) 2.5.dp else 1.dp, if (isSel) Color.White else Color.Transparent),
                                    CircleShape
                                )
                                .clickable { onSelectCrosshairColor(color) },
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSel) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = if (color == Color.White) Color.Black else Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SensitivitySliderItem(
    label: String,
    value: Int,
    onValueChange: (Int) -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = label, color = TextSecondary, fontSize = 12.sp)
            Text(text = "$value", color = FireSecondary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
        Slider(
            value = value.toFloat(),
            onValueChange = { onValueChange(it.toInt()) },
            valueRange = 0f..100f,
            colors = SliderDefaults.colors(
                thumbColor = FirePrimary,
                activeTrackColor = FirePrimary,
                inactiveTrackColor = DarkSurfaceElevated
            )
        )
    }
}
