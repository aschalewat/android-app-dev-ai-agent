# Onboarding (30 minutes)
1. Install: Git, JDK 17+, Claude Code, `jq` or Python 3; optionally Android Studio/SDK and Node.
2. `./scripts/setup.sh` (or `setup.ps1`): permissions, local settings file, environment and config validation. Set `ANDROID_HOME` in `.claude/settings.local.json` under `env`.
3. Read `CLAUDE.md`, then `docs/agents/AGENT_COLLABORATION.md`.
4. Try read-only: `claude` → `/android-status`.
5. Try the pipeline on the sample: read `examples/sample-android-app/docs/reports/feature-report-authentication.md`, then run `/android-feature <small feature>` in a scratch branch.
6. Optional: enable MCP servers (`docs/mcp/MCP_SETUP_GUIDE.md`).
7. Before first release: complete `docs/PRODUCTION_READINESS_CHECKLIST.md`; the human owns signing keys and publishing.
Windows users: use PowerShell for `scripts\*.ps1` and keep Git Bash installed (hooks).
