#!/usr/bin/env bash
# Shared helpers. Exit codes: 0 ok, 1 check failed, 2 missing prerequisite, 3 usage/refused.
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
c_red=$'\033[31m'; c_grn=$'\033[32m'; c_ylw=$'\033[33m'; c_off=$'\033[0m'
[ -t 1 ] || { c_red=""; c_grn=""; c_ylw=""; c_off=""; }
ok(){ echo "${c_grn}[ OK ]${c_off} $*"; }
warn(){ echo "${c_ylw}[WARN]${c_off} $*"; }
fail(){ echo "${c_red}[FAIL]${c_off} $*" >&2; }
need(){ command -v "$1" >/dev/null 2>&1 || { fail "required tool missing: $1 ${2:-}"; exit 2; }; }
# Locate an Android project: first arg, $ANDROID_PROJECT_DIR, or first dir with gradlew under repo.
find_project(){
  local d="${1:-${ANDROID_PROJECT_DIR:-}}"
  if [ -n "$d" ]; then [ -x "$d/gradlew" ] && { echo "$d"; return 0; }; fail "no executable gradlew in $d"; return 1; fi
  for d in "$ROOT" "$ROOT"/examples/* "$ROOT"/templates/*; do [ -x "$d/gradlew" ] && { echo "$d"; return 0; }; done
  fail "no Android project with ./gradlew found. Pass a path or set ANDROID_PROJECT_DIR."; return 1
}
need_sdk(){ [ -n "${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}" ] || { fail "ANDROID_HOME/ANDROID_SDK_ROOT not set; Android Gradle tasks cannot run"; exit 2; }; }
