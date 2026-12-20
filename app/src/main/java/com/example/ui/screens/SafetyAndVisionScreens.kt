package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.DirectionsWalk
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.PanTool
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.ShareLocation
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Sos
import androidx.compose.material.icons.rounded.Stairs
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded.WaterDamage
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.data.EyePathDrawables
import com.example.data.EyePathSampleData
import com.example.data.HazardSeverity
import com.example.data.HazardVariant
import com.example.ui.EyePathUiState
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.BottomNavTab
import com.example.ui.components.EyePathBackPillButton
import com.example.ui.components.EyePathBottomNavigationWithSos
import com.example.ui.components.EyePathHazardIllustration
import com.example.ui.components.EyePathReadButton
import com.example.ui.components.EyePathSosBeaconIllustration
import com.example.ui.components.LiveVisionOverlayCanvas
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.DangerContainer
import com.example.ui.theme.DangerRed
import com.example.ui.theme.DarkOnSurface
import com.example.ui.theme.DarkOnSurfaceVariant
import com.example.ui.theme.DarkOutline
import com.example.ui.theme.DarkOutlineVariant
import com.example.ui.theme.DarkSecondary
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.DarkSurfaceContainer
import com.example.ui.theme.LightSurfaceCard
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.OnDanger
import com.example.ui.theme.OnDangerContainer
import com.example.ui.theme.OnSuccess
import com.example.ui.theme.OnSunflowerGold
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.OnSuccessContainer
import com.example.ui.theme.SunflowerGold

