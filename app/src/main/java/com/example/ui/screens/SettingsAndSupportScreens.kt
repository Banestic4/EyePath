package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BatteryAlert
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.BluetoothConnected
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.Flare
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Sensors
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Speaker
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.AudioOutputMode
import com.example.data.EyePathDrawables
import com.example.data.HelperStatus
import com.example.data.VoiceLanguage
import com.example.data.WarningDistanceOption
import com.example.ui.EyePathUiState
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.BottomNavTab
import com.example.ui.components.EyePathBackIconButton
import com.example.ui.components.EyePathBackPillButton
import com.example.ui.components.EyePathBottomNavigationWithSos
import com.example.ui.components.EyePathFusionLogo
import com.example.ui.components.EyePathInteractiveMap
import com.example.ui.components.EyePathProfileAvatar
import com.example.ui.components.EyePathReadButton
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.CautionContainer
import com.example.ui.theme.DangerContainer
import com.example.ui.theme.DarkOnSurface
import com.example.ui.theme.DarkOnSurfaceVariant
import com.example.ui.theme.DarkOutline
import com.example.ui.theme.DarkOutlineVariant
import com.example.ui.theme.DarkSecondary
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.DarkSurfaceContainer
import com.example.ui.theme.LightOnPrimaryContainer
import com.example.ui.theme.LightPrimary
import com.example.ui.theme.LightPrimaryContainer
import com.example.ui.theme.LightSurfaceCard
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.OnCautionContainer
import com.example.ui.theme.OnDangerContainer
import com.example.ui.theme.OnSuccessContainer
import com.example.ui.theme.OnSunflowerGold
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SunflowerGold

