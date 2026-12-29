```mermaid
sequenceDiagram
  UI->>VM: Submit(email,pw)
  VM->>UseCase: login
  UseCase->>API: POST /auth/login
  API-->>UseCase: tokens
  UseCase->>SecureStore: save(encrypted)
  UseCase-->>VM: Session
```
