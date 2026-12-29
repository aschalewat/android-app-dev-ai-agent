#!/usr/bin/env bash
# Stop: block completion only when the session flagged an unfinished gate.
# Contract: agents write .claude/state/pending-gates.txt (one line per unfinished gate);
# delete the file or empty it when gates are done. Loop-safe via stop_hook_active.
. "$(dirname "$0")/lib.sh"
active="$(json_get '.stop_hook_active')"
[ "$active" = "true" ] && exit 0
f="$(project_dir)/.claude/state/pending-gates.txt"
if [ -s "$f" ]; then
  echo "Unfinished quality gates (listed in .claude/state/pending-gates.txt):" >&2
  cat "$f" >&2
  echo "Complete them, or report them honestly as NOT VERIFIED in the final report and clear the file." >&2
  exit 2
fi
exit 0
