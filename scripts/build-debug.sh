#!/usr/bin/env bash
. "$(dirname "$0")/_common.sh"
proj="$(find_project "${1:-}")" || exit 2; need java; need_sdk
cd "$proj" && ./gradlew assembleDebug --console=plain || { fail "debug build failed"; exit 1; }
ok "debug build succeeded"; find . -name '*-debug.apk' -path '*outputs*' 2>/dev/null | head
