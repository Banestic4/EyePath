# Hosting the EyePath Standalone Web Version

The `web/` folder is a complete, zero-build static web app. Everything (images, icons, Leaflet map library, CSS, and JavaScript) is bundled locally inside `web/`, so you can publish it directly to any free web host and share the link.

## Option 1: Netlify Drop (Fastest — Under 1 Minute)
1. Download or export the `web/` folder to your computer.
2. Open [app.netlify.com/drop](https://app.netlify.com/drop).
3. Drag and drop the **`web/`** folder onto the page.
4. Netlify gives you a live HTTPS shareable link immediately (HTTPS is also required by mobile browsers for live GPS and voice search).

## Option 2: GitHub Pages (Free Permanent Link)
1. Push this repository to GitHub.
2. Go to **Settings → Pages** in your repository.
3. Under **Deploy from a branch**, pick your branch and select `/web` (or copy `web/` into the repo root / `docs/`).
4. Share the generated `https://<username>.github.io/<repo>/` URL.

## Option 3: Vercel or Cloudflare Pages
- Create a new project pointing to this repository, set the **Root / Output Directory** to `web`, leave the **Build Command** blank, and deploy.

## Optional Google Maps Upgrade (Never Required)
By default, EyePath loads immediately using **Leaflet**, **OpenStreetMap** street tiles, and **Esri World Imagery** satellite tiles centered at ABU Samaru (`11.1512, 7.6546`). No API key is required or requested.

If a developer wants to upgrade to Google Maps later, define `window.VITE_GOOGLE_MAPS_API_KEY = "YOUR_KEY"` in `web/index.html` right before `<script src="./js/app.js"></script>`. If absent, EyePath silently stays on OpenStreetMap + Esri World Imagery.
