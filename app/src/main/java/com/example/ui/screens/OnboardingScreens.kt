package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.Bluetooth
import androidx.compose.material.icons.rounded.BluetoothSearching
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.NotificationsOff
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.SupervisorAccount
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Image
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.EyePathDrawables
import com.example.data.TextSizeOption
import com.example.data.VisionProfile
import com.example.data.VoiceLanguage
import com.example.ui.EyePathUiState
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.EyePathBackPillButton
import com.example.ui.components.EyePathFusionLogo
import com.example.ui.components.EyePathProfileAvatar
import com.example.ui.components.EyePathReadButton
import com.example.ui.components.StepIndicatorDots
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.CautionContainer
import com.example.ui.theme.DarkOnSurface
import com.example.ui.theme.DarkOnSurfaceVariant
import com.example.ui.theme.DarkOutline
import com.example.ui.theme.DarkOutlineVariant
import com.example.ui.theme.DarkSecondary
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.DarkSurfaceContainer
import com.example.ui.theme.LightSurfaceCard
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.OnCautionContainer
import com.example.ui.theme.OnSuccess
import com.example.ui.theme.OnSuccessContainer
import com.example.ui.theme.OnSunflowerGold
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SunflowerGold
import kotlin.math.roundToInt

// Screen 1: Landing / Welcome
@Composable
fun LandingScreen(
    onReadScreen: () -> Unit,
    onLanguageQuickPick: () -> Unit,
    onGetStarted: () -> Unit,
    onPairDevice: () -> Unit,
    onContinueHelper: () -> Unit,
) {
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
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // Top Utility Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    EyePathReadButton(
                        label = "Read Screen",
                        onClick = onReadScreen,
                    )

                    Button(
                        onClick = onLanguageQuickPick,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkSurfaceContainer.copy(alpha = 0.92f),
                            contentColor = DarkOnSurface,
                        ),
                        border = BorderStroke(1.dp, DarkOutline),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                        modifier = Modifier
                            .height(56.dp)
                            .testTag("language_quick_picker"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Translate,
                            contentDescription = null,
                            tint = SunflowerGold,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "EN · HA · YO · IG",
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1,
                        )
                    }
                }

                // Hero Logo + Wordmark
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MidnightNavy.copy(alpha = 0.78f),
                        border = BorderStroke(1.dp, DarkOutline.copy(alpha = 0.4f)),
                    ) {
                        Box(modifier = Modifier.padding(10.dp)) {
                            EyePathFusionLogo(size = 104.dp)
                        }
                    }

                    Text(
                        text = "EyePath",
                        style = MaterialTheme.typography.displayLarge,
                        color = DarkOnSurface,
                        textAlign = TextAlign.Center,
                    )
                }

                // Tagline
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = "Limited access should not mean limited opportunity.",
                        style = MaterialTheme.typography.headlineMedium,
                        color = SunflowerGold,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = "Wear the device, keep your phone in your pocket, and let the app be your eyes.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DarkOnSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                }

                // Slim Wearable Device Card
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
                            painter = painterResource(id = EyePathDrawables.DEVICE_CLIPPED),
                            contentDescription = "Slim EyePath wearable camera device (80mm by 50mm by 15mm) clipped neatly to a shirt",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(DarkSurfaceContainer),
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Device + GPS + Voice App",
                                style = MaterialTheme.typography.labelMedium,
                                color = DarkOnSurface,
                            )
                            Surface(
                                shape = CircleShape,
                                color = DarkSurfaceContainer,
                                border = BorderStroke(1.dp, SunflowerGold),
                            ) {
                                Text(
                                    text = "15mm Slim",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SunflowerGold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                        }
                    }
                }

                // Primary Actions Footer
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Button(
                        onClick = onGetStarted,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LightSurfaceCard,
                            contentColor = MidnightNavy,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("get_started_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Get Started", style = MaterialTheme.typography.labelLarge)
                    }

                    Button(
                        onClick = onPairDevice,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkSurfaceContainer,
                            contentColor = DarkOnSurface,
                        ),
                        border = BorderStroke(2.dp, SunflowerGold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("pair_my_device_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Bluetooth,
                            contentDescription = null,
                            tint = SunflowerGold,
                            modifier = Modifier.size(24.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Pair My Device", style = MaterialTheme.typography.labelLarge)
                    }

                    Button(
                        onClick = onContinueHelper,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MidnightNavy.copy(alpha = 0.0f),
                            contentColor = DarkOnSurfaceVariant,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("continue_helper_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.VolunteerActivism,
                            contentDescription = null,
                            tint = SunflowerGold,
                            modifier = Modifier.size(22.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Continue as Helper or Family",
                            style = MaterialTheme.typography.labelMedium.copy(
                                textDecoration = TextDecoration.Underline,
                            ),
                        )
                    }
                }
            }
        }
    }
}

