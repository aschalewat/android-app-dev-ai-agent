#!/usr/bin/env bash
# Aggregates available results (test XML, quality gates) into reports/summary.md. Reports only what exists.
. "$(dirname "$0")/_common.sh"
proj="$(find_project "${1:-}")" || exit 2
out="$ROOT/reports/summary.md"; mkdir -p "$ROOT/reports"
{ echo "# Report summary ($(date -u +%FT%TZ))"; echo
  echo "## Quality gates"; [ -f "$ROOT/reports/quality-gates.json" ] && cat "$ROOT/reports/quality-gates.json" || echo "NOT RUN"
  echo; echo "## Unit tests"
  n=$(find "$proj" -path '*test-results/testDebugUnitTest/*.xml' 2>/dev/null | wc -l | tr -d ' ')
  if [ "$n" -gt 0 ]; then
    t=$(cat $(find "$proj" -path '*test-results/testDebugUnitTest/*.xml') | grep -o 'tests="[0-9]*"' | grep -o '[0-9]*' | paste -sd+ - | bc 2>/dev/null)
    f=$(cat $(find "$proj" -path '*test-results/testDebugUnitTest/*.xml') | grep -o 'failures="[0-9]*"' | grep -o '[0-9]*' | paste -sd+ - | bc 2>/dev/null)
    echo "files: $n, tests: ${t:-?}, failures: ${f:-?}"
  else echo "NOT RUN (no result XML found)"; fi
} > "$out"; ok "wrote $out"
