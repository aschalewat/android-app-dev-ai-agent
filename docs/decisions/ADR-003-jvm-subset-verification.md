# ADR-003 JVM-subset verification build
- Status: accepted
- Context: Android modules cannot be built without the Android SDK and Google Maven, which CI sandboxes and quick checks often lack.
- Decision: keep `domain` and `data/auth` free of Android types so `examples/sample-android-app/verification/jvm-subset` compiles and tests them on a plain JVM; Android-only code (Keystore, DataStore, Hilt modules) lives in separate packages excluded from that build.
- Consequences: real test evidence for business logic and network mapping; it does NOT replace the full build or instrumented tests.
