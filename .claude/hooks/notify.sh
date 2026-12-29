#!/usr/bin/env bash
# Notification: best-effort desktop notification; silent no-op if unsupported.
. "$(dirname "$0")/lib.sh"
msg="$(json_get '.message')"; msg="${msg:-Claude Code needs your attention}"
if command -v notify-send >/dev/null 2>&1; then notify-send "Claude Code" "$msg" 2>/dev/null
elif command -v osascript >/dev/null 2>&1; then osascript -e "display notification \"${msg//\"/}\" with title \"Claude Code\"" 2>/dev/null
elif command -v powershell.exe >/dev/null 2>&1; then powershell.exe -NoProfile -Command "[console]::beep(800,200)" 2>/dev/null
fi
exit 0
