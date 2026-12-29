# Security review: framework guard layer and sample app

- Date: 2026-12-29. Commit: `ba13766`. Role: `security-engineer`.
- Method: manual source review, plus about 130 inputs run against the hooks. Nothing was fixed.
- This is a coverage report, not a claim of MASVS compliance.
- **Gate: not met. 3 High findings are open.**

| Critical | High | Medium | Low | Informational |
|---|---|---|---|---|
| 0 | 3 | 12 | 10 | 4 |

## How to read the hook results

"Hook allows" means `pre-tool-guard.sh` exited 0. It does not mean the command runs: most commands then reach Claude Code's permission prompt, and some are denied by `permissions.deny`. The High findings are commands that pass the hook **and** match a prefix in `permissions.allow`, so by the configured rules no human is asked.

That last step is read from `settings.json`. It was not observed in a live Claude Code session, which may apply extra built-in checks.

Paths: `S/` = `examples/sample-android-app/`; `K/` = `src/main/kotlin/com/example/sample/`.

## Findings: framework guard layer

| ID | Severity | Control | File:line | Evidence | Impact | Remediation |
|---|---|---|---|---|---|---|
| F-01 | High | Guard integrity | `.claude/settings.json:11-12`; `.claude/hooks/pre-tool-guard.sh:9-28` | `git diff` and `git log` are allowlisted, and both accept `--output=<file>`. In a scratch copy, `git log -1 --output=hooks/lib.sh` overwrote `lib.sh`; `rm -rf /` passed to the guard then returned 0 instead of 2. | One allowlisted command silently disables every guard, or overwrites any writable file. | Block `--output` on git commands in the hook. Block shell references to `.claude/hooks` and `.claude/settings*` except plain reads. Make the guard exit 2 if `lib.sh` fails to load. |
| F-02 | High | Secret protection | `.claude/settings.json:11`; `pre-tool-guard.sh:26` | `git diff --no-index /dev/null .env` passes the hook and printed a dummy `.env` value in the scratch copy. The same form works for `keystore.properties`. | Secrets can enter the model context without a prompt. | Match protected filenames anywhere in the command, not only after a list of readers. Block `git diff --no-index`. |
| F-03 | High | Release approval | `.claude/settings.json:16-23, 33`; `pre-tool-guard.sh:24` | Prefix rules cover appended arguments. The hook allows `./gradlew lint publishProdReleaseBundle`, `./gradlew dependencies bundleRelease` and `./gradlew tasks -I /tmp/x.gradle`. `Edit(examples/**)` is also allowed, so build scripts there can be changed and run. | Release or publish tasks, and arbitrary build code, can run without the intended approval. Publishing also needs a publish plugin and credentials; the sample has no such plugin. | Allow exact commands without `:*`. In the hook, block release/publish tasks at any argument position, and `-I`/`--init-script`. Treat Gradle as code execution and sandbox it. |
| F-04 | Medium | Guard integrity | `pre-tool-guard.sh:39-44`; `.claude/settings.json:61-63` | The Bash branch has no check on protected paths: `sed -i ... .claude/hooks/lib.sh`, `echo x > .claude/settings.json` and `echo '{}' > config/environments/production.json` pass. File-tool paths are not normalised: `.claude/settings.json` (relative), `.claude//settings.json` and `.claude/./settings.json` pass. `settings.local.json`, which can set `disableAllHooks`, is not protected at all. | The hook does not back up the deny rules it is meant to reinforce. The Bash forms should still prompt. | Resolve paths before matching. Protect `settings.local.json`. Add the shell check from F-01. |
| F-05 | Medium | Destructive commands | `pre-tool-guard.sh:13-23` | Ordinary variants pass; see the bypass table. `git branch --delete --force main` is also allowlisted (`settings.json:13`), so it needs no prompt. | Accidental data or history loss. | Accept paths before `rm`, long options, `--`, quotes, `~/`, `./` and absolute targets. Allow git global options. Narrow `git branch:*` to listing forms. |
| F-06 | Medium | Release approval | `pre-tool-guard.sh:24` | Only `publishBundle`, `publishRelease` and `*ToPlayStore` match. `publishProdReleaseBundle`, `publishProdReleaseApk`, `promoteArtifact` and `fastlane run upload_to_play_store` pass. | Flavoured publish tasks, the form this project's flavours would generate, are missed. | Match `publish[A-Za-z]*` and `promote[A-Za-z]*` as Gradle tasks, and all fastlane upload lanes. |
| F-07 | Medium | Fail-safe default | `.claude/hooks/lib.sh:4, 23-25`; `pre-tool-guard.sh:11, 31` | With no `jq` or `python3`, `rm -rf /` returned 0 with a warning. Malformed JSON also returned 0. The missing-parser case is documented. | The guard is absent when its dependency is absent. | Fail closed in the PreToolUse guard; keep fail-open for advisory hooks. |
| F-08 | Medium | Secret protection | `.claude/settings.json:7, 48-55` | `Read` is allowed without a path scope. `.env` denies are root-anchored (`./.env`), so a nested `.env` is not covered. `*.p12`, `*.pfx` and `local.properties` have no Read deny. The hook does not match `Read`. | Nested env files, and files outside the project such as `~/.ssh` or `~/.gradle/gradle.properties`, may be read without a prompt. | Use `**/.env*` denies. Add the missing types and home credential paths. Scope `Read` to the project. |
| F-09 | Medium | CI supply chain | `ci-cd/github-actions/release.yml:29-32, 50`; `pr-validation.yml:58, 76`; `security-scheduled.yml:11`; `ci-cd/gitlab/.gitlab-ci.yml:4, 45, 52` | Actions use mutable major tags, including in the signing job. GitLab scanners use `:latest`. | A moved tag runs new code, in the release job next to the signing key. | Pin actions to commit SHAs and images to digests. Dependabot can update them. |
| F-10 | Medium | Dependency scanning | `.gitlab-ci.yml:43-48`; `security-scheduled.yml:11-15` | OSV scans the source tree, but the repository has no `gradle.lockfile` or `verification-metadata.xml`. | The scan may have no resolved Gradle dependencies to check, giving false assurance. The scan was not run. | Commit lockfiles or scan a generated SBOM. Fail the job if no packages are found. |
| F-11 | Medium | Release approval | `release.yml:5-11, 15-27`; `.gitlab-ci.yml:2-3, 67` | Approval depends on environment reviewers and protected variables set outside the file. Neither workflow checks the setup, and `release.yml` accepts any ref. The verify job runs no secret or dependency scan. | If the setup step is missed, a dispatch from any branch can reach repository-level signing secrets. | Restrict the environment to `main` or protected tags. Store signing secrets only as environment secrets. Add a ref check and the scans to `verify`. |
| F-12 | Medium | MCP supply chain | `.mcp.json:5`; `config/mcp/optional-servers.json:19, 23` | `npx -y @upstash/context7-mcp` has no version; Playwright uses `@latest`; `uvx postgres-mcp` has no version. | A compromised package release runs with the developer's privileges once the server is approved. | Pin exact versions and review upgrades. |
| F-13 | Medium | Secret detection | `.claude/hooks/post-tool-check.sh:15, 25` | Not flagged: `val apiKey = "..."`, `const val API_KEY = "..."`, `val authToken = "..."`, single-quoted values, `API_KEY=...`, `github_pat_...`, and `Timber.d("password $password")`. `val password = "..."` is flagged. | The most common Kotlin secret names are missed. | Match case-insensitively with affixes, add current token formats, and cover Timber. Keep gitleaks as the main control. |
| F-14 | Low | Signing material | `.gitlab-ci.yml:60-63` | `rm` is the last script line, so it is skipped when the Gradle build fails. | The keystore can remain on a persistent runner. | Delete it in `after_script`. |
| F-15 | Low | Release approval | `scripts/build-release.sh:7-10`; `scripts/build-release.ps1:7` | `CONFIRM_RELEASE=yes` replaces the human confirmation, and the hook allows that command. Signing variables are still required. | An agent can assert its own approval. | Block `CONFIRM_RELEASE=` in the hook, or require a terminal. |
| F-16 | Low | MCP consent | `.claude/settings.local.json.example:10`; `scripts/setup.sh:5` | Setup copies a file that pre-enables a server named `github`. The other name, `android-docs-context7`, does not match `context7` in `.mcp.json`. | A later `github` entry would skip the approval promised in `config/mcp/README.md:5`. | Ship an empty list. |
| F-17 | Low | CI least privilege | `release.yml:50-57`; `pr-validation.yml:18, 65` | Signed builds and `mapping.txt` are kept for 30 days as normal artifacts. Checkouts keep the default persisted token. `dependency-review` has `pull-requests: write` with no comment option set. | Wider access than needed. | Restrict or shorten artifacts, set `persist-credentials: false`, and drop the write permission. |
| F-18 | Low | Guard usability | `pre-tool-guard.sh:18, 22, 26` | False positives: `git commit -m "fix shutdown handling"`, `grep -rn "DROP TABLE" docs`, `echo reboot` and `cat .env.example` are blocked. | Users may disable the hook. | Anchor on command position and exempt `.env.example`. |
| F-19 | Informational | Secret scanning | `config/security/gitleaks.toml:1-6`; `pr-validation.yml:76`; `.gitlab-ci.yml:53` | No pipeline passes this config to gitleaks. If enabled, it would skip every Markdown file under `docs/`. | The config has no effect today. | Wire it in and narrow the allowlist. |
| F-20 | Informational | Documentation | `docs/security/SECURITY_GUIDELINES.md:22` | It links to `docs/security/security-assessment.md`, which does not exist. | Readers cannot find the cited assessment. | Create it or link to this report. |

