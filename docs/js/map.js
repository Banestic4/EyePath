/* Interactive ABU Samaru Map (Leaflet + OpenStreetMap + Esri World Imagery + Optional Google Maps) */
(function () {
  const data = window.EyePathData;
  const ABU_CENTER = [data.ABU_SAMARU_LAT, data.ABU_SAMARU_LNG];

  let activeMap = null;
  let osmLayer = null;
  let esriLayer = null;
  let userMarker = null;
  let destMarker = null;
  let routeLine = null;
  let lastDestName = "";
  let resizeObserver = null;
  let mountedContainerId = null;

  let usingGoogle = false;
  let googleMap = null;
  let googleUserMarker = null;
  let googleDestMarker = null;
  let googleRoute = null;

  function escapeHtml(text) {
    return String(text || "")
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;")
      .replace(/'/g, "&#39;");
  }

  function buildWaypoints(uLat, uLng, dLat, dLng) {
    const midLat = (uLat + dLat) / 2 + 0.00025;
    const midLng = (uLng + dLng) / 2 - 0.00018;
    return [
      [uLat, uLng],
      [(uLat + midLat) / 2, uLng + 0.00015],
      [midLat, midLng],
      [dLat, dLng],
    ];
  }

  function getOptionalGoogleKey() {
    const raw = (window.VITE_GOOGLE_MAPS_API_KEY || "").trim();
    if (!raw || raw.startsWith("MY_") || raw.startsWith("YOUR_")) return "";
    return raw;
  }

  function cleanup() {
    if (resizeObserver) {
      resizeObserver.disconnect();
      resizeObserver = null;
    }
    if (activeMap) {
      try { activeMap.remove(); } catch (_) {}
      activeMap = null;
    }
    osmLayer = null;
    esriLayer = null;
    userMarker = null;
    destMarker = null;
    routeLine = null;
    lastDestName = "";
    mountedContainerId = null;
    usingGoogle = false;
    googleMap = null;
    googleUserMarker = null;
    googleDestMarker = null;
    googleRoute = null;
  }

  function updateGoogle(state) {
    if (!googleMap || !window.google) return;
    googleMap.setMapTypeId(state.isSatellite ? "hybrid" : "roadmap");
    const uPos = { lat: state.userLat, lng: state.userLng };
    const dPos = { lat: state.activeDest.latitude, lng: state.activeDest.longitude };
    if (googleUserMarker) googleUserMarker.setMap(null);
    googleUserMarker = new google.maps.Marker({ position: uPos, map: googleMap, title: "Your Location" });
    if (googleDestMarker) googleDestMarker.setMap(null);
    googleDestMarker = new google.maps.Marker({ position: dPos, map: googleMap, title: state.activeDest.fullName });
    if (googleRoute) googleRoute.setMap(null);
    const pts = buildWaypoints(uPos.lat, uPos.lng, dPos.lat, dPos.lng).map((p) => ({ lat: p[0], lng: p[1] }));
    googleRoute = new google.maps.Polyline({
      path: pts,
      geodesic: true,
      strokeColor: state.highContrastMap ? "#FFB703" : "#087FD6",
      strokeOpacity: 1.0,
      strokeWeight: 6,
    });
    googleRoute.setMap(googleMap);
  }

  function mountLeaflet(container, state) {
    if (typeof L === "undefined") return;
    activeMap = L.map(container, {
      center: ABU_CENTER,
      zoom: 16,
      zoomControl: true,
      attributionControl: true,
      preferCanvas: true,
    });

    osmLayer = L.tileLayer("https://tile.openstreetmap.org/{z}/{x}/{y}.png", {
      maxZoom: 19,
      attribution: "© OpenStreetMap",
    });

    esriLayer = L.tileLayer(
      "https://server.arcgisonline.com/ArcGIS/rest/services/World_Imagery/MapServer/tile/{z}/{y}/{x}",
      { maxZoom: 19, attribution: "© Esri World Imagery" }
    );

    (state.isSatellite ? esriLayer : osmLayer).addTo(activeMap);

    // Campus center marker
    L.marker(ABU_CENTER, {
      icon: L.divIcon({
        className: "",
        html: '<div class="marker-badge marker-campus">ABU Samaru</div>',
        iconSize: [96, 24],
        iconAnchor: [48, 12],
      }),
    })
      .addTo(activeMap)
      .bindPopup("<b>Ahmadu Bello University</b><br/>Samaru Campus Center (11.1512, 7.6546)");

    // Hazard markers: drainage, steps, hole
    data.mapHazards.forEach((h) => {
      L.marker([h.lat, h.lng], {
        icon: L.divIcon({
          className: "",
          html: `<div class="marker-badge ${h.cls}">${escapeHtml(h.label)}</div>`,
          iconSize: [110, 24],
          iconAnchor: [55, 12],
        }),
      })
        .addTo(activeMap)
        .bindPopup(h.popup);
    });

    updateLeaflet(state);

    const invalidate = () => {
      if (activeMap) activeMap.invalidateSize({ animate: false });
    };
    requestAnimationFrame(invalidate);
    setTimeout(invalidate, 150);
    setTimeout(invalidate, 420);

    if (typeof ResizeObserver !== "undefined") {
      resizeObserver = new ResizeObserver(invalidate);
      resizeObserver.observe(container);
    }
  }

  function updateLeaflet(state) {
    if (!activeMap) return;
    if (state.isSatellite) {
      if (activeMap.hasLayer(osmLayer)) activeMap.removeLayer(osmLayer);
      if (!activeMap.hasLayer(esriLayer)) esriLayer.addTo(activeMap);
    } else {
      if (activeMap.hasLayer(esriLayer)) activeMap.removeLayer(esriLayer);
      if (!activeMap.hasLayer(osmLayer)) osmLayer.addTo(activeMap);
    }

    if (userMarker) {
      userMarker.setLatLng([state.userLat, state.userLng]);
    } else {
      userMarker = L.marker([state.userLat, state.userLng], {
        icon: L.divIcon({
          className: "",
          html: '<div class="marker-user" title="Your live GPS location"></div>',
          iconSize: [22, 22],
          iconAnchor: [11, 11],
        }),
      })
        .addTo(activeMap)
        .bindPopup("<b>Your Location</b><br/>GPS Ready");
    }

    const dest = state.activeDest;
    if (destMarker && lastDestName === dest.fullName) {
      destMarker.setLatLng([dest.latitude, dest.longitude]);
    } else {
      if (destMarker) activeMap.removeLayer(destMarker);
      lastDestName = dest.fullName;
      const shortLabel = escapeHtml(dest.fullName.slice(0, 18));
      destMarker = L.marker([dest.latitude, dest.longitude], {
        icon: L.divIcon({
          className: "",
          html: `<div class="marker-badge marker-dest">${shortLabel}</div>`,
          iconSize: [130, 24],
          iconAnchor: [65, 12],
        }),
      })
        .addTo(activeMap)
        .bindPopup(`<b>Destination</b><br/>${escapeHtml(dest.fullName)}`);
    }

    const pts = buildWaypoints(state.userLat, state.userLng, dest.latitude, dest.longitude);
    const style = {
      color: state.highContrastMap ? "#FFB703" : "#087FD6",
      weight: state.highContrastMap ? 7 : 6,
      opacity: 0.95,
      dashArray: state.highContrastMap ? null : "10, 8",
    };
    if (routeLine) {
      routeLine.setLatLngs(pts);
      routeLine.setStyle(style);
    } else {
      routeLine = L.polyline(pts, style).addTo(activeMap);
    }
  }

  function mount(containerId, state) {
    const container = document.getElementById(containerId);
    if (!container) return;

    if (mountedContainerId === containerId && (activeMap || googleMap)) {
      if (usingGoogle) updateGoogle(state);
      else updateLeaflet(state);
      invalidate();
      return;
    }

    cleanup();
    mountedContainerId = containerId;

    const googleKey = getOptionalGoogleKey();
    if (googleKey) {
      window.__eyepathInitGoogle = () => {
        if (!window.google || !window.google.maps) {
          mountLeaflet(container, state);
          return;
        }
        usingGoogle = true;
        googleMap = new google.maps.Map(container, {
          center: { lat: ABU_CENTER[0], lng: ABU_CENTER[1] },
          zoom: 16,
          mapTypeId: state.isSatellite ? "hybrid" : "roadmap",
        });
        new google.maps.Marker({
          position: { lat: ABU_CENTER[0], lng: ABU_CENTER[1] },
          map: googleMap,
          title: "ABU Samaru Campus",
        });
        data.mapHazards.forEach((h) => {
          new google.maps.Marker({
            position: { lat: h.lat, lng: h.lng },
            map: googleMap,
            title: h.label,
          });
        });
        updateGoogle(state);
      };
      const script = document.createElement("script");
      script.src = `https://maps.googleapis.com/maps/api/js?key=${encodeURIComponent(googleKey)}&callback=__eyepathInitGoogle`;
      script.async = true;
      script.onerror = () => mountLeaflet(container, state);
      document.head.appendChild(script);
      return;
    }

    mountLeaflet(container, state);
  }

  function recenter(lat, lng, zoom) {
    const z = typeof zoom === "number" ? zoom : 16;
    if (usingGoogle && googleMap) {
      googleMap.setCenter({ lat, lng });
      googleMap.setZoom(z);
    } else if (activeMap) {
      activeMap.invalidateSize({ animate: false });
      activeMap.setView([lat, lng], z, { animate: true });
    }
  }

  function invalidate() {
    if (activeMap) {
      setTimeout(() => { if (activeMap) activeMap.invalidateSize({ animate: false }); }, 80);
    } else if (usingGoogle && googleMap && window.google) {
      google.maps.event.trigger(googleMap, "resize");
    }
  }

  function getBadgeLabel(isSatellite, defaultLabel) {
    const hasGoogle = Boolean(getOptionalGoogleKey());
    if (hasGoogle && isSatellite) return "Google Maps · Satellite";
    if (hasGoogle) return "Google Maps · Live";
    return isSatellite ? "Esri World Imagery" : defaultLabel || "ABU Samaru · OpenStreetMap";
  }

  window.EyePathMap = {
    mount,
    recenter,
    invalidate,
    cleanup,
    getBadgeLabel,
  };
})();
