---
name: retrofit-api-integration
description: Implement Retrofit/OkHttp clients with auth, errors, retry and tests. Use when: Integrating a REST API.
---

# retrofit-api-integration

## Description
Implement Retrofit/OkHttp clients with auth, errors, retry and tests.

## When to use
Integrating a REST API.

## Required inputs
API contract/OpenAPI, auth scheme.

## Procedure
1. Write/verify contract in docs/api.
2. DTOs with @Serializable; mappers.
3. OkHttpClient with timeouts, auth interceptor, Authenticator.
4. Error mapping to AppError.
5. MockWebServer tests.

## Technical standards
Base URL via config; HTTP logging debug-only with redaction; retries only idempotent.

## Examples
See reference.

Larger reference material: `references/client-template.md`.

## Common mistakes
Logging bodies; refreshing tokens concurrently; hardcoded URLs.

## Validation checklist
- [ ] 401 refresh test
- [ ] timeout test
- [ ] malformed JSON test

## Expected outputs
API client and tests.
