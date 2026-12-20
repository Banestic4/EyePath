package com.example.ui

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
import android.location.Location
import android.location.LocationManager
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.EyePathFeedbackEngine
import com.example.audio.HapticPattern
import com.example.data.AudioOutputMode
import com.example.data.CampusPlace
import com.example.data.EyePathPreferencesRepository
import com.example.data.EyePathSampleData
import com.example.data.HazardVariant
import com.example.data.HelperStatus
import com.example.data.PlaceCategory
import com.example.data.TextSizeOption
import com.example.data.VisionProfile
import com.example.data.VoiceLanguage
import com.example.data.WarningDistanceOption
import kotlin.math.roundToInt
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class EyePathUiState(
    val selectedLanguage: VoiceLanguage = VoiceLanguage.ENGLISH,
    val textSize: TextSizeOption = TextSizeOption.EXTRA_LARGE,
    val highContrastMode: Boolean = true,
    val voiceSpeed: Float = 0.95f,
    val visionProfile: VisionProfile = VisionProfile.TOTALLY_BLIND,
    val userName: String = "",
    val emergencyContact: String = "",
    val locationGranted: Boolean = false,
    val bluetoothGranted: Boolean = false,
    val microphoneGranted: Boolean = false,
    val notificationsGranted: Boolean = false,
    val isPairingSearching: Boolean = true,
    val isDevicePaired: Boolean = true,
    val deviceBatteryPercent: Int = 86,
    val isCalibratingSensors: Boolean = false,
    val calibrationStatusMessage: String = "Calibrated",
    val isFindingDevice: Boolean = false,
    val searchQuery: String = "",
    val selectedCategory: PlaceCategory = PlaceCategory.ALL,
    val offlineMapUpdatedLabel: String = "ABU Samaru (24 MB) · Hazard alerts work offline",
    val isVoiceSearching: Boolean = false,
    val activeDestination: CampusPlace = EyePathSampleData.places.first(),
    val remainingMeters: Int = 140,
    val remainingEtaMin: Int = 2,
    val isNavigationPaused: Boolean = false,
    val isSatelliteMap: Boolean = false,
    val userLatitude: Double = 11.1508,
    val userLongitude: Double = 7.6542,
    val gpsStatusLabel: String = "GPS ±3m · ABU Samaru",
    val mapRecenterTick: Int = 0,
    val activeHazard: HazardVariant = EyePathSampleData.hazards.first(),
    val helperOverlayEnabled: Boolean = true,
    val onDevicePrivacyActive: Boolean = true,
    val audioOutputMode: AudioOutputMode = AudioOutputMode.EARPHONE,
    val warningDistance: WarningDistanceOption = WarningDistanceOption.NEAR_2M,
    val vibrationStrength: Int = 3,
    val sosCountdownSeconds: Int? = null,
    val isSosSent: Boolean = false,
    val sosActionBanner: String? = null,
    val helperStatus: HelperStatus = HelperStatus.NAVIGATING,
    val helperCallBanner: String? = null,
    val feedbackDraft: String = "",
    val feedbackSubmittedBanner: String? = null,
) {
    val displayFirstName: String
        get() = userName.trim().split(" ").firstOrNull()?.takeIf { it.isNotBlank() } ?: "Sadiq"

    val displayFullName: String
        get() = userName.trim().takeIf { it.isNotBlank() } ?: "Sadiq Abdullahi"

    val filteredPlaces: List<CampusPlace>
        get() = EyePathSampleData.places.filter { place ->
            val categoryMatch = selectedCategory == PlaceCategory.ALL || place.category == selectedCategory
            val query = searchQuery.trim().lowercase()
            val queryMatch = query.isEmpty() ||
                place.fullName.lowercase().contains(query) ||
                place.shortTitle.lowercase().contains(query) ||
                place.tag.lowercase().contains(query)
            categoryMatch && queryMatch
        }
}

class EyePathViewModel(application: Application) : AndroidViewModel(application) {
    private val prefsRepo = EyePathPreferencesRepository(application)
    val feedbackEngine = EyePathFeedbackEngine(application)

    private val _uiState = MutableStateFlow(EyePathUiState())
    val uiState: StateFlow<EyePathUiState> = _uiState.asStateFlow()

    private var sosJob: Job? = null
    private var navWalkJob: Job? = null

    init {
        viewModelScope.launch {
            prefsRepo.settingsFlow.collect { stored ->
                _uiState.update { current ->
                    current.copy(
                        selectedLanguage = stored.language,
                        textSize = stored.textSize,
                        highContrastMode = stored.highContrastMode,
                        voiceSpeed = stored.voiceSpeed,
                        visionProfile = stored.visionProfile,
                        audioOutputMode = stored.audioOutput,
                        warningDistance = stored.warningDistance,
                        vibrationStrength = stored.vibrationStrength,
                        helperOverlayEnabled = stored.helperOverlayEnabled,
                        onDevicePrivacyActive = stored.privacyActive,
                    )
                }
            }
        }
    }

