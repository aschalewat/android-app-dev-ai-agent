# Testing
- Pyramid: many unit tests (JUnit4/5 as chosen, MockK, coroutines-test, Turbine), fewer integration (Room in-memory, MockWebServer, Hilt), few UI/E2E (Compose test, Espresso).
- Naming: `methodUnderTest_condition_expectedResult` or backtick sentences; Arrange-Act-Assert.
- Fakes over mocks for repositories; mock only boundaries. No `Thread.sleep`; use `runTest`, `advanceUntilIdle`, idling/`waitUntil`.
- Every acceptance criterion maps to at least one automated test; each bug fix adds a regression test.
- Cover loading, empty, error, offline, rotation, process death.
- Do not weaken or delete tests to make a build pass.
- Report only real results: pass/fail counts from the actual run; list what was not run.
