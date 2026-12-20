/* All 15 EyePath Accessible Screens & Shared SVG Components */
(function () {
  const data = window.EyePathData;
  const voice = window.EyePathVoice;

  function esc(text) {
    return String(text == null ? "" : text)
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;")
      .replace(/'/g, "&#39;");
  }

  function logoSvg(size, showRays) {
    const rays = showRays
      ? `<line x1="60" y1="16" x2="60" y2="7" stroke="#FFB703" stroke-width="6" stroke-linecap="round"/>
         <line x1="38" y1="22" x2="33" y2="13" stroke="#FFB703" stroke-width="6" stroke-linecap="round"/>
         <line x1="82" y1="22" x2="87" y2="13" stroke="#FFB703" stroke-width="6" stroke-linecap="round"/>`
      : "";
    const petals = showRays
      ? [0, 45, 90, 135, 180, 225, 270, 315]
          .map((deg) => `<ellipse cx="60" cy="48" rx="4" ry="8" fill="#FFB703" transform="rotate(${deg} 60 66)"/>`)
          .join("")
      : `<circle cx="60" cy="66" r="16" fill="#FFB703"/>`;
    return `<svg width="${size}" height="${size}" viewBox="0 0 120 120" role="img" aria-label="EyePath circular blue iris and golden sunflower logo with curved arc">
      <path d="M22 44 C32 24 46 16 60 16 C74 16 88 24 98 44" fill="none" stroke="#FFB703" stroke-width="7" stroke-linecap="round"/>
      ${rays}
      <circle cx="60" cy="66" r="44" fill="#FFFFFF" stroke="#087FD6" stroke-width="5"/>
      <circle cx="60" cy="66" r="30" fill="#064E8A"/>
      <circle cx="60" cy="66" r="24" fill="#087FD6"/>
      ${petals}
      <circle cx="60" cy="66" r="11" fill="#07182E"/>
      <circle cx="66" cy="59" r="4.5" fill="#FFFFFF"/>
    </svg>`;
  }

  function hazardIllustrationSvg(hazardId) {
    let shape = `<ellipse cx="150" cy="54" rx="35" ry="17" fill="rgba(200,30,30,0.45)" stroke="#FFB703" stroke-width="3"/>`;
    if (hazardId === "steps") {
      shape = `<rect x="82" y="34" width="136" height="12" rx="4" fill="#FFB703"/>
               <rect x="82" y="52" width="136" height="12" rx="4" fill="rgba(255,183,3,0.75)"/>
               <rect x="82" y="70" width="136" height="12" rx="4" fill="rgba(255,183,3,0.45)"/>`;
    } else if (hazardId === "drain") {
      shape = `<rect x="195" y="12" width="60" height="84" rx="8" fill="rgba(200,30,30,0.45)" stroke="#C81E1E" stroke-width="3"/>
               <line x1="210" y1="22" x2="210" y2="86" stroke="#FFFFFF" stroke-width="2"/>
               <line x1="225" y1="22" x2="225" y2="86" stroke="#FFFFFF" stroke-width="2"/>
               <line x1="240" y1="22" x2="240" y2="86" stroke="#FFFFFF" stroke-width="2"/>`;
    }
    const detour =
      hazardId === "drain" || hazardId === "person"
        ? `M150 86 Q95 54 115 16`
        : `M150 86 Q205 54 185 16`;
    return `<svg viewBox="0 0 300 104" width="100%" style="max-height:112px;border-radius:16px;background:#07182E;border:1px solid #36485E" role="img" aria-label="Hazard path illustration showing obstacle and safe detour direction">
      <line x1="70" y1="98" x2="112" y2="8" stroke="#36485E" stroke-width="3" stroke-dasharray="6 5"/>
      <line x1="230" y1="98" x2="188" y2="8" stroke="#36485E" stroke-width="3" stroke-dasharray="6 5"/>
      ${shape}
      <path d="${detour}" fill="none" stroke="#FFB703" stroke-width="5" stroke-linecap="round"/>
      <circle cx="${hazardId === "drain" || hazardId === "person" ? 115 : 185}" cy="16" r="5" fill="#FFB703"/>
    </svg>`;
  }

  function sosBeaconSvg(sent) {
    const color = sent ? "#12805C" : "#C81E1E";
    const fill = sent ? "rgba(18,128,92,0.18)" : "rgba(200,30,30,0.18)";
    const alt = sent ? "Active live emergency GPS beacon graphic" : "Emergency SOS radar beacon illustration";
    return `<svg width="72" height="72" viewBox="0 0 72 72" role="img" aria-label="${alt}">
      <circle cx="36" cy="36" r="34" fill="${fill}"/>
      <circle cx="36" cy="36" r="27" fill="none" stroke="${color}" stroke-width="2.5" opacity="0.65"/>
      <circle cx="36" cy="36" r="17" fill="${color}"/>
      <circle cx="36" cy="36" r="6.5" fill="#FFFFFF"/>
    </svg>`;
  }

  function visionOverlaySvg() {
    return `<svg class="ep-vision-svg" viewBox="0 0 350 256" preserveAspectRatio="none" aria-hidden="true">
      <line x1="40" y1="250" x2="110" y2="120" stroke="#087FD6" stroke-width="4" stroke-dasharray="6 4"/>
      <line x1="310" y1="250" x2="235" y2="120" stroke="#087FD6" stroke-width="4" stroke-dasharray="6 4"/>
      <polygon points="55,195 125,188 135,225 45,230" fill="rgba(200,30,30,0.38)" stroke="#C81E1E" stroke-width="3"/>
      <rect x="42" y="162" width="156" height="24" rx="6" fill="#C81E1E"/>
      <text x="50" y="178" fill="#FFFFFF" font-size="11" font-weight="800" font-family="sans-serif">Hole · 1.8m Left · 96%</text>
      <polygon points="210,148 295,148 305,178 205,178" fill="rgba(255,183,3,0.38)" stroke="#FFB703" stroke-width="3"/>
      <rect x="186" y="122" width="148" height="22" rx="6" fill="#FFB703"/>
      <text x="194" y="137" fill="#07182E" font-size="11" font-weight="800" font-family="sans-serif">Steps · 3.4m · 92%</text>
      <rect x="155" y="65" width="38" height="62" rx="4" fill="rgba(8,127,214,0.24)" stroke="#087FD6" stroke-width="2.5"/>
      <rect x="118" y="42" width="132" height="20" rx="6" fill="#07182E"/>
      <text x="126" y="56" fill="#F7FAFC" font-size="10.5" font-weight="800" font-family="sans-serif">Person · 5.2m · 94%</text>
    </svg>`;
  }

  function stepDots(activeStep, total) {
    let html = "";
    for (let i = 1; i <= total; i++) {
      html += `<span class="ep-step-dot ${i === activeStep ? "active" : ""}"></span>`;
    }
    return `<div class="ep-steps-dots" aria-label="Step ${activeStep} of ${total}">${html}</div>`;
  }

  function readBtn(label, speechText) {
    return `<button class="ep-btn ep-btn-outline compact" data-action="read" data-speech="${esc(speechText)}" aria-label="${esc(label)} screen aloud">
      <span aria-hidden="true">🔊</span><span>${esc(label)}</span>
    </button>`;
  }

  function backBtn() {
    return `<button class="ep-btn ep-btn-outline compact" data-action="back" aria-label="Go back">
      <span aria-hidden="true">←</span><span>Back</span>
    </button>`;
  }

  function bottomNav(activeTab) {
    const items = [
      { id: "home", route: "home", icon: "🏠", label: "Home" },
      { id: "map", route: "active_nav", icon: "🗺️", label: "Map" },
      { id: "vision", route: "live_vision", icon: "👁️", label: "Vision" },
      { id: "places", route: "places", icon: "📍", label: "Places" },
      { id: "settings", route: "settings", icon: "⚙️", label: "Settings" },
    ];
    return `<nav class="ep-bottom-nav-wrap" aria-label="Primary navigation">
      <div class="ep-bottom-nav-inner">
        <button class="ep-sos-fab" data-action="nav" data-route="sos" aria-label="Open SOS Emergency screen">SOS</button>
        <div class="ep-bottom-bar">
          ${items
            .map(
              (item) => `<button class="ep-nav-item ${activeTab === item.id ? "active" : ""}" data-action="nav" data-route="${item.route}" aria-current="${activeTab === item.id ? "page" : "false"}">
              <span aria-hidden="true" style="font-size:18px;line-height:1">${item.icon}</span>
              <span>${item.label}</span>
            </button>`
            )
            .join("")}
        </div>
      </div>
    </nav>`;
  }

  function mapWidget(containerId, state, defaultBadge, compact) {
    const badge = window.EyePathMap.getBadgeLabel(state.isSatellite, defaultBadge);
    const darkClass = state.route === "active_nav_dark" && !state.isSatellite ? "dark-tiles" : "";
    return `<div class="ep-map-wrapper ${compact ? "compact" : ""} ${darkClass}">
      <div id="${containerId}" class="ep-map-canvas" role="region" aria-label="Interactive ABU Samaru campus map centered at 11.1512, 7.6546 showing route to ${esc(state.activeDest.fullName)}"></div>
      <div class="ep-map-controls-tl">
        <span class="ep-map-badge">${esc(badge)}</span>
      </div>
      <div class="ep-map-controls-tr">
        <button class="ep-map-chip-btn ${state.isSatellite ? "active" : ""}" data-action="toggle-satellite" aria-label="${state.isSatellite ? "Switch to OpenStreetMap street view" : "Switch to Esri satellite imagery"}">
          ${state.isSatellite ? "🗺️ Map" : "🛰️ Satellite"}
        </button>
        <button class="ep-map-chip-btn gps" data-action="gps-recenter" aria-label="Center map on your live GPS location" title="My GPS Location">
          ◎
        </button>
      </div>
    </div>`;
  }

  function renderTopBar(title, sub, leftHtml, rightHtml) {
    return `<header class="ep-topbar">
      <div class="ep-topbar-inner">
        <div class="ep-topbar-title-group">
          ${leftHtml || logoSvg(34, false)}
          <div style="min-width:0">
            <h1 class="ep-top-title">${esc(title)}</h1>
            ${sub ? `<div class="ep-topbar-sub">${esc(sub)}</div>` : ""}
          </div>
        </div>
        <div class="ep-row" style="gap:6px;flex-shrink:0">${rightHtml || ""}</div>
      </div>
    </header>`;
  }

  function firstName(full) {
    return String(full || "Friend").trim().split(/\s+/)[0] || "Friend";
  }

  function initials(full) {
    const parts = String(full || "EP").trim().split(/\s+/);
    return parts.slice(0, 2).map((p) => p[0] || "").join("").toUpperCase() || "EP";
  }

  const renderers = {
    // 1. Landing / Welcome
    landing() {
      return `<section class="ep-screen">
        <main class="ep-container" style="align-items:center">
          <div class="ep-utility-row" style="width:100%">
            ${readBtn("Read Screen", "Welcome to EyePath. Limited access should not mean limited opportunity. Wear the device, keep your phone in your pocket, and let the app be your eyes.")}
            <button class="ep-btn ep-btn-outline compact" data-action="nav" data-route="language" aria-label="Choose language">
              🌐 EN · HA · YO · IG
            </button>
          </div>

          <div class="ep-col" style="align-items:center;gap:8px;margin-top:4px">
            <div class="ep-logo-ring">${logoSvg(104, true)}</div>
            <h1 class="ep-display-lg ep-center">EyePath</h1>
          </div>

          <div class="ep-col ep-center" style="gap:6px">
            <p class="ep-h1 ep-gold">Limited access should not mean limited opportunity.</p>
            <p class="ep-body">Wear the device, keep your phone in your pocket, and let the app be your eyes.</p>
          </div>

          <div class="ep-card" style="width:100%">
            <div class="ep-media-box" style="height:176px">
              <img src="${data.drawables.deviceClipped}" alt="Slim EyePath wearable camera device (80 millimeters by 50 millimeters by 15 millimeters) clipped neatly to a shirt" />
            </div>
            <div class="ep-row between">
              <span class="ep-label-md">Device + GPS + Voice App</span>
              <span class="ep-pill gold-outline">15mm Slim</span>
            </div>
          </div>

          <div class="ep-col" style="width:100%;gap:10px">
            <button class="ep-btn ep-btn-light block lg" data-action="nav" data-route="language">→ Get Started</button>
            <button class="ep-btn ep-btn-gold-outline block" data-action="nav" data-route="pair_device">Bluetooth · Pair My Device</button>
            <button class="ep-btn ep-btn-ghost block" data-action="nav" data-route="helper_view">Continue as Helper or Family</button>
          </div>
        </main>
      </section>`;
    },

    // 2. Language & Accessibility
    language(state) {
      return `<section class="ep-screen">
        <main class="ep-container">
          <div class="ep-utility-row">
            ${backBtn()}
            <span class="ep-label-md ep-gold">Step 1 of 3</span>
            ${readBtn("Read", "Choose your language, text size, contrast, and voice speed. English US is selected by default.")}
          </div>

          <div class="ep-col" style="gap:4px">
            <h1 class="ep-display-md">Language &amp; Accessibility</h1>
            <p class="ep-body">Tap Listen beside any language to hear a sample hazard warning.</p>
          </div>

          <div class="ep-col" style="gap:10px">
            <h2 class="ep-h2">Voice Language</h2>
            ${data.languages
              .map((lang) => {
                const selected = state.language === lang.id;
                return `<div class="ep-card ${selected ? "selected-card" : ""}" style="padding:14px 16px">
                  <div class="ep-row between">
                    <button class="ep-col ep-flex-1" style="background:none;border:0;color:inherit;text-align:left;cursor:pointer;font-family:inherit;min-height:48px;justify-content:center" data-action="select-lang" data-id="${lang.id}" aria-pressed="${selected}">
                      <span class="ep-row wrap" style="gap:8px">
                        <span class="ep-label-lg ${selected ? "ep-gold" : ""}">${esc(lang.displayName)}</span>
                        ${selected ? '<span class="ep-pill gold">Selected</span>' : ""}
                      </span>
                      <span class="ep-body">${esc(lang.sampleHazardText)}</span>
                    </button>
                    <button class="ep-btn ${selected ? "ep-btn-gold" : "ep-btn-outline"} compact" data-action="listen-sample" data-speech="${esc(lang.speechSample)}" data-locale="${esc(lang.localeTag)}" aria-label="Listen to ${esc(lang.displayName)} sample">
                      🔊 Listen
                    </button>
                  </div>
                </div>`;
              })
              .join("")}
          </div>

          <div class="ep-card">
            <div class="ep-col">
              <span class="ep-label-lg">Text Size</span>
              <div class="ep-btn-row nowrap">
                ${data.textSizes
                  .map(
                    (opt) => `<button class="ep-btn ${state.textSize === opt.id ? "ep-btn-gold" : "ep-btn-outline"} compact" data-action="select-text-size" data-id="${opt.id}" aria-pressed="${state.textSize === opt.id}">${esc(opt.label)}</button>`
                  )
                  .join("")}
              </div>
            </div>

            <label class="ep-switch-row">
              <span class="ep-label-lg">High Contrast Mode</span>
              <input type="checkbox" class="ep-switch" data-action="toggle-contrast" ${state.highContrast ? "checked" : ""} />
            </label>

            <div class="ep-col">
              <div class="ep-row between">
                <label class="ep-label-lg" for="lang-speed-slider">Voice Speed</label>
                <span class="ep-pill gold-outline">${state.voiceSpeed.toFixed(2)}x</span>
              </div>
              <input id="lang-speed-slider" type="range" class="ep-slider" min="0.7" max="1.5" step="0.05" value="${state.voiceSpeed}" data-action="voice-speed" />
              <button class="ep-btn ep-btn-outline compact" data-action="preview-speed">▶ Preview Speed</button>
            </div>
          </div>

          ${stepDots(1, 3)}
          <button class="ep-btn ep-btn-gold block lg" data-action="nav" data-route="profile">Continue to Profile →</button>
        </main>
      </section>`;
    },

    // 3. Profile & Permissions
    profile(state) {
      return `<section class="ep-screen">
        <main class="ep-container">
          <div class="ep-utility-row">
            ${backBtn()}
            <span class="ep-label-md ep-gold">Step 2 of 3</span>
            ${readBtn("Read", "Select your vision profile, optional name, emergency contact, and allow permissions.")}
          </div>

          <div class="ep-card">
            <div class="ep-row">
              <div class="ep-avatar" role="img" aria-label="User avatar badge for ${esc(state.visionProfile)} profile">${esc(initials(state.userName))}</div>
              <div class="ep-col" style="gap:2px">
                <h1 class="ep-h1">Profile &amp; Permissions</h1>
                <p class="ep-body">Personalized for ${esc(state.userName || "you")}</p>
              </div>
            </div>
          </div>

          <div class="ep-col" style="gap:10px">
            <h2 class="ep-h2">Choose Your Profile</h2>
            ${data.visionProfiles
              .map((p) => {
                const selected = state.visionProfile === p.id;
                return `<button class="ep-card clickable ${selected ? "selected-card" : ""}" data-action="select-profile" data-id="${p.id}" aria-pressed="${selected}">
                  <div class="ep-row between">
                    <div class="ep-col" style="gap:3px">
                      <span class="ep-label-lg ${selected ? "ep-gold" : ""}">${esc(p.title)}</span>
                      <span class="ep-body">${esc(p.subtitle)}</span>
                    </div>
                    ${selected ? '<span class="ep-pill gold">✓</span>' : ""}
                  </div>
                </button>`;
              })
              .join("")}
          </div>

          <div class="ep-card">
            <label class="ep-col" style="gap:6px">
              <span class="ep-label-md">Your Name (Optional)</span>
              <input class="ep-input" type="text" value="${esc(state.userName)}" data-action="user-name" placeholder="Enter your name" />
            </label>
            <label class="ep-col" style="gap:6px">
              <span class="ep-label-md">Emergency Contact Phone</span>
              <input class="ep-input" type="tel" value="${esc(state.emergencyContact)}" data-action="emergency-contact" placeholder="+234 803 456 7890" />
            </label>
          </div>

          <div class="ep-card">
            <h2 class="ep-h2">Permissions</h2>
            <div class="ep-row between">
              <div><div class="ep-label-md">Location (GPS)</div><div class="ep-body">Needed for ABU Samaru campus routing</div></div>
              <button class="ep-btn ${state.gpsGranted ? "ep-btn-success" : "ep-btn-outline"} compact" data-action="gps-recenter">${state.gpsGranted ? "✓ Enabled" : "Allow"}</button>
            </div>
            <div class="ep-row between">
              <div><div class="ep-label-md">Bluetooth Wearable</div><div class="ep-body">Connect EyePath Clip</div></div>
              <button class="ep-btn ${state.btGranted ? "ep-btn-success" : "ep-btn-outline"} compact" data-action="grant-bt">${state.btGranted ? "✓ Enabled" : "Allow"}</button>
            </div>
            <div class="ep-row between">
              <div><div class="ep-label-md">Microphone</div><div class="ep-body">Voice search in English (US)</div></div>
              <button class="ep-btn ${state.micGranted ? "ep-btn-success" : "ep-btn-outline"} compact" data-action="grant-mic">${state.micGranted ? "✓ Enabled" : "Allow"}</button>
            </div>
          </div>

          ${stepDots(2, 3)}
          <button class="ep-btn ep-btn-gold block lg" data-action="nav" data-route="pair_device">Continue to Pair Device →</button>
        </main>
      </section>`;
    },

    // 4. Pair EyePath Device
    pair_device(state) {
      return `<section class="ep-screen">
        <main class="ep-container">
          <div class="ep-utility-row">
            ${backBtn()}
            <span class="ep-label-md ep-gold">Step 3 of 3</span>
            ${readBtn("Read", `EyePath Clip found. Battery ${state.deviceBattery} percent, GPS ready. Tap Connect to pair.`)}
          </div>

          <div class="ep-col" style="gap:4px">
            <h1 class="ep-display-md">Pair EyePath Device</h1>
            <p class="ep-body">80mm × 50mm × 15mm wearable clip with front camera, laser, GPS, and Bluetooth.</p>
          </div>

          <div class="ep-card">
            <div class="ep-media-box" style="height:208px;background:#0F2742">
              <img src="${data.drawables.deviceViews}" alt="EyePath wearable device front view, slim 15 millimeter side with USB-C, LED and power button, and back pin and hook clip" />
            </div>
            <div class="ep-row between wrap">
              <span class="ep-label-lg">EyePath Clip · EP-01</span>
              <span class="ep-pill ${state.deviceConnected ? "success" : "gold-outline"}">${state.deviceConnected ? "Connected" : "Ready to Pair"}</span>
            </div>
            <p class="ep-body">Battery ${state.deviceBattery}% · GPS ±3 meters · Firmware v2.1</p>
          </div>

          ${
            state.deviceConnected
              ? `<div class="ep-card success-card">
                   <div class="ep-label-lg">✓ EyePath Clip paired and ready!</div>
                   <p style="font-size:15px">Keep your phone in your pocket and listen to voice guidance.</p>
                 </div>
                 <button class="ep-btn ep-btn-gold block lg" data-action="nav" data-route="home">Go to Home Dashboard →</button>`
              : `<button class="ep-btn ep-btn-gold block lg" data-action="connect-device">Connect EyePath Clip</button>
                 <button class="ep-btn ep-btn-ghost block" data-action="nav" data-route="home">Skip for now and explore EyePath</button>`
          }
          ${stepDots(3, 3)}
        </main>
      </section>`;
    },

    // 5. Home Dashboard
    home(state) {
      return `<section class="ep-screen">
        ${renderTopBar("EyePath", `Good morning, ${firstName(state.userName)}`, logoSvg(34, false), readBtn("Read", `Good morning ${firstName(state.userName)}. EyePath device is connected, battery ${state.deviceBattery} percent, GPS accuracy 3 meters.`))}
        <main class="ep-container has-bottom-nav">
          <!-- Device Status Card -->
          <button class="ep-card clickable selected-card" data-action="nav" data-route="device_management">
            <div class="ep-row between wrap">
              <div class="ep-col" style="gap:3px">
                <span class="ep-pill success">● ${state.deviceConnected ? "Device Connected" : "Preview Mode"}</span>
                <span class="ep-h2">EyePath Clip · ${state.deviceBattery}% Battery</span>
                <span class="ep-body">${esc(state.gpsStatus)} · Meta SAM &amp; DINO Ready</span>
              </div>
              <span class="ep-gold ep-h2" aria-hidden="true">→</span>
            </div>
          </button>

          <!-- Live Camera Feed Preview Card -->
          <button class="ep-card flush clickable" data-action="nav" data-route="live_vision" aria-label="Open Live AI Vision feed">
            <div class="ep-media-box" style="height:186px">
              <img src="${data.drawables.campusWalkway}" alt="Live EyePath camera preview of ABU Samaru campus walkway showing detected obstacles ahead" />
              <div class="ep-media-overlay-tl"><span class="ep-pill danger">● LIVE FEED</span></div>
              <div class="ep-media-overlay-tr"><span class="ep-pill gold">AI Active</span></div>
              <div class="ep-media-overlay-bl">
                <div style="background:rgba(7,24,46,0.86);padding:10px 12px;border-radius:14px;border:1px solid #36485E">
                  <div class="ep-label-md ep-gold">Hole 1.8m left · Steps 3.4m ahead</div>
                  <div class="ep-label-sm">Tap to open Live AI Vision →</div>
                </div>
              </div>
            </div>
          </button>

          <!-- Main Actions -->
          <div class="ep-btn-grid">
            <button class="ep-btn ep-btn-gold lg" style="border-radius:20px;flex-direction:column;gap:4px;min-height:88px" data-action="nav" data-route="places">
              <span aria-hidden="true" style="font-size:24px">🧭</span>
              <span>Start Navigation</span>
            </button>
            <button class="ep-btn ep-btn-outline lg" style="border-radius:20px;flex-direction:column;gap:4px;min-height:88px" data-action="nav" data-route="active_nav">
              <span aria-hidden="true" style="font-size:24px">🗺️</span>
              <span>Open Campus Map</span>
            </button>
            <button class="ep-btn ep-btn-outline" style="border-radius:20px;flex-direction:column;gap:4px;min-height:80px" data-action="nav" data-route="voice_settings">
              <span aria-hidden="true" style="font-size:22px">🔊</span>
              <span>Voice Settings</span>
            </button>
            <button class="ep-btn ep-btn-outline" style="border-radius:20px;flex-direction:column;gap:4px;min-height:80px" data-action="nav" data-route="hazard_alert">
              <span aria-hidden="true" style="font-size:22px">⚠️</span>
              <span>Hazard Preview</span>
            </button>
          </div>

          <!-- Quick Campus Destinations -->
          <div class="ep-col" style="gap:10px">
            <h2 class="ep-h2">Quick Destinations</h2>
            ${data.places
              .slice(0, 3)
              .map(
                (p) => `<button class="ep-card clickable" style="padding:14px 16px" data-action="start-route" data-id="${p.id}">
                  <div class="ep-row between">
                    <div class="ep-col" style="gap:2px">
                      <span class="ep-label-lg">${esc(p.fullName)}</span>
                      <span class="ep-body">${p.distanceMeters} meters · ${p.walkMinutes} min walk</span>
                    </div>
                    <span class="ep-pill gold">Go</span>
                  </div>
                </button>`
              )
              .join("")}
          </div>
        </main>
        ${bottomNav("home")}
      </section>`;
    },

    // 6. Places & Destination Search
    places(state) {
      const q = (state.searchQuery || "").trim().toLowerCase();
      const filtered = data.places.filter((p) => {
        const catOk = state.category === "ALL" || p.category === state.category;
        const textOk =
          !q ||
          p.fullName.toLowerCase().includes(q) ||
          p.shortTitle.toLowerCase().includes(q) ||
          p.tag.toLowerCase().includes(q);
        return catOk && textOk;
      });
      return `<section class="ep-screen">
        ${renderTopBar("Places", "ABU Samaru Campus", logoSvg(34, false), readBtn("Read", "Places and destination search. Tap Voice Search or select a campus building to navigate."))}
        <main class="ep-container has-bottom-nav">
          <button class="ep-btn ep-btn-gold block lg" data-action="voice-search">
            🎙️ ${state.isVoiceSearching ? "Listening (English US)..." : "Voice Search"}
          </button>

          <label class="ep-col" style="gap:6px">
            <span class="ep-label-md">Or type a destination</span>
            <input id="places-search-input" class="ep-input" type="search" value="${esc(state.searchQuery)}" data-action="search-query" placeholder="Lecture hall, library, hostel, gate..." />
          </label>

          <div class="ep-row wrap" style="gap:6px">
            ${data.categories
              .map(
                (c) => `<button class="ep-btn ${state.category === c.id ? "ep-btn-gold" : "ep-btn-outline"} compact" data-action="select-category" data-id="${c.id}" aria-pressed="${state.category === c.id}">${esc(c.label)}</button>`
              )
              .join("")}
          </div>

          <div class="ep-col" style="gap:10px">
            ${
              filtered.length === 0
                ? `<div class="ep-card"><p class="ep-body ep-center">No campus locations match "${esc(state.searchQuery)}". Try searching for Library, Engineering, or Main Gate.</p></div>`
                : filtered
                    .map(
                      (p) => `<button class="ep-card clickable" data-action="start-route" data-id="${p.id}">
                        <div class="ep-row between">
                          <div class="ep-col" style="gap:3px">
                            <span class="ep-label-sm ep-gold">${esc(p.tag)}</span>
                            <span class="ep-h2">${esc(p.fullName)}</span>
                            <span class="ep-body">${p.distanceMeters} meters · ${p.walkMinutes} min · ${esc(p.nextTurnInstruction)}</span>
                          </div>
                          <span class="ep-pill gold">Route →</span>
                        </div>
                      </button>`
                    )
                    .join("")
            }
          </div>

          <div class="ep-card">
            <div class="ep-row between wrap">
              <div>
                <div class="ep-label-md">Offline Campus Package</div>
                <div class="ep-body">ABU Samaru landmarks · ${esc(state.offlineMapStatus)}</div>
              </div>
              <button class="ep-btn ep-btn-outline compact" data-action="update-offline-map">Update</button>
            </div>
          </div>
        </main>
        ${bottomNav("places")}
      </section>`;
    },

    // 7. Active GPS Map Navigation
    active_nav(state) {
      const d = state.activeDest;
      return `<section class="ep-screen">
        ${renderTopBar(
          `To: ${d.shortTitle}`,
          `${state.remainingMeters}m left · ETA ${state.remainingEtaMin} min`,
          logoSvg(32, false),
          `<button class="ep-btn ep-btn-outline compact" data-action="nav" data-route="active_nav_dark" aria-label="Switch to high contrast dark navigation">◑ Max</button>${readBtn("Read", `${d.nextTurnInstruction} toward ${d.fullName}. ${state.remainingMeters} meters remaining, ${state.remainingEtaMin} minutes.`)}`
        )}
        <main class="ep-container has-bottom-nav">
          <div class="ep-card primary-card">
            <div class="ep-row between wrap">
              <span class="ep-pill gold">Next Turn · ${d.nextTurnDistanceMeters}m</span>
              <span class="ep-label-sm">${state.isPaused ? "Paused" : esc(state.gpsStatus)}</span>
            </div>
            <div class="ep-display-md" style="color:#FFFFFF">↱ ${esc(d.nextTurnInstruction)}</div>
            <p class="ep-body" style="color:#E7F2FF">${esc(d.followUpInstruction)}</p>
          </div>

          <div class="ep-card flush">
            ${mapWidget("eyepath-map-active", state, "ABU Samaru · OpenStreetMap", false)}
            <div class="ep-row wrap" style="padding:12px;gap:8px">
              <button class="ep-btn ep-btn-gold-outline compact" data-action="nav" data-route="places">🔍 Search</button>
              ${data.places
                .map(
                  (p) => `<button class="ep-btn ${p.id === d.id ? "ep-btn-gold" : "ep-btn-outline"} compact" data-action="start-route" data-id="${p.id}">${esc(p.shortTitle)}</button>`
                )
                .join("")}
            </div>
          </div>

          <div class="ep-btn-row nowrap">
            <button class="ep-btn ep-btn-gold" data-action="read" data-speech="${esc(d.nextTurnInstruction)} toward ${esc(d.fullName)}.">↻ Repeat</button>
            <button class="ep-btn ep-btn-outline" data-action="toggle-pause">${state.isPaused ? "▶ Resume" : "⏸ Pause"}</button>
            <button class="ep-btn ep-btn-danger" data-action="end-nav">■ End</button>
          </div>

          <button class="ep-btn ep-btn-gold-outline block" data-action="preview-hazard">⚠️ Preview Hazard Alert</button>
        </main>
        ${bottomNav("map")}
      </section>`;
    },

    // 8. Active Navigation (High Contrast Dark)
    active_nav_dark(state) {
      const d = state.activeDest;
      return `<section class="ep-screen dark-max-screen">
        ${renderTopBar(
          `To: ${d.shortTitle}`,
          `${state.remainingMeters}m left · High Contrast`,
          logoSvg(32, false),
          `<button class="ep-btn ep-btn-outline compact" data-action="nav" data-route="active_nav">☀ Standard</button>${readBtn("Read", `High contrast mode. ${d.nextTurnInstruction} toward ${d.fullName}.`)}`
        )}
        <main class="ep-container has-bottom-nav">
          <div class="ep-card" style="background:#FFB703;color:#07182E;border:3px solid #FFFFFF">
            <div class="ep-label-md">NEXT TURN · ${d.nextTurnDistanceMeters} METERS</div>
            <div class="ep-display-lg">↱ ${esc(d.nextTurnInstruction)}</div>
            <p style="font-weight:700">${esc(d.followUpInstruction)}</p>
          </div>

          <div class="ep-card flush" style="border:2px solid #FFB703">
            ${mapWidget("eyepath-map-dark", state, "High Contrast · OSM", false)}
          </div>

          <div class="ep-btn-row nowrap">
            <button class="ep-btn ep-btn-gold" data-action="read" data-speech="${esc(d.nextTurnInstruction)} toward ${esc(d.fullName)}.">↻ Repeat</button>
            <button class="ep-btn ep-btn-outline" data-action="toggle-pause">${state.isPaused ? "▶ Resume" : "⏸ Pause"}</button>
            <button class="ep-btn ep-btn-danger" data-action="end-nav">■ End</button>
          </div>
        </main>
        ${bottomNav("map")}
      </section>`;
    },

    // 9. Hazard Alert State
    hazard_alert(state) {
      const h = state.activeHazard;
      return `<section class="ep-screen">
        <main class="ep-container">
          <div class="ep-utility-row">
            ${backBtn()}
            <span class="ep-pill danger">⚠ ${esc(h.severity)}</span>
            ${readBtn("Read", h.spokenWarning)}
          </div>

          <div class="ep-card danger-card">
            <h1 class="ep-display-md" style="color:#FFFFFF">${esc(h.title)}</h1>
            <p class="ep-label-lg ep-gold">${esc(h.distanceMetersLabel)} · ${esc(h.vibrationLabel)}</p>
            ${hazardIllustrationSvg(h.id)}
          </div>

          <div class="ep-btn-row nowrap">
            <button class="ep-btn ep-btn-gold lg" data-action="repeat-hazard">↻ Repeat Warning</button>
            <button class="ep-btn ep-btn-success lg" data-action="safe-resume">✓ Safe · Resume</button>
          </div>

          <div class="ep-col" style="gap:10px">
            <h2 class="ep-h2">Preview Hazard Types</h2>
            ${data.hazards
              .map(
                (item) => `<button class="ep-card clickable ${item.id === h.id ? "selected-card" : ""}" style="padding:14px 16px" data-action="select-hazard" data-id="${item.id}">
                  <div class="ep-row between">
                    <div class="ep-col" style="gap:2px">
                      <span class="ep-label-lg">${esc(item.title)}</span>
                      <span class="ep-body">${esc(item.compactDetails)}</span>
                    </div>
                    <span class="ep-pill ${item.severity === "DANGER" ? "danger" : item.severity === "CAUTION" ? "caution" : "gold-outline"}">${esc(item.severity)}</span>
                  </div>
                </button>`
              )
              .join("")}
          </div>
        </main>
      </section>`;
    },

    // 10. Live AI Vision
    live_vision(state) {
      return `<section class="ep-screen">
        ${renderTopBar("Live AI Vision", "Meta SAM · Meta DINO", logoSvg(34, false), readBtn("Speak Scene", "Live AI Vision. Meta SAM and Meta DINO detected a hole 1.8 meters ahead on the left, steps 3.4 meters ahead, and a person 5.2 meters ahead."))}
        <main class="ep-container has-bottom-nav">
          <div class="ep-card flush">
            <div class="ep-media-box" style="height:256px">
              <img src="${data.drawables.campusWalkway}" alt="Wearable camera view of campus walkway with Meta SAM segmentation outlines and Meta DINO object labels" />
              ${state.helperOverlay ? visionOverlaySvg() : ""}
              <div class="ep-media-overlay-tl"><span class="ep-pill danger">● LIVE</span></div>
              <div class="ep-media-overlay-tr"><span class="ep-pill ${state.privacyActive ? "success" : "caution"}">${state.privacyActive ? "On-Device Privacy" : "Diagnostic Preview"}</span></div>
            </div>
            <div class="ep-card-body">
              <button class="ep-btn ep-btn-gold block" data-action="read" data-speech="Hole 1.8 meters ahead on the left. Steps 3.4 meters ahead. Person 5.2 meters ahead.">🔊 Speak Scene</button>
              <div class="ep-btn-row nowrap">
                <button class="ep-btn ${state.helperOverlay ? "ep-btn-gold-outline" : "ep-btn-outline"} compact" data-action="toggle-overlay">${state.helperOverlay ? "Hide AI Overlay" : "Show AI Overlay"}</button>
                <button class="ep-btn ${state.privacyActive ? "ep-btn-success" : "ep-btn-outline"} compact" data-action="toggle-privacy">${state.privacyActive ? "Privacy: On" : "Privacy: Off"}</button>
              </div>
            </div>
          </div>

          <div class="ep-card">
            <h2 class="ep-h2">Detected Objects</h2>
            <div class="ep-row between"><span class="ep-label-md">Hole (Left)</span><span class="ep-pill danger">1.8m · 96%</span></div>
            <div class="ep-row between"><span class="ep-label-md">Concrete Steps</span><span class="ep-pill caution">3.4m · 92%</span></div>
            <div class="ep-row between"><span class="ep-label-md">Person Walking</span><span class="ep-pill gold-outline">5.2m · 94%</span></div>
          </div>
        </main>
        ${bottomNav("vision")}
      </section>`;
    },

    // 11. Voice & Language Settings
    voice_settings(state) {
      const voiceLabel = voice.getActiveUsVoiceLabel();
      return `<section class="ep-screen">
        ${renderTopBar("Voice & Language", "English (US) Default", backBtn(), readBtn("Read", "Voice and language settings. Choose earphone or loudspeaker output, warning distance, and test your US English voice."))}
        <main class="ep-container has-bottom-nav">
          <div class="ep-card selected-card">
            <div class="ep-row between wrap">
              <div class="ep-col" style="gap:2px">
                <span class="ep-label-sm ep-gold">Active Voice Engine</span>
                <span class="ep-label-lg">${esc(voiceLabel)}</span>
                <span class="ep-body">Rate ${state.voiceSpeed.toFixed(2)}x · Pitch 1.0 · Exact en-US</span>
              </div>
            </div>
            <button class="ep-btn ep-btn-gold block lg" data-action="test-voice">🔊 Test Voice</button>
            <p class="ep-body">"${esc(data.TEST_VOICE_MESSAGE)}"</p>
          </div>

          <div class="ep-card">
            <h2 class="ep-h2">Audio Output</h2>
            <div class="ep-btn-grid">
              ${data.audioModes
                .map(
                  (m) => `<button class="ep-btn ${state.audioMode === m.id ? "ep-btn-gold" : "ep-btn-outline"} compact" data-action="select-audio" data-id="${m.id}">${esc(m.label)}</button>`
                )
                .join("")}
            </div>
          </div>

          <div class="ep-card">
            <h2 class="ep-h2">Warning Distance</h2>
            <div class="ep-btn-row nowrap">
              ${data.warningDistances
                .map(
                  (w) => `<button class="ep-btn ${state.warningDistance === w.id ? "ep-btn-gold" : "ep-btn-outline"} compact" data-action="select-distance" data-id="${w.id}">${esc(w.label)}</button>`
                )
                .join("")}
            </div>

            <div class="ep-col" style="margin-top:8px">
              <div class="ep-row between">
                <label class="ep-label-md" for="voice-speed-slider">Voice Speed</label>
                <span class="ep-pill gold-outline">${state.voiceSpeed.toFixed(2)}x</span>
              </div>
              <input id="voice-speed-slider" type="range" class="ep-slider" min="0.7" max="1.5" step="0.05" value="${state.voiceSpeed}" data-action="voice-speed" />
            </div>

            <div class="ep-col" style="margin-top:4px">
              <span class="ep-label-md">Vibration Strength</span>
              <div class="ep-btn-row nowrap">
                ${[1, 2, 3]
                  .map(
                    (lvl) => `<button class="ep-btn ${state.vibrationStrength === lvl ? "ep-btn-gold" : "ep-btn-outline"} compact" data-action="select-vibe" data-id="${lvl}">${lvl === 1 ? "Gentle" : lvl === 2 ? "Medium" : "Strong"}</button>`
                  )
                  .join("")}
              </div>
            </div>
          </div>

          <div class="ep-card">
            <h2 class="ep-h2">Language Samples</h2>
            ${data.languages
              .map(
                (lang) => `<div class="ep-row between" style="padding:4px 0">
                  <div class="ep-col" style="gap:2px">
                    <span class="ep-label-md">${esc(lang.displayName)}</span>
                    <span class="ep-body">${esc(lang.sampleHazardText)}</span>
                  </div>
                  <button class="ep-btn ep-btn-outline compact" data-action="listen-sample" data-speech="${esc(lang.speechSample)}" data-locale="${esc(lang.localeTag)}">Listen</button>
                </div>`
              )
              .join("")}
          </div>
        </main>
        ${bottomNav("settings")}
      </section>`;
    },

    // 12. Device Management
    device_management(state) {
      return `<section class="ep-screen">
        ${renderTopBar("Device Management", "EyePath Clip · EP-01", backBtn(), readBtn("Read", `EyePath wearable device connected. Battery ${state.deviceBattery} percent. Dimensions 80 by 50 by 15 millimeters.`))}
        <main class="ep-container has-bottom-nav">
          <div class="ep-card">
            <div class="ep-media-box" style="height:192px;background:#0F2742">
              <img src="${data.drawables.deviceViews}" alt="EyePath wearable hardware views showing camera, power button, USB-C port, and shirt clip" />
            </div>
            <div class="ep-row between">
              <span class="ep-h2">Battery ${state.deviceBattery}%</span>
              <span class="ep-pill success">Healthy</span>
            </div>
            <p class="ep-body">80mm × 50mm × 15mm · Firmware v2.1 · Bluetooth Ready</p>
          </div>

          <div class="ep-health-grid">
            <div class="ep-health-tile"><span class="ep-label-sm ep-gold">Camera</span><span class="ep-label-md">Active · Clear</span></div>
            <div class="ep-health-tile"><span class="ep-label-sm ep-gold">Laser Sensor</span><span class="ep-label-md">Healthy</span></div>
            <div class="ep-health-tile"><span class="ep-label-sm ep-gold">GPS Module</span><span class="ep-label-md">±3 meters</span></div>
            <div class="ep-health-tile"><span class="ep-label-sm ep-gold">Bluetooth</span><span class="ep-label-md">${state.deviceConnected ? "Connected" : "Standby"}</span></div>
          </div>

          <div class="ep-btn-row nowrap">
            <button class="ep-btn ep-btn-gold" data-action="calibrate-device">Calibrate Sensors</button>
            <button class="ep-btn ep-btn-outline" data-action="find-device">Find My Device</button>
          </div>
        </main>
        ${bottomNav("settings")}
      </section>`;
    },

    // 13. SOS Emergency
    sos(state) {
      return `<section class="ep-screen">
        <main class="ep-container">
          <div class="ep-utility-row">
            ${backBtn()}
            <span class="ep-pill ${state.sosSent ? "success" : "danger"}">${state.sosSent ? "SOS ACTIVE" : "EMERGENCY"}</span>
            ${readBtn("Read", "SOS Emergency screen. Tap the red SOS button to alert your helper and family with your live GPS location.")}
          </div>

          <div class="ep-col ep-center" style="align-items:center;gap:12px">
            ${sosBeaconSvg(state.sosSent)}
            <h1 class="ep-display-md">${state.sosSent ? "Help Alert Sent!" : "Emergency SOS"}</h1>
            <p class="ep-body">${state.sosSent ? `Live GPS coordinates (${state.userLat.toFixed(4)}, ${state.userLng.toFixed(4)}) shared with your trusted contact.` : "Alert your helper and family immediately with your ABU Samaru GPS location."}</p>
          </div>

          <button class="ep-sos-big-btn ${state.sosSent ? "sent" : ""}" data-action="${state.sosSent ? "cancel-sos" : "trigger-sos"}">
            <span style="font-size:38px;font-weight:900">${state.sosSent ? "✓" : "SOS"}</span>
            <span style="font-size:16px;font-weight:700">${state.sosSent ? "Tap to Cancel" : "Send Alert"}</span>
          </button>

          <div class="ep-card">
            <div class="ep-label-md">Emergency Contact: ${esc(state.emergencyContact)}</div>
            <div class="ep-btn-grid">
              <a class="ep-btn ep-btn-outline" href="tel:${esc(state.emergencyContact.replace(/\s+/g, ""))}">📞 Call Helper</a>
              <button class="ep-btn ep-btn-gold" data-action="nav" data-route="helper_view">📍 Live Helper View</button>
            </div>
            ${state.sosSent ? '<button class="ep-btn ep-btn-danger block" data-action="cancel-sos">Cancel SOS &amp; Return Home</button>' : ""}
          </div>
        </main>
      </section>`;
    },

    // 14. Helper & Family View
    helper_view(state) {
      return `<section class="ep-screen">
        ${renderTopBar("Helper & Family View", `${state.userName} · Live Status`, backBtn(), readBtn("Read", `Helper view for ${state.userName}. Status is ${state.helperStatus}. Battery ${state.deviceBattery} percent.`))}
        <main class="ep-container">
          <div class="ep-card">
            <span class="ep-label-md">Status</span>
            <div class="ep-row wrap" style="gap:8px">
              ${data.helperStatuses
                .map(
                  (s) => `<button class="ep-btn ${state.helperStatus === s.id ? "ep-btn-gold" : "ep-btn-outline"} compact" data-action="select-helper-status" data-id="${s.id}">${esc(s.label)}</button>`
                )
                .join("")}
            </div>
          </div>

          <div class="ep-card flush">
            ${mapWidget("eyepath-map-helper", state, "Helper Live · ABU Samaru", true)}
            <div class="ep-card-body">
              <div class="ep-row between wrap">
                <span class="ep-label-md">Battery ${state.deviceBattery}% · ${esc(state.gpsStatus)}</span>
                <span class="ep-pill gold-outline">Consent Active</span>
              </div>
              <button class="ep-btn ep-btn-gold block" data-action="read" data-speech="Calling ${esc(state.userName)} now.">📞 Call ${esc(firstName(state.userName))}</button>
            </div>
          </div>
        </main>
      </section>`;
    },

    // 15. Settings & About EyePath
    settings(state) {
      return `<section class="ep-screen">
        ${renderTopBar("Settings & About", "EyePath Web v2.0", logoSvg(34, false), readBtn("Read", "Settings, share link, voice controls, device management, feedback, and About EyePath."))}
        <main class="ep-container has-bottom-nav">
          <div class="ep-card selected-card">
            <div class="ep-row between wrap">
              <div class="ep-col" style="gap:2px">
                <span class="ep-label-lg">Share EyePath Web Link</span>
                <span class="ep-body">Copy this page's URL to share with others.</span>
              </div>
              <button class="ep-btn ep-btn-gold compact" data-action="copy-share-link">Copy Link</button>
            </div>
          </div>

          <div class="ep-col" style="gap:10px">
            <button class="ep-card clickable" data-action="nav" data-route="voice_settings">
              <div class="ep-row between"><span class="ep-label-lg">🔊 Voice &amp; Language Settings</span><span class="ep-gold">→</span></div>
            </button>
            <button class="ep-card clickable" data-action="nav" data-route="device_management">
              <div class="ep-row between"><span class="ep-label-lg">📡 Device Management</span><span class="ep-gold">→</span></div>
            </button>
            <button class="ep-card clickable" data-action="nav" data-route="helper_view">
              <div class="ep-row between"><span class="ep-label-lg">👥 Helper &amp; Family View</span><span class="ep-gold">→</span></div>
            </button>
          </div>

          <div class="ep-card">
            <div class="ep-row">
              ${logoSvg(48, true)}
              <div class="ep-col" style="gap:2px">
                <h2 class="ep-h2">About EyePath</h2>
                <p class="ep-body">ABU Samaru assistive navigation with live OpenStreetMap, Esri satellite imagery, and US English voice guidance.</p>
              </div>
            </div>
            <div class="ep-media-box" style="height:164px">
              <img src="${data.drawables.deviceClipped}" alt="EyePath wearable assistive navigation device worn on a shirt at ABU Samaru campus" />
            </div>
          </div>

          <div class="ep-card">
            <label class="ep-col" style="gap:6px">
              <span class="ep-h2">Send Pilot Feedback</span>
              <textarea class="ep-textarea" data-action="feedback-draft" placeholder="Share suggestions to improve EyePath...">${esc(state.feedbackDraft)}</textarea>
            </label>
            <button class="ep-btn ep-btn-gold block" data-action="send-feedback">Submit Feedback</button>
          </div>
        </main>
        ${bottomNav("settings")}
      </section>`;
    },
  };

  window.EyePathScreens = renderers;
})();
