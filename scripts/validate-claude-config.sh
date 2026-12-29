#!/usr/bin/env bash
# Static validation of the Claude Code configuration. Exit 1 on any error.
. "$(dirname "$0")/_common.sh"
cd "$ROOT" || exit 3
errs=0; e(){ fail "$*"; errs=$((errs+1)); }
json_ok(){ if command -v jq >/dev/null 2>&1; then jq -e . "$1" >/dev/null 2>&1; else python3 -I -c 'import json,sys;json.load(open(sys.argv[1]))' "$1" 2>/dev/null; fi; }
command -v jq >/dev/null 2>&1 || command -v python3 >/dev/null 2>&1 || { fail "need jq or python3"; exit 2; }
fm(){ awk 'NR==1&&$0!="---"{exit} NR>1&&$0=="---"{exit} NR>1{print}' "$1"; }
for f in .claude/settings.json .claude/settings.local.json.example .mcp.json config/mcp/optional-servers.json; do
  [ -f "$f" ] && { json_ok "$f" && ok "valid JSON: $f" || e "invalid JSON: $f"; } || e "missing: $f"
done
AG="android-orchestrator product-analyst solution-architect ui-ux-designer android-developer backend-integration-engineer qa-engineer security-engineer code-reviewer devops-release-engineer"
for a in $AG; do
  f=".claude/agents/$a.md"; [ -f "$f" ] || { e "missing agent $f"; continue; }
  h="$(fm "$f")"
  echo "$h" | grep -q "^name: $a\$" || e "$f: name must equal $a"
  echo "$h" | grep -q '^description: .\+' || e "$f: description missing"
  echo "$h" | grep -q '^tools: .\+' || e "$f: tools missing"
  echo "$h" | grep -Eq '^model: (opus|sonnet|haiku|inherit)$' || e "$f: model must be opus|sonnet|haiku|inherit"
  for n in 1 2 3 4 5 6 7 8 9 10 11 12; do grep -Eq "^## $n\. " "$f" || e "$f: section $n missing"; done
  for s in $(echo "$h" | sed -n 's/^skills: \[\(.*\)\]/\1/p' | tr -d ','); do [ -f ".claude/skills/$s/SKILL.md" ] || e "$f: unknown skill $s"; done
done
# orchestrator may delegate only to existing agents
for d in $(grep -o 'Agent([^)]*)' .claude/agents/android-orchestrator.md | head -1 | sed 's/Agent(//;s/)//;s/,/ /g'); do [ -f ".claude/agents/$d.md" ] || e "orchestrator delegates to missing agent $d"; done
RU="android-architecture kotlin-coding-standards jetpack-compose mvvm-patterns clean-architecture dependency-injection database-and-persistence api-integration error-handling security testing performance accessibility git-conventions documentation code-review release-management"
for r in $RU; do [ -s ".claude/rules/$r.md" ] || e "missing rule $r"; done
CM="android-init android-requirements android-plan android-architecture android-ui-design android-build android-feature android-api android-database android-test android-review android-security android-refactor android-performance android-document android-release android-audit android-status android-fix"
for c in $CM; do f=".claude/commands/$c.md"; [ -f "$f" ] || { e "missing command $c"; continue; }; fm "$f" | grep -q '^description: ' || e "$f: description"; grep -q '\$ARGUMENTS' "$f" || e "$f: no \$ARGUMENTS"; done
SK="android-project-initialisation kotlin-development jetpack-compose-development material-design-3 clean-architecture mvvm-implementation room-database retrofit-api-integration authentication-implementation navigation-implementation unit-testing ui-testing integration-testing android-security performance-optimisation accessibility gradle-build-management dependency-vulnerability-assessment code-review cicd-implementation android-release-management technical-documentation"
for s in $SK; do f=".claude/skills/$s/SKILL.md"; [ -f "$f" ] || { e "missing skill $s"; continue; }; fm "$f" | grep -q "^name: $s\$" || e "$f: name"; fm "$f" | grep -q '^description: ' || e "$f: description"; for h in "When to use" "Required inputs" "Procedure" "Technical standards" "Examples" "Common mistakes" "Validation checklist" "Expected outputs"; do grep -q "^## $h" "$f" || e "$f: section '$h'"; done; [ -d ".claude/skills/$s/references" ] || e "$s: references/ missing"; done
PR="requirements-analysis architecture-design database-design ui-ux-design feature-implementation api-integration authentication-design unit-test-generation ui-test-generation integration-test-generation security-audit code-review performance-review refactoring production-readiness release-preparation incident-analysis"
for p in $PR; do f=".claude/prompts/$p.md"; [ -f "$f" ] || { e "missing prompt $p"; continue; }; for h in Role Objective Context Constraints "Required actions" "Expected deliverables" "Acceptance criteria"; do grep -q "^## $h" "$f" || e "$f: section $h"; done; done
# hooks referenced in settings exist and are executable
for h in $(grep -o '\.claude/hooks/[a-z-]*\.sh' .claude/settings.json | sort -u); do [ -x "$h" ] && ok "hook executable: $h" || e "hook missing or not executable: $h"; done
# no secrets committed
if git ls-files 2>/dev/null | grep -Eq '\.(jks|keystore|p12)$|(^|/)\.env$|keystore\.properties$'; then e "signing/env files tracked in git"; fi
# settings sanity: no blanket Bash allow
grep -Eq '"Bash"|"Bash\(\*\)"|"Bash\(:\*\)"' <(sed -n '/"allow"/,/\]/p' .claude/settings.json) && e "settings.json allows unrestricted Bash"
[ $errs -eq 0 ] && ok "Claude configuration valid" || { fail "$errs error(s)"; exit 1; }
