#!/usr/bin/env bash
# Shared helpers for Claude Code hooks. Hooks receive a JSON event on stdin.
# Requires jq OR python3 to parse JSON. If neither exists, hooks cannot inspect events
# and the guard fails CLOSED (blocks) so safety is never silently lost.

HOOK_INPUT="$(cat || true)"

json_get() { # json_get '.tool_input.command'
  local path="$1"
  if command -v jq >/dev/null 2>&1; then
    printf '%s' "$HOOK_INPUT" | jq -r "$path // empty" 2>/dev/null
  elif command -v python3 >/dev/null 2>&1; then
    printf '%s' "$HOOK_INPUT" | python3 -I -c '
import sys, json
p = sys.argv[1].lstrip(".").split(".")
try:
    d = json.load(sys.stdin)
    for k in p:
        d = d.get(k) if isinstance(d, dict) else None
    print("" if d is None else d)
except Exception:
    pass' "$path" 2>/dev/null
  else
    # Fail CLOSED: without a JSON parser the guard cannot inspect the call.
    echo "BLOCKED by hook: neither jq nor python3 is installed, so tool calls cannot be inspected. Install one (see docs/troubleshooting)." >&2
    exit 2
  fi
}

project_dir() { printf '%s' "${CLAUDE_PROJECT_DIR:-$(pwd)}"; }

# Block the tool call: exit code 2 feeds stderr back to Claude.
deny() { echo "BLOCKED by hook: $1" >&2; exit 2; }
