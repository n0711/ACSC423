# ACSC423 — Lab 7: Google Maps (LBS)

AI-assisted reference implementation for study and review. Before submitting, verify the code yourself and follow the course's rules on AI use and attribution.

## Homework (slides 12–13)
- MainActivity: name, latitude, longitude and Go to Map button.
- Explicit Intent passes the name and double-precision coordinates to MapsActivity.
- MapsActivity uses SupportMapFragment and shows a titled marker at those coordinates; camera centers on it.

## Other lab exercises (slides 6–11)
Zoom controls; normal/satellite toggle; tap to reverse-geocode coordinates and show address; search to forward-geocode a place name. Geocoder runs off the UI thread, handles unavailable service, and preserves decimal coordinates. The original homework marker remains on the map.

## Setup
1. Open this Lab7 directory in Android Studio (AGP 9.0.1, Gradle 9.1.0, JDK 17, Android SDK 36; same tooling as Lab6).
2. In Google Cloud Console, select a project, enable Maps SDK for Android, and configure billing if required. Review billing terms and quotas before enabling.
3. Generate an API key. Restrict it to Maps SDK for Android and the Android app package `com.n0711.acsc423.lab7` and the SHA-1 of your debug signing certificate. Get SHA-1 via `./gradlew :app:signingReport` (Windows: `gradlew.bat :app:signingReport`).
4. Copy secrets.properties.example to secrets.properties and replace YOUR_API_KEY with your own key. Alternatively add MAPS_API_KEY to local.properties as in the lab notes. Both files are ignored; never commit your key. The build uses a non-secret placeholder when neither file supplies a key.
5. Sync Gradle and run on a device with Google Play services or a Google APIs/Play emulator with internet access. If tiles are blank, check the package/SHA-1 restrictions, billing, and Logcat authorization errors.

## Verification
Build and unit tests: `./gradlew :app:assembleDebug :app:testDebugUnitTest` (Windows: use gradlew.bat).
Manual test: enter Sydney, -34, 151; tap Go to Map. Expect a titled marker, centered camera, and zoom controls. Try normal/satellite, tap another location for address, search for Empire State Building, and return using Back. Try missing name, empty coordinates, latitude 91 and longitude 181; expect validation errors.
Record actual device screenshots only after running the app with your own key. Android build and live map rendering have not been verified in this environment.

## Sources
- ACSC423 Laboratory 7 — Google Maps, slides 6–13.
- Google Maps SDK for Android quickstart: https://developers.google.com/maps/documentation/android-sdk/start
