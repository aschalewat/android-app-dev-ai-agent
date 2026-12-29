# Authentication design (solution-architect role)
```mermaid
flowchart LR
  LS[LoginScreen] --> VM[LoginViewModel]
  VM --> LU[LoginUseCase<br/>validate then call repo]
  LU --> AR[(AuthRepository - domain interface)]
  AR -.impl.-> RI[AuthRepositoryImpl - data]
  RI --> API[AuthApi - Retrofit]
  RI --> TS[(TokenStore interface)]
  TS -.impl.-> KS[KeystoreTokenStore<br/>DataStore + AES-GCM]
  KS --> KC[KeystoreCipher - core:security]
  AV[AppViewModel] --> OS[ObserveSessionUseCase] --> AR
```
```mermaid
sequenceDiagram
  User->>LoginScreen: enter email + password, Submit
  LoginScreen->>LoginViewModel: Submit
  LoginViewModel->>LoginUseCase: invoke(email, password)
  LoginUseCase->>LoginUseCase: CredentialValidator
  LoginUseCase->>AuthRepositoryImpl: login
  AuthRepositoryImpl->>AuthApi: POST /v1/auth/login
  AuthApi-->>AuthRepositoryImpl: 200 tokens | 401 | 423 | 5xx | IO error
  AuthRepositoryImpl->>TokenStore: save(encrypted)
  AuthRepositoryImpl-->>LoginViewModel: Outcome
  TokenStore-->>AppViewModel: session Flow -> navigate to Dashboard
```
## Decisions (see docs/decisions in the framework for ADR format)
1. Tokens are not part of the domain `Session`; only the data layer sees them.
2. Navigation is driven by the session `Flow` (tri-state Unknown/SignedOut/SignedIn) so logout/revocation anywhere navigates to login and there is no login flash at startup.
3. `AuthApi` returns `Response<T>` to map status codes without exception control flow.
4. Alternatives rejected: EncryptedSharedPreferences (deprecated direction by Google; verify current status), plain DataStore (plaintext), storing the password for auto-login (never).
5. Token refresh (Authenticator) deferred until the backend contract defines it.
