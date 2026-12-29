# Home Hub for Android 7.0+

A full-screen, Nest Hub-inspired tablet dashboard starter app. It targets Android 7.0 (API 24) and newer.

## Included
- Full-screen immersive display and keep-screen-awake behavior
- Large live clock and date
- Greeting that changes by time of day
- Weather tile placeholder
- Music control interface demo (does not play audio yet)
- Light/dark theme toggle and night dimming
- Responsive layout for portrait and landscape

## Build
GitHub Actions builds a debug APK on every push. Open the **Actions** tab and download the `home-hub-debug-apk` artifact from the latest successful run.

To build locally, open this repository in Android Studio with JDK 17 and build the `app` debug variant.

## Notes
- `minSdk 24` supports Android 7.0 Nougat.
- Weather, photo slideshow, smart-home integrations, and real music playback are placeholders, not connected services.
- Independent dashboard inspired by smart displays; not an official Google Nest app.
