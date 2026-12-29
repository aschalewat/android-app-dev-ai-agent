# System architecture

The framework is a Claude Code project: configuration, not a runtime service. Claude Code loads `CLAUDE.md`, `.claude/settings.json` (permissions, hooks, default agent), `.claude/agents|rules|commands|skills`, and `.mcp.json`.

```mermaid
flowchart TB
  U[Developer] -->|prompt or /android-* command| CC[Claude Code session<br/>main agent: android-orchestrator]
  subgraph Config[Project configuration]
    CM[CLAUDE.md] --- ST[.claude/settings.json<br/>permissions + hooks]
    RU[.claude/rules] --- SK[.claude/skills] --- CO[.claude/commands]
    AG[.claude/agents]
  end
  Config --> CC
  CC -->|Agent tool + written brief| SA[Specialist subagents x9]
  SA -->|files + report block| FS[(Repository<br/>docs/handoffs, docs/*, src)]
  CC --> FS
  CC <-->|optional| MCP[MCP servers<br/>Context7, GitHub, GitLab, Jira, Playwright, Postgres]
  ST --> H[Hooks<br/>PreToolUse guard, PostToolUse checks,<br/>Stop gate, SessionStart, ...]
  H -. block / feedback .-> CC
  FS --> CI[CI/CD<br/>GitHub Actions / GitLab CI]
  CI --> ART[Signed AAB/APK artifacts]
  ART -. human approval .-> PLAY[Google Play - manual]
```

## Layers
| Layer | Mechanism | Location |
|---|---|---|
| Orientation | Root memory | `CLAUDE.md` |
| Standards | Path-scoped rules | `.claude/rules/` |
| Procedures | Skills with references | `.claude/skills/` |
| Entry points | Slash commands | `.claude/commands/` |
| Roles | Subagents | `.claude/agents/` |
| Enforcement | Permissions + hooks | `.claude/settings.json`, `.claude/hooks/` |
| Integrations | MCP | `.mcp.json`, `config/mcp/` |
| Products | Templates and example | `templates/`, `examples/` |
| Automation | Scripts, CI | `scripts/`, `ci-cd/`, `.github/` |

## Android application architecture (target of generated apps)
```mermaid
flowchart LR
  subgraph Presentation
    UI[Compose Screens] --> VM[ViewModel<br/>UiState StateFlow]
  end
  subgraph Domain[Domain - pure Kotlin]
    UC[Use cases] --> RI[Repository interfaces]
    M[Models, AppError, Outcome]
  end
  subgraph Data
    RIMP[Repository impls] --> RDS[Retrofit/OkHttp]
    RIMP --> LDS[Room / DataStore]
    RIMP --> SEC[Keystore-backed storage]
  end
  VM --> UC
  RIMP -.implements.-> RI
```
Dependency rule: Presentation → Domain ← Data. Modules: `app`, `core:*`, `feature:*`, `data`, `domain`, `build-logic` (see `templates/production-android`).

## Trust boundaries
- Agent tool access is limited per agent (`tools:` frontmatter) and globally by `permissions` in settings.
- Hooks are a second, deterministic layer: they block destructive commands and edits to secrets/signing/production config regardless of model behaviour.
- Project settings do **not** override enterprise managed policy; managed settings take precedence and can only further restrict. Check with your administrator.
- Secrets never live in the repo; MCP credentials come from environment variables.
