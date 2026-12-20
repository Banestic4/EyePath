package com.example.ui.components

import android.annotation.SuppressLint
import android.graphics.Paint
import android.graphics.Typeface
import android.os.Build
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.SatelliteAlt
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Sos
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.BuildConfig
import com.example.data.EyePathDrawables
import com.example.data.VisionProfile
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.DangerRed
import com.example.ui.theme.DarkOnSurface
import com.example.ui.theme.DarkOnSurfaceVariant
import com.example.ui.theme.DarkOutline
import com.example.ui.theme.DarkOutlineVariant
import com.example.ui.theme.DarkSecondary
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.DarkSurfaceContainer
import com.example.ui.theme.DeepIrisBlue
import com.example.ui.theme.EyePathBlue
import com.example.ui.theme.LightSurfaceCard
import com.example.ui.theme.MidnightNavy
import com.example.ui.theme.OnDanger
import com.example.ui.theme.OnSunflowerGold
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SunflowerGold
import org.json.JSONObject

enum class BottomNavTab {
    HOME,
    MAP,
    VISION,
    PLACES,
    SETTINGS,
}

@Composable
fun EyePathFusionLogo(
    size: Dp = 104.dp,
    showRays: Boolean = true,
    modifier: Modifier = Modifier,
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics {
                contentDescription = "EyePath circular blue iris and golden sunflower logo with navy eyelash arc"
            },
    ) {
        val w = this.size.width
        val h = this.size.height
        fun sx(v: Float) = v / 120f * w
        fun sy(v: Float) = v / 120f * h

        val arcPath = Path().apply {
            moveTo(sx(22f), sy(44f))
            cubicTo(sx(32f), sy(24f), sx(46f), sy(16f), sx(60f), sy(16f))
            cubicTo(sx(74f), sy(16f), sx(88f), sy(24f), sx(98f), sy(44f))
        }
        drawPath(
            path = arcPath,
            color = SunflowerGold,
            style = Stroke(width = sx(7f), cap = StrokeCap.Round),
        )

        if (showRays) {
            drawLine(
                color = SunflowerGold,
                start = Offset(sx(60f), sy(16f)),
                end = Offset(sx(60f), sy(7f)),
                strokeWidth = sx(6f),
                cap = StrokeCap.Round,
            )
            drawLine(
                color = SunflowerGold,
                start = Offset(sx(38f), sy(22f)),
                end = Offset(sx(33f), sy(13f)),
                strokeWidth = sx(6f),
                cap = StrokeCap.Round,
            )
            drawLine(
                color = SunflowerGold,
                start = Offset(sx(82f), sy(22f)),
                end = Offset(sx(87f), sy(13f)),
                strokeWidth = sx(6f),
                cap = StrokeCap.Round,
            )
        }

        val eyeCenter = Offset(sx(60f), sy(66f))
        drawCircle(color = LightSurfaceCard, radius = sx(44f), center = eyeCenter)
        drawCircle(
            color = EyePathBlue,
            radius = sx(44f),
            center = eyeCenter,
            style = Stroke(width = sx(5f)),
        )

        drawCircle(color = DeepIrisBlue, radius = sx(30f), center = eyeCenter)
        drawCircle(color = EyePathBlue, radius = sx(24f), center = eyeCenter)

        if (showRays) {
            val petalAngles = listOf(0f, 45f, 90f, 135f, 180f, 225f, 270f, 315f)
            petalAngles.forEach { angle ->
                rotate(degrees = angle, pivot = eyeCenter) {
                    drawOval(
                        color = SunflowerGold,
                        topLeft = Offset(sx(56f), sy(40f)),
                        size = Size(sx(8f), sy(16f)),
                    )
                }
            }
        } else {
            drawCircle(color = SunflowerGold, radius = sx(16f), center = eyeCenter)
        }

        drawCircle(color = MidnightNavy, radius = sx(11f), center = eyeCenter)
        drawCircle(color = LightSurfaceCard, radius = sx(4.5f), center = Offset(sx(66f), sy(59f)))
    }
}

