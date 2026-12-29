#!/usr/bin/env bash
# SessionStart: print a short project status. Stdout becomes context. Never blocks.
. "$(dirname "$0")/lib.sh"
root="$(project_dir)"
echo "[framework] Android Engineering Framework session context"
tools=""
for t in java gradle adb git jq python3; do command -v "$t" >/dev/null 2>&1 && tools="$tools $t" || tools="$tools !$t"; done
echo "[framework] tools:$tools  (! = missing)"
[ -n "${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}" ] && echo "[framework] Android SDK: configured" || echo "[framework] Android SDK: ANDROID_HOME not set (builds/tests of Android modules will not run)"
[ -f "$root/gradlew" ] && echo "[framework] Gradle wrapper present" || echo "[framework] No Gradle wrapper at repo root (use /android-init or a template)"
state="$root/.claude/state/quality-gates.json"
[ -f "$state" ] && echo "[framework] Quality-gate state file found: .claude/state/quality-gates.json" || echo "[framework] No quality-gate state yet (created by /android-status or scripts/run-quality-checks.*)"
[ -f "$root/docs/PROGRESS.md" ] && echo "[framework] Progress tracker: docs/PROGRESS.md"
exit 0
