package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Contrast
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.Hotel
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Navigation
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Sensors
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.TurnRight
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded.Wc
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.CampusPlace
import com.example.data.EyePathDrawables
import com.example.data.EyePathSampleData
import com.example.data.PlaceCategory
import com.example.ui.EyePathUiState
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.BottomNavTab
import com.example.ui.components.EyePathBottomNavigationWithSos
import com.example.ui.components.EyePathFusionLogo
import com.example.ui.components.EyePathInteractiveMap
import com.example.ui.components.EyePathReadButton
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.CautionContainer
import com.example.ui.theme.DangerRed
import com.example.ui.theme.DarkOnPrimary
import com.example.ui.theme.DarkOnPrimaryContainer
import com.example.ui.theme.DarkOnSurface
import com.example.ui.theme.DarkOnSurfaceVariant
import com.example.ui.theme.DarkOutline
import com.example.ui.theme.DarkOutlineVariant
import com.example.ui.theme.DarkPrimary
import com.example.ui.theme.DarkPrimaryContainer
import com.example.ui.theme.DarkSecondary
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.DarkSurfaceContainer
import com.example.ui.theme.LightSurfaceCard
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.OnCautionContainer
import com.example.ui.theme.OnDanger
import com.example.ui.theme.OnSunflowerGold
import com.example.ui.theme.SunflowerGold

