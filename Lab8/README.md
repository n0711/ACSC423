# Lab 8 - REST API

ACSC423 - Mobile & Ubiquitous Computing and Applications.

## Run

Open this Lab8 directory in Android Studio. Use JDK 17 and Android SDK 36, as in Lab6. Sync Gradle and run on an Android 8.0+ device or emulator with Internet access.

- Linux/macOS: `./gradlew assembleDebug testDebugUnitTest`
- Windows: `gradlew.bat assembleDebug testDebugUnitTest`

## Demonstration

1. Launch the app. A GET request to https://jsonplaceholder.typicode.com/posts/1 retrieves a JSON object; the title and body are shown.
2. Select **All posts**. A GET request to https://jsonplaceholder.typicode.com/posts retrieves a JSON array. The RecyclerView displays only each post title, in response order (normally 100 posts).
3. Scroll the list, then select **First post** to return to the original exercise.
4. Disable Internet access and retry after clearing the app cache or reinstalling. If no cached response is available, a failure message appears. Reconnect and tap either button to retry.

## Implementation

- INTERNET permission in AndroidManifest.xml.
- Volley 1.2.1: JsonObjectRequest and JsonArrayRequest.
- Gson 2.10: Post model and array-to-list conversion.
- RecyclerView: PostsAdapter and LinearLayoutManager.
- The two buttons preserve both the classroom example and the homework in one app.

Three local JUnit tests cover JSON object mapping, array ordering and empty arrays. Run the tests and the device demonstration before submission; the live API requires Internet access.
