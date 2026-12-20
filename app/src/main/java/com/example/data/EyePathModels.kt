package com.example.data

import com.example.R
import com.example.audio.HapticPattern

object EyePathDrawables {
    val ATMOSPHERIC_BG = R.drawable.img_eyepath_bg
    val DEVICE_CLIPPED = R.drawable.img_device_clipped
    val DEVICE_VIEWS = R.drawable.img_device_views
    val CAMPUS_WALKWAY_VISION = R.drawable.img_campus_walkway
}

enum class VoiceLanguage(
    val displayName: String,
    val shortCode: String,
    val localeTag: String,
    val sampleHazardText: String,
    val speechSample: String,
) {
    ENGLISH("English (US)", "EN-US", "en-US", "\"Hole ahead, move right.\"", "Hole ahead, move right."),
    HAUSA("Hausa", "HA", "ha", "\"Rami a gaba, koma dama.\"", "Rami a gaba, koma dama."),
    YORUBA("Yoruba", "YO", "yo", "\"Iho wa ni iwaju, yipada si apa otun.\"", "Iho wa ni iwaju, yipada si apa otun."),
    IGBO("Igbo", "IG", "ig", "\"Oghere di n'ihu, gaa n'aka nri.\"", "Oghere di n ihu, gaa n aka nri."),
    PIDGIN("Nigerian Pidgin", "PCM", "en-US", "\"Hole dey for front, shift go right.\"", "Hole dey for front, shift go right."),
}

enum class TextSizeOption(val label: String, val scale: Float) {
    LARGE("Large", 0.94f),
    EXTRA_LARGE("Extra Large", 1.0f),
    MAX("Max", 1.12f),
}

enum class VisionProfile(val title: String, val subtitle: String) {
    TOTALLY_BLIND("Totally Blind", "Voice-first, vibration & screen reader"),
    LOW_VISION("Low Vision", "Large text, high contrast & clear icons"),
    HELPER_FAMILY("Family, Lecturer, or Helper", "Receive SOS & live location with consent"),
}

enum class AudioOutputMode(val label: String) {
    EARPHONE("Earphone"),
    LOUDSPEAKER("Loudspeaker"),
    SHORT_VOICE_VIBE("Short Voice + Vibe"),
    VIBRATION_ONLY("Vibration Only"),
}

enum class WarningDistanceOption(val label: String, val meters: Int) {
    NEAR_2M("Near (2 meters)", 2),
    FAR_5M("Far (5 meters)", 5),
}

enum class PlaceCategory(val label: String) {
    ALL("All"),
    LECTURE_HALLS("Lecture Halls"),
    HOSTELS("Hostels"),
    TOILETS("Toilets"),
    GATES_BUS("Gates & Bus"),
}

enum class HelperStatus(val label: String) {
    SAFE("Safe"),
    NAVIGATING("Navigating"),
    HAZARD_ALERT("Hazard Alert"),
    SOS("SOS"),
}

data class CampusPlace(
    val id: String,
    val tag: String,
    val shortTitle: String,
    val fullName: String,
    val category: PlaceCategory,
    val distanceMeters: Int,
    val walkMinutes: Int,
    val nextTurnDistanceMeters: Int,
    val nextTurnInstruction: String,
    val followUpInstruction: String,
    val latitude: Double,
    val longitude: Double,
)

data class HazardVariant(
    val id: String,
    val title: String,
    val distanceMetersLabel: String,
    val compactDetails: String,
    val vibrationLabel: String,
    val severity: HazardSeverity,
    val hapticPattern: HapticPattern,
    val spokenWarning: String,
)

enum class HazardSeverity {
    DANGER,
    CAUTION,
    INFO,
}

object EyePathSampleData {
    const val ABU_SAMARU_LAT = 11.1512
    const val ABU_SAMARU_LNG = 7.6546
    const val TEST_VOICE_MESSAGE =
        "EyePath is ready. Drainage on your right, two meters ahead. Move left and continue straight."

