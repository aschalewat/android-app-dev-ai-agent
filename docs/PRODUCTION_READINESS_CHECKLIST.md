# Production readiness checklist

Status levels: **Implemented → Configuration validated → Locally tested → Integration tested → Production verified.** Record the highest level evidenced, with the command and date. Unevidenced items are `NOT VERIFIED`.

## Code quality
- [ ] Compiles (`assembleDebug`, `assembleRelease`)
- [ ] ktlint, detekt, Android Lint clean
- [ ] No architecture violations; no duplication hotspots
## Testing
- [ ] Unit tests pass; integration tests pass; UI tests pass where applicable
- [ ] Critical journeys + regression tests covered; acceptance criteria traced
## Security
- [ ] gitleaks clean; no secrets in repo/BuildConfig/logs
- [ ] Tokens Keystore-encrypted; no plaintext sensitive storage
- [ ] Manifest: minimal permissions, exported components justified, cleartext off, backup rules
- [ ] Dependency scan: no unresolved Critical/High
- [ ] TLS/pinning decision documented
## Performance
- [ ] No main-thread blocking (StrictMode run); recomposition reviewed; startup measured; DB queries/indices reviewed; network caching/pagination reviewed
## Accessibility
- [ ] TalkBack pass, 48dp targets, contrast, 200% font
## Release
- [ ] Release build succeeds and is signed (apksigner/bundletool verify)
- [ ] versionCode/versionName correct; R8 mapping archived
- [ ] Release notes, rollback plan, staged rollout plan
- [ ] Play Console: data safety, privacy policy, target API level, content rating
- [ ] **Human approval recorded** for signing and publishing
## Operations
- [ ] Crash reporting and monitoring configured (opt-in, PII-scrubbed)
- [ ] Backend contract/versioning and force-update strategy defined

For this repository's own state see `docs/reports/final-implementation-report.md`.
