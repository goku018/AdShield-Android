# AdShield Android — GeckoView architecture prototype v0.2.0

## Selected engine
GeckoView is the first production-engine candidate. Mozilla describes it as a self-contained embeddable Gecko engine intended for apps and browsers. It exposes browser-oriented APIs and built-in content-blocking / anti-tracking settings.

## Android compatibility
Configured for Android 9 (API 28) and newer. The build uses Java 17 (required by current GeckoView setup guidance) and Android SDK 35. Verify the selected GeckoView artifact and supported device matrix during release qualification.

## Current implementation
- Native Android browser shell.
- GeckoView engine.
- Gecko Enhanced Tracking Protection configured to STRICT.
- Address/search navigation.
- Dark AdShield shell.

## Not yet implemented
This is not a complete ad blocker and must not be marketed as one. Built-in tracking protection is not equivalent to full EasyList/uBlock filter-list support. A production ad-blocking layer still needs a tested filter engine integrated through supported GeckoView mechanisms (likely a Gecko WebExtension/content-blocking integration), plus filter-list licensing, updates, exception rules, cosmetic filtering, tests, and compatibility diagnostics.

The app does not promise removal of server-side ad insertion, ads baked into video streams, or all pre-roll/mid-roll ads. Those may be inseparable from the requested media or controlled by the streaming service.

## Commercial roadmap
1. Build and validate this GeckoView shell on Android 9+ devices.
2. Integrate a mature, maintained network + cosmetic filter engine through supported GeckoView APIs/WebExtensions. Do not rely on an improvised URL substring list.
3. Add tabs, bookmarks, history, downloads, private sessions, media/fullscreen handling, site permissions, HTTPS-only controls, and accessibility.
4. Add per-site allowlist, blocked-request diagnostics, filter updates with signatures/rollback, and false-positive reporting.
5. Validate DRM/Widevine and streaming playback on a representative site/device matrix.
6. Implement Google Play Billing subscriptions with server-side purchase-token validation, entitlement restoration, grace-period handling, cancellation/expiry handling, and Play policy compliance.
7. Complete privacy/security review, privacy policy, data-safety declarations, store listing, signing, and staged rollout.

## Business model
Free: baseline blocking and tracking protection.
Premium: advanced filter controls, custom lists, enhanced diagnostics and optional sync. Premium must not promise to defeat server-side or stream-integrated ads.

## Build
Open in Android Studio, use JDK 17, install Android SDK Platform 35, sync Gradle, and run `app` on an Android 9+ device/emulator. GeckoView is resolved from Mozilla's Maven repository.


## Optional cloud APK build with GitHub Actions
A workflow is included at `.github/workflows/android-apk.yml`. To use it:
1. Create a GitHub repository and upload the full project.
2. Ensure the repository contains the Gradle wrapper (`gradlew`, `gradlew.bat`, and `gradle/wrapper/gradle-wrapper.properties`). If absent, generate it once with Gradle 8.7 using `gradle wrapper --gradle-version 8.7`.
3. Push to the `main` branch, or run the workflow from the Actions tab.
4. Download `AdShield-debug-apk` from the completed workflow's Artifacts section.

This produces a debug-signed APK for testing, not a Play Store release. The source scaffold still needs a successful compile and device testing; the workflow does not certify functionality.
