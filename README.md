<picture>
  <source media="(prefers-color-scheme: dark)" srcset="assets/truverion-logo-dark.svg">
  <img src="assets/truverion-logo.svg" alt="Truverion" width="240">
</picture>

# ID Document Recognition for Android

Use ID Scan to capture a supported identity document or open a saved document photo. The sample shows the recognized document type, available previews, and extracted fields.

## Download the demo

**[Truverion-ID-Recognition-Android.zip](https://drive.google.com/file/d/1RIXkikmUZF3PhH6xwX93Kq-iZ5ErCOQS/view?usp=sharing)**

Extract the ZIP and follow the setup steps below for Android.

[Platform guide](https://docs.truverion.tech/id-documents/id-document-recognition-sdk/mobile/android/sample-application) · [Requirements](#requirements) · [Setup](#setup) · [Walkthrough](#walkthrough) · [Support](#contact--support)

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

### Open the project

Use the extracted demo folder for the setup steps below.

### Install the SDK and run in Android Studio

1. Place the `libidsdk/` Gradle module in the extracted project folder, next to `app/`, with the licensed SDK binary at `libidsdk/idsdk.aar`. If your download contains only the AAR, create `libidsdk/build.gradle` with the two lines below.

   ```groovy
   configurations.maybeCreate("default")
   artifacts.add("default", file("idsdk.aar"))
   ```

2. Add a license issued for `tech.truverion.id.rec` at `app/src/main/assets/license` without a file extension.
3. Open the extracted project folder in Android Studio. Set the **Gradle JVM** to JDK 17 and sync the project.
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

Contact us for SDK access, licensing, or help integrating this demo.

<img src="https://raw.githubusercontent.com/Truverion/Truverion-Face-Android-Demo/e74c1b44a332b7e7c030c1c26a53f0254d658169/assets/contact/email.svg" width="18" height="18" alt="">&nbsp; **Email** [contact@truverion.tech](mailto:contact@truverion.tech)  
<img src="https://raw.githubusercontent.com/Truverion/Truverion-Face-Android-Demo/e74c1b44a332b7e7c030c1c26a53f0254d658169/assets/contact/whatsapp.svg" width="18" height="18" alt="">&nbsp; **WhatsApp** [+1 (706) 254-1372](https://wa.me/17062541372)  
<img src="https://raw.githubusercontent.com/Truverion/Truverion-Face-Android-Demo/e74c1b44a332b7e7c030c1c26a53f0254d658169/assets/contact/telegram.svg" width="18" height="18" alt="">&nbsp; **Telegram** [@truverion](https://t.me/truverion)

[Demo documentation](https://docs.truverion.tech/id-documents/id-document-recognition-sdk/mobile/android/sample-application) · [Support request guide](https://docs.truverion.tech/resources-and-support/contact-and-support)

<img src="https://raw.githubusercontent.com/Truverion/Truverion-Face-Android-Demo/e74c1b44a332b7e7c030c1c26a53f0254d658169/assets/contact/website.svg" width="18" height="18" alt="">&nbsp; [Website](https://truverion.tech) · <img src="https://raw.githubusercontent.com/Truverion/Truverion-Face-Android-Demo/e74c1b44a332b7e7c030c1c26a53f0254d658169/assets/contact/linkedin.svg" width="18" height="18" alt="">&nbsp; [LinkedIn](https://www.linkedin.com/company/truverion) · <img src="https://raw.githubusercontent.com/Truverion/Truverion-Face-Android-Demo/e74c1b44a332b7e7c030c1c26a53f0254d658169/assets/contact/facebook.svg" width="18" height="18" alt="">&nbsp; [Facebook](https://www.facebook.com/share/1FbpXN8z6x/) · <img src="https://raw.githubusercontent.com/Truverion/Truverion-Face-Android-Demo/e74c1b44a332b7e7c030c1c26a53f0254d658169/assets/contact/x.svg" width="18" height="18" alt="">&nbsp; [X](https://x.com/Truverion)
