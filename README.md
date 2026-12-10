<picture>
  <source media="(prefers-color-scheme: dark)" srcset="assets/truverion-logo-dark.svg">
  <img src="assets/truverion-logo.svg" alt="Truverion" width="240">
</picture>

# ID Document Recognition for Android

Use ID Scan to capture a supported identity document or open a saved document photo. The sample shows the recognized document type, available previews, and extracted fields.

<p>
  <a href="https://drive.google.com/file/d/1kh3rjIo9EuHpGOQUtyjWaQ4iGj-_Z-O9/view?usp=sharing"><img src="assets/readme/sdk-download.svg" width="156" height="38" alt="Download SDK"></a>
  &ensp;
  <a href="https://docs.truverion.tech/id-documents/id-document-recognition-sdk/mobile/android/sample-application"><img src="assets/readme/sample-guide.svg" width="202" height="38" alt="GitBook sample guide"></a>
</p>

[Features](#features) · [Requirements](#requirements) · [Setup](#setup) · [Sample application](#sample-application) · [Troubleshooting](#troubleshooting) · [Support](#contact--support)

## Features

- Scan an ID with the camera or photo library.
- Recognize the document type and extract fields.
- Review document and portrait previews.

## Requirements

| Item | Required for this sample |
| --- | --- |
| Build tools | Android Studio, SDK Platform 34, and JDK 17 |
| Test device | ARM Android phone running Android 7.0 or later, with USB debugging enabled |
| Application ID | `tech.truverion.id.rec` |
| SDK and license | Use the SDK package for this sample and a license issued for the ID above. |

## Setup

### Get the source

```bash
git clone https://github.com/Truverion/Truverion-ID-Recognition-Android.git
cd Truverion-ID-Recognition-Android
```

### Install the SDK and run in Android Studio

1. Download the SDK. Place the `libidsdk/` Gradle module in the repository root, next to `app/`, with the licensed SDK binary at `libidsdk/idsdk.aar`. If your download contains only the AAR, create `libidsdk/build.gradle` with the two lines below.

   ```groovy
   configurations.maybeCreate("default")
   artifacts.add("default", file("idsdk.aar"))
   ```

2. Add a license issued for `tech.truverion.id.rec` at `app/src/main/assets/license` without a file extension.
3. Open the repository root in Android Studio. Set the **Gradle JVM** to JDK 17 and sync the project.
4. Select your connected phone, run the **app** configuration, and allow camera access when prompted.

## Sample application

Launch the app and check the license status before starting the workflow.

| Workflow | Start here | What to look for |
| --- | --- | --- |
| Scan with the camera | **Open Camera** | Place all four corners inside the guide, avoid glare, and hold steady while the app reads the document. |
| Scan a photo | **Choose a Photo** | Select a sharp image with the full document visible. |
| Review results | **Scan results** | Check the recognized type, document and portrait previews, and extracted fields. |

### Walkthrough

![Starting a scan, framing the document, holding steady, and reviewing scan results](assets/Truverion-ID-Document-Recognition-Android-Walkthrough.webp)

## Troubleshooting

| Symptom | What to check |
| --- | --- |
| Gradle sync cannot find the SDK | Check that the `libidsdk/` module and `idsdk.aar` are in the project root layout described above. |
| Gradle download times out | Confirm your network can reach the Gradle distribution server and its redirects, then retry sync. |
| SDK activation fails | Check the license file location and confirm the license was issued for `tech.truverion.id.rec`. |

## Next steps

- [Read the GitBook sample guide](https://docs.truverion.tech/id-documents/id-document-recognition-sdk/mobile/android/sample-application) for the platform walkthrough.
- [Check platform compatibility](https://docs.truverion.tech/get-started/platform-compatibility) before integrating the SDK.
- Explore the companion demo in [ID Scan for iOS](https://github.com/Truverion/Truverion-ID-Scan-iOS).

## Contact & Support

### Get SDK access

Need a demo package, native SDK files, or a license? Include the sample name and the application ID listed in [Requirements](#requirements).

<p>
  <a href="mailto:contact@truverion.tech?subject=SDK%20access%20%E2%80%94%20ID%20Document%20Recognition%20for%20Android"><img src="assets/readme/request-sdk.svg" width="179" height="38" alt="Request SDK access"></a>
  &ensp;
  <a href="https://docs.truverion.tech/resources-and-support/license-options">License options →</a>
</p>

### Get technical help

For build, activation, or integration issues, share the first step that fails, your OS and device model, and the exact error message. Remove license keys and personal data from any logs.

<p>
  <a href="mailto:contact@truverion.tech?subject=Technical%20support%20%E2%80%94%20ID%20Document%20Recognition%20for%20Android"><img src="assets/readme/technical-support.svg" width="207" height="38" alt="Email technical support"></a>
  &ensp;
  <a href="https://docs.truverion.tech/resources-and-support/contact-and-support">Support request guide →</a>
</p>

#### Direct channels

<p>
  <img src="assets/contact/email.svg" width="17" height="17" alt=""> <a href="mailto:contact@truverion.tech">contact@truverion.tech</a><br>
  <img src="assets/contact/whatsapp.svg" width="17" height="17" alt=""> <a href="https://wa.me/17062541372">WhatsApp · +1 (706) 254-1372</a><br>
  <img src="assets/contact/telegram.svg" width="17" height="17" alt=""> <a href="https://t.me/truverion">Telegram · @truverion</a>
</p>

<p>
  <a href="https://truverion.tech"><img src="assets/contact/website-circle.svg" width="28" height="28" alt="Truverion website"></a>
  &ensp;
  <a href="https://www.linkedin.com/company/truverion"><img src="assets/contact/linkedin-circle.svg" width="28" height="28" alt="Truverion on LinkedIn"></a>
  &ensp;
  <a href="https://www.facebook.com/share/1FbpXN8z6x/"><img src="assets/contact/facebook-circle.svg" width="28" height="28" alt="Truverion on Facebook"></a>
  &ensp;
  <a href="https://x.com/Truverion"><img src="assets/contact/x-circle.svg" width="28" height="28" alt="Truverion on X"></a>
</p>
