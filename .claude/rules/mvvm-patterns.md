---
paths:
  - "**/presentation/**/*.kt"
---

# MVVM patterns
- One `ViewModel` per screen; annotated `@HiltViewModel`.
- Expose a single immutable `UiState` as `StateFlow` (`stateIn(viewModelScope, WhileSubscribed(5_000), initial)`); one-off effects via `Channel`/`SharedFlow` consumed once.
- UI sends `UiEvent`/actions to `onEvent`; ViewModel never holds Context, View or Composable references.
- ViewModels call use cases, not DAOs or Retrofit services.
- State classes model Loading / Content / Empty / Error explicitly.
- Survive configuration change and process death: use `SavedStateHandle` for IDs and user input that must persist.
- Test ViewModels with Turbine and a `MainDispatcherRule`.
