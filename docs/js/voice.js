/* Central US English Speech Engine, Speech Recognition & Haptics */
(function () {
  const PREFERRED_US_VOICES = [
    "google us english",
    "microsoft aria",
    "microsoft jenny",
    "samantha",
    "alex",
  ];

  let cachedVoices = [];

  function loadVoices() {
    if (!("speechSynthesis" in window)) return [];
    const list = window.speechSynthesis.getVoices() || [];
    if (list.length > 0) cachedVoices = list;
    return cachedVoices;
  }

  if ("speechSynthesis" in window) {
    loadVoices();
    window.speechSynthesis.addEventListener("voiceschanged", loadVoices);
  }

  function normalizeTag(tag) {
    return String(tag || "").trim().replace(/_/g, "-").toLowerCase();
  }

  function selectExactUsVoice() {
    const voices = loadVoices();
    const exactUs = voices.filter((v) => {
      const lang = normalizeTag(v.lang);
      // Strictly en-US; never en-GB or en-NG.
      return lang === "en-us";
    });
    if (exactUs.length === 0) return null;

    for (const pref of PREFERRED_US_VOICES) {
      const match = exactUs.find((v) => v.name.toLowerCase().includes(pref));
      if (match) return match;
    }
    return exactUs[0];
  }

  function formatForSpeech(text) {
    return String(text || "")
      .replace(/\bmetres\b/gi, "meters")
      .replace(/\bmillimetres\b/gi, "millimeters")
      .replace(/\bcentre\b/gi, "center")
      .replace(/\bbehaviour\b/gi, "behavior")
      .replace(/\bcancelled\b/gi, "canceled")
      .replace(/(\d+(?:\.\d+)?)\s*m\b/g, "$1 meters")
      .replace(/\bGPS\b/g, "G P S")
      .replace(/\bSOS\b/g, "S O S")
      .replace(/±/g, "plus or minus ")
      .replace(/·/g, ", ");
  }

  function speak(text, options) {
    const opts = options || {};
    const announcer = document.getElementById("ep-live-announcer");
    if (announcer) {
      announcer.textContent = "";
      setTimeout(() => { announcer.textContent = text; }, 20);
    }

    if (opts.audioMode === "VIBRATION_ONLY") {
      return { spoken: false, voiceName: "Vibration Only" };
    }

    if (!("speechSynthesis" in window)) {
      return { spoken: false, voiceName: "Unavailable" };
    }

    try {
      window.speechSynthesis.cancel();
      const utterance = new SpeechSynthesisUtterance(formatForSpeech(text));
      const requestedTag = normalizeTag(opts.localeTag || "en-US");
      const useEnglishUs = !requestedTag || requestedTag.startsWith("en");

      if (useEnglishUs) {
        utterance.lang = "en-US";
        const voice = selectExactUsVoice();
        if (voice) utterance.voice = voice;
      } else {
        utterance.lang = opts.localeTag;
        const voices = loadVoices();
        const exact = voices.find((v) => normalizeTag(v.lang) === requestedTag);
        if (exact) utterance.voice = exact;
      }

      utterance.rate = typeof opts.rate === "number" ? opts.rate : 0.95;
      utterance.pitch = 1.0;

      window.speechSynthesis.speak(utterance);
      return {
        spoken: true,
        voiceName: utterance.voice ? utterance.voice.name : "en-US default",
      };
    } catch (_) {
      return { spoken: false, voiceName: "Error" };
    }
  }

  function vibrate(pattern, strength) {
    if (!("vibrate" in navigator)) return;
    const scale = strength === 1 ? 0.6 : strength === 2 ? 0.8 : 1.0;
    const arr = Array.isArray(pattern) ? pattern : [pattern || 120];
    const scaled = arr.map((ms) => Math.max(40, Math.round(ms * scale)));
    try {
      navigator.vibrate(scaled);
    } catch (_) {}
  }

  function startSpeechRecognition(onResult, onFallback) {
    const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
    if (!SpeechRecognition) {
      if (typeof onFallback === "function") onFallback();
      return null;
    }
    try {
      const recognition = new SpeechRecognition();
      recognition.lang = "en-US";
      recognition.interimResults = false;
      recognition.maxAlternatives = 1;
      recognition.onresult = (event) => {
        const transcript = event.results?.[0]?.[0]?.transcript || "";
        if (transcript && typeof onResult === "function") {
          onResult(transcript);
        }
      };
      recognition.onerror = () => {
        if (typeof onFallback === "function") onFallback();
      };
      recognition.start();
      return recognition;
    } catch (_) {
      if (typeof onFallback === "function") onFallback();
      return null;
    }
  }

  function getActiveUsVoiceLabel() {
    const v = selectExactUsVoice();
    return v ? `${v.name} (${v.lang})` : "English (US) (en-US)";
  }

  window.EyePathVoice = {
    speak,
    vibrate,
    formatForSpeech,
    startSpeechRecognition,
    getActiveUsVoiceLabel,
    selectExactUsVoice,
  };
})();
