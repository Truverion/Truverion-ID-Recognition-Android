# Truverion ID Scan for Android

Scan an ID document with the camera or select a document photo. The launcher name is **ID Scan** and the Android application ID is `tech.truverion.id.rec`.

[Download the Truverion ID Recognition SDK for Android](https://drive.google.com/file/d/1kh3rjIo9EuHpGOQUtyjWaQ4iGj-_Z-O9/view?usp=sharing) · [Developer documentation](https://docs.truverion.tech)

## Demo walkthrough

![Truverion Android ID Recognition demo showing the home screen, camera scan, scan results, and extracted fields](assets/Truverion-id-recognition-android-sample-walkthrough.webp)

## Run in Android Studio

1. Copy your licensed Android document recognition AAR to `libidsdk/idsdk.aar`. The sample expects the `com.bio.idsdk.IDSDK` API. The source attachment did not include this binary.
2. Place the matching Android license at `app/src/main/assets/license`, with no extension. The license must be issued for `tech.truverion.id.rec`.
3. Open the project in Android Studio, install Android SDK Platform 34, and select JDK 17 for Gradle. Sync and run on an ARM Android phone.

The Gradle wrapper downloads its pinned Gradle release over HTTPS. Android Studio provides debug signing for local runs. Configure your own release signing for distribution.
