package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import java.util.Locale

enum class HapticPattern {
    URGENT_THREE_PULSES,
    TWO_SHORT_PULSES,
    ONE_GENTLE_PULSE,
    CONTINUOUS_ALERT,
    CONFIRMATION,
}

class EyePathFeedbackEngine(context: Context) : TextToSpeech.OnInitListener {
    private val appContext = context.applicationContext
    private var tts: TextToSpeech? = null
    private var isReady = false
    private var pendingSpeech: PendingUtterance? = null
    private var preferredUsVoice: Voice? = null

    private data class PendingUtterance(
        val text: String,
        val rate: Float,
        val localeTag: String,
    )

    init {
        tts = TextToSpeech(appContext, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val engine = tts ?: return
            configureUsEnglishVoice(engine)
            engine.setPitch(1.0f)
            isReady = true
            pendingSpeech?.let { item ->
                pendingSpeech = null
                speak(
                    rawText = item.text,
                    rate = item.rate,
                    localeTag = item.localeTag,
                )
            }
        }
    }

    private fun configureUsEnglishVoice(engine: TextToSpeech) {
        engine.language = Locale.US
        val voices = runCatching { engine.voices?.toList().orEmpty() }.getOrDefault(emptyList())
        val exactUsVoices = voices.filter { voice ->
            voice.locale.language.equals("en", ignoreCase = true) &&
                voice.locale.country.equals("US", ignoreCase = true)
        }
        val preferredTokens = listOf("google", "aria", "jenny", "samantha", "alex", "en-us")
        val selected = exactUsVoices.firstOrNull { voice ->
            val nameLower = voice.name.lowercase(Locale.US)
            preferredTokens.any { token -> nameLower.contains(token) } && !voice.isNetworkConnectionRequired
        } ?: exactUsVoices.firstOrNull { voice ->
            val nameLower = voice.name.lowercase(Locale.US)
            preferredTokens.any { token -> nameLower.contains(token) }
        } ?: exactUsVoices.firstOrNull()

        if (selected != null) {
            preferredUsVoice = selected
            engine.voice = selected
        }
    }

    fun speak(
        rawText: String,
        rate: Float = 0.95f,
        audioOutputMode: String = "Earphone",
        localeTag: String = "en-US",
    ) {
        if (rawText.isBlank()) return
        if (audioOutputMode == "Vibration Only") {
            vibrate(HapticPattern.CONFIRMATION, strength = 2)
            return
        }
        val cleanText = formatForSpeech(rawText)
        if (!isReady) {
            pendingSpeech = PendingUtterance(cleanText, rate, localeTag)
            return
        }
        val engine = tts ?: return
        // Enforce US English (never en-GB or en-NG) when English is active
        if (localeTag.equals("en-US", ignoreCase = true) || localeTag.startsWith("en", ignoreCase = true)) {
            engine.language = Locale.US
            preferredUsVoice?.let { engine.voice = it } ?: configureUsEnglishVoice(engine)
        } else {
            val targetLocale = Locale.forLanguageTag(localeTag)
            val result = engine.setLanguage(targetLocale)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                engine.language = Locale.US
                preferredUsVoice?.let { engine.voice = it }
            }
        }
        engine.setPitch(1.0f)
        engine.setSpeechRate(rate.coerceIn(0.7f, 1.5f))
        engine.speak(cleanText, TextToSpeech.QUEUE_FLUSH, null, "eyepath_${System.currentTimeMillis()}")
    }

    fun stopSpeaking() {
        tts?.stop()
    }

    @Suppress("DEPRECATION")
    fun vibrate(pattern: HapticPattern, strength: Int = 3) {
        val vibrator: Vibrator? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val manager = appContext.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            manager?.defaultVibrator
        } else {
            appContext.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }
        if (vibrator == null || !vibrator.hasVibrator()) return

        val amplitudeFactor = when (strength.coerceIn(1, 3)) {
            1 -> 90
            2 -> 170
            else -> 255
        }

        val timings = when (pattern) {
            HapticPattern.URGENT_THREE_PULSES -> longArrayOf(0, 140, 80, 140, 80, 180)
            HapticPattern.TWO_SHORT_PULSES -> longArrayOf(0, 130, 100, 130)
            HapticPattern.ONE_GENTLE_PULSE -> longArrayOf(0, 160)
            HapticPattern.CONTINUOUS_ALERT -> longArrayOf(0, 480)
            HapticPattern.CONFIRMATION -> longArrayOf(0, 80)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val amplitudes = when (pattern) {
                HapticPattern.URGENT_THREE_PULSES -> intArrayOf(0, amplitudeFactor, 0, amplitudeFactor, 0, amplitudeFactor)
                HapticPattern.TWO_SHORT_PULSES -> intArrayOf(0, amplitudeFactor, 0, amplitudeFactor)
                HapticPattern.ONE_GENTLE_PULSE -> intArrayOf(0, (amplitudeFactor * 0.7f).toInt().coerceAtLeast(50))
                HapticPattern.CONTINUOUS_ALERT -> intArrayOf(0, amplitudeFactor)
                HapticPattern.CONFIRMATION -> intArrayOf(0, (amplitudeFactor * 0.6f).toInt().coerceAtLeast(45))
            }
            val effect = VibrationEffect.createWaveform(timings, amplitudes, -1)
            val attrs = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
                .build()
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                vibrator.vibrate(effect)
            } else {
                vibrator.vibrate(effect, attrs)
            }
        } else {
            vibrator.vibrate(timings, -1)
        }
    }

    fun formatForSpeech(text: String): String {
        return text
            .replace(Regex("""±\s*(\d+(?:\.\d+)?)\s*m\b""", RegexOption.IGNORE_CASE), "about $1 meters")
            .replace(Regex("""(\d+(?:\.\d+)?)\s*m\b""", RegexOption.IGNORE_CASE), "$1 meters")
            .replace(Regex("""\bfps\b""", RegexOption.IGNORE_CASE), "frames per second")
            .replace("GPS", "G P S")
            .replace("SOS", "S O S")
            .replace("·", ", ")
            .replace(Regex("""\s+"""), " ")
            .trim()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