// Screen 11: Voice & Language Settings
@Composable
fun VoiceLanguageSettingsScreen(
    uiState: EyePathUiState,
    onBack: () -> Unit,
    onReadScreen: () -> Unit,
    onSelectAudioOutput: (AudioOutputMode) -> Unit,
    onSelectWarningDistance: (WarningDistanceOption) -> Unit,
    onVoiceSpeedChange: (Float) -> Unit,
    onVibrationStrengthChange: (Int) -> Unit,
    onSpeakTranslation: (VoiceLanguage) -> Unit,
    onTestVoice: () -> Unit,
    onSelectBottomTab: (BottomNavTab) -> Unit,
    onSosClick: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        AtmosphericBackground()

        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                EyePathBottomNavigationWithSos(
                    selectedTab = BottomNavTab.SETTINGS,
                    onSelectTab = onSelectBottomTab,
                    onSosClick = onSosClick,
                )
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Surface(
                    color = DarkSurfaceCard.copy(alpha = 0.92f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .windowInsetsPadding(WindowInsets.statusBars)
                                .padding(horizontal = 20.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                EyePathBackIconButton(
                                    contentDescription = "Back to Settings",
                                    onClick = onBack,
                                )
                                Text(
                                    text = "Voice & Language",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = DarkOnSurface,
                                )
                            }
                            EyePathReadButton(label = "Read", onClick = onReadScreen)
                        }
                        HorizontalDivider(color = DarkOutlineVariant, thickness = 1.dp)
                    }
                }

                Column(
                    modifier = Modifier
                        .widthIn(max = 600.dp)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                ) {
                    // Audio Output 2x2 Grid
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Audio Output",
                            style = MaterialTheme.typography.titleLarge,
                            color = DarkOnSurface,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            AudioOutputTile(
                                icon = Icons.Rounded.Headphones,
                                label = AudioOutputMode.EARPHONE.label,
                                selected = uiState.audioOutputMode == AudioOutputMode.EARPHONE,
                                onClick = { onSelectAudioOutput(AudioOutputMode.EARPHONE) },
                                modifier = Modifier.weight(1f).testTag("audio_output_earphone"),
                            )
                            AudioOutputTile(
                                icon = Icons.Rounded.Speaker,
                                label = AudioOutputMode.LOUDSPEAKER.label,
                                selected = uiState.audioOutputMode == AudioOutputMode.LOUDSPEAKER,
                                onClick = { onSelectAudioOutput(AudioOutputMode.LOUDSPEAKER) },
                                modifier = Modifier.weight(1f).testTag("audio_output_loudspeaker"),
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            AudioOutputTile(
                                icon = Icons.Rounded.RecordVoiceOver,
                                label = AudioOutputMode.SHORT_VOICE_VIBE.label,
                                selected = uiState.audioOutputMode == AudioOutputMode.SHORT_VOICE_VIBE,
                                onClick = { onSelectAudioOutput(AudioOutputMode.SHORT_VOICE_VIBE) },
                                modifier = Modifier.weight(1f).testTag("audio_output_short_vibe"),
                            )
                            AudioOutputTile(
                                icon = Icons.Rounded.Vibration,
                                label = AudioOutputMode.VIBRATION_ONLY.label,
                                selected = uiState.audioOutputMode == AudioOutputMode.VIBRATION_ONLY,
                                onClick = { onSelectAudioOutput(AudioOutputMode.VIBRATION_ONLY) },
                                modifier = Modifier.weight(1f).testTag("audio_output_vibration_only"),
                            )
                        }
                    }

                    // Warning Distance & Speed & Vibration Card
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, DarkOutlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = "Warning Distance",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DarkOnSurface,
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    WarningDistanceOption.entries.forEach { option ->
                                        val selected = uiState.warningDistance == option
                                        Button(
                                            onClick = { onSelectWarningDistance(option) },
                                            shape = CircleShape,
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = if (selected) SunflowerGold else DarkSurfaceContainer,
                                                contentColor = if (selected) OnSunflowerGold else DarkOnSurface,
                                            ),
                                            border = if (selected) null else BorderStroke(1.dp, DarkOutline),
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(56.dp)
                                                .testTag("warning_distance_${option.meters}m"),
                                        ) {
                                            Text(
                                                text = option.label,
                                                style = MaterialTheme.typography.labelMedium,
                                                textAlign = TextAlign.Center,
                                                maxLines = 1,
                                            )
                                        }
                                    }
                                }
                            }

                            // Voice Speed
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(
                                        text = "Voice Speed",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = DarkOnSurface,
                                    )
                                    Text(
                                        text = "${String.format(java.util.Locale.US, "%.2f", uiState.voiceSpeed)}x",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SunflowerGold,
                                    )
                                }
                                Slider(
                                    value = uiState.voiceSpeed,
                                    onValueChange = onVoiceSpeedChange,
                                    valueRange = 0.7f..1.5f,
                                    steps = 7,
                                    colors = SliderDefaults.colors(
                                        thumbColor = SunflowerGold,
                                        activeTrackColor = SunflowerGold,
                                        inactiveTrackColor = DarkSurfaceContainer,
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("settings_voice_speed_slider"),
                                )
                            }

                            // Vibration Strength
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                val strengthText = when (uiState.vibrationStrength) {
                                    1 -> "Light"
                                    2 -> "Medium"
                                    else -> "Strong"
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(
                                        text = "Vibration Strength",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = DarkOnSurface,
                                    )
                                    Text(
                                        text = strengthText,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SunflowerGold,
                                    )
                                }
                                Slider(
                                    value = uiState.vibrationStrength.toFloat(),
                                    onValueChange = { onVibrationStrengthChange(it.toInt().coerceIn(1, 3)) },
                                    valueRange = 1f..3f,
                                    steps = 1,
                                    colors = SliderDefaults.colors(
                                        thumbColor = SunflowerGold,
                                        activeTrackColor = SunflowerGold,
                                        inactiveTrackColor = DarkSurfaceContainer,
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("vibration_strength_slider"),
                                )
                            }
                        }
                    }

                    // Multilingual Sample Translations
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, DarkOutlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = "Sample Hazard Translations",
                                style = MaterialTheme.typography.titleLarge,
                                color = DarkOnSurface,
                            )
                            VoiceLanguage.entries.forEach { lang ->
                                val labelName = if (lang == VoiceLanguage.PIDGIN) "Pidgin" else lang.displayName
                                Text(
                                    text = buildAnnotatedString {
                                        withStyle(SpanStyle(color = DarkOnSurface, fontWeight = FontWeight.Bold)) {
                                            append("$labelName: ")
                                        }
                                        append(lang.sampleHazardText.removeSurrounding("\""))
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DarkOnSurfaceVariant,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { onSpeakTranslation(lang) }
                                        .padding(vertical = 8.dp, horizontal = 4.dp),
                                )
                            }
                        }
                    }

                    // Voice Commands Card
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceContainer,
                        border = BorderStroke(1.dp, DarkOutline),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = "Voice Commands (Hands-Free)",
                                style = MaterialTheme.typography.labelLarge,
                                color = SunflowerGold,
                            )
                            Text(
                                text = "\"Where am I?\" · \"Take me to Library\" · \"Repeat instruction\" · \"Stop navigation\" · \"Call helper\" · \"SOS\"",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DarkOnSurface,
                            )
                        }
                    }

                    // Large Test Voice Button
                    Button(
                        onClick = onTestVoice,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LightSurfaceCard,
                            contentColor = MidnightNavy,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)
                            .testTag("test_voice_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Campaign,
                            contentDescription = null,
                            modifier = Modifier.size(28.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Test Voice", style = MaterialTheme.typography.headlineMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun AudioOutputTile(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = if (selected) SunflowerGold else DarkSurfaceCard.copy(alpha = 0.92f),
        border = if (selected) null else BorderStroke(1.dp, DarkOutlineVariant),
        modifier = modifier.height(72.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) OnSunflowerGold else SunflowerGold,
                modifier = Modifier.size(24.dp),
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = if (selected) OnSunflowerGold else DarkOnSurface,
                textAlign = TextAlign.Center,
                maxLines = 1,
            )
        }
    }
}

