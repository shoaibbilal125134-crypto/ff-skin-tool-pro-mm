package com.example

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.ViewModule
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.SkinCategory
import com.example.ui.components.InjectionProgressModal
import com.example.ui.screens.ConnectScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LoadoutScreen
import com.example.ui.screens.SensitivityScreen
import com.example.ui.screens.SkinCatalogScreen
import com.example.ui.screens.SkinDetailBottomSheet
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.FirePrimary
import com.example.ui.theme.FireSecondary
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.SkinToolViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val viewModel: SkinToolViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppContent(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppContent(viewModel: SkinToolViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val favoriteIds by viewModel.favoriteIds.collectAsStateWithLifecycle()
    val equippedSlots by viewModel.equippedSlots.collectAsStateWithLifecycle()
    val playerProfile by viewModel.playerProfile.collectAsStateWithLifecycle()

    var currentTab by remember { mutableIntStateOf(0) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    // Show toast / snackbar on user message
    LaunchedEffect(uiState.userMessage) {
        uiState.userMessage?.let { msg ->
            scope.launch {
                snackbarHostState.showSnackbar(msg)
            }
            viewModel.clearUserMessage()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DarkBackground,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(FirePrimary.copy(alpha = 0.2f))
                                .border(BorderStroke(1.dp, FirePrimary), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = "Logo",
                                tint = FireSecondary,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Text(
                            text = if (uiState.isHindi) "FF स्किन टूल" else "FF Skin Tool",
                            color = TextPrimary,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black
                        )
                    }
                },
                actions = {
                    // Language Switcher
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(DarkSurfaceVariant)
                            .border(BorderStroke(1.dp, Color(0x22FFFFFF)), RoundedCornerShape(8.dp))
                            .clickable { viewModel.toggleLanguage() }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                            .testTag("lang_toggle_btn"),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = "Language",
                                tint = NeonCyan,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (uiState.isHindi) "English" else "हिंदी",
                                color = NeonCyan,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkSurface,
                    titleContentColor = TextPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = DarkSurface,
                modifier = Modifier
                    .navigationBarsPadding()
                    .testTag("main_bottom_nav")
            ) {
                // Tab 0: Home
                NavigationBarItem(
                    selected = currentTab == 0,
                    onClick = { currentTab = 0 },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    },
                    label = {
                        Text(
                            text = if (uiState.isHindi) "होम" else "Home",
                            fontSize = 11.sp,
                            fontWeight = if (currentTab == 0) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = FireSecondary,
                        selectedTextColor = FireSecondary,
                        unselectedIconColor = TextMuted,
                        unselectedTextColor = TextMuted,
                        indicatorColor = FirePrimary.copy(alpha = 0.2f)
                    ),
                    modifier = Modifier.testTag("nav_tab_home")
                )

                // Tab 1: Catalog / Bundles
                NavigationBarItem(
                    selected = currentTab == 1,
                    onClick = { currentTab = 1 },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.ViewModule,
                            contentDescription = "Bundles"
                        )
                    },
                    label = {
                        Text(
                            text = if (uiState.isHindi) "बंडल" else "Bundles",
                            fontSize = 11.sp,
                            fontWeight = if (currentTab == 1) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = FireSecondary,
                        selectedTextColor = FireSecondary,
                        unselectedIconColor = TextMuted,
                        unselectedTextColor = TextMuted,
                        indicatorColor = FirePrimary.copy(alpha = 0.2f)
                    ),
                    modifier = Modifier.testTag("nav_tab_bundles")
                )

                // Tab 2: Free Fire Connect
                NavigationBarItem(
                    selected = currentTab == 2,
                    onClick = { currentTab = 2 },
                    icon = {
                        BadgedBox(
                            badge = {
                                if (playerProfile.isConnected) {
                                    Badge(containerColor = SuccessGreen)
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Link,
                                contentDescription = "Connect"
                            )
                        }
                    },
                    label = {
                        Text(
                            text = if (uiState.isHindi) "कनेक्ट" else "Connect",
                            fontSize = 11.sp,
                            fontWeight = if (currentTab == 2) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = FireSecondary,
                        selectedTextColor = FireSecondary,
                        unselectedIconColor = TextMuted,
                        unselectedTextColor = TextMuted,
                        indicatorColor = FirePrimary.copy(alpha = 0.2f)
                    ),
                    modifier = Modifier.testTag("nav_tab_connect")
                )

                // Tab 3: Active Loadout Vault
                NavigationBarItem(
                    selected = currentTab == 3,
                    onClick = { currentTab = 3 },
                    icon = {
                        BadgedBox(
                            badge = {
                                if (equippedSlots.isNotEmpty()) {
                                    Badge(
                                        containerColor = FirePrimary,
                                        contentColor = DarkBackground
                                    ) {
                                        Text(text = "${equippedSlots.size}")
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.FlashOn,
                                contentDescription = "Loadout"
                            )
                        }
                    },
                    label = {
                        Text(
                            text = if (uiState.isHindi) "वॉल्ट" else "Vault",
                            fontSize = 11.sp,
                            fontWeight = if (currentTab == 3) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = FireSecondary,
                        selectedTextColor = FireSecondary,
                        unselectedIconColor = TextMuted,
                        unselectedTextColor = TextMuted,
                        indicatorColor = FirePrimary.copy(alpha = 0.2f)
                    ),
                    modifier = Modifier.testTag("nav_tab_loadout")
                )

                // Tab 4: Sensitivity / Pro Tools
                NavigationBarItem(
                    selected = currentTab == 4,
                    onClick = { currentTab = 4 },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = "Pro Tools"
                        )
                    },
                    label = {
                        Text(
                            text = if (uiState.isHindi) "टूल्स" else "Tools",
                            fontSize = 11.sp,
                            fontWeight = if (currentTab == 4) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = FireSecondary,
                        selectedTextColor = FireSecondary,
                        unselectedIconColor = TextMuted,
                        unselectedTextColor = TextMuted,
                        indicatorColor = FirePrimary.copy(alpha = 0.2f)
                    ),
                    modifier = Modifier.testTag("nav_tab_tools")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                0 -> HomeScreen(
                    skins = viewModel.allSkins,
                    playerProfile = playerProfile,
                    pingMs = uiState.currentPingMs,
                    isHindi = uiState.isHindi,
                    favoriteIds = favoriteIds,
                    equippedSlots = equippedSlots,
                    onSelectSkin = { viewModel.openSkinDetail(it) },
                    onToggleFavorite = { viewModel.toggleFavorite(it) },
                    onNavigateToCategory = { cat ->
                        viewModel.setCategory(cat)
                        currentTab = 1
                    },
                    onNavigateToConnect = { currentTab = 2 },
                    onNavigateToLoadout = { currentTab = 3 },
                    onNavigateToSensitivity = { currentTab = 4 }
                )

                1 -> SkinCatalogScreen(
                    skins = viewModel.allSkins,
                    selectedCategory = uiState.selectedCategory,
                    searchQuery = uiState.searchQuery,
                    rarityFilter = uiState.rarityFilter,
                    isHindi = uiState.isHindi,
                    favoriteIds = favoriteIds,
                    equippedSlots = equippedSlots,
                    onSelectCategory = { viewModel.setCategory(it) },
                    onSearchQueryChange = { viewModel.setSearchQuery(it) },
                    onSelectRarity = { viewModel.setRarityFilter(it) },
                    onSelectSkin = { viewModel.openSkinDetail(it) },
                    onToggleFavorite = { viewModel.toggleFavorite(it) }
                )

                2 -> ConnectScreen(
                    profile = playerProfile,
                    isConnecting = uiState.isConnectingFf,
                    pingMs = uiState.currentPingMs,
                    isHindi = uiState.isHindi,
                    onConnect = { uid, ign, reg, edition ->
                        viewModel.updatePlayerProfile(uid, ign, reg, edition)
                    },
                    onRefreshPing = { reg ->
                        viewModel.refreshServerPing(reg)
                    }
                )

                3 -> LoadoutScreen(
                    allSkins = viewModel.allSkins,
                    equippedSlots = equippedSlots,
                    isHindi = uiState.isHindi,
                    onSelectSkinToInspect = { viewModel.openSkinDetail(it) },
                    onUnequipSlot = { viewModel.unequipSlot(it) },
                    onResetAll = { viewModel.resetAllEquipped() },
                    onNavigateToCatalogForSlot = { cat ->
                        viewModel.setCategory(cat)
                        currentTab = 1
                    },
                    onApplyBatchSkins = {
                        val firstSkin = viewModel.allSkins.firstOrNull()
                        if (firstSkin != null) {
                            viewModel.equipSkin(firstSkin)
                        }
                    }
                )

                4 -> SensitivityScreen(
                    config = uiState.sensitivityConfig,
                    crosshairStyle = uiState.crosshairStyle,
                    crosshairColor = uiState.crosshairColor,
                    crosshairSize = uiState.crosshairSize,
                    isHindi = uiState.isHindi,
                    onSelectRam = { viewModel.setSensitivityRam(it) },
                    onUpdateSlider = { field, valInt ->
                        viewModel.updateSensitivitySlider(field, valInt)
                    },
                    onSelectCrosshairStyle = { viewModel.setCrosshairStyle(it) },
                    onSelectCrosshairColor = { viewModel.setCrosshairColor(it) },
                    onUpdateCrosshairSize = { viewModel.setCrosshairSize(it) },
                    onCopyConfig = {
                        val msg = if (uiState.isHindi) "सेंसिटिविटी सेटिंग्स कॉपी हो गईं! 📋" else "Sensitivity config copied! 📋"
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                    }
                )
            }

            // Skin Detail Inspect Bottom Sheet
            uiState.selectedSkinForDetail?.let { skin ->
                val isFav = favoriteIds.contains(skin.id)
                val isEquipped = equippedSlots.values.contains(skin.id)
                SkinDetailBottomSheet(
                    skin = skin,
                    isHindi = uiState.isHindi,
                    isFavorite = isFav,
                    isEquipped = isEquipped,
                    onDismiss = { viewModel.closeSkinDetail() },
                    onEquip = { viewModel.equipSkin(it) },
                    onToggleFavorite = { viewModel.toggleFavorite(it) }
                )
            }

            // Live Injection Progress Modal
            if (uiState.isInjecting) {
                InjectionProgressModal(
                    progress = uiState.injectionProgress,
                    statusStep = uiState.injectionStatusStep,
                    isHindi = uiState.isHindi,
                    skinItem = uiState.lastInjectedSkin,
                    onDismiss = { /* lock modal while injecting */ }
                )
            }
        }
    }
}
