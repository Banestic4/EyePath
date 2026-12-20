package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ApplicationProvider
import com.example.audio.EyePathFeedbackEngine
import com.example.data.EyePathSampleData
import com.example.data.VoiceLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun appName_isEyePath() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("EyePath", appName)
    }

    @Test
    fun defaultLanguageIsEnglishUsAndTestPhraseIsConfigured() {
        assertEquals("English (US)", VoiceLanguage.ENGLISH.displayName)
        assertEquals("en-US", VoiceLanguage.ENGLISH.localeTag)
        assertEquals("Hausa", VoiceLanguage.HAUSA.displayName)
        assertEquals(
            "EyePath is ready. Drainage on your right, two meters ahead. Move left and continue straight.",
            EyePathSampleData.TEST_VOICE_MESSAGE,
        )
    }

    @Test
    fun formatForSpeech_usesAmericanSpellingAndExpandsAcronyms() {
        val engine = EyePathFeedbackEngine(ApplicationProvider.getApplicationContext())
        val formatted = engine.formatForSpeech("Hole 1.8m ahead. GPS and SOS ready.")
        engine.shutdown()
        assertTrue(formatted.contains("1.8 meters"))
        assertTrue(formatted.contains("G P S"))
        assertTrue(formatted.contains("S O S"))
    }

    @Test
    fun onboardingImagesMapAndVoiceFlow_workEndToEnd() {
        // 1. Landing image + eye logo visible
        composeTestRule.onNodeWithText("EyePath").assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription(
            "Slim EyePath wearable camera device (80mm by 50mm by 15mm) clipped neatly to a shirt",
        ).performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithTag("get_started_button").performScrollTo().performClick()

        // 2. Language & Accessibility ("English (US)" + "Hausa" + 0.95x speed)
        composeTestRule.onNodeWithText("English (US)").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText("Hausa").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithTag("continue_to_profile_button").performScrollTo().performClick()

        // 3. Profile & Permissions (avatar visible)
        composeTestRule.onNodeWithContentDescription(
            "User avatar badge for Totally Blind profile",
        ).assertIsDisplayed()
        composeTestRule.onNodeWithTag("continue_to_pair_button").performScrollTo().performClick()

        // 4. Pair EyePath Device (device views image visible)
        composeTestRule.onNodeWithContentDescription(
            "EyePath wearable device front, slim 15mm side with USB-C, LED and power button, and back pin and hook clip",
        ).performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithTag("connect_device_button").performScrollTo().performClick()
        composeTestRule.onNodeWithTag("paired_success_banner").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithTag("go_home_dashboard_button").performScrollTo().performClick()

        // 5. Home Dashboard (live-feed image visible) -> Voice Settings (Test Voice)
        composeTestRule.onNodeWithTag("home_live_feed_card").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithTag("home_voice_settings_button").performScrollTo().performClick()
        composeTestRule.onNodeWithTag("test_voice_button").performScrollTo().performClick()

        // 7. Active Navigation Map (ABU Samaru OSM/Esri map, Satellite toggle, GPS button, quick route)
        composeTestRule.onNodeWithTag("nav_tab_map").performClick()
        composeTestRule.onNodeWithTag("map_satellite_toggle").performScrollTo().performClick()
        composeTestRule.onNodeWithText("Esri World Imagery").assertIsDisplayed()
        composeTestRule.onNodeWithTag("map_gps_button").performClick()
        composeTestRule.onNodeWithTag("map_quick_route_library").performScrollTo().performClick()
        composeTestRule.onNodeWithText("To: Library").assertIsDisplayed()

        // 9. Hazard Alert illustration & resume
        composeTestRule.onNodeWithTag("preview_hazard_alert_button").performScrollTo().performClick()
        composeTestRule.onNodeWithTag("hazard_safe_resume_button").performScrollTo().performClick()

        // 10. Live AI Vision image & overlay
        composeTestRule.onNodeWithTag("nav_tab_vision").performClick()
        composeTestRule.onNodeWithContentDescription(
            "Wearable camera view of campus walkway with Meta SAM segmentation outlines and Meta DINO object labels",
        ).performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithTag("toggle_ai_overlay_button").performScrollTo().assertIsDisplayed()

        // 15. Settings & About image visible
        composeTestRule.onNodeWithTag("nav_tab_settings").performClick()
        composeTestRule.onNodeWithContentDescription(
            "EyePath wearable assistive navigation device worn on a shirt at ABU Samaru campus",
        ).performScrollTo().assertIsDisplayed()

        // 13. SOS Emergency via raised center SOS button
        composeTestRule.onNodeWithTag("sos_fab_button").performClick()
        composeTestRule.onNodeWithTag("sos_send_button").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun leafletMapAsset_loadsAbuSamaruWithoutApiKey() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertTrue(BuildConfig.VITE_GOOGLE_MAPS_API_KEY.isEmpty())

        val html = context.assets.open("leaflet/eyepath_map.html").bufferedReader().use { it.readText() }
        val css = context.assets.open("leaflet/leaflet.css").bufferedReader().use { it.readText() }
        val js = context.assets.open("leaflet/leaflet.js").bufferedReader().use { it.readText() }

        assertTrue(css.isNotEmpty() && js.isNotEmpty())
        assertTrue(html.contains("11.1512") && html.contains("7.6546"))
        assertTrue(html.contains("tile.openstreetmap.org"))
        assertTrue(html.contains("World_Imagery"))
        assertTrue(html.contains("Drainage") && html.contains("Steps") && html.contains("Hole"))
        assertTrue(html.contains("L.polyline"))
        assertTrue(html.contains("invalidateSize"))
    }
}
