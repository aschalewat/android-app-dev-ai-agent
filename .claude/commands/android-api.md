---
description: Design and implement an API integration
argument-hint: "<service/endpoint description or OpenAPI path>"
---

# /android-api

**Purpose:** Contract, Retrofit client, auth, error mapping, tests.

**Required inputs:** API docs/OpenAPI; auth scheme.
**Arguments received:** $ARGUMENTS

**Delegation:** backend-integration-engineer, qa-engineer, security-engineer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Write docs/api contract.
2. Delegate implementation to backend-integration-engineer.
3. QA runs MockWebServer failure-mode tests; security reviews TLS/auth/logging.

## Expected outputs
Retrofit service, DTOs, tests, docs/api/*.

## Validation
No secrets; error paths tested.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.