    val places: List<CampusPlace> = listOf(
        CampusPlace(
            id = "slt",
            tag = "Saved · Lecture Hall",
            shortTitle = "Lecture Hall",
            fullName = "SLT Main Lecture Theatre",
            category = PlaceCategory.LECTURE_HALLS,
            distanceMeters = 140,
            walkMinutes = 2,
            nextTurnDistanceMeters = 15,
            nextTurnInstruction = "Turn right in 15 meters",
            followUpInstruction = "Then walk straight 125m to SLT Main Lecture Theatre.",
            latitude = 11.1524,
            longitude = 7.6558,
        ),
        CampusPlace(
            id = "library",
            tag = "Recent · Library",
            shortTitle = "Library",
            fullName = "Kashim Ibrahim Library",
            category = PlaceCategory.LECTURE_HALLS,
            distanceMeters = 280,
            walkMinutes = 4,
            nextTurnDistanceMeters = 25,
            nextTurnInstruction = "Walk straight 25 meters, then keep left",
            followUpInstruction = "Follow tactile walkway 255m to Kashim Ibrahim Library entrance.",
            latitude = 11.1531,
            longitude = 7.6537,
        ),
        CampusPlace(
            id = "engineering",
            tag = "Faculty Building",
            shortTitle = "Engineering",
            fullName = "Faculty of Engineering",
            category = PlaceCategory.LECTURE_HALLS,
            distanceMeters = 350,
            walkMinutes = 5,
            nextTurnDistanceMeters = 30,
            nextTurnInstruction = "Turn left in 30 meters",
            followUpInstruction = "Continue past the roundabout 320m to Faculty of Engineering.",
            latitude = 11.1502,
            longitude = 7.6529,
        ),
        CampusPlace(
            id = "hostel",
            tag = "Student Residence",
            shortTitle = "Hostel",
            fullName = "Suleiman Hall Hostel",
            category = PlaceCategory.HOSTELS,
            distanceMeters = 420,
            walkMinutes = 6,
            nextTurnDistanceMeters = 20,
            nextTurnInstruction = "Turn left in 20 meters",
            followUpInstruction = "Walk along the shaded path 400m to Suleiman Hall gate.",
            latitude = 11.1494,
            longitude = 7.6562,
        ),
        CampusPlace(
            id = "toilet",
            tag = "Accessible Restroom",
            shortTitle = "Toilet",
            fullName = "SLT Ground Floor Restroom",
            category = PlaceCategory.TOILETS,
            distanceMeters = 65,
            walkMinutes = 1,
            nextTurnDistanceMeters = 10,
            nextTurnInstruction = "Turn right in 10 meters",
            followUpInstruction = "Step inside main corridor 55m to accessible restroom.",
            latitude = 11.1518,
            longitude = 7.6552,
        ),
        CampusPlace(
            id = "main_gate",
            tag = "Gate & Bus Stop",
            shortTitle = "Main Gate",
            fullName = "ABU Main Gate Bus Stop",
            category = PlaceCategory.GATES_BUS,
            distanceMeters = 610,
            walkMinutes = 8,
            nextTurnDistanceMeters = 45,
            nextTurnInstruction = "Continue straight 45 meters",
            followUpInstruction = "Follow main campus avenue 565m to ABU Main Gate Bus Stop.",
            latitude = 11.1479,
            longitude = 7.6574,
        ),
    )

    val hazards: List<HazardVariant> = listOf(
        HazardVariant(
            id = "hole",
            title = "Hole ahead, move right",
            distanceMetersLabel = "1.8 meters",
            compactDetails = "1.8m · 3 fast pulses",
            vibrationLabel = "Vibration: 3 fast pulses (Urgent)",
            severity = HazardSeverity.DANGER,
            hapticPattern = HapticPattern.URGENT_THREE_PULSES,
            spokenWarning = "Warning! Hole ahead, 1.8 meters. Move right.",
        ),
        HazardVariant(
            id = "steps",
            title = "Steps ahead, slow down",
            distanceMetersLabel = "2.2 meters",
            compactDetails = "2.2m · 2 short vibration pulses",
            vibrationLabel = "Vibration: 2 short pulses (Caution)",
            severity = HazardSeverity.CAUTION,
            hapticPattern = HapticPattern.TWO_SHORT_PULSES,
            spokenWarning = "Caution! Steps ahead, 2.2 meters. Slow down.",
        ),
        HazardVariant(
            id = "drain",
            title = "Open drain ahead, move left",
            distanceMetersLabel = "1.5 meters",
            compactDetails = "1.5m · 3 fast pulses",
            vibrationLabel = "Vibration: 3 fast pulses (Urgent)",
            severity = HazardSeverity.DANGER,
            hapticPattern = HapticPattern.URGENT_THREE_PULSES,
            spokenWarning = "Warning! Open drain ahead, 1.5 meters. Move left.",
        ),
        HazardVariant(
            id = "person",
            title = "Person ahead, keep left",
            distanceMetersLabel = "3.0 meters",
            compactDetails = "3.0m · 1 gentle pulse",
            vibrationLabel = "Vibration: 1 gentle pulse",
            severity = HazardSeverity.INFO,
            hapticPattern = HapticPattern.ONE_GENTLE_PULSE,
            spokenWarning = "Person ahead, 3 meters. Keep left.",
        ),
        HazardVariant(
            id = "vehicle",
            title = "Vehicle approaching, stop",
            distanceMetersLabel = "4.5 meters",
            compactDetails = "4.5m · Continuous pulse",
            vibrationLabel = "Vibration: Continuous urgent pulse",
            severity = HazardSeverity.DANGER,
            hapticPattern = HapticPattern.CONTINUOUS_ALERT,
            spokenWarning = "Danger! Vehicle approaching, 4.5 meters. Stop immediately.",
        ),
    )
}
