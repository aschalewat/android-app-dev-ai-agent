#!/usr/bin/env bash
# One-time local setup: permissions, local settings from example, environment check.
. "$(dirname "$0")/_common.sh"
chmod +x "$ROOT"/.claude/hooks/*.sh "$ROOT"/scripts/*.sh
[ -f "$ROOT/.claude/settings.local.json" ] || { cp "$ROOT/.claude/settings.local.json.example" "$ROOT/.claude/settings.local.json"; ok "created .claude/settings.local.json (git-ignored); edit ANDROID_HOME"; }
mkdir -p "$ROOT/reports" "$ROOT/.claude/state"
"$ROOT/scripts/validate-environment.sh" || exit $?
"$ROOT/scripts/validate-claude-config.sh" || exit $?
ok "setup complete. Start with: claude   (main agent: android-orchestrator)"
