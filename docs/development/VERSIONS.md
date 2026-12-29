# Version verification log

Policy: verify against official sources before pinning. Date of check: 2026-12-29, from the framework build sandbox.

| Dependency | Pinned | Source checked | Status |
|---|---|---|---|
| Kotlin | 2.5.0 | Maven Central metadata | verified (latest stable) |
| KSP plugin | 2.3.16 | Maven Central | verified |
| Hilt | 2.58 | exists on Maven Central; chosen because 2.59+ needs AGP 9; combination with AGP 8.13/KSP/Kotlin 2.5 not build-tested | partially verified |
| kotlinx.coroutines | 1.11.0 | Maven Central (1.12.0-rc01 exists, skipped) | verified |
| kotlinx.serialization | 1.13.0 | Maven Central | verified |
| Retrofit | 3.0.0 | Maven Central | verified |
| OkHttp | 5.5.1 | Maven Central | verified |
| Coil 3 | 3.7.0 | Maven Central | verified |
| Timber | 5.0.1 | Maven Central | verified |
| JUnit 4 / MockK / Turbine | 4.13.2 / 1.14.13 / 1.2.1 | Maven Central | verified |
| Detekt / ktlint-gradle | 1.23.8 / 15.0.1 | Maven Central / Gradle plugin portal | verified |
| Gradle wrapper | 8.14.3 | services.gradle.org (current release 9.x exists; 8.14.3 chosen for AGP 8.13 compatibility, **not verified**) | review |
| AGP | 8.13.2 | Google Maven unreachable (dl.google.com blocked) | **UNVERIFIED** |
| Compose BOM, Room, Navigation, Lifecycle, Activity, Hilt-Navigation, DataStore, WorkManager, core-ktx | see catalog | Google Maven unreachable | **UNVERIFIED** |
| compileSdk/targetSdk 36 | 36 | not checked against current Play policy | **UNVERIFIED** |

Run `./gradlew dependencyUpdates`-style checks or the Android Studio version-catalog assistant once with network access, then update this table. Compatibility matrices to check: AGP ↔ Gradle, Kotlin ↔ KSP ↔ Compose compiler plugin, Hilt ↔ KSP.

## Update after network access to dl.google.com was granted (2026-12-29)
Latest stable on Google Maven: AGP 9.5.3, Compose BOM 2026.12.00, Room 2.8.5, Navigation Compose 2.10.2, Hilt-Navigation-Compose 1.4.0, Lifecycle 2.11.1, Activity 1.13.1, DataStore 1.3.0, WorkManager 2.12.0, core-ktx 1.20.0.
The catalogs still pin the older UNVERIFIED values on purpose: nothing has been build-tested, and AGP 9 changes the Kotlin plugin model (built-in Kotlin), so `build-logic/Conventions.kt` needs migrating. Recommended follow-up: move to AGP 9.x + Gradle 9.x + Hilt 2.61 together, update the BOM/AndroidX pins, install the Android SDK and run the full build.
