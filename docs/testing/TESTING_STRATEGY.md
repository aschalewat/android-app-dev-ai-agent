# Testing strategy

| Level | Tools | Runs on | Where |
|---|---|---|---|
| Unit | JUnit4, MockK, coroutines-test, Turbine | JVM | `src/test` |
| Integration | Room in-memory, MockWebServer, Hilt test modules, WorkManager test | JVM (Robolectric) / device | `src/test`, `src/androidTest` |
| UI | Compose UI test, Espresso where Views exist, accessibility checks | emulator/device | `src/androidTest` |
| E2E journeys | Compose test + fake backend (MockWebServer) | emulator | `src/androidTest` |
| Framework | `scripts/test-hooks.sh`, `validate-claude-config.sh`, JVM-subset Gradle build | any | repo |

Rules: `.claude/rules/testing.md`. Every acceptance criterion maps to a test (traceability in `docs/testing/<feature>-test-plan.md`). Coverage tooling (JaCoCo/Kover) is not preconfigured to avoid unverified plugin versions; add per project and record thresholds in the test plan.

## Execution
```
./scripts/run-tests.sh [project]                 # unit tests
./scripts/run-tests.sh [project] --instrumented  # needs device/emulator
./scripts/generate-reports.sh [project]          # reports/summary.md from real result files
```
Reports state `NOT RUN` when no result files exist.

## Sample feature status
See `examples/sample-android-app/docs/reports/feature-report-authentication.md` for exactly which tests ran.