    fun speak(text: String, customRate: Float? = null, overrideLocaleTag: String? = null) {
        val state = _uiState.value
        feedbackEngine.speak(
            rawText = text,
            rate = customRate ?: state.voiceSpeed,
            audioOutputMode = state.audioOutputMode.label,
            localeTag = overrideLocaleTag ?: state.selectedLanguage.localeTag,
        )
    }

    fun vibrate(pattern: HapticPattern) {
        feedbackEngine.vibrate(pattern, _uiState.value.vibrationStrength)
    }

    fun selectLanguage(language: VoiceLanguage) {
        _uiState.update { it.copy(selectedLanguage = language) }
        viewModelScope.launch { prefsRepo.updateLanguage(language) }
        speak(language.speechSample, overrideLocaleTag = language.localeTag)
    }

    fun selectTextSize(option: TextSizeOption) {
        _uiState.update { it.copy(textSize = option) }
        viewModelScope.launch { prefsRepo.updateTextSize(option) }
        speak("Text size set to ${option.label}.")
    }

    fun toggleHighContrast(enabled: Boolean) {
        _uiState.update { it.copy(highContrastMode = enabled) }
        viewModelScope.launch { prefsRepo.updateHighContrast(enabled) }
        speak(if (enabled) "High contrast mode enabled." else "Standard contrast mode.")
    }

    fun updateVoiceSpeed(speed: Float) {
        val rounded = ((speed * 20f).roundToInt() / 20f).coerceIn(0.7f, 1.5f)
        _uiState.update { it.copy(voiceSpeed = rounded) }
        viewModelScope.launch { prefsRepo.updateVoiceSpeed(rounded) }
    }

    fun selectVisionProfile(profile: VisionProfile) {
        _uiState.update { it.copy(visionProfile = profile) }
        viewModelScope.launch { prefsRepo.updateVisionProfile(profile) }
        speak("${profile.title} selected.")
    }

    fun updateUserName(name: String) {
        _uiState.update { it.copy(userName = name) }
        viewModelScope.launch { prefsRepo.updateUserName(name) }
    }

    fun updateEmergencyContact(phone: String) {
        _uiState.update { it.copy(emergencyContact = phone) }
        viewModelScope.launch { prefsRepo.updateEmergencyContact(phone) }
    }

    fun grantBluetoothPermission() {
        _uiState.update { it.copy(bluetoothGranted = true) }
        vibrate(HapticPattern.CONFIRMATION)
        speak("Bluetooth permission allowed.")
    }

    fun grantMicrophonePermission() {
        _uiState.update { it.copy(microphoneGranted = true) }
        vibrate(HapticPattern.CONFIRMATION)
        speak("Microphone permission allowed.")
    }

    fun grantNotificationsPermission() {
        _uiState.update { it.copy(notificationsGranted = true) }
        vibrate(HapticPattern.CONFIRMATION)
        speak("Notifications allowed. Hazard alerts are active.")
    }

