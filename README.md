<picture>
  <source media="(prefers-color-scheme: dark)" srcset="assets/truverion-logo-dark.svg">
  <img src="assets/truverion-logo.svg" alt="Truverion" width="240">
</picture>

# ID Document Recognition for Android

Use ID Scan to capture a supported identity document or open a saved document photo. The sample shows the recognized document type, available previews, and extracted fields.

[![Download the Truverion SDK](https://img.shields.io/static/v1?label=&message=Download%20SDK&color=126C59&logo=android&style=flat-square&logoColor=white&labelColor=233A35)](https://drive.google.com/file/d/1kh3rjIo9EuHpGOQUtyjWaQ4iGj-_Z-O9/view?usp=sharing) [![GitBook sample guide](https://img.shields.io/static/v1?label=&message=GitBook%20sample%20guide&color=233A35&logo=gitbook&style=flat-square&logoColor=white&labelColor=233A35)](https://docs.truverion.tech/id-documents/id-document-recognition-sdk/mobile/android/sample-application)

[Requirements](#requirements) · [Setup](#setup) · [Sample application](#sample-application) · [Troubleshooting](#troubleshooting) · [Contact & Support](#contact--support)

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

For SDK integration, demo access, or licensing, see the [GitBook support guide](https://docs.truverion.tech/resources-and-support/contact-and-support) or contact Truverion directly.

[![Email contact@truverion.tech](https://img.shields.io/static/v1?label=Email&message=contact%40truverion.tech&color=126C59&logo=maildotru&style=flat-square&logoColor=white&labelColor=233A35)](mailto:contact@truverion.tech) [![Telegram @truverion](https://img.shields.io/static/v1?label=Telegram&message=%40truverion&color=167DA5&logo=telegram&style=flat-square&logoColor=white&labelColor=233A35)](https://t.me/truverion) [![WhatsApp +1 (706) 254-1372](https://img.shields.io/static/v1?label=WhatsApp&message=%2B1%20(706)%20254-1372&color=167649&logo=whatsapp&style=flat-square&logoColor=white&labelColor=233A35)](https://wa.me/17062541372)

**Website & social links**

[![Truverion website](https://img.shields.io/static/v1?label=&message=Website&color=126C59&logo=googlechrome&style=flat-square&logoColor=white&labelColor=233A35)](https://truverion.tech) [![Truverion on LinkedIn](https://img.shields.io/static/v1?label=&message=LinkedIn&color=0A66C2&logo=data%3Aimage%2Fsvg%2Bxml%3Bbase64%2CPHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCAyNCAyNCI%2BPHBhdGggZmlsbD0id2hpdGUiIGQ9Ik00IDhoNHYxM0g0ek0xMCA4aDR2MmMxLTIgNy00IDcgNHY3aC00di03YzAtMy0zLTMtMyAwdjdoLTR6Ii8%2BPGNpcmNsZSBmaWxsPSJ3aGl0ZSIgY3g9IjYiIGN5PSI0IiByPSIyIi8%2BPC9zdmc%2B&style=flat-square&logoColor=white&labelColor=233A35)](https://www.linkedin.com/company/truverion) [![Truverion on Facebook](https://img.shields.io/static/v1?label=&message=Facebook&color=0866FF&logo=facebook&style=flat-square&logoColor=white&labelColor=233A35)](https://www.facebook.com/share/1FbpXN8z6x/) [![Truverion on X](https://img.shields.io/static/v1?label=&message=X&color=24292F&logo=x&style=flat-square&logoColor=white&labelColor=233A35)](https://x.com/Truverion)
