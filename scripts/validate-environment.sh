#!/usr/bin/env bash
# Checks prerequisites. Exit 0 if all required present, 2 if a required tool is missing.
. "$(dirname "$0")/_common.sh"
missing=0
req(){ if command -v "$1" >/dev/null 2>&1; then ok "$1: $("$1" "${2:---version}" 2>&1 | head -1)"; else fail "$1 missing. $3"; missing=1; fi; }
req git --version "Install Git."
req java -version "Install JDK 17+ (Temurin)."
command -v claude >/dev/null 2>&1 && ok "claude: $(claude --version 2>&1 | head -1)" || warn "claude CLI not on PATH (needed to use the framework interactively)"
command -v jq >/dev/null 2>&1 || command -v python3 >/dev/null 2>&1 && ok "jq or python3 available (hooks need one)" || { fail "install jq or python3 (hooks cannot parse JSON)"; missing=1; }
command -v node >/dev/null 2>&1 && ok "node: $(node --version)" || warn "node missing (only needed for npx-based MCP servers)"
if [ -n "${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}" ]; then
  sdk="${ANDROID_HOME:-$ANDROID_SDK_ROOT}"; [ -d "$sdk/platform-tools" ] && ok "Android SDK: $sdk" || warn "SDK dir $sdk lacks platform-tools"
else warn "ANDROID_HOME not set (Android builds/tests will not run)"; fi
command -v adb >/dev/null 2>&1 && ok "adb present ($(adb devices 2>/dev/null | grep -c 'device$') device(s))" || warn "adb not on PATH"
command -v gradle >/dev/null 2>&1 && ok "gradle present (projects should use ./gradlew)" || warn "system gradle absent; fine if a wrapper exists"
[ "$missing" -eq 0 ] && ok "required prerequisites satisfied" || exit 2
