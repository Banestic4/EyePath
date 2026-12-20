# Hosting the EyePath Standalone Web Version

The `docs/` folder is a complete, zero-build static web app. Everything (images, icons, Leaflet map library, CSS, and JavaScript) is bundled locally inside `docs/`, and `.nojekyll` is included so GitHub Pages serves every file cleanly.

## Option 1: GitHub Pages (Fastest — Ready Now)
1. Push this repository to GitHub.
2. Go to **Settings → Pages** in your repository.
3. Under **Build and deployment**, pick your branch (`main`) and select **`/docs`**.
4. Click **Save** and share the generated `https://<username>.github.io/<repo>/` link (HTTPS enables live GPS and voice search on mobile).

## Option 2: Netlify Drop
1. Download or export the `docs/` folder to your computer.
2. Open [app.netlify.com/drop](https://app.netlify.com/drop).
3. Drag and drop the **`docs/`** folder onto the page.
4. Copy your instant HTTPS link.

## Option 3: Vercel or Cloudflare Pages
- Create a new project pointing to this repository, set the **Root / Output Directory** to `docs`, leave the **Build Command** blank, and deploy.

## Optional Google Maps Upgrade (Never Required)
By default, EyePath loads immediately using **Leaflet**, **OpenStreetMap** street tiles, and **Esri World Imagery** satellite tiles centered at ABU Samaru (`11.1512, 7.6546`). No API key is required or requested.

If a developer wants to upgrade to Google Maps later, define `window.VITE_GOOGLE_MAPS_API_KEY = "YOUR_KEY"` in `docs/index.html` right before `<script src="./js/app.js"></script>`. If absent, EyePath silently stays on OpenStreetMap + Esri World Imagery.
