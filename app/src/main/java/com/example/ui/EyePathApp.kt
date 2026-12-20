package com.example.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.audio.HapticPattern
import com.example.data.EyePathSampleData
import com.example.ui.components.BottomNavTab
import com.example.ui.screens.ActiveNavigationDarkScreen
import com.example.ui.screens.ActiveNavigationScreen
import com.example.ui.screens.DeviceManagementScreen
import com.example.ui.screens.HazardAlertScreen
import com.example.ui.screens.HelperFamilyViewScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.LandingScreen
import com.example.ui.screens.LanguageAccessibilityScreen
import com.example.ui.screens.LiveAIVisionScreen
import com.example.ui.screens.PairDeviceScreen
import com.example.ui.screens.PlacesSearchScreen
import com.example.ui.screens.ProfilePermissionsScreen
import com.example.ui.screens.SettingsAboutScreen
import com.example.ui.screens.SosEmergencyScreen
import com.example.ui.screens.VoiceLanguageSettingsScreen
import com.example.ui.theme.EyePathTheme

object EyePathRoutes {
    const val LANDING = "landing"
    const val LANGUAGE = "language"
    const val PROFILE = "profile"
    const val PAIR_DEVICE = "pair_device"
    const val HOME = "home_dashboard"
    const val PLACES = "places_search"
    const val ACTIVE_NAV = "active_navigation"
    const val ACTIVE_NAV_DARK = "active_navigation_dark"
    const val HAZARD_ALERT = "hazard_alert"
    const val LIVE_VISION = "live_ai_vision"
    const val VOICE_SETTINGS = "voice_language_settings"
    const val DEVICE_MANAGEMENT = "device_management"
    const val SOS = "sos_emergency"
    const val HELPER_VIEW = "helper_family_view"
    const val SETTINGS = "settings_about"
}

