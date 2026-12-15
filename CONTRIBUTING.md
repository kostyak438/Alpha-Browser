# Build and contribute

Open this directory in Android Studio Ladybug or a compatible newer version. Use JDK 17, Android SDK 35 and Build Tools 35.0.0. The Gradle wrapper downloads Gradle 8.9; the Android Gradle plugin is 8.7.3. First sync requires internet access.

```sh
bash tests/run.sh
bash gradlew assembleDebug
```

On Windows use `gradlew.bat assembleDebug` and run the tests with Git Bash. The debug APK is under `app/build/outputs/apk/debug/`. Its application ID ends in `.debug`, so it can coexist with the official release. `bash gradlew assembleRelease` produces an unsigned release; no signing secrets are required to build or contribute.

The JVM tests cover search, URL handling, history, tab expiry, menu order, version parsing and downloads using a loopback HTTP server. They are not Android instrumentation tests. Check your changes on a device or emulator. Include the Android and WebView versions in reports and explain which features you exercised. Update all three translations for new user-facing strings. Do not submit personal data, generated APKs or signing keys.

## Tag releases

Use `MAJOR.MINOR.PATCH` (for example, `1.0.0`). Increase versionCode, versionName and the About label before a new release. The in-app checker reads up to 30 recent public releases and compares numeric tags including those marked as GitHub prereleases. Tags with textual suffixes are ignored. Review the draft and test the APK before publishing.