// Screen 9: Hazard Alert State
@Composable
fun HazardAlertScreen(
    uiState: EyePathUiState,
    onReadScreen: () -> Unit,
    onRepeatWarning: () -> Unit,
    onSafeResume: () -> Unit,
    onSelectVariant: (HazardVariant) -> Unit,
) {
    val active = uiState.activeHazard

    Box(modifier = Modifier.fillMaxSize()) {
        AtmosphericBackground(isHazardRedScrim = true)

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
                    Surface(
                        shape = CircleShape,
                        color = DangerRed,
                    ) {
                        Text(
                            text = "HAZARD DETECTED",
                            style = MaterialTheme.typography.labelMedium,
                            color = OnDanger,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        )
                    }
                    EyePathReadButton(label = "Read", onClick = onReadScreen)
                }

                // Primary Full-Attention Hazard Alert Card
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DangerRed,
                    border = BorderStroke(4.dp, SunflowerGold),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = SunflowerGold,
                            modifier = Modifier.size(80.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Warning,
                                    contentDescription = null,
                                    tint = OnSunflowerGold,
                                    modifier = Modifier.size(48.dp),
                                )
                            }
                        }

                        Text(
                            text = active.title,
                            style = MaterialTheme.typography.displayLarge,
                            color = OnDanger,
                            textAlign = TextAlign.Center,
                        )

                        Surface(
                            shape = CircleShape,
                            color = MidnightNavy,
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = active.distanceMetersLabel,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = DarkOnSurface,
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = SunflowerGold,
                                    modifier = Modifier.size(32.dp),
                                )
                            }
                        }

                        EyePathHazardIllustration(hazardId = active.id)

                        // Vibration Pattern Indicator
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = DarkSurfaceCard,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Vibration,
                                    contentDescription = null,
                                    tint = SunflowerGold,
                                    modifier = Modifier.size(24.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = active.vibrationLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = DarkOnSurface,
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Button(
                                onClick = onRepeatWarning,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = SunflowerGold,
                                    contentColor = OnSunflowerGold,
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .testTag("hazard_repeat_warning_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Replay,
                                    contentDescription = null,
                                    modifier = Modifier.size(24.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "Repeat Warning", style = MaterialTheme.typography.labelLarge)
                            }

                            Button(
                                onClick = onSafeResume,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = LightSurfaceCard,
                                    contentColor = MidnightNavy,
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .testTag("hazard_safe_resume_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = SuccessGreen,
                                    modifier = Modifier.size(24.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "I Am Safe — Resume", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }

                // Other Hazard Alert Variants
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Other Hazard Alert Variants",
                        style = MaterialTheme.typography.titleLarge,
                        color = DarkOnSurface,
                    )

                    EyePathSampleData.hazards.drop(1).forEach { variant ->
                        val borderColor = when (variant.severity) {
                            HazardSeverity.DANGER -> DangerRed
                            HazardSeverity.CAUTION -> CautionAmber
                            HazardSeverity.INFO -> DarkSecondary
                        }
                        val leadIcon = when (variant.id) {
                            "steps" -> Icons.Rounded.Stairs
                            "drain" -> Icons.Rounded.WaterDamage
                            "person" -> Icons.Rounded.DirectionsWalk
                            else -> Icons.Rounded.DirectionsCar
                        }
                        val dirIcon = when (variant.id) {
                            "steps" -> Icons.Rounded.ArrowDownward
                            "drain", "person" -> Icons.AutoMirrored.Rounded.ArrowBack
                            else -> Icons.Rounded.PanTool
                        }
                        val accentColor = when (variant.severity) {
                            HazardSeverity.DANGER -> DangerRed
                            HazardSeverity.CAUTION -> SunflowerGold
                            HazardSeverity.INFO -> DarkSecondary
                        }

                        Surface(
                            onClick = { onSelectVariant(variant) },
                            shape = RoundedCornerShape(24.dp),
                            color = DarkSurfaceCard.copy(alpha = 0.92f),
                            border = BorderStroke(
                                width = if (variant.id == active.id) 3.dp else 2.dp,
                                color = if (variant.id == active.id) SunflowerGold else borderColor,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("hazard_variant_${variant.id}"),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = leadIcon,
                                        contentDescription = null,
                                        tint = accentColor,
                                        modifier = Modifier.size(28.dp),
                                    )
                                    Column {
                                        Text(
                                            text = variant.title,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = DarkOnSurface,
                                        )
                                        Text(
                                            text = variant.compactDetails,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = DarkOnSurfaceVariant,
                                        )
                                    }
                                }
                                Icon(
                                    imageVector = dirIcon,
                                    contentDescription = null,
                                    tint = accentColor,
                                    modifier = Modifier.size(24.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Screen 10: Live AI Vision
@Composable
fun LiveAIVisionScreen(
    uiState: EyePathUiState,
    onSpeakScene: () -> Unit,
    onToggleOverlay: () -> Unit,
    onTogglePrivacy: (Boolean) -> Unit,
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
                    selectedTab = BottomNavTab.VISION,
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
                                Icon(
                                    imageVector = Icons.Rounded.Visibility,
                                    contentDescription = null,
                                    tint = SunflowerGold,
                                    modifier = Modifier.size(28.dp),
                                )
                                Column {
                                    Text(
                                        text = "Live AI Vision",
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = DarkOnSurface,
                                    )
                                    Text(
                                        text = "Camera Connected · 30 fps",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SunflowerGold,
                                    )
                                }
                            }
                            EyePathReadButton(label = "Speak Scene", onClick = onSpeakScene)
                        }
                        HorizontalDivider(color = DarkOutlineVariant, thickness = 1.dp)
                    }
                }

                Column(
                    modifier = Modifier
                        .widthIn(max = 600.dp)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    // Model Status Badges
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        ModelReadyBadge(text = "Meta SAM: Ready", modifier = Modifier.weight(1f))
                        ModelReadyBadge(text = "Meta DINO: Ready", modifier = Modifier.weight(1f))
                    }

                    // Camera Feed with Meta SAM + Meta DINO Overlays
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard,
                        border = BorderStroke(2.dp, SunflowerGold),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(256.dp),
                            ) {
                                Image(
                                    painter = painterResource(id = EyePathDrawables.CAMPUS_WALKWAY_VISION),
                                    contentDescription = "Wearable camera view of campus walkway with Meta SAM segmentation outlines and Meta DINO object labels",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(DarkSurfaceContainer),
                                )
                                if (uiState.helperOverlayEnabled) {
                                    LiveVisionOverlayCanvas(modifier = Modifier.fillMaxSize())
                                }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(DarkSurfaceCard)
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                    Text(
                                        text = "Helper Visual Overlay",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = DarkOnSurface,
                                    )
                                    Text(
                                        text = "SAM boundaries + DINO labels",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = DarkOnSurfaceVariant,
                                    )
                                }
                                Button(
                                    onClick = onToggleOverlay,
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (uiState.helperOverlayEnabled) SunflowerGold else DarkSurfaceContainer,
                                        contentColor = if (uiState.helperOverlayEnabled) OnSunflowerGold else DarkOnSurface,
                                    ),
                                    border = if (uiState.helperOverlayEnabled) null else BorderStroke(1.dp, DarkOutline),
                                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                                    modifier = Modifier
                                        .height(48.dp)
                                        .testTag("toggle_ai_overlay_button"),
                                ) {
                                    Text(
                                        text = if (uiState.helperOverlayEnabled) "Overlay: ON" else "Overlay: OFF",
                                        style = MaterialTheme.typography.labelMedium,
                                    )
                                }
                            }
                        }
                    }

                    // AI Fusion Decision Card
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, DarkOutlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = "AI Fusion Decision",
                                style = MaterialTheme.typography.titleLarge,
                                color = DarkOnSurface,
                            )
                            Text(
                                text = buildAnnotatedString {
                                    append("Combines ")
                                    withStyle(SpanStyle(color = DarkOnSurface, fontWeight = FontWeight.Bold)) {
                                        append("Meta DINO")
                                    }
                                    append(" object recognition, ")
                                    withStyle(SpanStyle(color = DarkOnSurface, fontWeight = FontWeight.Bold)) {
                                        append("Meta SAM")
                                    }
                                    append(" hole & edge masks, laser distance (1.8m), and GPS route to issue: ")
                                    withStyle(SpanStyle(color = SunflowerGold, fontWeight = FontWeight.Bold)) {
                                        append("\"Hole ahead, move right.\"")
                                    }
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = DarkOnSurfaceVariant,
                            )
                        }
                    }

                    // On-Device Privacy Card
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, DarkSecondary),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.Checkbox) {
                                onTogglePrivacy(!uiState.onDevicePrivacyActive)
                            }
                            .testTag("privacy_active_toggle"),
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
                                    imageVector = Icons.Rounded.Shield,
                                    contentDescription = null,
                                    tint = DarkSecondary,
                                    modifier = Modifier.size(26.dp),
                                )
                                Column {
                                    Text(
                                        text = "On-Device Privacy Active",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = DarkOnSurface,
                                    )
                                    Text(
                                        text = "Video is processed for navigation and is not saved or shared.",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = DarkOnSurfaceVariant,
                                    )
                                }
                            }
                            Checkbox(
                                checked = uiState.onDevicePrivacyActive,
                                onCheckedChange = onTogglePrivacy,
                                colors = CheckboxDefaults.colors(
                                    checkedColor = SunflowerGold,
                                    checkmarkColor = OnSunflowerGold,
                                    uncheckedColor = SunflowerGold,
                                ),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ModelReadyBadge(
    text: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = SuccessGreen,
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = OnSuccess,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = OnSuccess,
            )
        }
    }
}

