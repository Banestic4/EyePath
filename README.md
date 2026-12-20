# EyePath

**EyePath** is a voice-first, high-contrast assistive navigation app designed for blind and low-vision users, family members, and campus helpers—centered on **Ahmadu Bello University, Samaru Campus** (`11.1512, 7.6546`).

> *Limited access should not mean limited opportunity.*

This repository contains **both**:
1. **Native Android App** (`app/`) — built with Kotlin, Jetpack Compose, and Material 3.
2. **Standalone Web Version** (`docs/`) — a zero-build static web app ready for **GitHub Pages** (`/docs`), Netlify, Vercel, or Cloudflare Pages so you can share a live browser link immediately.

---

## Features

- **15 Accessible Screens**:
  - Landing & Welcome
  - Language & Accessibility (`English (US)` default, `Hausa`, `Yoruba`, `Igbo`, `Nigerian Pidgin`, text size scaling, high-contrast mode, voice speed)
  - Profile & Permissions
  - Pair EyePath Device (wearable hardware views)
  - Home Dashboard (with live camera feed preview)
  - Places & Destination Search (voice search + category filters)
  - Active GPS Map Navigation
  - Active Navigation (High Contrast Dark)
  - Hazard Alert State (hole, steps, drainage, person, and vehicle warnings with safe detour graphic & vibration feedback)
  - Live AI Vision (camera walkway view with toggleable segmentation/object overlay and privacy mode)
  - Voice & Language Settings (with **Test Voice** button)
  - Device Management
  - SOS Emergency
  - Helper & Family View (live map & status pills)
  - Settings & About EyePath (including feedback & copy-link control)
- **Real Interactive Campus Map (No API Key Required)**:
  - Powered by locally bundled **Leaflet**, **OpenStreetMap** street tiles, and **Esri World Imagery** satellite tiles with a **Map / Satellite** toggle.
  - Centered on **ABU Samaru Campus (`11.1512, 7.6546`, zoom `16`)** with markers for the campus center, **drainage**, **steps**, and **hole** hazards.
  - Live GPS recenter button (`LocationManager` on Android; `navigator.geolocation` on Web).
  - Destination search and inline quick-route switching that draws a walking route polyline and speaks turn instructions.
- **US English Voice Guidance**:
  - Default language is **English (US)** (`en-US`), with **Hausa** and other local languages kept as separate options.
  - Central `speak()` engine selects an exact `en-US` voice (preferring Google US English, Microsoft Aria, Microsoft Jenny, Samantha, or Alex when available), rate `0.95`, pitch `1.0`.
  - Speech recognition uses `en-US`, and app copy uses American spelling (`meters`, `center`, `behavior`, `canceled`).
  - **Test Voice** in Voice Settings speaks: *"EyePath is ready. Drainage on your right, two meters ahead. Move left and continue straight."*
- **Local Bundled Visuals**:
  - All images, icons, and Leaflet assets are bundled locally with accessible alt text / `contentDescription`—no external image hotlinks or broken placeholders.

---

## Project Structure

```text
.
├── app/                   # Native Android app (Kotlin + Jetpack Compose)
│   └── src/main/
│       ├── assets/leaflet/  # Bundled Leaflet map library & HTML page
│       ├── java/com/example/ # App screens, ViewModel, audio/haptics, models
│       └── res/drawable/    # Local EyePath images & launcher icon
├── docs/                  # Standalone zero-build web version (GitHub Pages ready)
│   ├── assets/              # Local bundled EyePath images & icon
│   ├── js/                  # Data, US voice engine, Leaflet map, 15 screens, controller
│   ├── leaflet/             # Bundled Leaflet CSS & JS
│   ├── .nojekyll            # Serves all static assets cleanly on GitHub Pages
│   ├── HOSTING.md           # Quick hosting guide
│   ├── index.html
│   ├── manifest.webmanifest
│   └── styles.css
├── .env.example           # Optional config template (no key required)
└── README.md
```

---

## Hosting the Web Version (`docs/`)

Everything needed to run EyePath in a browser is inside the `docs/` folder. Always use an **HTTPS** link so mobile browsers allow live GPS and voice search.

### Option 1: GitHub Pages (Recommended — Ready Now)
1. Push this repository to GitHub.
2. Open **Settings → Pages**.
3. Under **Build and deployment**, select your branch (`main`) and choose **`/docs`** as the folder.
4. Click **Save** and share your live `https://<username>.github.io/<repo>/` URL.

### Option 2: Netlify Drop (Fastest)
1. Download or unzip this project on your computer.
2. Open [app.netlify.com/drop](https://app.netlify.com/drop).
3. Drag and drop the **`docs`** folder onto the page.
4. Copy and share your generated `https://...netlify.app` URL.

### Option 3: Vercel or Cloudflare Pages
- Import this GitHub repository, set the **Root / Output Directory** to `docs`, leave the **Build Command** empty, and deploy.

---

## Running & Testing the Android App

Open the project root in **Android Studio** (or build from the command line):

```bash
# Build debug APK
./gradlew assembleDebug

# Run unit and Robolectric tests
./gradlew :app:testDebugUnitTest
```

- **Package / Application ID**: `com.aistudio.eyepath.kmpqzx`
- **Min SDK**: `24` (Android 7.0+)

---

## Optional Google Maps Upgrade

EyePath works immediately **without any API key** using OpenStreetMap and Esri World Imagery.

If a developer wants to switch to Google Maps later:
- **Android**: Set `VITE_GOOGLE_MAPS_API_KEY` as an environment variable (or in your `.env` file, which is gitignored—never commit real API keys).
- **Web**: Define `window.VITE_GOOGLE_MAPS_API_KEY = "YOUR_KEY"` in `docs/index.html` right before `<script src="./js/app.js"></script>`.

When that key is absent, EyePath silently stays on OpenStreetMap + Esri World Imagery with no prompts or blockers.

---

## Security & Privacy Notes

- Never commit a `.env` file containing real API keys or private keystores.
- Restrict any optional Google Maps key to your app's domain / package name before production use.
- Live AI Vision privacy mode defaults to on-device status messaging in this prototype.

---

## License

Add your preferred license (for example, MIT) before distributing publicly.
