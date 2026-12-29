# Code review: email/password authentication

- **Reviewer role:** `code-reviewer` (independent of the author). **Date:** 2026-12-29
- **Scope:** `domain`, `data`, `core/{security,network,database,navigation,designsystem}`, `feature/authentication`, `app`, `build-logic`, version catalog (plus `config/detekt`, because it gates the build)
- **Paths** below are relative to `examples/sample-android-app`. Kotlin files are cited by file name after the first mention.

## Verdict: REJECT

| Critical | High | Medium | Low | Info |
|---|---|---|---|---|
| 1 | 9 | 12 | 8 | 3 |

The project cannot be built with the pinned versions. If it could, login state would be lost on rotation, dark-mode input would be close to unreadable, and users would have no way to sign out. The layering is sound and the domain/data code is clean. Re-review is required after the Critical and High items are fixed.

## How findings were established

**No Android module was compiled, linted or run** (no Android SDK; Google Maven is blocked). Evidence tags:

- **[RUN]** reproduced in a scratch copy outside the repository
- **[DOC]** stated by the upstream project
- **[READ]** concluded from reading the code; confirm on a device or with a real build

| Check | Result |
|---|---|
| JVM subset, scratch copy (Gradle 8.14.9, JDK 21) | 23/23 existing tests passed |
| `build-logic` compile, AGP DSL types replaced by hand-written stubs | **Failed** (CR-01). Passed once the KSP dependency was removed |
| `core/network`, `core/common`, `core/testing` Kotlin sources compiled on the JVM (no annotation processing) | Passed |
| detekt CLI 1.23.8 with the project config | **Failed**: invalid config. With the bad entry removed: 11 issues |
| ktlint CLI 1.7.1 with the project `.editorconfig` | **Failed**: about 275 violations. The Gradle plugin may use another ktlint version, so its count may differ |
| Behaviour probes for the repository, validator and UI state | Results quoted in the findings |
| `./gradlew` build, lint, unit tests of Android modules, instrumented tests | **Not run** |

## Findings

### Critical

| ID | Location | Evidence | Impact | Fix |
|---|---|---|---|---|
| CR-01 | `build-logic/convention/build.gradle.kts:9`, `gradle/wrapper/gradle-wrapper.properties:3`, `gradle/libs.versions.toml:6` | **[RUN]** Gradle 8.14 embeds Kotlin 2.0.21. `compileOnly(libs.ksp.gradle.plugin)` adds KSP 2.3.16, and `:convention:compileKotlin` fails: "Module was compiled with an incompatible version of Kotlin. The binary version of its metadata is 2.3.0, expected version is 2.0.0". | Convention plugins do not compile, so no module can be configured or built. | Delete line 9: `Conventions.kt` uses no KSP types. The compile then passes. Resolve together with CR-02, which needs a newer Gradle anyway. |

### High

