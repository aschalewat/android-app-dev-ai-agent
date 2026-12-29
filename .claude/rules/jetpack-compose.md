---
paths:
  - "**/ui/**/*.kt"
---

# Jetpack Compose
- Composables are stateless where possible: state hoisting, `(state, onEvent)` signature for screens.
- Screen composable collects `uiState` with `collectAsStateWithLifecycle()`.
- Every composable that renders UI accepts `modifier: Modifier = Modifier` as the first optional parameter.
- Use Material 3 components and theme roles (`MaterialTheme.colorScheme/typography/shapes`); no raw colour literals outside `core/designsystem`.
- Provide `@Preview` for light, dark and large font for reusable components.
- Use `remember`/`derivedStateOf` appropriately; keys on `LazyColumn` items; pass stable/immutable types; avoid allocating lambdas/objects in hot paths.
- Side effects only in `LaunchedEffect`/`DisposableEffect`; never launch coroutines in composition body.
- Strings in `strings.xml`, never hardcoded in composables.
