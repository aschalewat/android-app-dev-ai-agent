# Requirements: email/password authentication (US-001..US-004)
Produced following `.claude/agents/product-analyst.md` (authored in the framework-building session, not by a separate subagent run; see docs/reports/feature-report-authentication.md).

## Functional requirements
- FR-001 User signs in with email and password.
- FR-002 Inputs are validated client-side (UX only); server is authoritative.
- FR-003 Session persists across app restarts and process death until logout.
- FR-004 User can log out; local credentials are always erased.
- FR-005 Failures are shown with actionable messages (credentials, locked, offline, timeout, server).
## Non-functional
- NFR-001 Tokens encrypted at rest with a hardware-backed Keystore key where available.
- NFR-002 No token/password in logs, `toString`, backups or saved state.
- NFR-003 Error messages must not reveal whether an email exists.
- NFR-004 Login screen supports TalkBack, 200% font, dark/light.
- NFR-005 Network timeouts: connect 15 s, read 30 s.

## Stories and acceptance criteria
**US-001 Sign in** (FR-001, FR-002, FR-005)
- Given valid credentials, When I submit, Then I reach the dashboard and my session persists.
- Given a wrong password, Then I see "Email or password is incorrect" and stay on the login screen (negative).
- Given an empty or malformed email, Then a field error shows and no request is sent (negative).
- Given a password shorter than 8 characters, Then a field error shows and no request is sent (negative).
- Given no connectivity, Then I see a network error with the option to retry (negative).
- Given the server times out / returns 5xx / malformed JSON, Then a generic retryable error shows (negative).
- Given the account is locked (423), Then the locked message shows.
**US-002 Stay signed in** (FR-003): restart/process death keeps me signed in; unreadable stored data signs me out.
**US-003 Sign out** (FR-004): logout clears tokens even if the server call fails or I am offline.
**US-004 Privacy** (NFR-002/003): password is never restored after process death; 401 and unknown user are indistinguishable.

## Assumptions / open questions
- Backend contract (`POST /v1/auth/login`, `/v1/auth/logout`) is assumed; replace with the real API. **Open:** token refresh endpoint and lifetime, lockout policy, MFA, "forgot password", biometric re-auth — out of scope here.
