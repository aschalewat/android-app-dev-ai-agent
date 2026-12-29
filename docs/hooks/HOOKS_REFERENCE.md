# Hooks reference

Configured in `.claude/settings.json`; scripts in `.claude/hooks/`. Each hook reads the event JSON on stdin (via `jq` or `python3`), exits **2** to block/feed back to Claude, **0** otherwise. If neither `jq` nor `python3` exists the guards print a warning and allow (fail-open); `scripts/validate-environment.*` reports it. On Windows, Claude Code runs hook commands through Git Bash, so Git for Windows is required.

| Event | Script | Behaviour | Cost |
|---|---|---|---|
| PreToolUse (`Bash\|Write\|Edit\|MultiEdit`) | `pre-tool-guard.sh` | Blocks: `rm -rf` of root/home/parent/wildcard, force-push, `reset --hard`, `clean -f`, `branch -D`, `DROP/TRUNCATE`, `DELETE FROM` without WHERE, `curl\|sh`, publish tasks, reading/copying keystores or `.env` via shell, writes to `*.jks/*.keystore/keystore.properties/.env*`, production environment config, `.claude/settings.json` and hooks | ms |
| PostToolUse (`Write\|Edit\|MultiEdit`) | `post-tool-check.sh` | Per-file only: hard-coded secret patterns, `!!`, `GlobalScope`, `runBlocking`/`Thread.sleep` in prod code, sensitive logging, hardcoded Gradle dependency versions/signing passwords, risky manifest flags. Feeds findings back (exit 2). No builds. | ms |
| UserPromptSubmit | `user-prompt-submit.sh` | Adds lifecycle-stage hint, nudges for clarification on very short implementation requests, flags sensitive operations. Never blocks. | ms |
| Stop | `stop-gate.sh` | Blocks finishing while `.claude/state/pending-gates.txt` has lines; loop-safe via `stop_hook_active`. | ms |
| SessionStart | `session-start.sh` | Prints tool availability, SDK/wrapper/gate state. | ms |
| Notification | `notify.sh` | Best-effort desktop notification (`notify-send`, `osascript`, or beep); no-op otherwise. | ms |

## Design limits (be aware)
- Guards are regex heuristics; they raise the bar, they are not a sandbox. Determined obfuscation (e.g. `bash -c "$(...)"`) can bypass them. Pair with `permissions.deny` and OS-level protections.
- Hook output about secrets is based on patterns; always run gitleaks in CI.
- Expensive checks (full Gradle build, lint) are deliberately **not** in hooks; they run via `scripts/run-quality-checks.*`.

## Install / enable / disable / test
- Install: `chmod +x .claude/hooks/*.sh` (done by `scripts/setup.sh`). Windows: install Git for Windows.
- Test: `./scripts/test-hooks.sh` (31 cases) and `./scripts/validate-claude-config.sh`.
- Disable one hook temporarily: put an override in `.claude/settings.local.json`? Hooks merge across scopes and cannot be removed by local settings; instead edit `.claude/settings.json` (human only: the guard blocks agent edits) or run `claude --settings <file>` with a trimmed hooks block. To disable all hooks set `"disableAllHooks": true` in your **user or local** settings.
- Pending-gate workflow: agents append lines like `qa: integration tests not run` to `.claude/state/pending-gates.txt`; clear the file when the gate is evidenced.