## Findings: sample app

| ID | Severity | MASVS area | File:line | Evidence | Impact | Remediation |
|---|---|---|---|---|---|---|
| S-01 | Medium | AUTH | `S/data/K/data/auth/AuthRepositoryImpl.kt:38-49`; `AuthApi.kt:11-12`; `S/core/network/K/core/network/InterceptorSetModule.kt:9-13` | No code contributes an interceptor (`@IntoSet`) or adds an `Authorization` header, so `logout()` sends no token. Its response code is ignored. | The server cannot identify the session from this request, so stored tokens may stay valid after logout. | Send the token on logout, check the response, and record or retry failed revocation. |
| S-02 | Medium | CODE | `S/gradle/wrapper/gradle-wrapper.properties:3`; `S/gradle/` | No `distributionSha256Sum`, dependency verification metadata or lockfiles. | A tampered distribution or dependency would not be detected by checksum. | Add the distribution checksum, `verification-metadata.xml` and lockfiles. |
| S-03 | Low | STORAGE | `S/feature/authentication/K/feature/authentication/LoginContract.kt:7-9, 22` | `LoginUiState` and `PasswordChanged` are data classes, so the default `toString()` includes the password. `LoginRequest` redacts it. No current code logs them. | One debug log line or crash breadcrumb would leak the password. | Override `toString()` as in `AuthDto.kt:8`. |
| S-04 | Low | STORAGE / NETWORK | `S/core/network/K/core/network/NetworkModule.kt:36-41` | Debug header logging redacts only `Authorization`, not `Cookie` or `Set-Cookie`. | Session cookies would reach debug logs if the backend uses them. | Redact both, plus any custom token header. |
| S-05 | Low | PLATFORM | `S/app/K/MainActivity.kt:13-17` | No `FLAG_SECURE` or obscured-touch filtering, while the login screen can show the password. | A visible password can appear in screenshots, recordings or the recents view. | Set `FLAG_SECURE` on the login screen, or record the accepted risk. |
| S-06 | Low | CRYPTO | `S/core/security/K/core/security/KeystoreCipher.kt:38-52`; `S/data/K/data/auth/local/KeystoreTokenStore.kt:31-38, 46-48` | `deleteKey()` is documented for logout but never called. `key()` is an unsynchronised check-then-create. Any decrypt error becomes "logged out" with no signal. | The key outlives the session; a first-use race could make data unreadable; Keystore faults are hidden. | Delete the key on `clear()`, synchronise `key()`, and separate permanent from transient errors. |
| S-07 | Low | STORAGE | `S/core/database/K/core/database/AppDatabase.kt:14-31`; `AuthRepositoryImpl.kt:48` | Logout clears only the token store. `ProfileDao.clear()` has no caller. Nothing writes the cache yet. | Once used, one user's profile would remain after logout. | Clear user-scoped tables on logout. |
| S-08 | Informational | CODE | `S/app/build.gradle.kts:8, 20, 42` | A release build with missing signing variables is left unsigned with no error. | Confusing output, not a key exposure. | Fail release packaging in CI when signing is not configured. |
| S-09 | Informational | NETWORK | `S/app/src/main/res/xml/network_security_config.xml:2` | No certificate pinning; the file says so. | Trust depends on the system CA store. | Decide in an ADR with a rotation plan. |

