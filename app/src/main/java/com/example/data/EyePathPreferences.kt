package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.eyePathDataStore: DataStore<Preferences> by preferencesDataStore(name = "eyepath_prefs")

data class StoredSettings(
    val language: VoiceLanguage = VoiceLanguage.ENGLISH,
    val textSize: TextSizeOption = TextSizeOption.EXTRA_LARGE,
    val highContrastMode: Boolean = true,
    val voiceSpeed: Float = 0.95f,
    val visionProfile: VisionProfile = VisionProfile.TOTALLY_BLIND,
    val userName: String = "Sadiq Abdullahi",
    val emergencyContact: String = "+234 803 456 7890",
    val audioOutput: AudioOutputMode = AudioOutputMode.EARPHONE,
    val warningDistance: WarningDistanceOption = WarningDistanceOption.NEAR_2M,
    val vibrationStrength: Int = 3,
    val helperOverlayEnabled: Boolean = true,
    val privacyActive: Boolean = true,
)

class EyePathPreferencesRepository(context: Context) {
    private val dataStore = context.applicationContext.eyePathDataStore

    private object Keys {
        val LANGUAGE = stringPreferencesKey("language")
        val TEXT_SIZE = stringPreferencesKey("text_size")
        val HIGH_CONTRAST = booleanPreferencesKey("high_contrast")
        val VOICE_SPEED = floatPreferencesKey("voice_speed")
        val VISION_PROFILE = stringPreferencesKey("vision_profile")
        val USER_NAME = stringPreferencesKey("user_name")
        val EMERGENCY_CONTACT = stringPreferencesKey("emergency_contact")
        val AUDIO_OUTPUT = stringPreferencesKey("audio_output")
        val WARNING_DISTANCE = stringPreferencesKey("warning_distance")
        val VIBRATION_STRENGTH = intPreferencesKey("vibration_strength")
        val HELPER_OVERLAY = booleanPreferencesKey("helper_overlay")
        val PRIVACY_ACTIVE = booleanPreferencesKey("privacy_active")
    }

    val settingsFlow: Flow<StoredSettings> = dataStore.data.map { prefs ->
        StoredSettings(
            language = prefs[Keys.LANGUAGE]?.let { runCatching { VoiceLanguage.valueOf(it) }.getOrNull() }
                ?: VoiceLanguage.ENGLISH,
            textSize = prefs[Keys.TEXT_SIZE]?.let { runCatching { TextSizeOption.valueOf(it) }.getOrNull() }
                ?: TextSizeOption.EXTRA_LARGE,
            highContrastMode = prefs[Keys.HIGH_CONTRAST] ?: true,
            voiceSpeed = prefs[Keys.VOICE_SPEED] ?: 0.95f,
            visionProfile = prefs[Keys.VISION_PROFILE]?.let { runCatching { VisionProfile.valueOf(it) }.getOrNull() }
                ?: VisionProfile.TOTALLY_BLIND,
            userName = prefs[Keys.USER_NAME] ?: "Sadiq Abdullahi",
            emergencyContact = prefs[Keys.EMERGENCY_CONTACT] ?: "+234 803 456 7890",
            audioOutput = prefs[Keys.AUDIO_OUTPUT]?.let { runCatching { AudioOutputMode.valueOf(it) }.getOrNull() }
                ?: AudioOutputMode.EARPHONE,
            warningDistance = prefs[Keys.WARNING_DISTANCE]?.let { runCatching { WarningDistanceOption.valueOf(it) }.getOrNull() }
                ?: WarningDistanceOption.NEAR_2M,
            vibrationStrength = prefs[Keys.VIBRATION_STRENGTH] ?: 3,
            helperOverlayEnabled = prefs[Keys.HELPER_OVERLAY] ?: true,
            privacyActive = prefs[Keys.PRIVACY_ACTIVE] ?: true,
        )
    }

    suspend fun updateLanguage(language: VoiceLanguage) {
        dataStore.edit { it[Keys.LANGUAGE] = language.name }
    }

    suspend fun updateTextSize(textSize: TextSizeOption) {
        dataStore.edit { it[Keys.TEXT_SIZE] = textSize.name }
    }

    suspend fun updateHighContrast(enabled: Boolean) {
        dataStore.edit { it[Keys.HIGH_CONTRAST] = enabled }
    }

    suspend fun updateVoiceSpeed(speed: Float) {
        dataStore.edit { it[Keys.VOICE_SPEED] = speed.coerceIn(0.7f, 1.5f) }
    }

    suspend fun updateVisionProfile(profile: VisionProfile) {
        dataStore.edit { it[Keys.VISION_PROFILE] = profile.name }
    }

    suspend fun updateUserName(name: String) {
        dataStore.edit { it[Keys.USER_NAME] = name }
    }

    suspend fun updateEmergencyContact(phone: String) {
        dataStore.edit { it[Keys.EMERGENCY_CONTACT] = phone }
    }

    suspend fun updateAudioOutput(mode: AudioOutputMode) {
        dataStore.edit { it[Keys.AUDIO_OUTPUT] = mode.name }
    }

    suspend fun updateWarningDistance(distance: WarningDistanceOption) {
        dataStore.edit { it[Keys.WARNING_DISTANCE] = distance.name }
    }

    suspend fun updateVibrationStrength(strength: Int) {
        dataStore.edit { it[Keys.VIBRATION_STRENGTH] = strength.coerceIn(1, 3) }
    }

    suspend fun updateHelperOverlay(enabled: Boolean) {
        dataStore.edit { it[Keys.HELPER_OVERLAY] = enabled }
    }

    suspend fun updatePrivacyActive(enabled: Boolean) {
        dataStore.edit { it[Keys.PRIVACY_ACTIVE] = enabled }
    }
}
