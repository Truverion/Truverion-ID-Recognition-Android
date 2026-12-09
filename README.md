# Truverion ID Scan for Android

Scan an ID document with the camera or select a document photo. The launcher name is **ID Scan** and the Android application ID is `tech.truverion.id.rec`.

[Download the Truverion ID Recognition Android SDK](https://drive.google.com/file/d/1kh3rjIo9EuHpGOQUtyjWaQ4iGj-_Z-O9/view?usp=sharing) · [Developer documentation](https://docs.truverion.tech)

[Setup](#run-in-android-studio) · [Walkthrough](#sample-application-walkthrough) · [Try the demo](#try-the-demo)

## Sample application walkthrough

![Four Android screens showing how to start a scan, frame the ID, hold it steady, and review the scan results](assets/Truverion-ID-Document-Recognition-Android-Walkthrough.webp)

## Requirements

- Android Studio with Android SDK Platform 34 and JDK 17.
- An ARM Android device running Android 7.0 or later.
- The document recognition SDK AAR and a license for `tech.truverion.id.rec`.

## Run in Android Studio

1. Copy your licensed Android document recognition AAR to `libidsdk/idsdk.aar`. The sample expects the `com.bio.idsdk.IDSDK` API.
2. Place the matching Android license at `app/src/main/assets/license`, with no extension. The license must be issued for `tech.truverion.id.rec`.
3. Open the project in Android Studio, install Android SDK Platform 34, and select JDK 17 for Gradle. Sync and run on an ARM Android phone.

The Gradle wrapper downloads its pinned Gradle release over HTTPS. Android Studio provides debug signing for local runs. Configure your own release signing for distribution.

## Try the demo

1. Tap **Open Camera** or **Choose a Photo**.
2. For camera scans, keep all four corners within the guide, avoid glare, and hold steady while the app reads the document.
3. Review the identified document type, document and portrait previews, and extracted fields.
