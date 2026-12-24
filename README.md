# Для Сони

The Android app wraps the page in `index.html` and can be installed on Android.

To get the APK, open the repository's **Actions** tab, select the latest
**Build Android APK** run, and download the `for-sonya-apk` artifact. The
artifact contains `app-debug.apk`.

To build locally with Android SDK 35 and Gradle 8.7 installed, run:

```sh
gradle assembleDebug
```

The APK will be at `app/build/outputs/apk/debug/app-debug.apk`.