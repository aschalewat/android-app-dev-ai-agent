#!/usr/bin/env bash
# HUMAN-RUN. Signing secrets must come from environment variables; never from files in the repo.
. "$(dirname "$0")/_common.sh"
proj="$(find_project "${1:-}")" || exit 2; need java; need_sdk
for v in KEYSTORE_PATH KEYSTORE_PASSWORD KEY_ALIAS KEY_PASSWORD; do [ -n "${!v:-}" ] || { fail "$v not set; refusing to build release without signing environment"; exit 3; }; done
[ -f "$KEYSTORE_PATH" ] || { fail "KEYSTORE_PATH does not exist"; exit 3; }
if [ "${CONFIRM_RELEASE:-}" != "yes" ]; then
  [ -t 0 ] || { fail "non-interactive: set CONFIRM_RELEASE=yes to confirm human approval"; exit 3; }
  read -r -p "Build SIGNED RELEASE artifacts? (type 'release'): " a; [ "$a" = "release" ] || { fail "not confirmed"; exit 3; }
fi
cd "$proj" && ./gradlew bundleRelease assembleRelease --console=plain || { fail "release build failed"; exit 1; }
ok "release build finished. This script does NOT upload anything."