// Screen 13: SOS Emergency
@Composable
fun SosEmergencyScreen(
    uiState: EyePathUiState,
    onBack: () -> Unit,
    onReadScreen: () -> Unit,
    onTriggerSos: () -> Unit,
    onCallHelper: () -> Unit,
    onCallFamily: () -> Unit,
    onShareLiveGps: () -> Unit,
    onCancelSos: () -> Unit,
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
                        text = "SOS",
                        style = MaterialTheme.typography.titleLarge,
                        color = DangerRed,
                    )
                    EyePathReadButton(label = "Read", onClick = onReadScreen)
                }

                // Very Large Red SEND SOS Button (supports both press-and-hold and single tap)
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DangerRed,
                    border = BorderStroke(4.dp, LightSurfaceCard),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onTap = { onTriggerSos() },
                                onLongPress = { onTriggerSos() },
                            )
                        }
                        .testTag("sos_send_button"),
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Sos,
                            contentDescription = null,
                            tint = OnDanger,
                            modifier = Modifier.size(48.dp),
                        )
                        Text(
                            text = if (uiState.isSosSent) "SOS SENT" else "SEND SOS",
                            style = MaterialTheme.typography.displayMedium,
                            color = OnDanger,
                        )
                        Text(
                            text = when {
                                uiState.isSosSent -> "Live GPS alert active"
                                uiState.sosCountdownSeconds != null -> "Sending in ${uiState.sosCountdownSeconds}..."
                                else -> "Press and hold for 3 seconds"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = OnDanger,
                        )
                    }
                }

                // Countdown & SOS Sent Status Banner
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = if (uiState.isSosSent) SuccessContainer else DangerContainer,
                    border = BorderStroke(2.dp, if (uiState.isSosSent) SuccessGreen else DangerRed),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sos_status_banner"),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            modifier = Modifier.weight(1f).padding(end = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = if (uiState.isSosSent) SuccessGreen else DangerRed,
                                modifier = Modifier.size(28.dp),
                            )
                            Column {
                                Text(
                                    text = when {
                                        uiState.isSosSent -> "SOS Alert Shared!"
                                        uiState.sosCountdownSeconds != null -> "Sending SOS Alert..."
                                        else -> "SOS Ready · 3s Hold"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (uiState.isSosSent) OnSuccessContainer else OnDangerContainer,
                                )
                                Text(
                                    text = if (uiState.isSosSent) {
                                        "Live GPS shared with helper & family"
                                    } else {
                                        "Tap above to trigger live GPS alert"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (uiState.isSosSent) OnSuccessContainer else OnDangerContainer,
                                )
                            }
                        }

                        Surface(
                            shape = CircleShape,
                            color = if (uiState.isSosSent) SuccessGreen else DangerRed,
                        ) {
                            Text(
                                text = when {
                                    uiState.isSosSent -> "LIVE"
                                    uiState.sosCountdownSeconds != null -> "${uiState.sosCountdownSeconds}..."
                                    else -> "3... 2... 1"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = OnDanger,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            )
                        }
                    }
                }

                AnimatedVisibility(visible = uiState.sosActionBanner != null) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = DarkSurfaceContainer,
                        border = BorderStroke(1.dp, SunflowerGold),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = uiState.sosActionBanner.orEmpty(),
                            style = MaterialTheme.typography.labelMedium,
                            color = SunflowerGold,
                            modifier = Modifier.padding(14.dp),
                        )
                    }
                }

                // Current Location & Device Battery Card + SOS Beacon Graphic
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DarkSurfaceCard.copy(alpha = 0.92f),
                    border = BorderStroke(1.dp, DarkOutlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        EyePathSosBeaconIllustration(isSosSent = uiState.isSosSent)
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = "Current Location",
                                style = MaterialTheme.typography.labelMedium,
                                color = SunflowerGold,
                            )
                            Text(
                                text = "Near SLT Lecture Theatre, ABU Samaru",
                                style = MaterialTheme.typography.titleLarge,
                                color = DarkOnSurface,
                            )
                            Text(
                                text = "11.1514° N, 7.6542° E · ${uiState.deviceBatteryPercent}% Battery",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DarkOnSurfaceVariant,
                            )
                        }
                    }
                }

                // Quick Emergency Actions
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onCallHelper,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LightSurfaceCard,
                            contentColor = MidnightNavy,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("sos_call_helper_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Call,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Call Helper (Amina)", style = MaterialTheme.typography.labelLarge)
                    }

                    Button(
                        onClick = onCallFamily,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkSurfaceContainer,
                            contentColor = DarkOnSurface,
                        ),
                        border = BorderStroke(1.dp, DarkOutline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("sos_call_family_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.FamilyRestroom,
                            contentDescription = null,
                            tint = SunflowerGold,
                            modifier = Modifier.size(24.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Call Family", style = MaterialTheme.typography.labelLarge)
                    }

                    Button(
                        onClick = onShareLiveGps,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SunflowerGold,
                            contentColor = OnSunflowerGold,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("sos_share_gps_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ShareLocation,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Share Live GPS Location", style = MaterialTheme.typography.labelLarge)
                    }
                }

                // Footer: Cancel SOS
                Button(
                    onClick = onCancelSos,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DarkSurfaceCard.copy(alpha = 0.92f),
                        contentColor = DarkOnSurface,
                    ),
                    border = BorderStroke(2.dp, DarkOutline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .testTag("sos_cancel_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Cancel SOS", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}
