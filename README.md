# PHOENIX CHALLENGER 21 PRO MAX — Foundation 0.1.0

A fresh native Android launcher/application foundation using Kotlin and Jetpack Compose.

## Current build scope
- PHOENIX charcoal/gold/silver identity.
- Dashboard departments open individual screens (no longer inert tiles).
- Camera launch intent.
- Shortcuts to Android Settings, battery, network, storage and security settings.
- Declares itself as a Home app so Android can offer it as the default launcher.
- GitHub Actions workflow builds a debug APK and publishes it as an artifact.

## Important limitations
This is an Android application/launcher, not a replacement operating system or firmware. It cannot change the manufacturer's bootloader splash, Android system UI, hardware capabilities, or protected settings by itself. The boot animation and deeper system integration require a compatible firmware/system-level path and device-specific testing. The AI screen is a placeholder until an AI provider and secure backend are integrated. Do not place API keys in the Android app.

## Build
Requires JDK 17 and Gradle 8.9 or a compatible Gradle 8.x release, with Android SDK Platform 35 and Build Tools installed.

```bash
gradle :app:assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## GitHub mobile workflow
Upload these project files to the root of the `phoenix-ai` repository. The included workflow builds the APK on GitHub Actions. Download the `phoenix-challenger-debug-apk` artifact from the completed workflow run.

## Default launcher
After installing, press Home and select PHOENIX when Android asks which Home app to use. Choose Always only after testing. The original launcher remains installed and can be selected again in Android's Default apps settings.
