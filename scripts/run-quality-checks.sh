#!/usr/bin/env bash
# Runs ktlint, detekt, lint. Writes reports/quality-gates.json with real results only.
# Usage: run-quality-checks.sh [project-dir] [--security]
. "$(dirname "$0")/_common.sh"
proj="$(find_project "${1:-}")" || exit 2; need java; need_sdk
mkdir -p "$ROOT/reports" "$ROOT/.claude/state"
cd "$proj" || exit 2; overall=0; results=""
gate(){ local n="$1"; shift; if ./gradlew "$@" --console=plain >"$ROOT/reports/$n.log" 2>&1; then s=passed; ok "$n"; else s=failed; fail "$n (see reports/$n.log)"; overall=1; fi; results="$results\"$n\":\"$s\","; }
gate ktlint ktlintCheck
gate detekt detekt
gate lint lintDebug
[ "${2:-}" = "--security" ] || [ "${1:-}" = "--security" ] && warn "dependency scan: configure OWASP dependency-check/osv-scanner; not run by default"
printf '{%s"generatedAt":"%s"}\n' "$results" "$(date -u +%FT%TZ)" > "$ROOT/reports/quality-gates.json"
cp "$ROOT/reports/quality-gates.json" "$ROOT/.claude/state/quality-gates.json"
exit $overall
