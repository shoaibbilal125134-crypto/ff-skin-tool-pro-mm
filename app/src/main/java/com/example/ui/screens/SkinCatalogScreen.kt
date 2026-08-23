package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.SkinCategory
import com.example.data.model.SkinItem
import com.example.data.model.SkinRarity
import com.example.ui.components.CategoryFilterRow
import com.example.ui.components.SkinCardItem
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.FirePrimary
import com.example.ui.theme.FireSecondary
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun SkinCatalogScreen(
    skins: List<SkinItem>,
    selectedCategory: SkinCategory,
    searchQuery: String,
    rarityFilter: SkinRarity?,
    isHindi: Boolean,
    favoriteIds: Set<String>,
    equippedSlots: Map<String, String>,
    onSelectCategory: (SkinCategory) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onSelectRarity: (SkinRarity?) -> Unit,
    onSelectSkin: (SkinItem) -> Unit,
    onToggleFavorite: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Filtered Skins
    val filteredSkins = skins.filter { skin ->
        val matchesCategory = if (selectedCategory == SkinCategory.ALL) true else skin.category == selectedCategory
        val matchesRarity = if (rarityFilter == null) true else skin.rarity == rarityFilter
        val matchesSearch = if (searchQuery.isBlank()) true else {
            val q = searchQuery.trim().lowercase()
            skin.nameEn.lowercase().contains(q) ||
                    skin.nameHi.lowercase().contains(q) ||
                    skin.descriptionEn.lowercase().contains(q) ||
                    skin.descriptionHi.lowercase().contains(q) ||
                    skin.tags.any { it.lowercase().contains(q) }
        }
        matchesCategory && matchesRarity && matchesSearch
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        // Search Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("skin_search_input"),
                placeholder = {
                    Text(
                        text = if (isHindi) "बंडल, गन या इमोट खोजें (उदा. साकुरा, क्रिमिनल)..." else "Search bundles, weapons, emotes...",
                        color = TextMuted,
                        fontSize = 13.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = FireSecondary
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = "Clear",
                                tint = TextSecondary
                            )
                        }
                    }
                },
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = FirePrimary,
                    unfocusedBorderColor = Color(0x22FFFFFF),
                    focusedContainerColor = DarkSurfaceVariant,
                    unfocusedContainerColor = DarkSurfaceVariant,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                ),
                singleLine = true
            )
        }

        // Category Filter Tabs
        CategoryFilterRow(
            categories = SkinCategory.entries,
            selectedCategory = selectedCategory,
            isHindi = isHindi,
            onSelectCategory = onSelectCategory,
            modifier = Modifier.padding(bottom = 6.dp)
        )

        // Rarity Filter Chips
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            item {
                val isAllSelected = rarityFilter == null
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isAllSelected) FireSecondary.copy(alpha = 0.2f) else DarkSurface)
                        .border(
                            BorderStroke(1.dp, if (isAllSelected) FireSecondary else Color(0x22FFFFFF)),
                            RoundedCornerShape(8.dp)
                        )
                        .clickable { onSelectRarity(null) }
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = if (isHindi) "सभी रेयरिटी" else "All Rarities",
                        color = if (isAllSelected) FireSecondary else TextSecondary,
                        fontSize = 11.sp,
                        fontWeight = if (isAllSelected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }

            items(SkinRarity.entries) { rarity ->
                val isSelected = rarityFilter == rarity
                val color = Color(rarity.colorHex)
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) color.copy(alpha = 0.25f) else DarkSurface)
                        .border(
                            BorderStroke(1.dp, if (isSelected) color else Color(0x1AFFFFFF)),
                            RoundedCornerShape(8.dp)
                        )
                        .clickable { onSelectRarity(if (isSelected) null else rarity) }
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = if (isHindi) rarity.labelHi else rarity.labelEn,
                        color = if (isSelected) color else TextSecondary,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }

        // Result Count
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isHindi) "${filteredSkins.size} स्किन बंडल उपलब्ध हैं" else "${filteredSkins.size} skins available",
                color = TextMuted,
                fontSize = 12.sp
            )
        }

        // Grid of Skins
        if (filteredSkins.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.SearchOff,
                        contentDescription = "Not found",
                        tint = TextMuted,
                        modifier = Modifier.size(56.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = if (isHindi) "कोई स्किन नहीं मिली" else "No skins matched your filter",
                        color = TextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isHindi) "कृपया सर्च कीवर्ड बदलें या फिल्टर्स हटाएं" else "Try clearing your search or filters",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            onSearchQueryChange("")
                            onSelectRarity(null)
                            onSelectCategory(SkinCategory.ALL)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = FirePrimary),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = if (isHindi) "सभी फिल्टर्स रीसेट करें" else "Reset All Filters",
                            color = DarkBackground,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredSkins, key = { it.id }) { skin ->
                    val isEquipped = equippedSlots.values.contains(skin.id)
                    val isFav = favoriteIds.contains(skin.id)
                    SkinCardItem(
                        skin = skin,
                        isHindi = isHindi,
                        isFavorite = isFav,
                        isEquipped = isEquipped,
                        onToggleFavorite = { onToggleFavorite(skin.id) },
                        onClick = { onSelectSkin(skin) }
                    )
                }
            }
        }
    }
}