@Composable
fun AtmosphericBackground(
    isHazardRedScrim: Boolean = false,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MidnightNavy),
    ) {
        Image(
            painter = painterResource(id = EyePathDrawables.ATMOSPHERIC_BG),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(if (isHazardRedScrim) 0.35f else 0.45f)
                .blur(26.dp),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = if (isHazardRedScrim) {
                            listOf(
                                DangerRed.copy(alpha = 0.42f),
                                MidnightNavy.copy(alpha = 0.88f),
                                MidnightNavy,
                            )
                        } else {
                            listOf(
                                MidnightNavy.copy(alpha = 0.94f),
                                MidnightNavy.copy(alpha = 0.68f),
                                MidnightNavy,
                            )
                        },
                    ),
                ),
        )
    }
}

@Composable
fun EyePathProfileAvatar(
    initials: String,
    visionProfile: VisionProfile,
    modifier: Modifier = Modifier,
) {
    val ringColor = when (visionProfile) {
        VisionProfile.TOTALLY_BLIND -> SunflowerGold
        VisionProfile.LOW_VISION -> EyePathBlue
        VisionProfile.HELPER_FAMILY -> SuccessGreen
    }
    Canvas(
        modifier = modifier
            .size(64.dp)
            .semantics {
                contentDescription = "User avatar badge for ${visionProfile.title} profile"
            },
    ) {
        val center = Offset(size.width / 2f, size.height / 2f)
        drawCircle(color = DarkSurfaceContainer, radius = size.minDimension / 2f, center = center)
        drawCircle(
            color = ringColor,
            radius = size.minDimension / 2f - 2.dp.toPx(),
            center = center,
            style = Stroke(width = 3.dp.toPx()),
        )
        drawContext.canvas.nativeCanvas.drawText(
            initials.take(2).uppercase(),
            center.x,
            center.y + 8.dp.toPx(),
            Paint().apply {
                color = DarkOnSurface.toArgb()
                textSize = 22.dp.toPx()
                textAlign = Paint.Align.CENTER
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                isAntiAlias = true
            },
        )
    }
}

@Composable
fun EyePathHazardIllustration(
    hazardId: String,
    modifier: Modifier = Modifier,
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(92.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MidnightNavy.copy(alpha = 0.85f))
            .semantics {
                contentDescription = "Visual path diagram showing detected $hazardId obstacle ahead and safe avoidance path"
            },
    ) {
        val w = size.width
        val h = size.height
        fun sx(v: Float) = v / 300f * w
        fun sy(v: Float) = v / 92f * h

        // Walkway lines
        drawLine(
            color = EyePathBlue.copy(alpha = 0.65f),
            start = Offset(sx(70f), sy(86f)),
            end = Offset(sx(115f), sy(14f)),
            strokeWidth = sx(3f),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(sx(6f), sx(4f))),
        )
        drawLine(
            color = EyePathBlue.copy(alpha = 0.65f),
            start = Offset(sx(230f), sy(86f)),
            end = Offset(sx(185f), sy(14f)),
            strokeWidth = sx(3f),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(sx(6f), sx(4f))),
        )

        // Obstacle visual by type
        when (hazardId) {
            "steps" -> {
                for (i in 0..2) {
                    val y = sy(34f + i * 11f)
                    drawRoundRect(
                        color = CautionAmber,
                        topLeft = Offset(sx(110f), y),
                        size = Size(sx(80f), sy(7f)),
                        cornerRadius = CornerRadius(sx(3f), sx(3f)),
                    )
                }
            }
            "drain" -> {
                drawRoundRect(
                    color = DangerRed.copy(alpha = 0.45f),
                    topLeft = Offset(sx(160f), sy(26f)),
                    size = Size(sx(68f), sy(46f)),
                    cornerRadius = CornerRadius(sx(6f), sx(6f)),
                )
                drawRoundRect(
                    color = DangerRed,
                    topLeft = Offset(sx(160f), sy(26f)),
                    size = Size(sx(68f), sy(46f)),
                    cornerRadius = CornerRadius(sx(6f), sx(6f)),
                    style = Stroke(width = sx(2.5f)),
                )
            }
            else -> {
                // Hole / vehicle / person focal zone
                drawOval(
                    color = DangerRed.copy(alpha = 0.4f),
                    topLeft = Offset(sx(115f), sy(36f)),
                    size = Size(sx(70f), sy(34f)),
                )
                drawOval(
                    color = SunflowerGold,
                    topLeft = Offset(sx(115f), sy(36f)),
                    size = Size(sx(70f), sy(34f)),
                    style = Stroke(width = sx(3f)),
                )
            }
        }

        // Safe detour arrow in Sunflower Gold
        val detourPath = Path().apply {
            moveTo(sx(150f), sy(82f))
            if (hazardId == "drain" || hazardId == "person") {
                quadraticTo(sx(95f), sy(52f), sx(115f), sy(16f))
            } else {
                quadraticTo(sx(205f), sy(52f), sx(185f), sy(16f))
            }
        }
        drawPath(
            path = detourPath,
            color = SunflowerGold,
            style = Stroke(width = sx(4.5f), cap = StrokeCap.Round, join = StrokeJoin.Round),
        )
    }
}