| ID | Location | Evidence | Impact | Fix |
|---|---|---|---|---|
| CR-02 | `gradle/libs.versions.toml:4,7` | **[DOC]** The Hilt Gradle plugin has required AGP 9 (and Gradle 9.1) since [Dagger 2.59](https://github.com/google/dagger/releases/tag/dagger-2.59). The catalog pins Hilt 2.61 with AGP 8.13.2 and Gradle 8.14.3. | Every module using `sample.android.hilt` is on an unsupported combination and is expected to fail. | Either pin Hilt 2.58 or lower and check it against Kotlin 2.5.0 and KSP 2.3.16, or move to AGP 9 and Gradle 9.1+. The AGP 9 route also needs `Conventions.kt` migrated (built-in Kotlin, changed `CommonExtension`). |
| CR-03 | `app/src/main/kotlin/com/example/sample/AppRoot.kt:26-32` | **[READ]** `LaunchedEffect(authState)` also runs on first composition, so it re-runs after every activity recreation. It then pops the whole restored graph and navigates to a fresh destination. | Rotation on the login screen destroys `LoginViewModel`: typed input is lost and an in-flight login is cancelled. Email restoration after process death fails too, because the restored entry is discarded. When signed in, rotation resets navigation to the dashboard. | Skip navigation when the current destination already matches the auth state, or act only on real transitions. Keep `startDestination` fixed for the lifetime of the graph. Add a `StateRestorationTester`/recreation test. |
| CR-04 | `core/designsystem/src/main/kotlin/com/example/sample/core/designsystem/Theme.kt:40`, `app/src/main/res/values/themes.xml:3`, `MainActivity.kt:16` | **[READ]** There is no `Surface` or `Scaffold` anywhere, and the window theme is always `Theme.Material.Light`. | In dark mode, light `onSurface` input text is drawn on a light window background. Login input is close to unreadable, violating NFR-004. | Wrap content in `Surface(Modifier.fillMaxSize())`, and use a DayNight window theme or a `values-night` variant. |
| CR-05 | `app/src/main/kotlin/com/example/sample/AppViewModel.kt:31`, `feature/dashboard/.../DashboardScreen.kt:18` | **[READ]** `AppViewModel.logout()` has no caller, and no screen offers sign-out. | US-003 / FR-004 cannot be reached by a user. | Add a sign-out action on the dashboard or settings screen, passed in as a callback, with a UI test. |
| CR-06 | `core/network/.../InterceptorSetModule.kt:13`, `data/.../auth/AuthApi.kt:12`, `AuthRepositoryImpl.kt:41` | **[RUN]** Nothing contributes an auth interceptor. The recorded logout request has `Authorization=null` and an empty body. The HTTP status is ignored. | The server cannot tell which session to revoke, so tokens probably stay valid after logout, and nothing reports it. The design defers token *refresh*, not token attachment. | Send the token on logout, by interceptor or explicit header, and assert the header with MockWebServer. |
| CR-07 | `data/.../auth/local/KeystoreTokenStore.kt:19,31` | **[RUN]** with a throwing fake: a read `IOException` leaves the `session` flow uncaught. `runCatching` covers only decryption, and DataStore has no `corruptionHandler`. `AppViewModel` collects the flow in `viewModelScope` with no `catch`. | A corrupt preferences file crashes the app at every launch until data is cleared. US-002 requires sign-out instead. | Add `ReplaceFileCorruptionHandler { emptyPreferences() }` and `.catch { if (it is IOException) emit(emptyPreferences()) else throw it }` before `map`. |
| CR-08 | `build-logic/convention/src/main/kotlin/Conventions.kt:42-51`, `app/build.gradle.kts:48-65`, `app/src/test/.../AuthStateTest.kt:3` | **[READ]** The application plugin adds no test dependencies and neither does `app`, but `AuthStateTest` imports JUnit. | `:app` unit tests do not compile. | Move the shared test dependencies into a helper used by both the library and application plugins. |
| CR-09 | `config/detekt/detekt.yml:17-18` | **[RUN]** "Property 'style>UnsafeCallOnNullableType' is misspelled or does not exist", exit code 3. The rule belongs under `potential-bugs`. | detekt stops at config validation in every module, so the static-analysis gate cannot pass. | Move the rule, then fix the 11 issues it was hiding (`MagicNumber` 6, `MaxLineLength` 2, and one each of `ReturnCount`, `TooGenericExceptionCaught`, `MatchingDeclarationName`). |
| CR-10 | `Conventions.kt:17-26`, `app/build.gradle.kts:16` | **[READ]** `testInstrumentationRunner` is set only in `app`, which has no instrumented tests. `feature/authentication` has them but uses the legacy default runner. | The JUnit4 `LoginScreenTest` will not be run by the AndroidX runner, so the only UI tests give no protection. | Set `androidx.test.runner.AndroidJUnitRunner` in `configureAndroid`, and declare the runner dependency explicitly. |

### Medium

| ID | Location | Evidence | Impact | Fix |
|---|---|---|---|---|
| CR-11 | `AuthRepositoryImpl.kt:38-48` | **[RUN]** Tokens are cleared only after the revoke call ends. With a stalled server they were still stored 1.5 s later and were cleared only at the timeout. | On a bad network the user appears signed in for 15-30 s or more. If the process dies in that window, the credentials remain. | Read the token, clear locally first, then revoke as best effort with a short timeout. |
| CR-12 | `KeystoreTokenStore.kt:31-42`, `KeystoreCipher.kt:20,41-52` | **[READ]** Keystore load, key generation, encryption and decryption run on the caller's dispatcher, which is `Dispatchers.Main` from `viewModelScope`. `DispatcherProvider` exists but is never bound or injected. | Blocking Keystore calls on the main thread at startup and login; breaks the performance rule. | Inject an IO dispatcher, use `flowOn(io)` for reads and `withContext(io)` for writes. Create the `KeyStore` lazily. |
| CR-13 | `AuthRepositoryImpl.kt:21-36`, `AuthErrorMapper.kt:16` | **[RUN]** An `IOException` from `store.save` (for example, disk full) returns `AppError.Network`. | The user is told "No connection" after the server accepted the login. | Handle storage failures separately from the API call, with their own error type. |
| CR-14 | `KeystoreCipher.kt:38-39,41-42` | **[READ]** `deleteKey()` says "used on logout / key invalidation" but has no caller. A permanently unusable key is never replaced. | Every login on an affected device fails with "Something went wrong" until app data is cleared. | On a key failure during `encrypt`, delete the key and retry once. Correct the comment. |
| CR-15 | `LoginContract.kt:7-16,22` | **[RUN]** `LoginUiState.toString()` and `PasswordChanged.toString()` print the password in clear text. | Violates NFR-002. Nothing logs them today, but one debug log or crash breadcrumb would leak it. | Override `toString()` in both, as `LoginRequest` does, and test it. |
| CR-16 | `CredentialValidator.kt:10` | **[RUN]** `pat.o'brien@example.com` is rejected as `INVALID_FORMAT`. Other legal characters and internationalised addresses are rejected too. | Users with valid addresses cannot sign in at all, although the server is meant to be authoritative. | Relax to a basic shape check: non-blank local part, `@`, dotted domain. |
| CR-17 | `MainActivity.kt:15`, `LoginScreen.kt:57-60` | **[READ]** Edge-to-edge is enabled, but no window-inset or IME padding is applied. | The title can sit under the status bar, and the keyboard can cover "Sign in" with no way to scroll to it. | Apply `safeDrawingPadding()` and `imePadding()`, or use `Scaffold` insets. |
| CR-18 | `LoginScreen.kt:91-98,61` | **[READ]** The form error has no `liveRegion`, and the title is not marked as a heading. | TalkBack users are not told that sign-in failed (NFR-004). | Add `semantics { liveRegion = LiveRegionMode.Polite }` to the error and `heading()` to the title. |
| CR-19 | `KeystoreCipher.kt:16` | **[READ]** The comment says "covered by androidTest", but no such test exists in the repository. | NFR-001 and the "unreadable data signs me out" criterion are untested, and the comment misleads reviewers. | Add instrumented tests: round trip, tampered blob, missing key, corrupt file, ciphertext on disk. |
| CR-20 | `Conventions.kt:17-26`, `domain/build.gradle.kts:6`, `build-logic/convention/build.gradle.kts:3` | **[RUN]** for `build-logic`: warning "compileJava (17) and compileKotlin (21)" on JDK 21. **[READ]** Android modules also set only the Java target, and no toolchain resolver is configured. | Builds depend on the installed JDK. CI uses 17, which hides the problem from developers on 21. | Set `jvmToolchain(17)` in the convention plugins and add a toolchain resolver, or set `jvmTarget` explicitly. |
| CR-21 | `Conventions.kt:22-24`, `app/src/main/AndroidManifest.xml:6-15` | **[READ]** All lint warnings are errors, but the app declares no `android:icon`. Version-freshness checks also become errors. | `:app` lint is expected to fail on `MissingApplicationIcon`, and later on unrelated upstream releases. | Add a launcher icon and downgrade the version-freshness checks to informational. |
| CR-22 | `.editorconfig:9-14` and most Kotlin files | **[RUN]** ktlint CLI 1.7.1 reports about 275 violations, mainly signature and wrapping rules. | The formatting gate probably fails. | Pin the ktlint version, choose the code style explicitly, then run `ktlintFormat`. |

### Low

| ID | Location | Finding and fix |
|---|---|---|
| CR-23 | `LoginContract.kt:28-30`, `LoginViewModel.kt:29-30,53`, `AppRoot.kt:34` | `LoginEffect.LoggedIn` ends in an empty callback, because navigation follows the session flow. Remove the effect. |
| CR-24 | `AppRoot.kt:21` | "Loading" is hardcoded. Move it to `strings.xml`. |
| CR-25 | `AuthErrorMapper.kt:9,11` | 400 is shown as wrong credentials, and 429 as "Something went wrong on our side". Confirm the contract and map both explicitly. |
| CR-26 | `domain/build.gradle.kts:9-10` | `Flow` is in the public API, so coroutines should be `api`. `javax.inject` bypasses the version catalog. |
| CR-27 | `CredentialValidator.kt:14` | Length is checked before trimming but the pattern after it. Trim once first. |
| CR-28 | `LoginScreen.kt:106` | The default-size spinner makes the button grow while loading. Give it a fixed size. |
| CR-29 | `KeystoreCipher.kt:41-52` | Key creation is not synchronised, so two concurrent first uses could replace the key. Guard it with a lock. |
| CR-30 | `data/build.gradle.kts:12`, `core/database/.../AppDatabase.kt:14-37` | Room is wired in but unused by this feature. `AppDatabase.kt:33` says the schema JSON is committed, but `schemas/` is empty. Remove it, or commit the schema and correct the comment. |

### Info

| ID | Location | Note |
|---|---|---|
| CR-31 | `AuthErrorMapper.kt:10` | A 423 response can reveal that an account exists (NFR-003). Settle this with the open lockout-policy question. |
| CR-32 | `LogoutUseCase.kt:6`, `ObserveSessionUseCase.kt:8` | Both only forward one call. The architecture rule accepts this only as a documented convention, so document it. |
| CR-33 | `app/build.gradle.kts:29-34`, `ci-cd/github-actions/pr-validation.yml:27,41` | `app` has flavors, so its tasks are named like `testDevDebugUnitTest`. The CI commands `testDebugUnitTest` and `lintDebug` probably skip `:app` without an error, hiding CR-08 and CR-21. The CI file is outside this scope. |

## Checked and found sound

- Dependency direction: `domain` has no Android imports, and features depend on neither `data` nor each other.
- `CancellationException` is rethrown, and local clearing on logout is non-cancellable.
- AES-GCM uses a fresh IV per encryption and a non-exportable key.
- DTO and `StoredAuth` `toString()` are redacted. Header logging is debug-only with `Authorization` redacted.
- Timeouts match NFR-005. Backup is disabled, cleartext is blocked, and release signing reads only environment variables.

## Test adequacy against acceptance criteria

The 23 JVM tests are real behavioural tests: MockWebServer exercises the actual Retrofit and serialization stack. They stop at the repository boundary, while most serious defects sit above it (navigation, theme) or below it (storage). The ViewModel and UI tests exist but have not been run.

| Criterion | Coverage | Assessment |
|---|---|---|
| US-001 valid login reaches dashboard, session persists | Repository (run), ViewModel (not run) | **Partial.** Nothing tests navigation or real persistence |
| US-001 wrong password | Repository (run), ViewModel (not run) | Adequate for logic; message text not asserted |
| US-001 empty or malformed email, no request sent | Use case (run) | **Partial.** Only the blank-email test verifies that no request is sent |
| US-001 short password, no request sent | Use case (run) | **Partial.** "No request" is not verified |
| US-001 offline with retry | Repository (run), ViewModel (not run) | **Partial.** The repository test accepts `Network` or `Timeout`; retry is untested |
| US-001 timeout, 5xx, malformed JSON | Repository (run) | Adequate for mapping |
| US-001 locked account (423) | Repository (run) | Adequate for mapping |
| US-002 stays signed in; unreadable data signs out | None | **Missing** (CR-07, CR-19) |
| US-003 logout clears tokens on server failure or offline | Repository with a fake store (run) | **Partial.** No UI path, stalled-server, cancellation or auth-header test |
| US-004 password not restored | ViewModel (not run) | **Weak.** It never types a password and then inspects saved state |
| US-004 unknown user same as 401 | 401 mapping only | **Partial.** Depends on the server contract |
| NFR-001 encryption at rest | None | **Missing** |
| NFR-002 no secrets in `toString` | DTO and `StoredAuth` (run) | **Partial.** Misses UI state and events (CR-15) |
| NFR-004 TalkBack, 200% font, dark mode | None | **Missing** (CR-04, CR-17, CR-18) |

Test quality issues to fix:

- `AuthStateTest.kt:7-10` only asserts that distinct objects differ. Replace it with `AppViewModel` tests for the three states and logout.
- `LoginScreenTest.kt:21-26` claims an enabled submit button but never asserts it.
- The double-submit guard (`LoginViewModel.kt:47`) has no test.
- `FakeTokenStore` cannot fail, which is why CR-07 and CR-13 went unnoticed.

## Conditions for re-review

1. Fix CR-01 to CR-10, and attach real output from `assembleDevDebug`, the unit tests, lint, detekt and ktlint on a machine with the Android SDK.
2. Add regression tests for CR-03, CR-05, CR-06 and CR-07.
3. Run the instrumented tests on an emulator, including dark mode and activity recreation.
4. Assign an owner to each Medium item.