// Screen 12: Device Management
@Composable
fun DeviceManagementScreen(
    uiState: EyePathUiState,
    onBack: () -> Unit,
    onReadScreen: () -> Unit,
    onCalibrateSensors: () -> Unit,
    onFindMyDevice: () -> Unit,
    onSelectBottomTab: (BottomNavTab) -> Unit,
    onSosClick: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        AtmosphericBackground()

        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                EyePathBottomNavigationWithSos(
                    selectedTab = BottomNavTab.SETTINGS,
                    onSelectTab = onSelectBottomTab,
                    onSosClick = onSosClick,
                )
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Surface(
                    color = DarkSurfaceCard.copy(alpha = 0.92f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .windowInsetsPadding(WindowInsets.statusBars)
                                .padding(horizontal = 20.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                EyePathBackIconButton(
                                    contentDescription = "Back to Home",
                                    onClick = onBack,
                                )
                                Text(
                                    text = "EyePath Device",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = DarkOnSurface,
                                )
                            }
                            EyePathReadButton(label = "Read", onClick = onReadScreen)
                        }
                        HorizontalDivider(color = DarkOutlineVariant, thickness = 1.dp)
                    }
                }

                Column(
                    modifier = Modifier
                        .widthIn(max = 600.dp)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    // Large Slim Device Image + Dimensions
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, DarkOutlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Image(
                                painter = painterResource(id = EyePathDrawables.DEVICE_VIEWS),
                                contentDescription = "Slim EyePath wearable hardware showing front camera, sensor, laser, 15mm side with USB-C, LED and power button, and back clip",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(176.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(LightSurfaceCard),
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "EyePath Clip #EP-402",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = DarkOnSurface,
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = DarkSurfaceContainer,
                                    border = BorderStroke(1.dp, SunflowerGold),
                                ) {
                                    Text(
                                        text = "80 × 50 × 15 mm",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SunflowerGold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    )
                                }
                            }
                            Text(
                                text = if (uiState.isFindingDevice) {
                                    "Firmware v2.4.1 · LED Status: Flashing Gold & Ringing!"
                                } else {
                                    "Firmware v2.4.1 · LED Status: Solid Blue (Active)"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (uiState.isFindingDevice) SunflowerGold else DarkOnSurfaceVariant,
                            )
                        }
                    }

                    // Hardware Health 2x3 Grid
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            HardwareHealthCard(
                                icon = Icons.Rounded.BatteryChargingFull,
                                title = "Battery ${uiState.deviceBatteryPercent}%",
                                subtitle = "~11 hrs remaining",
                                subtitleColor = DarkOnSurfaceVariant,
                                modifier = Modifier.weight(1f),
                            )
                            HardwareHealthCard(
                                icon = Icons.Rounded.BluetoothConnected,
                                title = "Bluetooth 5.3",
                                subtitle = "Connected",
                                subtitleColor = DarkSecondary,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            HardwareHealthCard(
                                icon = Icons.Rounded.GpsFixed,
                                title = "Device GPS",
                                subtitle = "±3m Locked",
                                subtitleColor = DarkSecondary,
                                modifier = Modifier.weight(1f),
                            )
                            HardwareHealthCard(
                                icon = Icons.Rounded.PhotoCamera,
                                title = "Camera",
                                subtitle = "Healthy · Clean",
                                subtitleColor = DarkSecondary,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            HardwareHealthCard(
                                icon = Icons.Rounded.Sensors,
                                title = "Depth Sensor",
                                subtitle = uiState.calibrationStatusMessage,
                                subtitleColor = if (uiState.isCalibratingSensors) SunflowerGold else DarkSecondary,
                                modifier = Modifier.weight(1f),
                            )
                            HardwareHealthCard(
                                icon = Icons.Rounded.Flare,
                                title = "Laser Range",
                                subtitle = "0.2m – 8m OK",
                                subtitleColor = DarkSecondary,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }

                    // Low-Battery Alert Rule Banner
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = CautionContainer,
                        border = BorderStroke(2.dp, CautionAmber),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.BatteryAlert,
                                contentDescription = null,
                                tint = OnCautionContainer,
                                modifier = Modifier.size(26.dp),
                            )
                            Text(
                                text = buildAnnotatedString {
                                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                                        append("Low-Battery Alert Rule: ")
                                    }
                                    append("Speaks & vibrates at 20% and 10% via USB Type-C reminder.")
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = OnCautionContainer,
                            )
                        }
                    }

                    // Actions
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = onCalibrateSensors,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LightSurfaceCard,
                                contentColor = MidnightNavy,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .testTag("calibrate_sensors_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Tune,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (uiState.isCalibratingSensors) "Calibrating..." else "Calibrate Sensors",
                                style = MaterialTheme.typography.labelLarge,
                            )
                        }

                        Button(
                            onClick = onFindMyDevice,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SunflowerGold,
                                contentColor = OnSunflowerGold,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .testTag("find_my_device_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.NotificationsActive,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (uiState.isFindingDevice) "Ringing Clip..." else "Find My Device",
                                style = MaterialTheme.typography.labelLarge,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HardwareHealthCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    subtitleColor: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = DarkSurfaceCard.copy(alpha = 0.92f),
        border = BorderStroke(1.dp, DarkOutlineVariant),
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = SunflowerGold,
                modifier = Modifier.size(26.dp),
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = DarkOnSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = subtitleColor,
            )
        }
    }
}