// Screen 5: Home Dashboard
@Composable
fun HomeDashboardScreen(
    uiState: EyePathUiState,
    onReadScreen: () -> Unit,
    onDeviceCardClick: () -> Unit,
    onStartNavigation: () -> Unit,
    onLiveAiVision: () -> Unit,
    onVoiceSettings: () -> Unit,
    onQuickDestination: (CampusPlace) -> Unit,
    onRepeatRecentRoute: () -> Unit,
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
                    selectedTab = BottomNavTab.HOME,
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
                // Consistent Dark App Header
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
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                EyePathFusionLogo(size = 36.dp, showRays = false)
                                Column {
                                    Text(
                                        text = "EyePath",
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = DarkOnSurface,
                                    )
                                    Text(
                                        text = "ABU Samaru Campus",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = DarkOnSurfaceVariant,
                                    )
                                }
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
                    // Greeting
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Good morning, ${uiState.displayFirstName}",
                            style = MaterialTheme.typography.headlineLarge,
                            color = DarkOnSurface,
                        )
                        Text(
                            text = "Wear your clip, keep your phone in your pocket.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DarkOnSurfaceVariant,
                        )
                    }

                    // Large Device Connected Card
                    Surface(
                        onClick = onDeviceCardClick,
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard.copy(alpha = 0.92f),
                        border = BorderStroke(2.dp, SunflowerGold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_device_connected_card"),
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
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = SunflowerGold,
                                        modifier = Modifier.size(28.dp),
                                    )
                                    Text(
                                        text = if (uiState.isDevicePaired) "Device Connected" else "Device Ready",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = DarkOnSurface,
                                    )
                                }
                                Surface(
                                    shape = CircleShape,
                                    color = SunflowerGold,
                                ) {
                                    Text(
                                        text = "${uiState.deviceBatteryPercent}% Battery",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = OnSunflowerGold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                DeviceStatusBadge(
                                    icon = Icons.Rounded.GpsFixed,
                                    text = "GPS ±3m High",
                                    modifier = Modifier.weight(1f),
                                )
                                DeviceStatusBadge(
                                    icon = Icons.Rounded.Psychology,
                                    text = "SAM + DINO Ready",
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }

                    // Huge Start Navigation + Quick Vision & Voice Row
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = onStartNavigation,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LightSurfaceCard,
                                contentColor = MidnightNavy,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(72.dp)
                                .testTag("home_start_navigation_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Navigation,
                                contentDescription = null,
                                modifier = Modifier.size(30.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Start Navigation",
                                style = MaterialTheme.typography.headlineMedium,
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Button(
                                onClick = onLiveAiVision,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DarkSurfaceContainer,
                                    contentColor = DarkOnSurface,
                                ),
                                border = BorderStroke(1.dp, DarkOutline),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(56.dp)
                                    .testTag("home_live_vision_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Visibility,
                                    contentDescription = null,
                                    tint = DarkSecondary,
                                    modifier = Modifier.size(22.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Live AI Vision",
                                    style = MaterialTheme.typography.labelMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }

                            Button(
                                onClick = onVoiceSettings,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = SunflowerGold,
                                    contentColor = OnSunflowerGold,
                                ),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(56.dp)
                                    .testTag("home_voice_settings_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Mic,
                                    contentDescription = null,
                                    modifier = Modifier.size(22.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Voice Settings",
                                    style = MaterialTheme.typography.labelMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }

                    // Live Wearable Camera Feed Card
                    Surface(
                        onClick = onLiveAiVision,
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, DarkOutlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_live_feed_card"),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(148.dp)
                                    .clip(RoundedCornerShape(16.dp)),
                            ) {
                                Image(
                                    painter = painterResource(id = EyePathDrawables.CAMPUS_WALKWAY_VISION),
                                    contentDescription = "Live wearable camera feed preview showing ABU Samaru campus walkway with Meta SAM and Meta DINO active",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize(),
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = MidnightNavy.copy(alpha = 0.88f),
                                    border = BorderStroke(1.dp, SunflowerGold),
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(10.dp),
                                ) {
                                    Text(
                                        text = "Live Camera Feed · 30 fps",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SunflowerGold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "Wearable View · Tap to inspect hazards",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = DarkOnSurface,
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = SunflowerGold,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }
                    }

                    // Quick Destinations
                    val places = EyePathSampleData.places
                    val lectureHall = places.first { it.id == "slt" }
                    val library = places.first { it.id == "library" }
                    val hostel = places.first { it.id == "hostel" }
                    val toilet = places.first { it.id == "toilet" }

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Quick Destinations",
                            style = MaterialTheme.typography.titleLarge,
                            color = DarkOnSurface,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            QuickDestinationCard(
                                icon = Icons.Rounded.School,
                                title = "Lecture Hall",
                                subtitle = "140m · 2 min",
                                onClick = { onQuickDestination(lectureHall) },
                                modifier = Modifier.weight(1f).testTag("quick_dest_lecture_hall"),
                            )
                            QuickDestinationCard(
                                icon = Icons.Rounded.LocalLibrary,
                                title = "Library",
                                subtitle = "280m · 4 min",
                                onClick = { onQuickDestination(library) },
                                modifier = Modifier.weight(1f).testTag("quick_dest_library"),
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            QuickDestinationCard(
                                icon = Icons.Rounded.Hotel,
                                title = "Hostel",
                                subtitle = "420m · 6 min",
                                onClick = { onQuickDestination(hostel) },
                                modifier = Modifier.weight(1f).testTag("quick_dest_hostel"),
                            )
                            QuickDestinationCard(
                                icon = Icons.Rounded.Wc,
                                title = "Toilet",
                                subtitle = "65m · 1 min",
                                onClick = { onQuickDestination(toilet) },
                                modifier = Modifier.weight(1f).testTag("quick_dest_toilet"),
                            )
                        }
                    }

                    // Recent Route
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, DarkOutlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f).padding(end = 10.dp)) {
                                Text(
                                    text = "Recent Route",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SunflowerGold,
                                )
                                Text(
                                    text = "Faculty of Engineering",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DarkOnSurface,
                                )
                                Text(
                                    text = "350m · Yesterday",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DarkOnSurfaceVariant,
                                )
                            }
                            Button(
                                onClick = onRepeatRecentRoute,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DarkSurfaceContainer,
                                    contentColor = DarkOnSurface,
                                ),
                                border = BorderStroke(1.dp, DarkOutline),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .height(56.dp)
                                    .testTag("repeat_recent_route_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Replay,
                                    contentDescription = null,
                                    tint = SunflowerGold,
                                    modifier = Modifier.size(20.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "Repeat", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DeviceStatusBadge(
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = DarkSurfaceContainer,
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = SunflowerGold,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = DarkOnSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun QuickDestinationCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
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
                modifier = Modifier.size(28.dp),
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = DarkOnSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = DarkOnSurfaceVariant,
            )
        }
    }
}

// Screen 6: Places & Destination Search
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlacesSearchScreen(
    uiState: EyePathUiState,
    onReadScreen: () -> Unit,
    onVoiceSearch: () -> Unit,
    onVoiceSearchResult: (String) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onSelectCategory: (PlaceCategory) -> Unit,
    onUpdateOfflineMap: () -> Unit,
    onNavigateToPlace: (CampusPlace) -> Unit,
    onSelectBottomTab: (BottomNavTab) -> Unit,
    onSosClick: () -> Unit,
) {
    val context = LocalContext.current
    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult(),
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val matches = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val spoken = matches?.firstOrNull().orEmpty()
            if (spoken.isNotBlank()) {
                onVoiceSearchResult(spoken)
            }
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {
        AtmosphericBackground()

        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                EyePathBottomNavigationWithSos(
                    selectedTab = BottomNavTab.PLACES,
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
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                EyePathFusionLogo(size = 36.dp, showRays = false)
                                Text(
                                    text = "Places",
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
                    // Large Voice Search Button (en-US speech recognition with graceful simulation fallback)
                    Button(
                        onClick = {
                            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                putExtra(
                                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM,
                                )
                                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
                                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "en-US")
                                putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, "en-US")
                                putExtra(RecognizerIntent.EXTRA_PROMPT, "Say a campus destination (English US)")
                            }
                            if (intent.resolveActivity(context.packageManager) != null) {
                                runCatching { speechLauncher.launch(intent) }.onFailure { onVoiceSearch() }
                            } else {
                                onVoiceSearch()
                            }
                        },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SunflowerGold,
                            contentColor = OnSunflowerGold,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)
                            .testTag("places_voice_search_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Mic,
                            contentDescription = null,
                            modifier = Modifier.size(28.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (uiState.isVoiceSearching) "Listening..." else "Voice Search",
                            style = MaterialTheme.typography.headlineMedium,
                        )
                    }

                    // Typed Search Field
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Or type a destination",
                            style = MaterialTheme.typography.labelMedium,
                            color = DarkOnSurface,
                        )
                        OutlinedTextField(
                            value = uiState.searchQuery,
                            onValueChange = onSearchQueryChange,
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = null,
                                    tint = SunflowerGold,
                                    modifier = Modifier.size(24.dp),
                                )
                            },
                            placeholder = {
                                Text(
                                    text = "Lecture hall, library, hostel, gate...",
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
                                .testTag("places_search_input"),
                        )
                    }

                    // Category Chips
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        PlaceCategory.entries.forEach { category ->
                            val selected = category == uiState.selectedCategory
                            Button(
                                onClick = { onSelectCategory(category) },
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (selected) LightSurfaceCard else DarkSurfaceContainer,
                                    contentColor = if (selected) MidnightNavy else DarkOnSurface,
                                ),
                                border = if (selected) null else BorderStroke(1.dp, DarkOutline),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("places_category_${category.name.lowercase()}"),
                            ) {
                                Text(text = category.label, style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }

                    // Offline Campus Map Card
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceContainer.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, DarkSecondary),
                        modifier = Modifier.fillMaxWidth(),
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
                                    imageVector = Icons.Rounded.OfflinePin,
                                    contentDescription = null,
                                    tint = DarkSecondary,
                                    modifier = Modifier.size(26.dp),
                                )
                                Column {
                                    Text(
                                        text = "Offline Campus Map Ready",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = DarkOnSurface,
                                    )
                                    Text(
                                        text = uiState.offlineMapUpdatedLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = DarkOnSurfaceVariant,
                                    )
                                }
                            }
                            Button(
                                onClick = onUpdateOfflineMap,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = SunflowerGold,
                                    contentColor = OnSunflowerGold,
                                ),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("update_offline_map_button"),
                            ) {
                                Text(text = "Update", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }

                    // Saved & Campus Places
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Saved & Campus Places",
                            style = MaterialTheme.typography.titleLarge,
                            color = DarkOnSurface,
                        )

                        val filtered = uiState.filteredPlaces
                        if (filtered.isEmpty()) {
                            Surface(
                                shape = RoundedCornerShape(24.dp),
                                color = DarkSurfaceCard.copy(alpha = 0.9f),
                                border = BorderStroke(1.dp, DarkOutlineVariant),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text(
                                    text = "No matching campus buildings found. Tap All or clear search.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DarkOnSurfaceVariant,
                                    modifier = Modifier.padding(20.dp),
                                )
                            }
                        } else {
                            filtered.forEach { place ->
                                Surface(
                                    shape = RoundedCornerShape(24.dp),
                                    color = DarkSurfaceCard.copy(alpha = 0.92f),
                                    border = BorderStroke(1.dp, DarkOutlineVariant),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("place_card_${place.id}"),
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .padding(end = 10.dp),
                                        ) {
                                            Text(
                                                text = place.tag,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = SunflowerGold,
                                            )
                                            Text(
                                                text = place.fullName,
                                                style = MaterialTheme.typography.titleLarge,
                                                color = DarkOnSurface,
                                            )
                                            Text(
                                                text = "${place.distanceMeters} meters · ${place.walkMinutes} min walk",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = DarkOnSurfaceVariant,
                                            )
                                        }
                                        Button(
                                            onClick = { onNavigateToPlace(place) },
                                            shape = CircleShape,
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = LightSurfaceCard,
                                                contentColor = MidnightNavy,
                                            ),
                                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                                            modifier = Modifier
                                                .height(56.dp)
                                                .testTag("navigate_button_${place.id}"),
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Navigation,
                                                contentDescription = null,
                                                modifier = Modifier.size(20.dp),
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(text = "Navigate", style = MaterialTheme.typography.labelMedium)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// Screen 7: Active GPS Map Navigation
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ActiveNavigationScreen(
    uiState: EyePathUiState,
    onSwitchHighContrastDark: () -> Unit,
    onReadScreen: () -> Unit,
    onRepeatInstruction: () -> Unit,
    onTogglePause: () -> Unit,
    onEndNavigation: () -> Unit,
    onToggleSatellite: () -> Unit,
    onGpsRecenter: (Boolean) -> Unit,
    onSelectDestination: (CampusPlace) -> Unit,
    onOpenDestinationSearch: () -> Unit,
    onPreviewHazardAlert: () -> Unit,
    onSelectBottomTab: (BottomNavTab) -> Unit,
    onSosClick: () -> Unit,
) {
    val context = LocalContext.current
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
    ) { grants ->
        val granted = grants[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            grants[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        onGpsRecenter(granted)
    }
    val dest = uiState.activeDestination

    Box(modifier = Modifier.fillMaxSize()) {
        AtmosphericBackground()

        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                EyePathBottomNavigationWithSos(
                    selectedTab = BottomNavTab.MAP,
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
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Navigation,
                                    contentDescription = null,
                                    tint = SunflowerGold,
                                    modifier = Modifier.size(28.dp),
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "To: ${dest.shortTitle}",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = DarkOnSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = "${uiState.remainingMeters}m left · ETA ${uiState.remainingEtaMin} min",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SunflowerGold,
                                    )
                                }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Button(
                                    onClick = onSwitchHighContrastDark,
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = DarkSurfaceContainer,
                                        contentColor = DarkOnSurface,
                                    ),
                                    border = BorderStroke(1.dp, DarkOutline),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                                    modifier = Modifier
                                        .height(56.dp)
                                        .testTag("nav_switch_max_contrast_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Contrast,
                                        contentDescription = null,
                                        tint = SunflowerGold,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = "Max", style = MaterialTheme.typography.labelSmall)
                                }
                                EyePathReadButton(label = "Read", onClick = onReadScreen)
                            }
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
                    // Top Voice-First Instruction Card
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkPrimaryContainer,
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
                                Surface(
                                    shape = CircleShape,
                                    color = SunflowerGold,
                                ) {
                                    Text(
                                        text = "Next Turn · ${dest.nextTurnDistanceMeters}m",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = OnSunflowerGold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    )
                                }
                                Text(
                                    text = if (uiState.isNavigationPaused) "Paused" else uiState.gpsStatusLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = DarkOnPrimaryContainer,
                                )
                            }

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.TurnRight,
                                    contentDescription = null,
                                    tint = SunflowerGold,
                                    modifier = Modifier.size(48.dp),
                                )
                                Text(
                                    text = dest.nextTurnInstruction,
                                    style = MaterialTheme.typography.displayMedium,
                                    color = DarkOnPrimaryContainer,
                                )
                            }

                            Text(
                                text = dest.followUpInstruction,
                                style = MaterialTheme.typography.bodyMedium,
                                color = DarkOnSurfaceVariant,
                            )
                        }
                    }

                    // Real Interactive ABU Samaru Campus Map (OpenStreetMap + Esri Satellite + optional Google Maps)
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = DarkSurfaceCard,
                        border = BorderStroke(2.dp, DarkOutlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            EyePathInteractiveMap(
                                userLat = uiState.userLatitude,
                                userLng = uiState.userLongitude,
                                destLat = dest.latitude,
                                destLng = dest.longitude,
                                destName = dest.fullName,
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
                                mapHeight = 264.dp,
                            )

                            // Inline Destination Switcher & Search Shortcut
                            FlowRow(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Button(
                                    onClick = onOpenDestinationSearch,
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = DarkSurfaceContainer,
                                        contentColor = SunflowerGold,
                                    ),
                                    border = BorderStroke(1.dp, SunflowerGold),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
                                    modifier = Modifier
                                        .height(48.dp)
                                        .testTag("map_search_destinations_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Search,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = "Search", style = MaterialTheme.typography.labelSmall)
                                }

                                EyePathSampleData.places.forEach { place ->
                                    val active = place.id == dest.id
                                    Button(
                                        onClick = { onSelectDestination(place) },
                                        shape = CircleShape,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (active) SunflowerGold else DarkSurfaceContainer,
                                            contentColor = if (active) OnSunflowerGold else DarkOnSurface,
                                        ),
                                        border = if (active) null else BorderStroke(1.dp, DarkOutline),
                                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
                                        modifier = Modifier
                                            .height(48.dp)
                                            .testTag("map_quick_route_${place.id}"),
                                    ) {
                                        Text(
                                            text = place.shortTitle,
                                            style = MaterialTheme.typography.labelSmall,
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Primary Voice & Route Controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Button(
                            onClick = onRepeatInstruction,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SunflowerGold,
                                contentColor = OnSunflowerGold,
                            ),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                                .testTag("nav_repeat_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Replay,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Repeat", style = MaterialTheme.typography.labelMedium)
                        }

                        Button(
                            onClick = onTogglePause,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DarkSurfaceContainer,
                                contentColor = DarkOnSurface,
                            ),
                            border = BorderStroke(1.dp, DarkOutline),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                                .testTag("nav_pause_button"),
                        ) {
                            Icon(
                                imageVector = if (uiState.isNavigationPaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (uiState.isNavigationPaused) "Resume" else "Pause",
                                style = MaterialTheme.typography.labelMedium,
                            )
                        }

                        Button(
                            onClick = onEndNavigation,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DangerRed,
                                contentColor = OnDanger,
                            ),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                                .testTag("nav_end_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Stop,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "End", style = MaterialTheme.typography.labelMedium)
                        }
                    }

                    // Link to Hazard Alert State
                    Surface(
                        onClick = onPreviewHazardAlert,
                        shape = RoundedCornerShape(24.dp),
                        color = CautionContainer,
                        border = BorderStroke(2.dp, CautionAmber),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("preview_hazard_alert_button"),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Warning,
                                    contentDescription = null,
                                    tint = OnCautionContainer,
                                    modifier = Modifier.size(24.dp),
                                )
                                Text(
                                    text = "Preview Hazard Alert State",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = OnCautionContainer,
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = OnCautionContainer,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

// Screen 8: Active Navigation (High Contrast Dark)
@Composable
fun ActiveNavigationDarkScreen(
    uiState: EyePathUiState,
    onSwitchStandardMode: () -> Unit,
    onReadScreen: () -> Unit,
    onRepeatInstruction: () -> Unit,
    onTogglePause: () -> Unit,
    onEndNavigation: () -> Unit,
    onToggleSatellite: () -> Unit,
    onGpsRecenter: (Boolean) -> Unit,
    onSelectBottomTab: (BottomNavTab) -> Unit,
    onSosClick: () -> Unit,
) {
    val context = LocalContext.current
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
    ) { grants ->
        val granted = grants[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            grants[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        onGpsRecenter(granted)
    }
    val dest = uiState.activeDestination

    Scaffold(
        containerColor = MidnightNavy,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            EyePathBottomNavigationWithSos(
                selectedTab = BottomNavTab.MAP,
                onSelectTab = onSelectBottomTab,
                onSosClick = onSosClick,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MidnightNavy)
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // High Contrast Dark Header
            Surface(
                color = DarkSurfaceCard,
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
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Navigation,
                                contentDescription = null,
                                tint = DarkPrimary,
                                modifier = Modifier.size(28.dp),
                            )
                            Column {
                                Text(
                                    text = "To: ${dest.shortTitle}",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = DarkOnSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "${uiState.remainingMeters}m left · ETA ${uiState.remainingEtaMin} min",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = DarkPrimary,
                                )
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Button(
                                onClick = onSwitchStandardMode,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DarkSurfaceContainer,
                                    contentColor = DarkOnSurface,
                                ),
                                border = BorderStroke(2.dp, DarkOutline),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .height(56.dp)
                                    .testTag("nav_switch_light_mode_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.LightMode,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp),
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "Light", style = MaterialTheme.typography.labelSmall)
                            }

                            Button(
                                onClick = onReadScreen,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DarkPrimary,
                                    contentColor = DarkOnPrimary,
                                ),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .height(56.dp)
                                    .testTag("dark_nav_read_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(22.dp),
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "Read", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                    HorizontalDivider(color = DarkOutlineVariant, thickness = 2.dp)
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
                // High Contrast Sunflower Gold Instruction Card
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DarkPrimary,
                    border = BorderStroke(2.dp, DarkOnSurface),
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
                            Surface(
                                shape = CircleShape,
                                color = MidnightNavy,
                            ) {
                                Text(
                                    text = "Next Turn · ${dest.nextTurnDistanceMeters}m",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = DarkOnSurface,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                            Text(
                                text = "Weak GPS · Using Device",
                                style = MaterialTheme.typography.labelSmall,
                                color = DarkOnPrimary,
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.TurnRight,
                                contentDescription = null,
                                tint = MidnightNavy,
                                modifier = Modifier.size(52.dp),
                            )
                            Text(
                                text = dest.nextTurnInstruction,
                                style = MaterialTheme.typography.displayMedium,
                                color = DarkOnPrimary,
                            )
                        }

                        Text(
                            text = dest.followUpInstruction,
                            style = MaterialTheme.typography.labelMedium,
                            color = DarkOnPrimary,
                        )
                    }
                }

                // High Contrast Dark Interactive Map
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DarkSurfaceCard,
                    border = BorderStroke(2.dp, DarkOutline),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    EyePathInteractiveMap(
                        userLat = uiState.userLatitude,
                        userLng = uiState.userLongitude,
                        destLat = dest.latitude,
                        destLng = dest.longitude,
                        destName = dest.fullName,
                        isSatellite = uiState.isSatelliteMap,
                        highContrastDarkMode = true,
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
                        mapHeight = 248.dp,
                        badgeText = "High Contrast · OSM",
                    )
                }

                // Large High Contrast Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Button(
                        onClick = onRepeatInstruction,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkPrimary,
                            contentColor = DarkOnPrimary,
                        ),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .testTag("dark_nav_repeat_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Replay,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "Repeat", style = MaterialTheme.typography.labelMedium)
                    }

                    Button(
                        onClick = onTogglePause,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkSurfaceContainer,
                            contentColor = DarkOnSurface,
                        ),
                        border = BorderStroke(2.dp, DarkOnSurface),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .testTag("dark_nav_pause_button"),
                    ) {
                        Icon(
                            imageVector = if (uiState.isNavigationPaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (uiState.isNavigationPaused) "Resume" else "Pause",
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }

                    Button(
                        onClick = onEndNavigation,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DangerRed,
                            contentColor = OnDanger,
                        ),
                        border = BorderStroke(2.dp, DarkOnSurface),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .testTag("dark_nav_end_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Stop,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "End", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }
}
