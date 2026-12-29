# Production Android template

Multi-module Clean Architecture app (app, core/*, feature/*, data, domain, build-logic), derived from `examples/sample-android-app`, which is the same code after the framework implemented a feature (email/password authentication) through the full lifecycle.

## Use it
`/android-init MyApp production` (or copy manually), then:
1. Replace package `com.example.sample` and `rootProject.name`, `applicationId`, namespaces (search for `com.example.sample`).
2. Set real base URLs in `app/build.gradle.kts` (`.invalid` hosts are placeholders on purpose).
3. Replace the authentication API contract (`data/.../auth/AuthApi.kt`) with your backend's.
4. Delete modules you do not need (remove from `settings.gradle.kts` and `app/build.gradle.kts`). Not every app needs `core:database`, `feature:profile`, etc.
5. `feature:dashboard|profile|settings` are placeholders; create real screens from `docs/design/`.
6. Verify catalog versions marked UNVERIFIED in `gradle/libs.versions.toml`.

## Status (see docs/PRODUCTION_READINESS_CHECKLIST.md)
Android modules have NOT been compiled in the framework's build sandbox (no Android SDK / Google Maven access). The Android-free parts (domain, data/auth) are compiled and tested via `verification/jvm-subset`.
