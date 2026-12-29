# Troubleshooting

| Symptom | Cause | Fix |
|---|---|---|
| Hook "BLOCKED by hook: ..." | Guard did its job | Read the message; ask the human to run the operation or choose a safe alternative |
| Hooks do nothing / warn "neither jq nor python3" | JSON parser missing | Install `jq` or Python 3; rerun `scripts/validate-environment.sh` |
| Hook "permission denied" | Not executable | `chmod +x .claude/hooks/*.sh scripts/*.sh` (`scripts/setup.sh`) |
| Hooks fail on Windows | No Git Bash | Install Git for Windows; run Claude Code from PowerShell/Git Bash |
| `/android-*` commands missing | Wrong directory or old Claude Code | Start `claude` at repo root; `claude --version`; check `.claude/commands` |
| Orchestrator cannot delegate | Running as subagent, or `Agent(...)` list names a missing agent | Use main-thread agent (`claude --agent android-orchestrator`); run `validate-claude-config.sh` |
| Subagent lacks context | Subagents start fresh | Write a brief in `docs/handoffs/` and reference it |
| `ANDROID_HOME not set` / SDK tasks fail | SDK missing | Install SDK, set `ANDROID_HOME` in shell or `.claude/settings.local.json` `env` |
| Gradle: "Cannot find a Java installation" | Toolchain 17 absent | Install JDK 17 (the JVM-subset build uses the running JDK) |
| Gradle cannot resolve AGP | No access to Google Maven | Allow `dl.google.com`/`maven.google.com` in network policy or proxy |
| MCP server not connecting | Missing env var, Node, or approval | `/mcp`; check variables; `enableAllProjectMcpServers` is false, so approve it |
| Stop hook keeps blocking | `.claude/state/pending-gates.txt` non-empty | Finish gates or record NOT VERIFIED and clear the file |
| `build-release.sh` refuses | Signing env vars/confirmation missing | Set the four variables and `CONFIRM_RELEASE=yes` (human) |
| ktlint/detekt fail on first run | Style drift | `./gradlew ktlintFormat`, then fix detekt findings; don't relax config to pass |
| PowerShell script blocked | Execution policy | `powershell -ExecutionPolicy Bypass -File scripts\validate-environment.ps1` |
