package com.example.ui.viewmodel

import android.app.Application
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.CrosshairStyle
import com.example.data.model.EquippedLoadout
import com.example.data.model.GameEdition
import com.example.data.model.GameRegion
import com.example.data.model.PlayerProfile
import com.example.data.model.SensitivityConfig
import com.example.data.model.SkinCategory
import com.example.data.model.SkinItem
import com.example.data.model.SkinRarity
import com.example.data.repository.SkinRepository
import com.example.ui.theme.FirePrimary
import com.example.ui.theme.NeonCyan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class UiState(
    val isHindi: Boolean = true,
    val selectedCategory: SkinCategory = SkinCategory.ALL,
    val searchQuery: String = "",
    val rarityFilter: SkinRarity? = null,
    val selectedSkinForDetail: SkinItem? = null,
    val isInjecting: Boolean = false,
    val injectionProgress: Float = 0f,
    val injectionStatusStep: String = "",
    val showSuccessInjectionDialog: Boolean = false,
    val lastInjectedSkin: SkinItem? = null,
    val isConnectingFf: Boolean = false,
    val currentPingMs: Long = 28L,
    val userMessage: String? = null,
    val sensitivityConfig: SensitivityConfig = SensitivityConfig(),
    val crosshairStyle: CrosshairStyle = CrosshairStyle.CIRCLE_DOT,
    val crosshairColor: Color = NeonCyan,
    val crosshairSize: Float = 28f
)

class SkinToolViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SkinRepository

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        val db = AppDatabase.getInstance(application)
        repository = SkinRepository(db.skinDao())
        
        // Initialize with default equipped outfit if database is empty
        viewModelScope.launch {
            repository.equipSkinToSlot("BUNDLE", "sakura_bundle")
            repository.equipSkinToSlot("MAIN_WEAPON", "ak47_blue_flame")
            repository.equipSkinToSlot("SECONDARY_WEAPON", "mp40_cobra")
            repository.equipSkinToSlot("GLOO_WALL", "deaths_eye_gloo")
            repository.equipSkinToSlot("EMOTE", "emote_lol")
            
            // Initial server ping test
            refreshServerPing(GameRegion.INDIA)
        }
    }

    val allSkins: List<SkinItem> = repository.allSkins

    val favoriteIds: StateFlow<Set<String>> = repository.getFavoriteIds()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val equippedSlots: StateFlow<Map<String, String>> = repository.getEquippedSlotsMap()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val playerProfile: StateFlow<PlayerProfile> = repository.getSavedPlayerProfile()
        .combine(MutableStateFlow(PlayerProfile())) { saved, defaultProfile ->
            saved ?: defaultProfile
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), PlayerProfile())

    fun toggleLanguage() {
        _uiState.value = _uiState.value.copy(isHindi = !_uiState.value.isHindi)
    }

    fun setCategory(category: SkinCategory) {
        _uiState.value = _uiState.value.copy(selectedCategory = category)
    }

    fun setSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }

    fun setRarityFilter(rarity: SkinRarity?) {
        _uiState.value = _uiState.value.copy(rarityFilter = rarity)
    }

    fun openSkinDetail(skin: SkinItem) {
        _uiState.value = _uiState.value.copy(selectedSkinForDetail = skin)
    }

    fun closeSkinDetail() {
        _uiState.value = _uiState.value.copy(selectedSkinForDetail = null)
    }

    fun toggleFavorite(skinId: String) {
        viewModelScope.launch {
            val isFav = favoriteIds.value.contains(skinId)
            repository.toggleFavorite(skinId, isFav)
            val msg = if (_uiState.value.isHindi) {
                if (isFav) "पसंदीदा से हटाया गया" else "पसंदीदा में जोड़ा गया ❤️"
            } else {
                if (isFav) "Removed from favorites" else "Added to favorites ❤️"
            }
            _uiState.value = _uiState.value.copy(userMessage = msg)
        }
    }

    fun equipSkin(skin: SkinItem) {
        viewModelScope.launch {
            val slotName = when (skin.category) {
                SkinCategory.RARE_BUNDLES, SkinCategory.OLD_BUNDLES, SkinCategory.NEW_BUNDLES, SkinCategory.ALL -> "BUNDLE"
                SkinCategory.WEAPONS -> if (skin.id.contains("mp40") || skin.id.contains("m1014") || skin.id.contains("m1887")) "SECONDARY_WEAPON" else "MAIN_WEAPON"
                SkinCategory.GLOO_WALLS -> "GLOO_WALL"
                SkinCategory.EMOTES -> "EMOTE"
            }

            // Start safe simulation injector sequence
            _uiState.value = _uiState.value.copy(
                isInjecting = true,
                injectionProgress = 0.1f,
                injectionStatusStep = if (_uiState.value.isHindi) "टेक्सचर पैकेज लोड हो रहा है..." else "Loading 3D Texture Mesh...",
                lastInjectedSkin = skin
            )

            delay(350)
            _uiState.value = _uiState.value.copy(
                injectionProgress = 0.45f,
                injectionStatusStep = if (_uiState.value.isHindi) "गेम वॉल्ट के साथ सिंक हो रहा है..." else "Syncing with Game Vault..."
            )

            delay(400)
            _uiState.value = _uiState.value.copy(
                injectionProgress = 0.85f,
                injectionStatusStep = if (_uiState.value.isHindi) "एंटी-बैन सेफ मोड सक्रिय किया जा रहा है..." else "Applying Safe-HUD Overlay..."
            )

            delay(350)
            repository.equipSkinToSlot(slotName, skin.id)

            _uiState.value = _uiState.value.copy(
                isInjecting = false,
                injectionProgress = 1.0f,
                injectionStatusStep = if (_uiState.value.isHindi) "सफलतापूर्वक सक्रिय किया गया!" else "Successfully Applied!",
                showSuccessInjectionDialog = true
            )
        }
    }

    fun dismissSuccessDialog() {
        _uiState.value = _uiState.value.copy(showSuccessInjectionDialog = false)
    }

    fun unequipSlot(slotName: String) {
        viewModelScope.launch {
            repository.unequipSlot(slotName)
            val msg = if (_uiState.value.isHindi) "स्किन अन-इक्विप की गई" else "Skin unequipped"
            _uiState.value = _uiState.value.copy(userMessage = msg)
        }
    }

    fun resetAllEquipped() {
        viewModelScope.launch {
            repository.unequipAllSlots()
            val msg = if (_uiState.value.isHindi) "सभी स्किन डिफॉल्ट पर रीसेट की गईं" else "All skins reset to default"
            _uiState.value = _uiState.value.copy(userMessage = msg)
        }
    }

    fun updatePlayerProfile(uid: String, ign: String, region: GameRegion, edition: GameEdition) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isConnectingFf = true)
            val ping = repository.testServerPing(region)
            delay(500)

            val updated = PlayerProfile(
                uid = uid.ifBlank { "2849174021" },
                ign = ign.ifBlank { "⚡FF_PRO_PLAYER⚡" },
                region = region,
                gameEdition = edition,
                level = (60..85).random(),
                rank = listOf("Grandmaster", "Heroic ⭐⭐⭐⭐", "Master", "Heroic ⭐⭐").random(),
                likes = (9000..28000).random(),
                isConnected = true
            )
            repository.savePlayerProfile(updated, ping)
            _uiState.value = _uiState.value.copy(
                isConnectingFf = false,
                currentPingMs = ping,
                userMessage = if (_uiState.value.isHindi) "Free Fire अकाउंट सफलतापूर्वक कनेक्ट हुआ! 🎮" else "Free Fire account connected successfully! 🎮"
            )
        }
    }

    fun refreshServerPing(region: GameRegion) {
        viewModelScope.launch {
            val ping = repository.testServerPing(region)
            _uiState.value = _uiState.value.copy(currentPingMs = ping)
        }
    }

    fun setSensitivityRam(ram: String) {
        val newConfig = when (ram) {
            "2GB - 3GB RAM" -> SensitivityConfig(
                deviceName = "Low End Device",
                ramCategory = ram,
                general = 100,
                redDot = 98,
                scope2x = 95,
                scope4x = 90,
                sniperScope = 60,
                freeLook = 80,
                recommendedDpi = 390,
                fireButtonSize = 52
            )
            "4GB RAM" -> SensitivityConfig(
                deviceName = "Mid Range Device",
                ramCategory = ram,
                general = 98,
                redDot = 94,
                scope2x = 90,
                scope4x = 86,
                sniperScope = 64,
                freeLook = 75,
                recommendedDpi = 420,
                fireButtonSize = 48
            )
            "6GB - 8GB RAM" -> SensitivityConfig(
                deviceName = "High Performance Gaming",
                ramCategory = ram,
                general = 95,
                redDot = 90,
                scope2x = 85,
                scope4x = 82,
                sniperScope = 65,
                freeLook = 70,
                recommendedDpi = 460,
                fireButtonSize = 44
            )
            "12GB+ / ROG Phone" -> SensitivityConfig(
                deviceName = "Ultra Flagship / Pro E-Sports",
                ramCategory = ram,
                general = 92,
                redDot = 86,
                scope2x = 82,
                scope4x = 78,
                sniperScope = 60,
                freeLook = 65,
                recommendedDpi = 520,
                fireButtonSize = 40
            )
            else -> SensitivityConfig()
        }
        _uiState.value = _uiState.value.copy(sensitivityConfig = newConfig)
    }

    fun updateSensitivitySlider(field: String, value: Int) {
        val current = _uiState.value.sensitivityConfig
        val updated = when (field) {
            "general" -> current.copy(general = value)
            "redDot" -> current.copy(redDot = value)
            "scope2x" -> current.copy(scope2x = value)
            "scope4x" -> current.copy(scope4x = value)
            "sniperScope" -> current.copy(sniperScope = value)
            "freeLook" -> current.copy(freeLook = value)
            else -> current
        }
        _uiState.value = _uiState.value.copy(sensitivityConfig = updated)
    }

    fun setCrosshairStyle(style: CrosshairStyle) {
        _uiState.value = _uiState.value.copy(crosshairStyle = style)
    }

    fun setCrosshairColor(color: Color) {
        _uiState.value = _uiState.value.copy(crosshairColor = color)
    }

    fun setCrosshairSize(size: Float) {
        _uiState.value = _uiState.value.copy(crosshairSize = size)
    }

    fun clearUserMessage() {
        _uiState.value = _uiState.value.copy(userMessage = null)
    }
}
