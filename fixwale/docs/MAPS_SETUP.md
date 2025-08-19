## Maps Setup (Free)

Preferred: Google Maps SDK (has free $200/mo credit, sufficient for MVP). If billing cannot be added, use MapLibre as debug fallback.

### Google Maps
1. Go to Google Cloud Console → APIs & Services
2. Enable: Maps SDK for Android, Places SDK (optional)
3. Create API key → restrict to Android app SHA-1 and package `com.fixwale.app`
4. Add to `AndroidManifest.xml` as meta-data `com.google.android.geo.API_KEY`

### Open-source Fallback (Optional)
- Use MapLibre GL Android (`org.maplibre.gl:android-sdk`). Replace map screen in debug builds.

