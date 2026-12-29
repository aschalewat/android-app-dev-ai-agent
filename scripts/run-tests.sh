#!/usr/bin/env bash
# Usage: run-tests.sh [project-dir] [--instrumented]  Unit tests by default.
. "$(dirname "$0")/_common.sh"
proj="$(find_project "${1:-}")" || exit 2; need java; need_sdk
cd "$proj" || exit 2
task=testDebugUnitTest; [ "${2:-}" = "--instrumented" ] && { need adb; adb devices | grep -q 'device$' || { fail "no device/emulator for instrumented tests"; exit 2; }; task=connectedDebugAndroidTest; }
./gradlew "$task" --console=plain || { fail "$task failed"; exit 1; }
ok "$task passed"
