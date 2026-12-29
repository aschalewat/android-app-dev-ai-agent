---
paths:
  - "**/{network,remote}/**/*.kt"
---

# API integration
- Retrofit interface per backend area; DTOs annotated `@Serializable`; kotlinx.serialization converter.
- Base URL and flags from `BuildConfig`/environment config; never hardcoded literals for prod.
- OkHttp: explicit connect/read/write timeouts, `HttpLoggingInterceptor` only in debug at `BASIC`/`HEADERS` with redaction of `Authorization`.
- Auth: interceptor adds token; `Authenticator` refreshes once (synchronised) and retries once; on refresh failure emit logged-out state.
- Retry only idempotent requests with bounded exponential backoff + jitter.
- Map HTTP/IO/serialization failures to a sealed `AppError`; never surface raw exceptions to UI.
- Document each contract in `docs/api/`; test with MockWebServer.
