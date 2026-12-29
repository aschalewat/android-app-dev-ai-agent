# Clean Architecture
- Use case = one business action, `operator fun invoke(...)`, returns `Flow<T>` or `Result`-like sealed type; no Android types.
- Repository interfaces live in `domain`; implementations in `data`.
- Mapping: DTO ↔ Entity ↔ Domain ↔ UiModel in dedicated mappers; never leak DTO/Entity upward.
- Do not create a use case that only forwards one repository call unless it removes real coupling or is a documented team convention.
- Error handling crosses layers as domain error types, not exceptions from libraries.
- Violations (e.g. `domain` importing `data`) are Critical review findings.
