# Error handling
- Model expected failures as types (`sealed interface AppError`, `Result`), not exceptions; catch at the data boundary.
- Never catch `Throwable`/`Exception` broadly without rethrowing `CancellationException`.
- ViewModels convert errors to user-facing state with localisable messages and a retry action where meaningful.
- Log with Timber (debug tree only in debug); never log PII, tokens or full request bodies.
- Crash reporting integration must be opt-in and scrub PII.
- Every error path has a test.
