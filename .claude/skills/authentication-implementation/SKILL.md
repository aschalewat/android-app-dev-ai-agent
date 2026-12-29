---
name: authentication-implementation
description: Implement email/password and token-based auth securely. Use when: Login, registration, session management.
---

# authentication-implementation

## Description
Implement email/password and token-based auth securely.

## When to use
Login, registration, session management.

## Required inputs
Auth API contract, session requirements.

## Procedure
1. Define AuthRepository interface and domain errors (InvalidCredentials, Network, Locked).
2. Store tokens encrypted with a Keystore-backed AES-GCM key (Tink or AndroidX security alternatives; verify current library status).
3. Implement refresh via OkHttp Authenticator (single-flight).
4. Expose session state as Flow; navigation reacts to it.
5. Client-side validation only for UX; server is authoritative.
6. Tests: success, wrong password, network failure, token expiry, logout clears storage.

## Technical standards
Never persist passwords; tokens never in plain prefs; clear on logout; no tokens in logs; biometric optional via BiometricPrompt.

## Examples
`/android-feature Add user authentication using email and password`.

Larger reference material: `references/auth-flow.md`.

## Common mistakes
Storing tokens in SharedPreferences; ignoring rotation of refresh tokens; leaking error detail enabling user enumeration.

## Validation checklist
- [ ] Keystore-wrapped storage
- [ ] Logout wipes tokens
- [ ] Security review

## Expected outputs
Auth feature module, tests.
