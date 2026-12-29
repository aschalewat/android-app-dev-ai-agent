# Android Agent Engineering Framework

A Claude Code project that turns Claude into a coordinated team of ten specialist agents for the full Android lifecycle: requirements, architecture, UI/UX, implementation, API integration, testing, security, independent review, CI/CD and release preparation. Default stack: Kotlin, Jetpack Compose, Material 3, Clean Architecture, MVVM, Hilt, Room, Retrofit.

> **Honest status.** See [docs/reports/final-implementation-report.md](docs/reports/final-implementation-report.md). In short: configuration is validated and hooks and Android-free sample code are tested locally; the Android modules and CI pipelines have **not** been compiled or executed (no Android SDK / Google Maven in the build sandbox); nothing is production verified.

## Quick start
```bash
git clone <this repo> && cd android-app-dev-ai-agent
./scripts/setup.sh              # Windows: scripts\setup.ps1
claude                          # starts as the android-orchestrator main agent
> /android-init MyApp production
> /android-feature Add user authentication using email and password
```
Prerequisites: Claude Code, Git, JDK 17+, `jq` or Python 3 (hooks), Android SDK for building apps, Node (optional, MCP). Check with `./scripts/validate-environment.sh`.

## What is inside
| Path | Content |
|---|---|
| `CLAUDE.md` | Short project memory and Definition of Done |
| `.claude/agents` | 10 agents (orchestrator + 9 specialists) |
| `.claude/rules` | 17 standards (some path-scoped) |
| `.claude/commands` | 19 `/android-*` commands |
| `.claude/skills` | 22 skills with reference files |
| `.claude/prompts` | 17 reusable prompt templates |
| `.claude/hooks` | PreToolUse/PostToolUse/UserPromptSubmit/Stop/SessionStart/Notification |
| `config/` | MCP, security baseline, environment examples |
| `templates/` | `basic-android`, `production-android` |
| `examples/sample-android-app` | Authentication sample written by the framework-building session (not a live orchestrator run), with lifecycle docs and independent reviews |
| `scripts/` | setup, validation, quality, tests, builds, reports (`.sh` + `.ps1`) |
| `ci-cd/` | GitHub Actions and GitLab CI templates |
| `docs/` | Architecture, agents, hooks, MCP, security, testing, deployment, ... ([index](docs/README.md)) |

## Architecture at a glance
```mermaid
flowchart LR
  You --> O[android-orchestrator]
  O --> A[analyst] & B[architect] & C[ui-ux] & D[developer] & E[backend] & F[qa] & G[security] & H[reviewer] & I[devops]
  H -. independent verdict .-> O
  I -. human approval .-> Release[(Signed artifacts)]
```
Key rules: subagents cannot spawn subagents, so the orchestrator is the main-thread agent; delegation happens through written briefs; authors never review their own work; sensitive actions (signing, production config, publishing, destructive operations) always need a human.

## Validate the framework
```bash
./scripts/validate-claude-config.sh   # structure, frontmatter, references
./scripts/test-hooks.sh               # 37 hook cases
(cd examples/sample-android-app/verification/jvm-subset && gradle test)   # domain + data/auth on plain JVM
```

## Docs
[System architecture](docs/architecture/SYSTEM_ARCHITECTURE.md) · [Agents](docs/agents/AGENT_ARCHITECTURE.md) · [Collaboration](docs/agents/AGENT_COLLABORATION.md) · [Android guide](docs/development/ANDROID_DEVELOPMENT_GUIDE.md) · [Claude Code config](docs/configuration/CLAUDE_CODE_CONFIGURATION.md) · [MCP](docs/mcp/MCP_SETUP_GUIDE.md) · [Commands](docs/commands/COMMAND_REFERENCE.md) · [Skills](docs/skills/SKILLS_REFERENCE.md) · [Hooks](docs/hooks/HOOKS_REFERENCE.md) · [Security](docs/security/SECURITY_GUIDELINES.md) · [Testing](docs/testing/TESTING_STRATEGY.md) · [CI/CD](docs/deployment/CI_CD_GUIDE.md) · [Troubleshooting](docs/troubleshooting/TROUBLESHOOTING.md) · [Production readiness](docs/PRODUCTION_READINESS_CHECKLIST.md) · [Onboarding](docs/onboarding/ONBOARDING.md) · [Contributing](CONTRIBUTING.md)

License: MIT.