// Screen 14: Helper & Family View
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HelperFamilyViewScreen(
    uiState: EyePathUiState,
    onBack: () -> Unit,
    onReadScreen: () -> Unit,
    onSelectStatus: (HelperStatus) -> Unit,
    onToggleSatellite: () -> Unit,
    onGpsRecenter: (Boolean) -> Unit,
    onCallUser: () -> Unit,
) {
    val context = LocalContext.current
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
    ) { grants ->
        val granted = grants[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            grants[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        onGpsRecenter(granted)
    }
    Box(modifier = Modifier.fillMaxSize()) {
        AtmosphericBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    EyePathBackPillButton(onClick = onBack)
                    Text(
                        text = "Helper View",
                        style = MaterialTheme.typography.headlineMedium,
                        color = DarkOnSurface,
                    )
                    EyePathReadButton(label = "Read", onClick = onReadScreen)
                }

                // User Status Banner + Interactive State Chips
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DarkSurfaceCard.copy(alpha = 0.92f),
                    border = BorderStroke(2.dp, SunflowerGold),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                EyePathProfileAvatar(
                                    initials = uiState.displayFullName
                                        .split(" ")
                                        .mapNotNull { it.firstOrNull()?.uppercaseChar() }
                                        .joinToString("")
                                        .ifBlank { "SA" },
                                    visionProfile = uiState.visionProfile,
                                    modifier = Modifier.size(48.dp),
                                )
                                Text(
                                    text = uiState.displayFullName,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = DarkOnSurface,
                                )
                            }
                            Surface(
                                shape = CircleShape,
                                color = DarkSurfaceContainer,
                                border = BorderStroke(1.dp, SunflowerGold),
                            ) {
                                Text(
                                    text = uiState.helperStatus.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SunflowerGold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                )
                            }
                        }

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            HelperStatus.entries.forEach { status ->
                                val active = status == uiState.helperStatus
                                val (bg, fg, border) = when (status) {
                                    HelperStatus.SAFE -> Triple(SuccessContainer, OnSuccessContainer, SuccessGreen)
                                    HelperStatus.NAVIGATING -> Triple(LightPrimaryContainer, LightOnPrimaryContainer, LightPrimary)
                                    HelperStatus.HAZARD_ALERT -> Triple(CautionContainer, OnCautionContainer, CautionAmber)
                                    HelperStatus.SOS -> Triple(DangerContainer, OnDangerContainer, Color(0xFFC81E1E))
                                }
                                Surface(
                                    onClick = { onSelectStatus(status) },
                                    shape = CircleShape,
                                    color = bg,
                                    border = BorderStroke(if (active) 2.dp else 1.dp, border),
                                    modifier = Modifier.testTag("helper_status_${status.name.lowercase()}"),
                                ) {
                                    Text(
                                        text = status.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = fg,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    )
                                }
                            }
                        }
                    }
                }

                // Live Location Map
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DarkSurfaceCard.copy(alpha = 0.92f),
                    border = BorderStroke(2.dp, DarkOutlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column {
                        EyePathInteractiveMap(
                            userLat = uiState.userLatitude,
                            userLng = uiState.userLongitude,
                            destLat = uiState.activeDestination.latitude,
                            destLng = uiState.activeDestination.longitude,
                            destName = uiState.activeDestination.fullName,
                            isSatellite = uiState.isSatelliteMap,
                            highContrastDarkMode = false,
                            recenterTick = uiState.mapRecenterTick,
                            onToggleSatellite = onToggleSatellite,
                            onGpsRecenter = {
                                val hasFine = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.ACCESS_FINE_LOCATION,
                                ) == PackageManager.PERMISSION_GRANTED
                                val hasCoarse = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.ACCESS_COARSE_LOCATION,
                                ) == PackageManager.PERMISSION_GRANTED
                                if (hasFine || hasCoarse) {
                                    onGpsRecenter(true)
                                } else {
                                    locationPermissionLauncher.launch(
                                        arrayOf(
                                            Manifest.permission.ACCESS_FINE_LOCATION,
                                            Manifest.permission.ACCESS_COARSE_LOCATION,
                                        ),
                                    )
                                }
                            },
                            mapHeight = 224.dp,
                            badgeText = "Helper Live · ABU Samaru",
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Battery ${uiState.deviceBatteryPercent}% · ${uiState.gpsStatusLabel}",
                                style = MaterialTheme.typography.labelMedium,
                                color = DarkOnSurface,
                            )
                            Text(
                                text = "Live 5s ago",
                                style = MaterialTheme.typography.labelSmall,
                                color = DarkSecondary,
                            )
                        }
                    }
                }

                // Last Hazard Detected
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = CautionContainer,
                    border = BorderStroke(2.dp, CautionAmber),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Warning,
                            contentDescription = null,
                            tint = OnCautionContainer,
                            modifier = Modifier.size(28.dp),
                        )
                        Column {
                            Text(
                                text = "Last Hazard Cleared (2 min ago)",
                                style = MaterialTheme.typography.labelMedium,
                                color = OnCautionContainer,
                            )
                            Text(
                                text = "Hole ahead, 1.8m — moved right safely.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = OnCautionContainer,
                            )
                        }
                    }
                }

                // Consent & Privacy Note
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DarkSurfaceContainer,
                    border = BorderStroke(1.dp, DarkOutline),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.VerifiedUser,
                            contentDescription = null,
                            tint = SunflowerGold,
                            modifier = Modifier.size(24.dp),
                        )
                        Text(
                            text = "Location is shared only with ${uiState.displayFirstName}'s explicit permission and can be paused anytime.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DarkOnSurface,
                        )
                    }
                }

                AnimatedVisibility(visible = uiState.helperCallBanner != null) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = SuccessContainer,
                        border = BorderStroke(1.dp, SuccessGreen),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = uiState.helperCallBanner.orEmpty(),
                            style = MaterialTheme.typography.labelMedium,
                            color = OnSuccessContainer,
                            modifier = Modifier.padding(14.dp),
                        )
                    }
                }

                // Call User Button
                Button(
                    onClick = onCallUser,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LightSurfaceCard,
                        contentColor = MidnightNavy,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .testTag("helper_call_user_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Call,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Call User", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

// Screen 15: Settings & About EyePath
@Composable
fun SettingsAboutScreen(
    uiState: EyePathUiState,
    onReadScreen: () -> Unit,
    onOpenVoiceSettings: () -> Unit,
    onOpenDeviceManagement: () -> Unit,
    onOpenEmergencyContacts: () -> Unit,
    onFeedbackDraftChange: (String) -> Unit,
    onSendFeedback: () -> Unit,
    onSelectBottomTab: (BottomNavTab) -> Unit,
    onSosClick: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        AtmosphericBackground()

        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                EyePathBottomNavigationWithSos(
                    selectedTab = BottomNavTab.SETTINGS,
                    onSelectTab = onSelectBottomTab,
                    onSosClick = onSosClick,
                )
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Surface(
                    color = DarkSurfaceCard.copy(alpha = 0.92f),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .windowInsetsPadding(WindowInsets.statusBars)
                                .padding(horizontal = 20.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                EyePathFusionLogo(size = 36.dp, showRays = false)
                                Text(
                                    text = "Settings & About",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = DarkOnSurface,
                                )
                            }
                            EyePathReadButton(label = "Read", onClick = onReadScreen)
                        }
                        HorizontalDivider(color = DarkOutlineVariant, thickness = 1.dp)
                    }
                }

                Column(
                    modifier = Modifier
                        .widthIn(max = 600.dp)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    // Quick Settings Links
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        SettingsLinkCard(
                            icon = Icons.Rounded.RecordVoiceOver,
                            title = "Voice, Language & Accessibility",
                            onClick = onOpenVoiceSettings,
                            testTag = "settings_link_voice",
                        )
                        SettingsLinkCard(
                            icon = Icons.Rounded.Devices,
                            title = "Wearable Device & Calibration",
                            onClick = onOpenDeviceManagement,
                            testTag = "settings_link_device",
                        )
                        SettingsLinkCard(
                            icon = Icons.Rounded.Shield,
                            title = "Emergency Contacts & Privacy",
                            onClick = onOpenEmergencyContacts,
                            testTag = "settings_link_emergency",
                        )
                    }

                    // Campus Pilot Feedback Card
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, DarkOutlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(
                                text = "Campus Pilot Feedback",
                                style = MaterialTheme.typography.titleLarge,
                                color = DarkOnSurface,
                            )
                            Text(
                                text = "Built with students and staff in Nigeria to support independence, safety, and dignity on campus.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DarkOnSurfaceVariant,
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "Report an obstacle or share feedback",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = DarkOnSurface,
                                )
                                OutlinedTextField(
                                    value = uiState.feedbackDraft,
                                    onValueChange = onFeedbackDraftChange,
                                    placeholder = {
                                        Text(
                                            text = "e.g. Uncovered drain near Engineering Block...",
                                            color = DarkOnSurfaceVariant.copy(alpha = 0.75f),
                                        )
                                    },
                                    minLines = 2,
                                    maxLines = 4,
                                    shape = RoundedCornerShape(16.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = DarkSurfaceContainer,
                                        unfocusedContainerColor = DarkSurfaceContainer,
                                        focusedBorderColor = SunflowerGold,
                                        unfocusedBorderColor = DarkOutline,
                                        focusedTextColor = DarkOnSurface,
                                        unfocusedTextColor = DarkOnSurface,
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("settings_feedback_input"),
                                )
                            }

                            AnimatedVisibility(visible = uiState.feedbackSubmittedBanner != null) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = SuccessContainer,
                                    border = BorderStroke(1.dp, SuccessGreen),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Text(
                                        text = uiState.feedbackSubmittedBanner.orEmpty(),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = OnSuccessContainer,
                                        modifier = Modifier.padding(12.dp),
                                    )
                                }
                            }

                            Button(
                                onClick = onSendFeedback,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = LightSurfaceCard,
                                    contentColor = MidnightNavy,
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .testTag("settings_send_feedback_button"),
                            ) {
                                Text(text = "Send Feedback", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }

                    // About EyePath Card
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard.copy(alpha = 0.92f),
                        border = BorderStroke(2.dp, SunflowerGold),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            EyePathFusionLogo(size = 64.dp, showRays = false)
                            Image(
                                painter = painterResource(id = EyePathDrawables.DEVICE_CLIPPED),
                                contentDescription = "EyePath wearable assistive navigation device worn on a shirt at ABU Samaru campus",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(140.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(DarkSurfaceContainer),
                            )
                            Text(
                                text = "About EyePath v1.0",
                                style = MaterialTheme.typography.headlineMedium,
                                color = DarkOnSurface,
                                textAlign = TextAlign.Center,
                            )
                            Text(
                                text = buildAnnotatedString {
                                    append("Limited access should not mean limited opportunity. Powered by ")
                                    withStyle(SpanStyle(color = DarkOnSurface, fontWeight = FontWeight.Bold)) {
                                        append("Meta SAM")
                                    }
                                    append(" segmentation and ")
                                    withStyle(SpanStyle(color = DarkOnSurface, fontWeight = FontWeight.Bold)) {
                                        append("Meta DINO")
                                    }
                                    append(" visual recognition.")
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = DarkOnSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsLinkCard(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit,
    testTag: String,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = DarkSurfaceCard.copy(alpha = 0.92f),
        border = BorderStroke(1.dp, DarkOutlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier.weight(1f).padding(end = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = SunflowerGold,
                    modifier = Modifier.size(26.dp),
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    color = DarkOnSurface,
                )
            }
            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = DarkOnSurfaceVariant,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}