    fun connectWearableDevice() {
        _uiState.update { it.copy(isPairingSearching = false, isDevicePaired = true) }
        vibrate(HapticPattern.CONFIRMATION)
        speak("EyePath Clip connected successfully. Camera, laser and GPS synced.")
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectCategory(category: PlaceCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun applyVoiceSearchResult(spokenText: String) {
        val cleaned = spokenText.trim()
        _uiState.update { it.copy(isVoiceSearching = false, searchQuery = cleaned) }
        val matched = EyePathSampleData.places.firstOrNull {
            it.fullName.contains(cleaned, ignoreCase = true) ||
                it.shortTitle.contains(cleaned, ignoreCase = true)
        }
        if (matched != null) {
            speak("Found ${matched.fullName}, ${matched.distanceMeters} meters away.")
        } else if (cleaned.isNotBlank()) {
            speak("Searching campus places for $cleaned.")
        }
    }

    fun triggerVoiceSearchSimulation() {
        _uiState.update { it.copy(isVoiceSearching = true) }
        speak("Listening in US English. Say Lecture Hall or Library.")
        viewModelScope.launch {
            delay(1800)
            _uiState.update { it.copy(isVoiceSearching = false, searchQuery = "Lecture") }
        }
    }

    fun updateOfflineMap() {
        _uiState.update {
            it.copy(offlineMapUpdatedLabel = "ABU Samaru (24 MB) · Updated just now")
        }
        vibrate(HapticPattern.CONFIRMATION)
        speak("Offline campus map updated for A B U Samaru.")
    }

    fun toggleMapSatelliteMode() {
        val next = !_uiState.value.isSatelliteMap
        _uiState.update { it.copy(isSatelliteMap = next) }
        vibrate(HapticPattern.CONFIRMATION)
        speak(if (next) "Satellite imagery view enabled." else "Street map view enabled.")
    }

    @SuppressLint("MissingPermission")
    fun recenterWithDeviceGps(permissionGranted: Boolean) {
        val app = getApplication<Application>()
        var foundLocation: Location? = null
        if (permissionGranted) {
            val lm = app.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
            val providers = listOf(LocationManager.GPS_PROVIDER, LocationManager.NETWORK_PROVIDER, LocationManager.PASSIVE_PROVIDER)
            for (provider in providers) {
                val loc = runCatching { lm?.getLastKnownLocation(provider) }.getOrNull()
                if (loc != null) {
                    foundLocation = loc
                    break
                }
            }
        }
        val lat = foundLocation?.latitude ?: _uiState.value.userLatitude
        val lng = foundLocation?.longitude ?: _uiState.value.userLongitude
        val statusText = if (foundLocation != null) {
            "GPS Live (${String.format("%.4f", lat)}, ${String.format("%.4f", lng)})"
        } else if (permissionGranted) {
            "GPS ±3m · ABU Samaru"
        } else {
            "GPS Campus Anchor · ABU Samaru"
        }
        _uiState.update { state ->
            state.copy(
                locationGranted = permissionGranted,
                userLatitude = lat,
                userLongitude = lng,
                gpsStatusLabel = statusText,
                mapRecenterTick = state.mapRecenterTick + 1,
            )
        }
        vibrate(HapticPattern.CONFIRMATION)
        speak(
            if (foundLocation != null) {
                "Map centered on your live G P S location."
            } else {
                "Map centered on your position at Ahmadu Bello University Samaru Campus."
            },
        )
    }

    fun startNavigationTo(place: CampusPlace) {
        _uiState.update {
            it.copy(
                activeDestination = place,
                remainingMeters = place.distanceMeters,
                remainingEtaMin = place.walkMinutes,
                isNavigationPaused = false,
                helperStatus = HelperStatus.NAVIGATING,
                mapRecenterTick = it.mapRecenterTick + 1,
            )
        }
        startWalkSimulation()
        speak("Starting navigation to ${place.fullName}. ${place.nextTurnInstruction}.")
    }

    fun toggleNavigationPause() {
        val paused = !_uiState.value.isNavigationPaused
        _uiState.update { it.copy(isNavigationPaused = paused) }
        if (paused) {
            navWalkJob?.cancel()
            speak("Navigation paused.")
        } else {
            startWalkSimulation()
            speak("Navigation resumed. ${_uiState.value.activeDestination.nextTurnInstruction}.")
        }
    }

    fun stopNavigation() {
        navWalkJob?.cancel()
        _uiState.update { it.copy(isNavigationPaused = false, helperStatus = HelperStatus.SAFE) }
        speak("Navigation ended.")
    }

    private fun startWalkSimulation() {
        navWalkJob?.cancel()
        navWalkJob = viewModelScope.launch {
            while (true) {
                delay(4500)
                _uiState.update { state ->
                    if (state.isNavigationPaused || state.remainingMeters <= 10) state
                    else {
                        val nextMeters = (state.remainingMeters - 5).coerceAtLeast(10)
                        val eta = ((nextMeters / 70f).toInt() + 1).coerceAtLeast(1)
                        state.copy(remainingMeters = nextMeters, remainingEtaMin = eta)
                    }
                }
            }
        }
    }

    fun selectHazardVariant(variant: HazardVariant) {
        _uiState.update {
            it.copy(activeHazard = variant, helperStatus = HelperStatus.HAZARD_ALERT)
        }
        vibrate(variant.hapticPattern)
        speak(variant.spokenWarning)
    }

    fun acknowledgeHazardSafe() {
        _uiState.update { it.copy(helperStatus = HelperStatus.NAVIGATING) }
        vibrate(HapticPattern.CONFIRMATION)
        speak("Resuming safe navigation.")
    }

    fun toggleHelperOverlay() {
        val next = !_uiState.value.helperOverlayEnabled
        _uiState.update { it.copy(helperOverlayEnabled = next) }
        viewModelScope.launch { prefsRepo.updateHelperOverlay(next) }
        speak(if (next) "Helper visual overlay on." else "Helper visual overlay off.")
    }

    fun toggleOnDevicePrivacy(enabled: Boolean) {
        _uiState.update { it.copy(onDevicePrivacyActive = enabled) }
        viewModelScope.launch { prefsRepo.updatePrivacyActive(enabled) }
        speak(if (enabled) "On-device privacy active." else "Temporary diagnostic preview enabled.")
    }

    fun selectAudioOutput(mode: AudioOutputMode) {
        _uiState.update { it.copy(audioOutputMode = mode) }
        viewModelScope.launch { prefsRepo.updateAudioOutput(mode) }
        if (mode == AudioOutputMode.VIBRATION_ONLY) {
            vibrate(HapticPattern.TWO_SHORT_PULSES)
        } else {
            speak("Audio output set to ${mode.label}.")
        }
    }

    fun selectWarningDistance(distance: WarningDistanceOption) {
        _uiState.update { it.copy(warningDistance = distance) }
        viewModelScope.launch { prefsRepo.updateWarningDistance(distance) }
        speak("Warning distance set to ${distance.label}.")
    }

    fun updateVibrationStrength(strength: Int) {
        val clamped = strength.coerceIn(1, 3)
        _uiState.update { it.copy(vibrationStrength = clamped) }
        viewModelScope.launch { prefsRepo.updateVibrationStrength(clamped) }
        feedbackEngine.vibrate(HapticPattern.ONE_GENTLE_PULSE, clamped)
    }

    fun calibrateSensors() {
        if (_uiState.value.isCalibratingSensors) return
        _uiState.update {
            it.copy(isCalibratingSensors = true, calibrationStatusMessage = "Calibrating...")
        }
        speak("Calibrating depth and laser sensors. Hold device steady for 3 seconds.")
        viewModelScope.launch {
            delay(2500)
            _uiState.update {
                it.copy(isCalibratingSensors = false, calibrationStatusMessage = "Calibrated · 100%")
            }
            vibrate(HapticPattern.CONFIRMATION)
            speak("Sensors calibrated successfully.")
        }
    }

    fun findMyDevice() {
        _uiState.update { it.copy(isFindingDevice = true) }
        vibrate(HapticPattern.URGENT_THREE_PULSES)
        speak("Ringing your EyePath Clip with sound and LED flash.")
        viewModelScope.launch {
            delay(2500)
            _uiState.update { it.copy(isFindingDevice = false) }
        }
    }

    fun triggerSosCountdownOrImmediate() {
        if (_uiState.value.isSosSent) {
            vibrate(HapticPattern.URGENT_THREE_PULSES)
            speak("S O S already active! Live G P S location shared with your helper and family.")
            return
        }
        if (sosJob?.isActive == true) return
        sosJob = viewModelScope.launch {
            for (sec in listOf(3, 2, 1)) {
                _uiState.update { it.copy(sosCountdownSeconds = sec) }
                vibrate(HapticPattern.ONE_GENTLE_PULSE)
                delay(750)
            }
            _uiState.update {
                it.copy(
                    sosCountdownSeconds = null,
                    isSosSent = true,
                    helperStatus = HelperStatus.SOS,
                    sosActionBanner = "Emergency alert sent to Amina Bello and family.",
                )
            }
            vibrate(HapticPattern.URGENT_THREE_PULSES)
            speak("S O S Sent! Live G P S location shared with your helper and family.")
        }
    }

    fun callHelperFromSos() {
        _uiState.update { it.copy(sosActionBanner = "Calling helper Amina Bello...") }
        speak("Calling your helper, Amina Bello.")
    }

    fun callFamilyFromSos() {
        val contact = _uiState.value.emergencyContact.ifBlank { "emergency contact" }
        _uiState.update { it.copy(sosActionBanner = "Calling family contact ($contact)...") }
        speak("Calling your family emergency contact.")
    }

    fun cancelSos() {
        sosJob?.cancel()
        _uiState.update {
            it.copy(
                sosCountdownSeconds = null,
                isSosSent = false,
                sosActionBanner = null,
                helperStatus = HelperStatus.SAFE,
            )
        }
        speak("S O S canceled.")
    }

    fun selectHelperStatus(status: HelperStatus) {
        _uiState.update { it.copy(helperStatus = status) }
        speak("Status updated to ${status.label}.")
    }

    fun callUserFromHelper() {
        val name = _uiState.value.displayFullName
        _uiState.update { it.copy(helperCallBanner = "Calling $name via EyePath audio...") }
        speak("Calling $name now.")
    }

    fun updateFeedbackDraft(text: String) {
        _uiState.update { it.copy(feedbackDraft = text, feedbackSubmittedBanner = null) }
    }

    fun submitFeedback() {
        val draft = _uiState.value.feedbackDraft.trim()
        _uiState.update {
            it.copy(
                feedbackDraft = "",
                feedbackSubmittedBanner = if (draft.isNotEmpty()) {
                    "Feedback recorded: \"$draft\""
                } else {
                    "Thank you! Campus feedback recorded."
                },
            )
        }
        vibrate(HapticPattern.CONFIRMATION)
        speak("Thank you. Your campus feedback has been recorded.")
    }

    override fun onCleared() {
        super.onCleared()
        sosJob?.cancel()
        navWalkJob?.cancel()
        feedbackEngine.shutdown()
    }
}