@Composable
fun EyePathApp(
    viewModel: EyePathViewModel = viewModel(),
    navController: NavHostController = rememberNavController(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val navigateTab: (BottomNavTab) -> Unit = { tab ->
        val route = when (tab) {
            BottomNavTab.HOME -> EyePathRoutes.HOME
            BottomNavTab.MAP -> EyePathRoutes.ACTIVE_NAV
            BottomNavTab.VISION -> EyePathRoutes.LIVE_VISION
            BottomNavTab.PLACES -> EyePathRoutes.PLACES
            BottomNavTab.SETTINGS -> EyePathRoutes.SETTINGS
        }
        navController.navigate(route) {
            popUpTo(EyePathRoutes.HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    EyePathTheme(
        textScale = uiState.textSize.scale,
        highContrast = uiState.highContrastMode,
    ) {
        NavHost(
            navController = navController,
            startDestination = EyePathRoutes.LANDING,
        ) {
            // 1. Landing / Welcome
            composable(EyePathRoutes.LANDING) {
                LandingScreen(
                    onReadScreen = {
                        viewModel.speak(
                            "Welcome to EyePath. Limited access should not mean limited opportunity. Wear the device, keep your phone in your pocket, and let the app be your eyes.",
                        )
                    },
                    onLanguageQuickPick = { navController.navigate(EyePathRoutes.LANGUAGE) },
                    onGetStarted = { navController.navigate(EyePathRoutes.LANGUAGE) },
                    onPairDevice = { navController.navigate(EyePathRoutes.PAIR_DEVICE) },
                    onContinueHelper = { navController.navigate(EyePathRoutes.HELPER_VIEW) },
                )
            }

            // 2. Language & Accessibility
            composable(EyePathRoutes.LANGUAGE) {
                LanguageAccessibilityScreen(
                    uiState = uiState,
                    onBack = { navController.popBackStack() },
                    onReadScreen = {
                        viewModel.speak("Choose your language, text size, contrast, and voice speed. English US is selected by default.")
                    },
                    onSelectLanguage = { viewModel.selectLanguage(it) },
                    onListenSample = { viewModel.speak(it) },
                    onSelectTextSize = { viewModel.selectTextSize(it) },
                    onToggleHighContrast = { viewModel.toggleHighContrast(it) },
                    onVoiceSpeedChange = { viewModel.updateVoiceSpeed(it) },
                    onPreviewVoiceSpeed = {
                        viewModel.speak("EyePath voice speed is set to ${String.format("%.2f", uiState.voiceSpeed)} times.")
                    },
                    onContinue = { navController.navigate(EyePathRoutes.PROFILE) },
                )
            }

            // 3. Profile & Permissions
            composable(EyePathRoutes.PROFILE) {
                ProfilePermissionsScreen(
                    uiState = uiState,
                    onBack = { navController.popBackStack() },
                    onReadScreen = {
                        viewModel.speak("Select your vision profile, optional name, emergency contact, and allow permissions.")
                    },
                    onSelectProfile = { viewModel.selectVisionProfile(it) },
                    onNameChange = { viewModel.updateUserName(it) },
                    onEmergencyContactChange = { viewModel.updateEmergencyContact(it) },
                    onAllowBluetooth = { viewModel.grantBluetoothPermission() },
                    onAllowMicrophone = { viewModel.grantMicrophonePermission() },
                    onAllowNotifications = { viewModel.grantNotificationsPermission() },
                    onContinue = { navController.navigate(EyePathRoutes.PAIR_DEVICE) },
                )
            }

            // 4. Pair EyePath Device
            composable(EyePathRoutes.PAIR_DEVICE) {
                PairDeviceScreen(
                    uiState = uiState,
                    onReadScreen = {
                        viewModel.speak("EyePath Clip found. Battery ${uiState.deviceBatteryPercent} percent, GPS ready. Tap Connect to pair.")
                    },
                    onConnectDevice = { viewModel.connectWearableDevice() },
                    onGoHome = {
                        navController.navigate(EyePathRoutes.HOME) {
                            popUpTo(EyePathRoutes.LANDING) { inclusive = false }
                            launchSingleTop = true
                        }
                    },
                )
            }

            // 5. Home Dashboard
            composable(EyePathRoutes.HOME) {
                HomeDashboardScreen(
                    uiState = uiState,
                    onReadScreen = {
                        viewModel.speak(
                            "Good morning ${uiState.displayFirstName}. EyePath device is connected, battery ${uiState.deviceBatteryPercent} percent, GPS accuracy 3 meters, Meta SAM and Meta DINO are ready.",
                        )
                    },
                    onDeviceCardClick = { navController.navigate(EyePathRoutes.DEVICE_MANAGEMENT) },
                    onStartNavigation = { navController.navigate(EyePathRoutes.PLACES) },
                    onLiveAiVision = { navigateTab(BottomNavTab.VISION) },
                    onVoiceSettings = { navController.navigate(EyePathRoutes.VOICE_SETTINGS) },
                    onQuickDestination = { place ->
                        viewModel.startNavigationTo(place)
                        navigateTab(BottomNavTab.MAP)
                    },
                    onRepeatRecentRoute = {
                        val engineering = EyePathSampleData.places.first { it.id == "engineering" }
                        viewModel.startNavigationTo(engineering)
                        navigateTab(BottomNavTab.MAP)
                    },
                    onSelectBottomTab = navigateTab,
                    onSosClick = { navController.navigate(EyePathRoutes.SOS) },
                )
            }

            // 6. Places & Destination Search
            composable(EyePathRoutes.PLACES) {
                PlacesSearchScreen(
                    uiState = uiState,
                    onReadScreen = {
                        viewModel.speak("Places and destination search. Tap Voice Search or select a campus building to navigate.")
                    },
                    onVoiceSearch = { viewModel.triggerVoiceSearchSimulation() },
                    onVoiceSearchResult = { spoken -> viewModel.applyVoiceSearchResult(spoken) },
                    onSearchQueryChange = { viewModel.updateSearchQuery(it) },
                    onSelectCategory = { viewModel.selectCategory(it) },
                    onUpdateOfflineMap = { viewModel.updateOfflineMap() },
                    onNavigateToPlace = { place ->
                        viewModel.startNavigationTo(place)
                        navigateTab(BottomNavTab.MAP)
                    },
                    onSelectBottomTab = navigateTab,
                    onSosClick = { navController.navigate(EyePathRoutes.SOS) },
                )
            }

            // 7. Active GPS Map Navigation
            composable(EyePathRoutes.ACTIVE_NAV) {
                ActiveNavigationScreen(
                    uiState = uiState,
                    onSwitchHighContrastDark = { navController.navigate(EyePathRoutes.ACTIVE_NAV_DARK) },
                    onReadScreen = {
                        val d = uiState.activeDestination
                        viewModel.speak("${d.nextTurnInstruction} toward ${d.fullName}. ${uiState.remainingMeters} meters remaining, ${uiState.remainingEtaMin} minutes.")
                    },
                    onRepeatInstruction = {
                        val d = uiState.activeDestination
                        viewModel.speak("${d.nextTurnInstruction} toward ${d.fullName}.")
                    },
                    onTogglePause = { viewModel.toggleNavigationPause() },
                    onEndNavigation = {
                        viewModel.stopNavigation()
                        navigateTab(BottomNavTab.HOME)
                    },
                    onToggleSatellite = { viewModel.toggleMapSatelliteMode() },
                    onGpsRecenter = { granted -> viewModel.recenterWithDeviceGps(granted) },
                    onSelectDestination = { place -> viewModel.startNavigationTo(place) },
                    onOpenDestinationSearch = { navigateTab(BottomNavTab.PLACES) },
                    onPreviewHazardAlert = {
                        viewModel.vibrate(uiState.activeHazard.hapticPattern)
                        viewModel.speak(uiState.activeHazard.spokenWarning)
                        navController.navigate(EyePathRoutes.HAZARD_ALERT)
                    },
                    onSelectBottomTab = navigateTab,
                    onSosClick = { navController.navigate(EyePathRoutes.SOS) },
                )
            }

            // 8. Active Navigation (High Contrast Dark)
            composable(EyePathRoutes.ACTIVE_NAV_DARK) {
                ActiveNavigationDarkScreen(
                    uiState = uiState,
                    onSwitchStandardMode = { navController.popBackStack() },
                    onReadScreen = {
                        val d = uiState.activeDestination
                        viewModel.speak("High contrast mode. ${d.nextTurnInstruction} toward ${d.fullName}.")
                    },
                    onRepeatInstruction = {
                        val d = uiState.activeDestination
                        viewModel.speak("${d.nextTurnInstruction} toward ${d.fullName}.")
                    },
                    onTogglePause = { viewModel.toggleNavigationPause() },
                    onEndNavigation = {
                        viewModel.stopNavigation()
                        navigateTab(BottomNavTab.HOME)
                    },
                    onToggleSatellite = { viewModel.toggleMapSatelliteMode() },
                    onGpsRecenter = { granted -> viewModel.recenterWithDeviceGps(granted) },
                    onSelectBottomTab = navigateTab,
                    onSosClick = { navController.navigate(EyePathRoutes.SOS) },
                )
            }

            // 9. Hazard Alert State
            composable(EyePathRoutes.HAZARD_ALERT) {
                HazardAlertScreen(
                    uiState = uiState,
                    onReadScreen = {
                        viewModel.vibrate(uiState.activeHazard.hapticPattern)
                        viewModel.speak(uiState.activeHazard.spokenWarning)
                    },
                    onRepeatWarning = {
                        viewModel.vibrate(uiState.activeHazard.hapticPattern)
                        viewModel.speak(uiState.activeHazard.spokenWarning)
                    },
                    onSafeResume = {
                        viewModel.acknowledgeHazardSafe()
                        navController.popBackStack()
                    },
                    onSelectVariant = { viewModel.selectHazardVariant(it) },
                )
            }

            // 10. Live AI Vision
            composable(EyePathRoutes.LIVE_VISION) {
                LiveAIVisionScreen(
                    uiState = uiState,
                    onSpeakScene = {
                        viewModel.speak(
                            "Live AI Vision. Meta SAM and Meta DINO detected a hole 1.8 meters ahead on the left, steps 3.4 meters ahead, and a person 5.2 meters ahead.",
                        )
                    },
                    onToggleOverlay = { viewModel.toggleHelperOverlay() },
                    onTogglePrivacy = { viewModel.toggleOnDevicePrivacy(it) },
                    onSelectBottomTab = navigateTab,
                    onSosClick = { navController.navigate(EyePathRoutes.SOS) },
                )
            }

            // 11. Voice & Language Settings
            composable(EyePathRoutes.VOICE_SETTINGS) {
                VoiceLanguageSettingsScreen(
                    uiState = uiState,
                    onBack = { navController.popBackStack() },
                    onReadScreen = {
                        viewModel.speak("Voice and language settings. Choose earphone or loudspeaker output, warning distance, and test your US English voice.")
                    },
                    onSelectAudioOutput = { viewModel.selectAudioOutput(it) },
                    onSelectWarningDistance = { viewModel.selectWarningDistance(it) },
                    onVoiceSpeedChange = { viewModel.updateVoiceSpeed(it) },
                    onVibrationStrengthChange = { viewModel.updateVibrationStrength(it) },
                    onSpeakTranslation = { lang ->
                        viewModel.speak(lang.speechSample, overrideLocaleTag = lang.localeTag)
                    },
                    onTestVoice = {
                        viewModel.vibrate(HapticPattern.TWO_SHORT_PULSES)
                        viewModel.speak(
                            text = EyePathSampleData.TEST_VOICE_MESSAGE,
                            overrideLocaleTag = "en-US",
                        )
                    },
                    onSelectBottomTab = navigateTab,
                    onSosClick = { navController.navigate(EyePathRoutes.SOS) },
                )
            }

            // 12. Device Management
            composable(EyePathRoutes.DEVICE_MANAGEMENT) {
                DeviceManagementScreen(
                    uiState = uiState,
                    onBack = { navController.popBackStack() },
                    onReadScreen = {
                        viewModel.speak(
                            "EyePath wearable device connected. Battery ${uiState.deviceBatteryPercent} percent. Dimensions 80 by 50 by 15 millimeters. Camera, sensor, laser, GPS, and Bluetooth are healthy.",
                        )
                    },
                    onCalibrateSensors = { viewModel.calibrateSensors() },
                    onFindMyDevice = { viewModel.findMyDevice() },
                    onSelectBottomTab = navigateTab,
                    onSosClick = { navController.navigate(EyePathRoutes.SOS) },
                )
            }

            // 13. SOS Emergency
            composable(EyePathRoutes.SOS) {
                SosEmergencyScreen(
                    uiState = uiState,
                    onBack = { navController.popBackStack() },
                    onReadScreen = {
                        viewModel.speak("SOS Emergency screen. Press and hold the red SOS button for 3 seconds to alert your helper and family with your live GPS location.")
                    },
                    onTriggerSos = { viewModel.triggerSosCountdownOrImmediate() },
                    onCallHelper = { viewModel.callHelperFromSos() },
                    onCallFamily = { viewModel.callFamilyFromSos() },
                    onShareLiveGps = { navController.navigate(EyePathRoutes.HELPER_VIEW) },
                    onCancelSos = {
                        viewModel.cancelSos()
                        navigateTab(BottomNavTab.HOME)
                    },
                )
            }

            // 14. Helper & Family View
            composable(EyePathRoutes.HELPER_VIEW) {
                HelperFamilyViewScreen(
                    uiState = uiState,
                    onBack = { navController.popBackStack() },
                    onReadScreen = {
                        viewModel.speak(
                            "Helper view for ${uiState.displayFullName}. Status is ${uiState.helperStatus.label}. Device battery ${uiState.deviceBatteryPercent} percent, GPS accuracy 3 meters.",
                        )
                    },
                    onSelectStatus = { viewModel.selectHelperStatus(it) },
                    onToggleSatellite = { viewModel.toggleMapSatelliteMode() },
                    onGpsRecenter = { granted -> viewModel.recenterWithDeviceGps(granted) },
                    onCallUser = { viewModel.callUserFromHelper() },
                )
            }

            // 15. Settings & About EyePath
            composable(EyePathRoutes.SETTINGS) {
                SettingsAboutScreen(
                    uiState = uiState,
                    onReadScreen = {
                        viewModel.speak("Settings, offline maps, privacy controls, pilot feedback, and About EyePath.")
                    },
                    onOpenVoiceSettings = { navController.navigate(EyePathRoutes.VOICE_SETTINGS) },
                    onOpenDeviceManagement = { navController.navigate(EyePathRoutes.DEVICE_MANAGEMENT) },
                    onOpenEmergencyContacts = { navController.navigate(EyePathRoutes.HELPER_VIEW) },
                    onFeedbackDraftChange = { viewModel.updateFeedbackDraft(it) },
                    onSendFeedback = { viewModel.submitFeedback() },
                    onSelectBottomTab = navigateTab,
                    onSosClick = { navController.navigate(EyePathRoutes.SOS) },
                )
            }
        }
    }
}
