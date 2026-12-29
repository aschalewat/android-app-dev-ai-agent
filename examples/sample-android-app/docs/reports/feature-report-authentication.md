# Feature report: email/password authentication

## How this was produced (read first)
The Claude CLI was not authenticated in the build sandbox, so `/android-feature` and the orchestrator could **not** be run. The requirements, design and code were written by the framework-building session following the agent definitions. Three **independent reviews** were then run in fresh-context subagents that read the agent contracts (`docs/reviews/code-review-authentication.md`, `docs/reviews/security-review-framework-and-sample.md` at repo root, `docs/reviews/framework-review.md`). The remediation below responds to them. So: the framework's *delegation mechanism* is untested live; the *artifacts and review loop* are real.

## Evidence (commands actually run)
| Check | Result |
|---|---|
| `gradle test` in `verification/jvm-subset` (domain + data/auth, MockWebServer) | 25 tests, 0 failures, run 3 times consecutively green |
| `scripts/validate-claude-config.sh` | pass |
| `scripts/test-hooks.sh` | 37/37 pass |
| Android modules compile / lint / ktlint / detekt / instrumented tests | **NOT RUN** (no Android SDK; Google Maven blocked) |
| `LoginViewModelTest`, `LoginScreenTest`, KeystoreCipher | written, **NOT RUN**; Keystore code has no test yet |
| PowerShell scripts | **NOT RUN** (no pwsh) |

## Review outcome and remediation
First-round verdicts: code review REJECT (1 Critical, 9 High), framework review REJECT (1 Critical, 5 High), security review: 3 High (guard/allowlist bypasses).
Fixed after review: Hilt/AGP incompatibility (Hilt pinned to 2.58), build-logic KSP line, navigation reset on rotation, dark-mode surface, sign-out UI, logout token + local-first clear, corrupt DataStore crash, app unit-test dependency, instrumentation runner, detekt config, password in `toString`, email validator over-strictness, `lint`/`test` task names (cover all modules/variants), command/skill name collision (skill renamed `mobile-security`), settings allowlist hardening, hook bypasses (+ 6 new test cases), fail-closed hooks, GitLab SDK image, doc claims.
**Not yet re-reviewed**: these fixes were verified only by the JVM-subset tests and config validators. A second independent review round is still required.

## Open issues (accepted for now)
Token refresh and lockout contract undefined; no tests for US-002 persistence and NFR-001 Keystore (needs instrumented tests); IME/insets handling (CR-17), live-region a11y (CR-18), Keystore on main thread (CR-12), save-failure error mapping (CR-13), unused `deleteKey` (CR-14), ktlint style violations (CR-22, run `ktlintFormat`), Room module unused by this feature (CR-30), CI actions not SHA-pinned, MCP versions unpinned. See the review files for the complete lists.