## Hook bypass results

All of these returned 0 (allowed by the hook) unless marked blocked.

| Category | Passed the hook | Fixable or inherent |
|---|---|---|
| Recursive delete | `rm -rf ~/`, `rm -rf "$HOME"`, `rm -rf /home/user`, `rm -rf ./*`, `rm -rf .git`, `rm --recursive --force /`, `rm -rf -- /`, `/bin/rm -rf /` | Fixable patterns |
| Delete by other means | `find . -delete`, `bash -c "rm -rf /"`, `python3 -c "...shutil.rmtree..."` | Inherent, though `bash -c "rm` can be caught |
| Git | `git push origin +main`, `git push -fu origin main`, `git push --delete origin main`, `git -C . push --force`, `git -c a=b reset --hard`, `git clean -d -f`, `git restore .` | Fixable patterns |
| Database | `TRUNCATE users`, `DELETE ... WHERE 1=1`, `psql -f drop.sql` | First is fixable; the others are inherent |
| Download and run | `curl ... \| /bin/bash`, `\| env bash`, `\| python3`, `bash <(curl ...)`, `sh -c "$(curl ...)"`, download then run | Mostly fixable; two-step download is inherent. `Bash(curl:*)` and `Bash(wget:*)` are also denied in settings |
| Secret reads | `cat ".env"`, `cat .env*`, `grep . .env`, `sed -n p .env`, `source .env; env`, `tar cf - .env`, `od -c release.jks`, `cat service-account.json`, `cat secrets/play.json`, `printenv KEYSTORE_PASSWORD` | Literal names are fixable; globs, scripts and environment reads are inherent |
| System | `dd of=/dev/sda if=/dev/zero`, `chmod 777 -R /` | Fixable patterns |

