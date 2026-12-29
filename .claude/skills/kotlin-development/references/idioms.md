# Idioms
- Prefer `when` over if-chains on sealed types (exhaustive).
- `runCatching` swallows cancellation: rethrow `CancellationException`.
- Use `Flow.flowOn(dispatcher)` instead of `withContext` inside `flow {}` builders.
- Use `@JvmInline value class` for typed IDs.
