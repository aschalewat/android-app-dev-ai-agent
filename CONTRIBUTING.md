# Contributing

## Changing the framework
- Agents, rules, commands, skills: edit the Markdown; keep the required sections (validated by `scripts/validate-claude-config.sh`).
- Hooks and `.claude/settings.json` are guard configuration: changes need review from the security CODEOWNER (agents are blocked from editing them on purpose).
- Add a hook test case to `scripts/test-hooks.sh` for every hook change.
- Verify any Claude Code syntax you add against the current official docs; never invent frontmatter keys or hook events.
- Don't add placeholder files; every file must be functional or documented as a template.

## Before opening a PR
```bash
./scripts/validate-claude-config.sh && ./scripts/test-hooks.sh
(cd examples/sample-android-app/verification/jvm-subset && gradle test)
```
Report only what you ran. Use Conventional Commits and the PR template. Never commit secrets, keystores or `.env` files.

## Adding an agent
Copy an existing definition, keep all 12 sections, add it to the orchestrator's `Agent(...)` allow-list, the validator lists, and `docs/agents/`.
