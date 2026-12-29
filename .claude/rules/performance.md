# Performance
- No blocking calls on main thread; check with StrictMode in debug.
- Compose: stable params, `key` in lazy lists, `derivedStateOf`, avoid reading state high in the tree; verify with recomposition counts/Layout Inspector.
- Startup: defer non-critical init (App Startup/WorkManager), provide Baseline Profile for production apps.
- DB: index hot queries, paginate large sets (Paging 3), avoid N+1.
- Network: caching headers, compression, pagination, image sizing via Coil.
- Memory: avoid leaking Context/Activity; use lifecycle-aware collection.
- Measure before optimising; record before/after numbers.
