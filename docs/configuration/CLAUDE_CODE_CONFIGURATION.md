# Claude Code configuration

Verified against Claude Code 2.1.358 (`claude --version`) and its `--help` (flags `--agent`, `--agents`, `--settings`, `--mcp-config`, `--permission-mode`). Syntax below is what the repository uses; re-check Claude Code docs after upgrades.

| File | Purpose |
|---|---|
| `CLAUDE.md` | Always-loaded project memory (kept short) |
| `.claude/settings.json` | Shared: default `agent`, `permissions` (allow/ask/deny), `hooks`, `env`, `enableAllProjectMcpServers: false` |
| `.claude/settings.local.json` | Personal, git-ignored; copy from `.example` |
| `.claude/agents/*.md` | Subagents (frontmatter: `name`, `description`, `tools`, `model`, `skills`) |
| `.claude/rules/*.md` | Modular memory; optional `paths:` frontmatter scopes a rule to matching files |
| `.claude/commands/*.md` | Slash commands (`description`, `argument-hint`, `$ARGUMENTS`) |
| `.claude/skills/<name>/SKILL.md` | Skills (`name`, `description`) with `references/` loaded on demand |
| `.mcp.json` | Project MCP servers (approval required per server) |

## Permissions
Least privilege: read-only git, Gradle quality/test tasks and project scripts are allowed; `git push`, release builds, `rm`, `WebFetch` ask; `sudo`, `curl`, `wget`, force-push, hard reset, publishing and signing/env files are denied. Deny rules take precedence. No blanket `Bash` allow (validated by `validate-claude-config.sh`). **Precedence:** enterprise managed settings > command-line > local > project > user; project settings cannot loosen managed policy.

Permission modes: default is `default` (prompt). For unattended CI use `--permission-mode` deliberately and keep deny rules; never use bypass modes with this repo.

## Environments
`config/environments/` holds non-secret examples: `dev.example.json`, `staging.example.json`, `prod.example.json`. Real production values are managed by humans in CI secrets (the guard blocks edits to `config/environments/production*`).

## Selecting the agent
Default main agent is the orchestrator (settings). Override: `claude --agent <name>`. Individual specialists can also be invoked directly (`@agent-qa-engineer` or by asking Claude to use it).

## Settings that are intentionally not set
`bypassPermissions`, `skipDangerousModePermissionPrompt`, broad `Bash(*)` allows, auto-enabling project MCP servers.
