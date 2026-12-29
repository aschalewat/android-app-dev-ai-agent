#!/usr/bin/env bash
# UserPromptSubmit: add lifecycle-stage context. Stdout is added to Claude's context (exit 0).
# Never blocks. Heuristic only.
. "$(dirname "$0")/lib.sh"
p="$(json_get '.prompt')"
[ -z "$p" ] && exit 0
lc="$(printf '%s' "$p" | tr '[:upper:]' '[:lower:]')"
stage=""
case "$lc" in
  *requirement*|*user\ stor*|*persona*) stage="DISCOVERY" ;;
  *architect*|*design\ the*|*schema*|*ui\ design*) stage="DESIGN" ;;
  *implement*|*add\ *|*build\ a*|*create\ a*|*feature*) stage="DEVELOPMENT" ;;
  *test*|*coverage*) stage="VALIDATION" ;;
  *security*|*audit*|*review*) stage="REVIEW" ;;
  *release*|*publish*|*deploy*|*signing*) stage="RELEASE" ;;
  *fix*|*bug*|*crash*) stage="REMEDIATION" ;;
esac
[ -n "$stage" ] && echo "[framework] Likely lifecycle stage: $stage. Follow CLAUDE.md workflow and the matching /android-* command."
words=$(printf '%s' "$p" | wc -w | tr -d ' ')
if [ "$stage" = "DEVELOPMENT" ] && [ "$words" -lt 6 ]; then
  echo "[framework] Request is very short. If acceptance criteria, target screens or backend contract are unknown, ask the user concise clarifying questions before implementing."
fi
printf '%s' "$lc" | grep -Eq 'publish|deploy to (play|production)|release to production|rotate.*(key|secret)' \
  && echo "[framework] Sensitive operation requested: human approval is mandatory before any publish, signing or credential change."
exit 0