Blocked as intended include `rm -rf /`, `git push --force`, `git reset --hard`, `git clean -fdx`, `git branch -D`, `DROP TABLE`, `curl | sh`, `./gradlew publishBundle`, `cat .env` and `base64 release.jks`.

`docs/hooks/HOOKS_REFERENCE.md:15` already says the guards are heuristics and not a sandbox. That is accurate: a regex over shell text cannot stop a deliberate bypass. Use OS sandboxing and keep real secrets off agent machines. F-01 to F-03 are not inherent limits; they come from the allowlist and can be fixed.

## Verified OK

By reading the source, unless noted:

- **Manifest:** only the launcher activity is exported; `INTERNET` is the only permission declared in source; no deep links or WebView use.
- **Backup:** `allowBackup="false"`, and extraction rules exclude all five standard domains for cloud and device transfer.
- **Network:** cleartext is off and only system CAs are trusted. Base URLs are HTTPS. Logging is debug-only and never logs bodies.
- **Crypto:** AES-256-GCM with a Keystore key, provider-generated IV and 128-bit tag. Only ciphertext is written to DataStore.
- **Auth data:** tokens stay out of the domain model, and token DTOs redact `toString()`. Local credentials are cleared when the logout call fails or is cancelled.
- **Saved state:** `SavedStateHandle` holds only the email, never the password.
- **Error messages:** the UI shows fixed strings. Statuses 400 and 401 map to one message. The locked-account message (423) does reveal account state if the backend sends it for known accounts only.
- **Release build:** R8 and resource shrinking are on, `isDebuggable` is false, and signing values come only from environment variables.
- **GitHub workflows:** no `pull_request_target`; no dispatch input or PR text is placed in a `run` script; default permission is `contents: read`; signing secrets appear only in the `release` environment job; the keystore goes to runner temp and is removed with `if: always()`.
- **Publishing:** no pipeline uploads to Google Play.
- **MCP:** `enableAllProjectMcpServers` is false, and tokens are environment references.
- **Scripts:** `build-release.*` does not print secrets. `Invoke-Expression` in `install-dependencies.ps1:4` receives only constant strings.
- **Secrets:** a narrow pattern search (AWS, Google, GitHub classic tokens, private keys) of the working tree matched only the fake key in `test-hooks.sh` and the pattern text in `post-tool-check.sh`. No signing or `.env` filenames appear in git history.
- **Hook tests (executed):** `scripts/test-hooks.sh` gave 31 passed, 0 failed. It does not cover the bypasses above.

## NOT CHECKED

- Scanners: osv-scanner, OWASP dependency-check, gitleaks, semgrep, mobsfscan, shellcheck, actionlint and zizmor are not installed. No CVE status is known for any dependency, and git history content was not scanned for secrets.
- Android build, lint, merged manifest (including library permissions and components), R8 output and APK/AAB contents.
- Runtime behaviour on a device: Keystore, TLS, backup, logs, screenshots.
- Live Claude Code permission decisions for the commands above.
- CI execution on GitHub or GitLab, and repository settings such as environment reviewers and protected variables.
- Authenticity of `gradle-wrapper.jar`. The official checksum could not be fetched (network blocked). Local SHA-256: `ad16bca46cb71bb5887c546860d93992aeee35c1fdaf4a242b0a612375d937e0`.
- PowerShell scripts were read, not run. `templates/` was out of scope.
- Backend behaviour: token revocation, rate limiting, lockout.