// Screen 2: Language & Accessibility (Step 1 of 3)
@Composable
fun LanguageAccessibilityScreen(
    uiState: EyePathUiState,
    onBack: () -> Unit,
    onReadScreen: () -> Unit,
    onSelectLanguage: (VoiceLanguage) -> Unit,
    onListenSample: (String) -> Unit,
    onSelectTextSize: (TextSizeOption) -> Unit,
    onToggleHighContrast: (Boolean) -> Unit,
    onVoiceSpeedChange: (Float) -> Unit,
    onPreviewVoiceSpeed: () -> Unit,
    onContinue: () -> Unit,
) {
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
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    EyePathBackPillButton(onClick = onBack)
                    Text(
                        text = "Step 1 of 3",
                        style = MaterialTheme.typography.labelMedium,
                        color = SunflowerGold,
                    )
                    EyePathReadButton(label = "Read", onClick = onReadScreen)
                }

                // Title
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Language & Accessibility",
                        style = MaterialTheme.typography.headlineLarge,
                        color = DarkOnSurface,
                    )
                    Text(
                        text = "Tap Listen beside any language to hear a sample hazard warning.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DarkOnSurfaceVariant,
                    )
                }

                // Voice Language Section
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Voice Language",
                        style = MaterialTheme.typography.titleLarge,
                        color = DarkOnSurface,
                    )

                    VoiceLanguage.entries.forEach { lang ->
                        val isSelected = lang == uiState.selectedLanguage
                        Surface(
                            onClick = { onSelectLanguage(lang) },
                            shape = RoundedCornerShape(24.dp),
                            color = DarkSurfaceCard.copy(alpha = if (isSelected) 0.94f else 0.86f),
                            border = BorderStroke(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) SunflowerGold else DarkOutlineVariant,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("language_card_${lang.shortCode.lowercase()}"),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Text(
                                            text = lang.displayName,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = if (isSelected) SunflowerGold else DarkOnSurface,
                                        )
                                        if (isSelected) {
                                            Text(
                                                text = "Selected",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = SunflowerGold,
                                            )
                                        }
                                    }
                                    Text(
                                        text = lang.sampleHazardText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = DarkOnSurfaceVariant,
                                    )
                                }

                                Button(
                                    onClick = { onListenSample(lang.speechSample) },
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isSelected) SunflowerGold else DarkSurfaceContainer,
                                        contentColor = if (isSelected) OnSunflowerGold else DarkOnSurface,
                                    ),
                                    border = if (isSelected) null else BorderStroke(1.dp, DarkOutline),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                                    modifier = Modifier
                                        .height(56.dp)
                                        .testTag("listen_button_${lang.shortCode.lowercase()}"),
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = null,
                                        tint = if (isSelected) OnSunflowerGold else SunflowerGold,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = "Listen", style = MaterialTheme.typography.labelMedium)
                                }
                            }
                        }
                    }
                }

                // Display & Voice Controls Card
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
                        // Text Size
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Text Size",
                                style = MaterialTheme.typography.labelLarge,
                                color = DarkOnSurface,
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                TextSizeOption.entries.forEach { option ->
                                    val selected = option == uiState.textSize
                                    Button(
                                        onClick = { onSelectTextSize(option) },
                                        shape = RoundedCornerShape(16.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (selected) SunflowerGold else DarkSurfaceContainer,
                                            contentColor = if (selected) OnSunflowerGold else DarkOnSurface,
                                        ),
                                        border = BorderStroke(
                                            width = if (selected) 2.dp else 1.dp,
                                            color = if (selected) SunflowerGold else DarkOutline,
                                        ),
                                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 8.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(56.dp)
                                            .testTag("text_size_${option.name.lowercase()}"),
                                    ) {
                                        Text(
                                            text = option.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            textAlign = TextAlign.Center,
                                            maxLines = 2,
                                        )
                                    }
                                }
                            }
                        }

                        // High Contrast Mode
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .clickable(role = Role.Checkbox) {
                                    onToggleHighContrast(!uiState.highContrastMode)
                                }
                                .testTag("high_contrast_toggle"),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "High Contrast Mode",
                                style = MaterialTheme.typography.labelLarge,
                                color = DarkOnSurface,
                            )
                            Checkbox(
                                checked = uiState.highContrastMode,
                                onCheckedChange = onToggleHighContrast,
                                colors = CheckboxDefaults.colors(
                                    checkedColor = SunflowerGold,
                                    checkmarkColor = OnSunflowerGold,
                                    uncheckedColor = SunflowerGold,
                                ),
                            )
                        }

                        // Voice Speed Slider
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            val speedLabel = when {
                                uiState.voiceSpeed < 0.9f -> "${String.format(java.util.Locale.US, "%.2f", uiState.voiceSpeed)}x Slow"
                                uiState.voiceSpeed > 1.1f -> "${String.format(java.util.Locale.US, "%.2f", uiState.voiceSpeed)}x Fast"
                                else -> "${String.format(java.util.Locale.US, "%.2f", uiState.voiceSpeed)}x Normal"
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "Voice Speed",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DarkOnSurface,
                                )
                                Text(
                                    text = speedLabel,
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
                                    .testTag("voice_speed_slider"),
                            )

                            Button(
                                onClick = onPreviewVoiceSpeed,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DarkSurfaceContainer,
                                    contentColor = DarkOnSurface,
                                ),
                                border = BorderStroke(2.dp, SunflowerGold),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .testTag("preview_voice_speed_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = null,
                                    tint = SunflowerGold,
                                    modifier = Modifier.size(22.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "Preview Voice Speed", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }

                // Step Dots + Continue
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    StepIndicatorDots(currentStep = 1)
                    Button(
                        onClick = onContinue,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LightSurfaceCard,
                            contentColor = MidnightNavy,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("continue_to_profile_button"),
                    ) {
                        Text(text = "Continue", style = MaterialTheme.typography.labelLarge)
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                        )
                    }
                }
            }
        }
    }
}