@Composable
fun EyePathSosBeaconIllustration(
    isSosSent: Boolean,
    modifier: Modifier = Modifier,
) {
    val ringColor = if (isSosSent) SuccessGreen else DangerRed
    Canvas(
        modifier = modifier
            .size(72.dp)
            .semantics {
                contentDescription = if (isSosSent) {
                    "Active live emergency GPS beacon graphic"
                } else {
                    "Emergency SOS radar beacon illustration"
                }
            },
    ) {
        val c = Offset(size.width / 2f, size.height / 2f)
        drawCircle(color = ringColor.copy(alpha = 0.16f), radius = size.minDimension * 0.48f, center = c)
        drawCircle(
            color = ringColor.copy(alpha = 0.55f),
            radius = size.minDimension * 0.38f,
            center = c,
            style = Stroke(width = 2.dp.toPx()),
        )
        drawCircle(color = ringColor, radius = size.minDimension * 0.24f, center = c)
        drawCircle(color = LightSurfaceCard, radius = size.minDimension * 0.09f, center = c)
    }
}

@Composable
fun EyePathReadButton(
    label: String = "Read",
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = DarkSurfaceContainer.copy(alpha = 0.92f),
            contentColor = DarkOnSurface,
        ),
        border = BorderStroke(1.dp, DarkOutline),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        modifier = modifier
            .height(56.dp)
            .testTag("read_screen_button"),
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
            contentDescription = null,
            tint = SunflowerGold,
            modifier = Modifier.size(22.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1,
        )
    }
}

@Composable
fun EyePathBackPillButton(
    label: String = "Back",
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = DarkSurfaceContainer.copy(alpha = 0.92f),
            contentColor = DarkOnSurface,
        ),
        border = BorderStroke(1.dp, DarkOutline),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        modifier = modifier
            .height(56.dp)
            .testTag("back_button"),
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = null,
            modifier = Modifier.size(22.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1,
        )
    }
}

