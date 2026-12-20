/* EyePath Web App Controller — State, Hash Routing, localStorage & GPS */
(function () {
  const data = window.EyePathData;
  const voice = window.EyePathVoice;
  const mapCtrl = window.EyePathMap;
  const screens = window.EyePathScreens;

  const STORAGE_KEY = "eyepath_web_prefs_v1";

  const defaultPrefs = {
    language: "ENGLISH",
    textSize: "EXTRA_LARGE",
    highContrast: true,
    voiceSpeed: 0.95,
    visionProfile: "TOTALLY_BLIND",
    userName: "Sadiq Abdullahi",
    emergencyContact: "+234 803 456 7890",
    audioMode: "EARPHONE",
    warningDistance: "NEAR_2M",
    vibrationStrength: 3,
    helperOverlay: true,
    privacyActive: true,
  };

  function loadPrefs() {
    try {
      const saved = JSON.parse(localStorage.getItem(STORAGE_KEY) || "{}");
      return Object.assign({}, defaultPrefs, saved);
    } catch (_) {
      return Object.assign({}, defaultPrefs);
    }
  }

  function savePrefs() {
    const payload = {
      language: state.language,
      textSize: state.textSize,
      highContrast: state.highContrast,
      voiceSpeed: state.voiceSpeed,
      visionProfile: state.visionProfile,
      userName: state.userName,
      emergencyContact: state.emergencyContact,
      audioMode: state.audioMode,
      warningDistance: state.warningDistance,
      vibrationStrength: state.vibrationStrength,
      helperOverlay: state.helperOverlay,
      privacyActive: state.privacyActive,
    };
    try { localStorage.setItem(STORAGE_KEY, JSON.stringify(payload)); } catch (_) {}
  }

  const prefs = loadPrefs();
  const state = Object.assign({}, prefs, {
    route: "landing",
    btGranted: false,
    micGranted: false,
    gpsGranted: false,
    deviceConnected: false,
    deviceBattery: 87,
    userLat: 11.1508,
    userLng: 7.6542,
    gpsStatus: "GPS ±3m · ABU Samaru",
    isSatellite: false,
    searchQuery: "",
    category: "ALL",
    isVoiceSearching: false,
    offlineMapStatus: "Ready",
    activeDest: data.places[0],
    remainingMeters: data.places[0].distanceMeters,
    remainingEtaMin: data.places[0].walkMinutes,
    isPaused: false,
    activeHazard: data.hazards[0],
    sosSent: false,
    helperStatus: "SAFE",
    feedbackDraft: "",
  });

  let walkTimer = null;
  let toastTimer = null;

  function showToast(msg) {
    const el = document.getElementById("ep-toast");
    if (!el) return;
    el.textContent = msg;
    el.hidden = false;
    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => { el.hidden = true; }, 2800);
  }

  function speakText(text, localeTag) {
    const langObj = data.languages.find((l) => l.id === state.language) || data.languages[0];
    return voice.speak(text, {
      localeTag: localeTag || langObj.localeTag || "en-US",
      rate: state.voiceSpeed,
      audioMode: state.audioMode,
    });
  }

  function applyBodyTheme() {
    document.body.classList.remove("text-large", "text-extra_large", "text-max");
    document.body.classList.add(`text-${state.textSize.toLowerCase()}`);
    document.body.classList.toggle("high-contrast", Boolean(state.highContrast));
    const scrim = document.getElementById("ep-bg-scrim");
    if (scrim) scrim.classList.toggle("hazard-scrim", state.route === "hazard_alert");
  }

  function getRouteFromHash() {
    const raw = (window.location.hash || "").replace(/^#\/?/, "").trim();
    return screens[raw] ? raw : "landing";
  }

  function navigate(route, pushHash) {
    const target = screens[route] ? route : "landing";
    if (target !== state.route && !isMapRoute(target)) {
      mapCtrl.cleanup();
    }
    state.route = target;
    if (pushHash !== false && window.location.hash !== `#/${target}`) {
      window.location.hash = `#/${target}`;
    }
    render();
    window.scrollTo({ top: 0, behavior: "instant" });
  }

  function isMapRoute(route) {
    return route === "active_nav" || route === "active_nav_dark" || route === "helper_view";
  }

  function getMapId(route) {
    if (route === "active_nav") return "eyepath-map-active";
    if (route === "active_nav_dark") return "eyepath-map-dark";
    if (route === "helper_view") return "eyepath-map-helper";
    return null;
  }

  function startWalkSimulation() {
    clearInterval(walkTimer);
    walkTimer = setInterval(() => {
      if (state.isPaused || state.remainingMeters <= 10) return;
      if (state.route !== "active_nav" && state.route !== "active_nav_dark") return;
      state.remainingMeters = Math.max(10, state.remainingMeters - 5);
      state.remainingEtaMin = Math.max(1, Math.floor(state.remainingMeters / 70) + 1);
      const sub = document.querySelector(".ep-topbar-sub");
      if (sub && state.route === "active_nav") {
        sub.textContent = `${state.remainingMeters}m left · ETA ${state.remainingEtaMin} min`;
      }
    }, 4500);
  }

  function requestGpsAndRecenter() {
    if (!("geolocation" in navigator)) {
      state.gpsStatus = "GPS Campus Anchor · ABU Samaru";
      showToast("Geolocation unavailable — centered on ABU Samaru campus.");
      mapCtrl.recenter(data.ABU_SAMARU_LAT, data.ABU_SAMARU_LNG, 16);
      speakText("Map centered on Ahmadu Bello University Samaru Campus.");
      return;
    }

    showToast("Requesting live GPS location...");
    navigator.geolocation.getCurrentPosition(
      (pos) => {
        state.gpsGranted = true;
        state.userLat = pos.coords.latitude;
        state.userLng = pos.coords.longitude;
        state.gpsStatus = `GPS Live (${state.userLat.toFixed(4)}, ${state.userLng.toFixed(4)})`;
        voice.vibrate(100, state.vibrationStrength);
        speakText("Map centered on your live GPS location.");
        showToast("Centered on your live GPS location.");
        render();
        mapCtrl.recenter(state.userLat, state.userLng, 16);
      },
      () => {
        state.gpsGranted = false;
        state.gpsStatus = "GPS Campus Anchor · ABU Samaru";
        speakText("Location permission denied. Centered on Ahmadu Bello University Samaru Campus.");
        showToast("Centered on ABU Samaru campus (11.1512, 7.6546).");
        render();
        mapCtrl.recenter(data.ABU_SAMARU_LAT, data.ABU_SAMARU_LNG, 16);
      },
      { enableHighAccuracy: true, timeout: 8000 }
    );
  }

  function render() {
    applyBodyTheme();
    const app = document.getElementById("ep-app");
    if (!app) return;
    const renderer = screens[state.route] || screens.landing;
    app.innerHTML = renderer(state);

    const mapId = getMapId(state.route);
    if (mapId) {
      mapCtrl.mount(mapId, {
        userLat: state.userLat,
        userLng: state.userLng,
        activeDest: state.activeDest,
        isSatellite: state.isSatellite,
        highContrastMap: state.route === "active_nav_dark",
      });
    }
  }

  function handleClick(e) {
    const el = e.target.closest("[data-action]");
    if (!el) return;
    const action = el.dataset.action;

    if (action === "nav") {
      navigate(el.dataset.route);
      return;
    }
    if (action === "back") {
      if (window.history.length > 1) window.history.back();
      else navigate("home");
      return;
    }
    if (action === "read") {
      speakText(el.dataset.speech || "");
      return;
    }
    if (action === "listen-sample") {
      speakText(el.dataset.speech || "", el.dataset.locale || "en-US");
      return;
    }
    if (action === "select-lang") {
      state.language = el.dataset.id;
      savePrefs();
      const lang = data.languages.find((l) => l.id === state.language);
      if (lang) speakText(`${lang.displayName} selected.`, lang.localeTag);
      render();
      return;
    }
    if (action === "select-text-size") {
      state.textSize = el.dataset.id;
      savePrefs();
      speakText(`Text size set to ${state.textSize.replace("_", " ").toLowerCase()}.`);
      render();
      return;
    }
    if (action === "select-profile") {
      state.visionProfile = el.dataset.id;
      savePrefs();
      render();
      return;
    }
    if (action === "grant-bt") {
      state.btGranted = true;
      showToast("Bluetooth permission enabled.");
      render();
      return;
    }
    if (action === "grant-mic") {
      state.micGranted = true;
      showToast("Microphone permission enabled for English (US).");
      render();
      return;
    }
    if (action === "connect-device") {
      state.deviceConnected = true;
      voice.vibrate([120, 80, 120], state.vibrationStrength);
      speakText("EyePath Clip connected. Battery 87 percent, ready to guide you.");
      showToast("EyePath Clip paired!");
      render();
      return;
    }
    if (action === "start-route") {
      const place = data.places.find((p) => p.id === el.dataset.id);
      if (!place) return;
      state.activeDest = place;
      state.remainingMeters = place.distanceMeters;
      state.remainingEtaMin = place.walkMinutes;
      state.isPaused = false;
      state.helperStatus = "NAVIGATING";
      startWalkSimulation();
      speakText(`Starting navigation to ${place.fullName}. ${place.nextTurnInstruction}.`);
      navigate("active_nav");
      return;
    }
    if (action === "select-category") {
      state.category = el.dataset.id;
      render();
      return;
    }
    if (action === "voice-search") {
      state.isVoiceSearching = true;
      render();
      voice.startSpeechRecognition(
        (spoken) => {
          state.isVoiceSearching = false;
          state.searchQuery = spoken;
          state.category = "ALL";
          const match = data.places.find(
            (p) =>
              p.fullName.toLowerCase().includes(spoken.toLowerCase()) ||
              p.shortTitle.toLowerCase().includes(spoken.toLowerCase())
          );
          if (match) {
            state.activeDest = match;
            state.remainingMeters = match.distanceMeters;
            state.remainingEtaMin = match.walkMinutes;
            speakText(`Found ${match.fullName}. Starting route.`);
            navigate("active_nav");
          } else {
            speakText(`Showing results for ${spoken}.`);
            render();
          }
        },
        () => {
          state.isVoiceSearching = false;
          state.searchQuery = "Library";
          state.category = "ALL";
          speakText("Voice search matched Kashim Ibrahim Library.");
          showToast("Voice search: matched Library");
          render();
        }
      );
      return;
    }
    if (action === "update-offline-map") {
      state.offlineMapStatus = "Updated just now";
      speakText("Offline campus map package updated.");
      showToast("Offline campus map updated.");
      render();
      return;
    }
    if (action === "toggle-satellite") {
      state.isSatellite = !state.isSatellite;
      speakText(state.isSatellite ? "Satellite view enabled." : "Street map view enabled.");
      render();
      return;
    }
    if (action === "gps-recenter") {
      requestGpsAndRecenter();
      return;
    }
    if (action === "toggle-pause") {
      state.isPaused = !state.isPaused;
      speakText(state.isPaused ? "Navigation paused." : `Navigation resumed. ${state.activeDest.nextTurnInstruction}.`);
      render();
      return;
    }
    if (action === "end-nav") {
      clearInterval(walkTimer);
      state.isPaused = false;
      state.helperStatus = "SAFE";
      speakText("Navigation ended.");
      navigate("home");
      return;
    }
    if (action === "preview-hazard") {
      voice.vibrate(state.activeHazard.hapticPattern, state.vibrationStrength);
      speakText(state.activeHazard.spokenWarning);
      navigate("hazard_alert");
      return;
    }
    if (action === "select-hazard") {
      const h = data.hazards.find((item) => item.id === el.dataset.id);
      if (!h) return;
      state.activeHazard = h;
      state.helperStatus = "HAZARD_ALERT";
      voice.vibrate(h.hapticPattern, state.vibrationStrength);
      speakText(h.spokenWarning);
      render();
      return;
    }
    if (action === "repeat-hazard") {
      voice.vibrate(state.activeHazard.hapticPattern, state.vibrationStrength);
      speakText(state.activeHazard.spokenWarning);
      return;
    }
    if (action === "safe-resume") {
      state.helperStatus = "NAVIGATING";
      voice.vibrate(100, state.vibrationStrength);
      speakText("Resuming safe navigation.");
      navigate("active_nav");
      return;
    }
    if (action === "toggle-overlay") {
      state.helperOverlay = !state.helperOverlay;
      savePrefs();
      speakText(state.helperOverlay ? "AI visual overlay on." : "AI visual overlay off.");
      render();
      return;
    }
    if (action === "toggle-privacy") {
      state.privacyActive = !state.privacyActive;
      savePrefs();
      speakText(state.privacyActive ? "On-device privacy active." : "Diagnostic preview enabled.");
      render();
      return;
    }
    if (action === "test-voice") {
      voice.vibrate([120, 80, 120], state.vibrationStrength);
      const res = speakText(data.TEST_VOICE_MESSAGE, "en-US");
      showToast(`Speaking (${res.voiceName}) · rate ${state.voiceSpeed.toFixed(2)}x`);
      return;
    }
    if (action === "preview-speed") {
      speakText(`EyePath voice speed is set to ${state.voiceSpeed.toFixed(2)} times.`, "en-US");
      return;
    }
    if (action === "select-audio") {
      state.audioMode = el.dataset.id;
      savePrefs();
      if (state.audioMode === "VIBRATION_ONLY") {
        voice.vibrate([140, 100, 140], state.vibrationStrength);
      } else {
        const mode = data.audioModes.find((m) => m.id === state.audioMode);
        if (mode) speakText(`Audio output set to ${mode.label}.`);
      }
      render();
      return;
    }
    if (action === "select-distance") {
      state.warningDistance = el.dataset.id;
      savePrefs();
      const dObj = data.warningDistances.find((w) => w.id === state.warningDistance);
      if (dObj) speakText(`Warning distance set to ${dObj.label}.`);
      render();
      return;
    }
    if (action === "select-vibe") {
      state.vibrationStrength = Number(el.dataset.id) || 3;
      savePrefs();
      voice.vibrate([160, 80, 160], state.vibrationStrength);
      render();
      return;
    }
    if (action === "calibrate-device") {
      voice.vibrate([120, 80, 120], state.vibrationStrength);
      speakText("Sensors calibrated and healthy.");
      showToast("EyePath sensors calibrated.");
      return;
    }
    if (action === "find-device") {
      voice.vibrate([200, 100, 200], state.vibrationStrength);
      speakText("Playing chime on your EyePath Clip.");
      showToast("Ringing EyePath Clip...");
      return;
    }
    if (action === "trigger-sos") {
      state.sosSent = true;
      state.helperStatus = "SOS";
      voice.vibrate([400, 100, 400, 100, 400], 3);
      speakText("Emergency SOS alert sent with your live GPS location.");
      showToast("SOS alert sent!");
      render();
      return;
    }
    if (action === "cancel-sos") {
      state.sosSent = false;
      state.helperStatus = "SAFE";
      speakText("SOS alert canceled.");
      showToast("SOS alert canceled.");
      render();
      return;
    }
    if (action === "select-helper-status") {
      state.helperStatus = el.dataset.id;
      render();
      return;
    }
    if (action === "send-feedback") {
      if (!state.feedbackDraft.trim()) {
        showToast("Please type a short message first.");
        return;
      }
      state.feedbackDraft = "";
      speakText("Thank you. Your feedback has been saved.");
      showToast("Feedback saved locally. Thank you!");
      render();
      return;
    }
    if (action === "copy-share-link") {
      const url = window.location.href.split("#")[0];
      if (navigator.clipboard && navigator.clipboard.writeText) {
        navigator.clipboard.writeText(url).then(
          () => showToast("Share link copied to clipboard!"),
          () => showToast(url)
        );
      } else {
        showToast(url);
      }
    }
  }

  function handleInput(e) {
    const el = e.target;
    const action = el.dataset && el.dataset.action;
    if (!action) return;

    if (action === "toggle-contrast") {
      state.highContrast = Boolean(el.checked);
      savePrefs();
      applyBodyTheme();
      return;
    }
    if (action === "voice-speed") {
      state.voiceSpeed = Number(el.value) || 0.95;
      savePrefs();
      const pill = el.parentElement?.querySelector(".ep-pill");
      if (pill) pill.textContent = `${state.voiceSpeed.toFixed(2)}x`;
      return;
    }
    if (action === "user-name") {
      state.userName = el.value;
      savePrefs();
      return;
    }
    if (action === "emergency-contact") {
      state.emergencyContact = el.value;
      savePrefs();
      return;
    }
    if (action === "feedback-draft") {
      state.feedbackDraft = el.value;
      return;
    }
    if (action === "search-query") {
      state.searchQuery = el.value;
      const cursorPos = el.selectionStart;
      render();
      const input = document.getElementById("places-search-input");
      if (input) {
        input.focus();
        try { input.setSelectionRange(cursorPos, cursorPos); } catch (_) {}
      }
    }
  }

  window.addEventListener("hashchange", () => {
    const next = getRouteFromHash();
    if (next !== state.route) {
      navigate(next, false);
    }
  });

  window.addEventListener("resize", () => mapCtrl.invalidate());

  document.addEventListener("click", handleClick);
  document.addEventListener("input", handleInput);
  document.addEventListener("change", handleInput);

  state.route = getRouteFromHash();
  render();
})();