// Screen 3: Profile & Permissions (Step 2 of 3)
@Composable
fun ProfilePermissionsScreen(
    uiState: EyePathUiState,
    onBack: () -> Unit,
    onReadScreen: () -> Unit,
    onSelectProfile: (VisionProfile) -> Unit,
    onNameChange: (String) -> Unit,
    onEmergencyContactChange: (String) -> Unit,
    onAllowBluetooth: () -> Unit,
    onAllowMicrophone: () -> Unit,
    onAllowNotifications: () -> Unit,
    onContinue: () -> Unit,
) {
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
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    EyePathBackPillButton(onClick = onBack)
                    Text(
                        text = "Step 2 of 3",
                        style = MaterialTheme.typography.labelMedium,
                        color = SunflowerGold,
                    )
                    EyePathReadButton(label = "Read", onClick = onReadScreen)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    EyePathProfileAvatar(
                        initials = uiState.displayFullName
                            .split(" ")
                            .mapNotNull { it.firstOrNull()?.uppercaseChar() }
                            .joinToString("")
                            .ifBlank { "SA" },
                        visionProfile = uiState.visionProfile,
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "Profile & Permissions",
                            style = MaterialTheme.typography.headlineLarge,
                            color = DarkOnSurface,
                        )
                        Text(
                            text = "Tailor EyePath to how you navigate.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DarkOnSurfaceVariant,
                        )
                    }
                }

                // Vision Type Selection
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "How do you use EyePath?",
                        style = MaterialTheme.typography.titleLarge,
                        color = DarkOnSurface,
                    )

                    VisionProfile.entries.forEach { profile ->
                        val isSelected = profile == uiState.visionProfile
                        val icon = when (profile) {
                            VisionProfile.TOTALLY_BLIND -> Icons.Rounded.RecordVoiceOver
                            VisionProfile.LOW_VISION -> Icons.Rounded.Visibility
                            VisionProfile.HELPER_FAMILY -> Icons.Rounded.SupervisorAccount
                        }
                        Surface(
                            onClick = { onSelectProfile(profile) },
                            shape = RoundedCornerShape(24.dp),
                            color = DarkSurfaceCard.copy(alpha = if (isSelected) 0.94f else 0.86f),
                            border = BorderStroke(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) SunflowerGold else DarkOutlineVariant,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("vision_profile_${profile.name.lowercase()}"),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    modifier = Modifier.weight(1f),
                                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = null,
                                        tint = if (isSelected) SunflowerGold else DarkSecondary,
                                        modifier = Modifier.size(28.dp),
                                    )
                                    Column {
                                        Text(
                                            text = profile.title,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = if (isSelected) SunflowerGold else DarkOnSurface,
                                        )
                                        Text(
                                            text = profile.subtitle,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = DarkOnSurfaceVariant,
                                        )
                                    }
                                }
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Selected",
                                        tint = SunflowerGold,
                                        modifier = Modifier.size(26.dp),
                                    )
                                }
                            }
                        }
                    }
                }

                // Optional Name & Emergency Contact
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DarkSurfaceCard.copy(alpha = 0.92f),
                    border = BorderStroke(1.dp, DarkOutlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Your Name (Optional)",
                                style = MaterialTheme.typography.labelMedium,
                                color = DarkOnSurface,
                            )
                            OutlinedTextField(
                                value = uiState.userName,
                                onValueChange = onNameChange,
                                placeholder = {
                                    Text(
                                        text = "e.g. Sadiq Abdullahi",
                                        color = DarkOutline,
                                    )
                                },
                                singleLine = true,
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
                                    .testTag("profile_name_input"),
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Emergency Contact (Phone)",
                                style = MaterialTheme.typography.labelMedium,
                                color = DarkOnSurface,
                            )
                            OutlinedTextField(
                                value = uiState.emergencyContact,
                                onValueChange = onEmergencyContactChange,
                                placeholder = {
                                    Text(
                                        text = "+234 803 456 7890",
                                        color = DarkOutline,
                                    )
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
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
                                    .testTag("emergency_contact_input"),
                            )
                        }
                    }
                }

                // App Permissions Cards
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "App Permissions",
                        style = MaterialTheme.typography.titleLarge,
                        color = DarkOnSurface,
                    )

                    PermissionCard(
                        icon = Icons.Rounded.LocationOn,
                        title = "Location (GPS)",
                        description = "Guides your campus route and SOS location.",
                        granted = uiState.locationGranted,
                        isCautionWhenDenied = false,
                        onAllow = {},
                        testTag = "permission_location",
                    )

                    PermissionCard(
                        icon = Icons.Rounded.Bluetooth,
                        title = "Bluetooth",
                        description = "Connects to your wearable EyePath clip.",
                        granted = uiState.bluetoothGranted,
                        isCautionWhenDenied = false,
                        onAllow = onAllowBluetooth,
                        testTag = "permission_bluetooth",
                    )

                    PermissionCard(
                        icon = Icons.Rounded.Mic,
                        title = "Microphone",
                        description = "Lets you speak commands hands-free.",
                        granted = uiState.microphoneGranted,
                        isCautionWhenDenied = false,
                        onAllow = onAllowMicrophone,
                        testTag = "permission_microphone",
                    )

                    PermissionCard(
                        icon = Icons.Rounded.NotificationsOff,
                        title = if (uiState.notificationsGranted) "Notifications" else "Notifications (Needed)",
                        description = "Delivers hazard alerts while phone is in pocket.",
                        granted = uiState.notificationsGranted,
                        isCautionWhenDenied = true,
                        onAllow = onAllowNotifications,
                        testTag = "permission_notifications",
                    )
                }

                // Step Dots + Continue
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    StepIndicatorDots(currentStep = 2)
                    Button(
                        onClick = onContinue,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LightSurfaceCard,
                            contentColor = MidnightNavy,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("continue_to_pair_button"),
                    ) {
                        Text(text = "Continue to Pair Device", style = MaterialTheme.typography.labelLarge)
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PermissionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String,
    granted: Boolean,
    isCautionWhenDenied: Boolean,
    onAllow: () -> Unit,
    testTag: String,
) {
    val showCaution = !granted && isCautionWhenDenied
    val cardColor = if (showCaution) CautionContainer else DarkSurfaceCard.copy(alpha = 0.88f)
    val borderColor = if (showCaution) CautionAmber else DarkOutlineVariant
    val titleColor = if (showCaution) OnCautionContainer else DarkOnSurface
    val descColor = if (showCaution) OnCautionContainer else DarkOnSurfaceVariant
    val iconColor = if (showCaution) OnCautionContainer else DarkSecondary

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = cardColor,
        border = BorderStroke(if (showCaution) 2.dp else 1.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier.weight(1f).padding(end = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(26.dp),
                )
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelLarge,
                        color = titleColor,
                    )
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = descColor,
                    )
                }
            }

            if (granted) {
                Surface(
                    shape = CircleShape,
                    color = SuccessGreen,
                ) {
                    Row(
                        modifier = Modifier
                            .height(56.dp)
                            .padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                            tint = OnSuccess,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = "Allowed",
                            style = MaterialTheme.typography.labelMedium,
                            color = OnSuccess,
                        )
                    }
                }
            } else {
                Button(
                    onClick = onAllow,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (showCaution) MidnightNavy else SunflowerGold,
                        contentColor = if (showCaution) DarkOnSurface else OnSunflowerGold,
                    ),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                    modifier = Modifier
                        .height(56.dp)
                        .testTag("${testTag}_allow_button"),
                ) {
                    Text(text = "Allow", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

// Screen 4: Pair EyePath Device (Step 3 of 3)
@Composable
fun PairDeviceScreen(
    uiState: EyePathUiState,
    onReadScreen: () -> Unit,
    onConnectDevice: () -> Unit,
    onGoHome: () -> Unit,
) {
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
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        EyePathFusionLogo(size = 36.dp, showRays = false)
                        Text(
                            text = "Pair EyePath",
                            style = MaterialTheme.typography.headlineMedium,
                            color = DarkOnSurface,
                        )
                    }
                    EyePathReadButton(label = "Read", onClick = onReadScreen)
                }

                // Device Diagram Card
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
                            contentDescription = "EyePath wearable device front, slim 15mm side with USB-C, LED and power button, and back pin and hook clip",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(LightSurfaceCard),
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            DeviceDiagramChip(
                                title = "Front",
                                subtitle = "Cam · Sensor · Laser",
                                modifier = Modifier.weight(1f),
                            )
                            DeviceDiagramChip(
                                title = "Side (15mm)",
                                subtitle = "USB-C · LED · Power",
                                modifier = Modifier.weight(1f),
                            )
                            DeviceDiagramChip(
                                title = "Back",
                                subtitle = "Pin & Hook Clip",
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }

                // Bluetooth Searching Status
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DarkSurfaceContainer.copy(alpha = 0.92f),
                    border = BorderStroke(1.dp, DarkSecondary),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.BluetoothSearching,
                            contentDescription = null,
                            tint = DarkSecondary,
                            modifier = Modifier.size(28.dp),
                        )
                        Column {
                            Text(
                                text = if (uiState.isDevicePaired) {
                                    "Bluetooth Linked · EyePath Clip"
                                } else {
                                    "Searching nearby via Bluetooth..."
                                },
                                style = MaterialTheme.typography.labelLarge,
                                color = DarkOnSurface,
                            )
                            Text(
                                text = "Press the side power button for 2 seconds.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DarkOnSurfaceVariant,
                            )
                        }
                    }
                }

                // EyePath Device Found Card
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DarkSurfaceCard.copy(alpha = 0.94f),
                    border = BorderStroke(2.dp, SunflowerGold),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "EyePath Clip #EP-402",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = DarkOnSurface,
                                )
                                Text(
                                    text = "80 × 50 × 15mm · Ready to pair",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DarkOnSurfaceVariant,
                                )
                            }
                            Surface(
                                shape = CircleShape,
                                color = SuccessGreen,
                            ) {
                                Text(
                                    text = "Found",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = OnSuccess,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            DeviceStatTile(
                                icon = Icons.Rounded.BatteryChargingFull,
                                iconTint = SunflowerGold,
                                label = "${uiState.deviceBatteryPercent}%",
                                modifier = Modifier.weight(1f),
                            )
                            DeviceStatTile(
                                icon = Icons.Rounded.GpsFixed,
                                iconTint = DarkSecondary,
                                label = "GPS Ready",
                                modifier = Modifier.weight(1f),
                            )
                            DeviceStatTile(
                                icon = Icons.Rounded.LightMode,
                                iconTint = DarkSecondary,
                                label = "LED Blue",
                                modifier = Modifier.weight(1f),
                            )
                        }

                        Button(
                            onClick = onConnectDevice,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SunflowerGold,
                                contentColor = OnSunflowerGold,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .testTag("connect_device_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Link,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Connect Device", style = MaterialTheme.typography.labelLarge)
                        }

                        AnimatedVisibility(visible = uiState.isDevicePaired) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = SuccessContainer,
                                border = BorderStroke(1.dp, SuccessGreen),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("paired_success_banner"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = SuccessGreen,
                                        modifier = Modifier.size(24.dp),
                                    )
                                    Text(
                                        text = "Connected! Camera, laser & GPS synced.",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = OnSuccessContainer,
                                    )
                                }
                            }
                        }
                    }
                }

                // Step Dots + Go to Home Dashboard
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    StepIndicatorDots(currentStep = 3)
                    Button(
                        onClick = onGoHome,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LightSurfaceCard,
                            contentColor = MidnightNavy,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("go_home_dashboard_button"),
                    ) {
                        Text(text = "Go to Home Dashboard", style = MaterialTheme.typography.labelLarge)
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DeviceDiagramChip(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = DarkSurfaceContainer,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = DarkOnSurface,
                textAlign = TextAlign.Center,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = DarkOnSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun DeviceStatTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: androidx.compose.ui.graphics.Color,
    label: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = DarkSurfaceContainer,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(24.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = DarkOnSurface,
                textAlign = TextAlign.Center,
            )
        }
    }
}