@Composable
fun EyePathBackIconButton(
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = DarkSurfaceContainer,
        border = BorderStroke(1.dp, DarkOutline),
        modifier = modifier
            .size(48.dp)
            .testTag("back_icon_button")
            .semantics { this.contentDescription = contentDescription },
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = null,
                tint = DarkOnSurface,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
fun EyePathBottomNavigationWithSos(
    selectedTab: BottomNavTab,
    onSelectTab: (BottomNavTab) -> Unit,
    onSosClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.BottomCenter,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Spacer(modifier = Modifier.height(22.dp))

            Surface(
                color = DarkSurfaceCard,
                border = BorderStroke(2.dp, DarkOutlineVariant),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .padding(top = 20.dp, bottom = 8.dp, start = 6.dp, end = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    BottomNavTabItem(
                        icon = Icons.Rounded.Home,
                        label = "Home",
                        selected = selectedTab == BottomNavTab.HOME,
                        onClick = { onSelectTab(BottomNavTab.HOME) },
                        modifier = Modifier.weight(1f),
                    )
                    BottomNavTabItem(
                        icon = Icons.Rounded.Map,
                        label = "Map",
                        selected = selectedTab == BottomNavTab.MAP,
                        onClick = { onSelectTab(BottomNavTab.MAP) },
                        modifier = Modifier.weight(1f),
                    )
                    BottomNavTabItem(
                        icon = Icons.Rounded.Visibility,
                        label = "Vision",
                        selected = selectedTab == BottomNavTab.VISION,
                        onClick = { onSelectTab(BottomNavTab.VISION) },
                        modifier = Modifier.weight(1f),
                    )
                    BottomNavTabItem(
                        icon = Icons.Rounded.Place,
                        label = "Places",
                        selected = selectedTab == BottomNavTab.PLACES,
                        onClick = { onSelectTab(BottomNavTab.PLACES) },
                        modifier = Modifier.weight(1f),
                    )
                    BottomNavTabItem(
                        icon = Icons.Rounded.Settings,
                        label = "Settings",
                        selected = selectedTab == BottomNavTab.SETTINGS,
                        onClick = { onSelectTab(BottomNavTab.SETTINGS) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        Button(
            onClick = onSosClick,
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = DangerRed,
                contentColor = OnDanger,
            ),
            border = BorderStroke(4.dp, MidnightNavy),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .height(56.dp)
                .testTag("sos_fab_button"),
        ) {
            Icon(
                imageVector = Icons.Rounded.Sos,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "SOS Emergency",
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun BottomNavTabItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bg = if (selected) SunflowerGold else Color.Transparent
    val fg = if (selected) OnSunflowerGold else DarkOnSurfaceVariant

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .height(56.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(bg)
            .clickable(role = Role.Tab, onClick = onClick)
            .testTag("nav_tab_${label.lowercase()}"),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = fg,
            modifier = Modifier.size(24.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

private const val WEBVIEW_DESTROYED_TAG = "eyepath_webview_destroyed"

private fun destroyWebViewSafely(webView: WebView) {
    if (webView.tag == WEBVIEW_DESTROYED_TAG) return
    webView.tag = WEBVIEW_DESTROYED_TAG
    runCatching {
        webView.stopLoading()
        webView.webChromeClient = null
        webView.webViewClient = WebViewClient()
        webView.onPause()
        (webView.parent as? ViewGroup)?.removeView(webView)
        webView.removeAllViews()
        webView.destroy()
    }
}

@SuppressLint("SetJavaScriptEnabled", "ClickableViewAccessibility")
@Composable
fun EyePathInteractiveMap(
    userLat: Double,
    userLng: Double,
    destLat: Double,
    destLng: Double,
    destName: String,
    isSatellite: Boolean,
    highContrastDarkMode: Boolean,
    recenterTick: Int,
    onToggleSatellite: () -> Unit,
    onGpsRecenter: () -> Unit,
    modifier: Modifier = Modifier,
    mapHeight: Dp = 264.dp,
    badgeText: String = "ABU Samaru · OpenStreetMap",
) {
    var pageLoaded by remember { mutableStateOf(false) }
    var webViewRef by remember { mutableStateOf<WebView?>(null) }
    var webViewGeneration by remember { mutableIntStateOf(0) }
    var crashCount by remember { mutableIntStateOf(0) }
    val useSoftwareLayer = crashCount > 0
    val showFallback = crashCount >= 2

    val lifecycleOwner = LocalLifecycleOwner.current

    val googleMapsKey = remember {
        BuildConfig.VITE_GOOGLE_MAPS_API_KEY.trim()
            .takeIf { it.isNotEmpty() && !it.startsWith("MY_") && !it.startsWith("YOUR_") }
            .orEmpty()
    }

    val configJson = remember(
        userLat,
        userLng,
        destLat,
        destLng,
        destName,
        isSatellite,
        highContrastDarkMode,
        googleMapsKey,
    ) {
        JSONObject().apply {
            put("userLat", userLat)
            put("userLng", userLng)
            put("destLat", destLat)
            put("destLng", destLng)
            put("destName", destName)
            put("satellite", isSatellite)
            put("highContrastDark", highContrastDarkMode)
            put("googleApiKey", googleMapsKey)
        }.toString()
    }

    LaunchedEffect(pageLoaded, configJson, webViewGeneration) {
        val wv = webViewRef ?: return@LaunchedEffect
        if (pageLoaded && !showFallback && wv.tag != WEBVIEW_DESTROYED_TAG) {
            runCatching {
                wv.evaluateJavascript(
                    "if (typeof window.updateEyePathMap === 'function') { window.updateEyePathMap($configJson); }",
                    null,
                )
            }
        }
    }

    LaunchedEffect(pageLoaded, recenterTick, userLat, userLng, webViewGeneration) {
        val wv = webViewRef ?: return@LaunchedEffect
        if (pageLoaded && recenterTick > 0 && !showFallback && wv.tag != WEBVIEW_DESTROYED_TAG) {
            runCatching {
                wv.evaluateJavascript(
                    "if (typeof window.recenterEyePathMap === 'function') { window.recenterEyePathMap($userLat, $userLng, 16); }",
                    null,
                )
            }
        }
    }

    DisposableEffect(lifecycleOwner, webViewRef, webViewGeneration) {
        val observer = LifecycleEventObserver { _, event ->
            val wv = webViewRef ?: return@LifecycleEventObserver
            if (wv.tag == WEBVIEW_DESTROYED_TAG) return@LifecycleEventObserver
            when (event) {
                Lifecycle.Event.ON_RESUME -> runCatching { wv.onResume() }
                Lifecycle.Event.ON_PAUSE -> runCatching { wv.onPause() }
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(mapHeight)
            .clip(RoundedCornerShape(22.dp))
            .background(MidnightNavy)
            .semantics {
                contentDescription = "Interactive campus map centered at Ahmadu Bello University Samaru Campus showing route to $destName, hazard markers, and live GPS position"
            },
    ) {
        if (showFallback) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(DarkSurfaceCard)
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Map,
                    contentDescription = null,
                    tint = SunflowerGold,
                    modifier = Modifier.size(36.dp),
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "ABU Samaru Campus (11.1512, 7.6546)",
                    style = MaterialTheme.typography.labelLarge,
                    color = DarkOnSurface,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Route to $destName · Live map view paused to keep EyePath stable.",
                    style = MaterialTheme.typography.labelSmall,
                    color = DarkOnSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        pageLoaded = false
                        crashCount = 0
                        webViewGeneration += 1
                    },
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SunflowerGold,
                        contentColor = OnSunflowerGold,
                    ),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("map_reload_button"),
                ) {
                    Text(text = "Reload Map", style = MaterialTheme.typography.labelMedium)
                }
            }
        } else {
            key(webViewGeneration) {
                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { context ->
                        WebView(context).apply {
                            layoutParams = ViewGroup.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.MATCH_PARENT,
                            )
                            setBackgroundColor(MidnightNavy.toArgb())
                            if (useSoftwareLayer) {
                                setLayerType(View.LAYER_TYPE_SOFTWARE, null)
                            }
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                setRendererPriorityPolicy(WebView.RENDERER_PRIORITY_IMPORTANT, true)
                            }
                            settings.javaScriptEnabled = true
                            settings.domStorageEnabled = true
                            settings.allowFileAccess = true
                            settings.allowContentAccess = false
                            settings.javaScriptCanOpenWindowsAutomatically = false
                            settings.mediaPlaybackRequiresUserGesture = true
                            settings.builtInZoomControls = false
                            settings.displayZoomControls = false
                            settings.cacheMode = WebSettings.LOAD_DEFAULT
                            webChromeClient = WebChromeClient()
                            webViewClient = object : WebViewClient() {
                                override fun onPageFinished(view: WebView?, url: String?) {
                                    if (view == null || view.tag == WEBVIEW_DESTROYED_TAG) return
                                    pageLoaded = true
                                    runCatching {
                                        view.evaluateJavascript(
                                            "if (typeof window.updateEyePathMap === 'function') { window.updateEyePathMap($configJson); } if (typeof window.invalidateMapSize === 'function') { window.invalidateMapSize(); }",
                                            null,
                                        )
                                    }
                                }

                                override fun onRenderProcessGone(
                                    view: WebView?,
                                    detail: RenderProcessGoneDetail?,
                                ): Boolean {
                                    val didCrash = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                        detail?.didCrash() == true
                                    } else {
                                        true
                                    }
                                    Log.w(
                                        "EyePathMap",
                                        "WebView renderer process gone (didCrash=$didCrash). Recovering safely.",
                                    )
                                    pageLoaded = false
                                    if (view != null) {
                                        destroyWebViewSafely(view)
                                    }
                                    if (webViewRef === view) {
                                        webViewRef = null
                                    }
                                    crashCount += 1
                                    webViewGeneration += 1
                                    return true
                                }
                            }
                            setOnTouchListener { v, event ->
                                when (event.actionMasked) {
                                    MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE -> {
                                        v.parent?.requestDisallowInterceptTouchEvent(true)
                                    }
                                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                                        v.parent?.requestDisallowInterceptTouchEvent(false)
                                    }
                                }
                                false
                            }
                            loadUrl("file:///android_asset/leaflet/eyepath_map.html")
                            webViewRef = this
                        }
                    },
                    update = { view ->
                        if (view.tag != WEBVIEW_DESTROYED_TAG) {
                            webViewRef = view
                        }
                    },
                    onRelease = { view ->
                        if (webViewRef === view) {
                            webViewRef = null
                        }
                        pageLoaded = false
                        destroyWebViewSafely(view)
                    },
                )
            }
        }

        // Top-left map mode badge
        Surface(
            shape = CircleShape,
            color = DarkSurfaceCard.copy(alpha = 0.94f),
            border = BorderStroke(1.dp, DarkOutline),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(10.dp),
        ) {
            Text(
                text = when {
                    googleMapsKey.isNotEmpty() && isSatellite -> "Google Maps · Satellite"
                    googleMapsKey.isNotEmpty() -> "Google Maps · Live"
                    isSatellite -> "Esri World Imagery"
                    else -> badgeText
                },
                style = MaterialTheme.typography.labelSmall,
                color = SunflowerGold,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            )
        }

        // Top-right Map / Satellite toggle + GPS Recenter buttons (48dp touch targets)
        Row(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Button(
                onClick = onToggleSatellite,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSatellite) SunflowerGold else DarkSurfaceCard.copy(alpha = 0.94f),
                    contentColor = if (isSatellite) OnSunflowerGold else DarkOnSurface,
                ),
                border = BorderStroke(1.dp, if (isSatellite) SunflowerGold else DarkOutline),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("map_satellite_toggle"),
            ) {
                Icon(
                    imageVector = if (isSatellite) Icons.Rounded.Layers else Icons.Rounded.SatelliteAlt,
                    contentDescription = if (isSatellite) "Switch to street map" else "Switch to satellite imagery",
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = if (isSatellite) "Map" else "Satellite",
                    style = MaterialTheme.typography.labelSmall,
                )
            }

            Surface(
                onClick = onGpsRecenter,
                shape = CircleShape,
                color = DarkSurfaceCard.copy(alpha = 0.94f),
                border = BorderStroke(1.dp, SunflowerGold),
                modifier = Modifier
                    .size(48.dp)
                    .testTag("map_gps_button")
                    .semantics {
                        contentDescription = "Center map on your live GPS location"
                    },
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.MyLocation,
                        contentDescription = null,
                        tint = SunflowerGold,
                        modifier = Modifier.size(22.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun LiveVisionOverlayCanvas(
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        fun sx(v: Float) = v / 350f * w
        fun sy(v: Float) = v / 256f * h

        val dash = PathEffect.dashPathEffect(floatArrayOf(sx(6f), sx(4f)))
        drawLine(
            color = EyePathBlue,
            start = Offset(sx(40f), sy(250f)),
            end = Offset(sx(110f), sy(120f)),
            strokeWidth = sx(4f),
            pathEffect = dash,
        )
        drawLine(
            color = EyePathBlue,
            start = Offset(sx(310f), sy(250f)),
            end = Offset(sx(235f), sy(120f)),
            strokeWidth = sx(4f),
            pathEffect = dash,
        )

        val holePath = Path().apply {
            moveTo(sx(55f), sy(195f))
            lineTo(sx(125f), sy(188f))
            lineTo(sx(135f), sy(225f))
            lineTo(sx(45f), sy(230f))
            close()
        }
        drawPath(path = holePath, color = DangerRed.copy(alpha = 0.38f))
        drawPath(path = holePath, color = DangerRed, style = Stroke(width = sx(3f)))

        drawRoundRect(
            color = DangerRed,
            topLeft = Offset(sx(42f), sy(162f)),
            size = Size(sx(156f), sy(24f)),
            cornerRadius = CornerRadius(sx(6f), sy(6f)),
        )
        drawContext.canvas.nativeCanvas.drawText(
            "Hole · 1.8m Left · 96%",
            sx(50f),
            sy(178f),
            Paint().apply {
                color = OnDanger.toArgb()
                textSize = sx(11f)
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                isAntiAlias = true
            },
        )

        val stepsPath = Path().apply {
            moveTo(sx(210f), sy(148f))
            lineTo(sx(295f), sy(148f))
            lineTo(sx(305f), sy(178f))
            lineTo(sx(205f), sy(178f))
            close()
        }
        drawPath(path = stepsPath, color = SunflowerGold.copy(alpha = 0.38f))
        drawPath(path = stepsPath, color = SunflowerGold, style = Stroke(width = sx(3f)))

        drawRoundRect(
            color = SunflowerGold,
            topLeft = Offset(sx(186f), sy(122f)),
            size = Size(sx(148f), sy(22f)),
            cornerRadius = CornerRadius(sx(6f), sy(6f)),
        )
        drawContext.canvas.nativeCanvas.drawText(
            "Steps · 3.4m · 92%",
            sx(194f),
            sy(137f),
            Paint().apply {
                color = MidnightNavy.toArgb()
                textSize = sx(11f)
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                isAntiAlias = true
            },
        )

        drawRoundRect(
            color = EyePathBlue.copy(alpha = 0.24f),
            topLeft = Offset(sx(155f), sy(65f)),
            size = Size(sx(38f), sy(62f)),
            cornerRadius = CornerRadius(sx(4f), sy(4f)),
        )
        drawRoundRect(
            color = EyePathBlue,
            topLeft = Offset(sx(155f), sy(65f)),
            size = Size(sx(38f), sy(62f)),
            cornerRadius = CornerRadius(sx(4f), sy(4f)),
            style = Stroke(width = sx(2.5f)),
        )
        drawRoundRect(
            color = MidnightNavy,
            topLeft = Offset(sx(118f), sy(42f)),
            size = Size(sx(132f), sy(20f)),
            cornerRadius = CornerRadius(sx(6f), sy(6f)),
        )
        drawContext.canvas.nativeCanvas.drawText(
            "Person · 5.2m · 94%",
            sx(126f),
            sy(56f),
            Paint().apply {
                color = DarkOnSurface.toArgb()
                textSize = sx(10.5f)
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                isAntiAlias = true
            },
        )
    }
}

@Composable
fun StepIndicatorDots(
    currentStep: Int,
    totalSteps: Int = 3,
    modifier: Modifier = Modifier,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.semantics {
            contentDescription = "Step $currentStep of $totalSteps"
        },
    ) {
        for (step in 1..totalSteps) {
            Box(
                modifier = Modifier
                    .width(if (step == currentStep) 24.dp else 8.dp)
                    .height(8.dp)
                    .clip(CircleShape)
                    .background(if (step == currentStep) SunflowerGold else DarkOutline),
            )
        }
    }
}
