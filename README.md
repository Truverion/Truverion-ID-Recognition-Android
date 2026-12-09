<picture>
  <source media="(prefers-color-scheme: dark)" srcset="assets/truverion-logo-dark.svg">
  <img src="assets/truverion-logo.svg" alt="Truverion" width="240">
</picture>

# ID Document Recognition for Android

Use ID Scan to capture a supported identity document or open a saved document photo. The sample shows the recognized document type, available previews, and extracted fields.

<p>
  <a href="https://drive.google.com/file/d/1kh3rjIo9EuHpGOQUtyjWaQ4iGj-_Z-O9/view?usp=sharing"><img src="https://img.shields.io/static/v1?label=&amp;message=Download%20SDK&amp;color=22564B&amp;logo=android&amp;style=for-the-badge&amp;logoColor=white&amp;labelColor=22564B" alt="Download the Truverion SDK"></a>
  &nbsp;&nbsp;
  <a href="https://docs.truverion.tech/id-documents/id-document-recognition-sdk/mobile/android/sample-application"><img src="https://img.shields.io/static/v1?label=&amp;message=GitBook%20sample%20guide&amp;color=22564B&amp;logo=gitbook&amp;style=for-the-badge&amp;logoColor=white&amp;labelColor=22564B" alt="GitBook sample guide"></a>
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

For SDK access, licensing, or integration help, contact Truverion through any of these channels.

| Channel | Contact |
| --- | --- |
| <a href="mailto:contact@truverion.tech"><img src="https://img.shields.io/static/v1?label=&amp;message=Email&amp;color=22564B&amp;logo=maildotru&amp;style=flat&amp;logoColor=white&amp;labelColor=22564B" alt="Email"></a> | [contact@truverion.tech](mailto:contact@truverion.tech) |
| <a href="https://t.me/truverion"><img src="https://img.shields.io/static/v1?label=&amp;message=Telegram&amp;color=22564B&amp;logo=telegram&amp;style=flat&amp;logoColor=white&amp;labelColor=22564B" alt="Telegram"></a> | [@truverion](https://t.me/truverion) |
| <a href="https://wa.me/17062541372"><img src="https://img.shields.io/static/v1?label=&amp;message=WhatsApp&amp;color=22564B&amp;logo=whatsapp&amp;style=flat&amp;logoColor=white&amp;labelColor=22564B" alt="WhatsApp"></a> | [+1 (706) 254-1372](https://wa.me/17062541372) |

See the [GitBook support guide](https://docs.truverion.tech/resources-and-support/contact-and-support) for what to include when requesting a license or reporting an issue.

### Website and social channels

<p>
  <a href="https://truverion.tech"><img src="https://img.shields.io/static/v1?label=&amp;message=Website&amp;color=22564B&amp;logo=googlechrome&amp;style=flat&amp;logoColor=white&amp;labelColor=22564B" alt="Truverion website"></a>
  &nbsp;&nbsp;
  <a href="https://www.linkedin.com/company/truverion"><img src="https://img.shields.io/static/v1?label=&amp;message=LinkedIn&amp;color=22564B&amp;logo=data%3Aimage%2Fsvg%2Bxml%3Bbase64%2CPHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCAyNCAyNCI%2BPHBhdGggZmlsbD0id2hpdGUiIGQ9Ik00IDhoNHYxM0g0ek0xMCA4aDR2MmMxLTIgNy00IDcgNHY3aC00di03YzAtMy0zLTMtMyAwdjdoLTR6Ii8%2BPGNpcmNsZSBmaWxsPSJ3aGl0ZSIgY3g9IjYiIGN5PSI0IiByPSIyIi8%2BPC9zdmc%2B&amp;style=flat&amp;logoColor=white&amp;labelColor=22564B" alt="Truverion on LinkedIn"></a>
  &nbsp;&nbsp;
  <a href="https://www.facebook.com/share/1FbpXN8z6x/"><img src="https://img.shields.io/static/v1?label=&amp;message=Facebook&amp;color=22564B&amp;logo=facebook&amp;style=flat&amp;logoColor=white&amp;labelColor=22564B" alt="Truverion on Facebook"></a>
  &nbsp;&nbsp;
  <a href="https://x.com/Truverion"><img src="https://img.shields.io/static/v1?label=&amp;message=X&amp;color=22564B&amp;logo=x&amp;style=flat&amp;logoColor=white&amp;labelColor=22564B" alt="Truverion on X"></a>
</p>
