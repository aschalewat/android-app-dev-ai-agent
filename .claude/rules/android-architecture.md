# Android architecture
- Layers: `presentation` (Compose + ViewModel) → `domain` (pure Kotlin: models, use cases, repository interfaces) ← `data` (Room, Retrofit, repository implementations). Dependencies point inward only.
- `domain` has no Android or framework imports (no `android.*`, Room, Retrofit, Hilt annotations beyond `javax.inject.Inject`).
- Feature modules (`feature/<name>`) depend on `domain`, `core:designsystem`, `core:navigation`, never on other feature modules or on `data` implementations.
- `app` wires everything (Hilt entry point, navigation host, build variants).
- Single source of truth per piece of data (usually Room); UI observes `Flow`.
- Start with the smallest structure that fits: single-module for basic apps, multi-module for production (see `templates/`).
- Every architectural decision with trade-offs gets an ADR in `docs/decisions/`.
