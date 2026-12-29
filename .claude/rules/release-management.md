# Release management
- Versioning: SemVer `versionName`; `versionCode` strictly increasing (derive from CI run or tag, documented).
- Signing: config reads `KEYSTORE_PATH`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD` from env/CI secrets; no literals; keystores never in repo.
- Release builds only after: tests green, lint/detekt/ktlint green, security review without Critical/High, code review APPROVE.
- Produce AAB for Play and APK for sideload/testing; verify signature.
- Publishing to Google Play and creating production tags requires explicit human approval; pipelines use manual approval environments.
- Every release has notes, a rollback plan and a staged-rollout recommendation.
