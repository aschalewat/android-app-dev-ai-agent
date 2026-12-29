#!/usr/bin/env bash
# PostToolUse: cheap, per-file checks only (no project builds).
# Secret scan on any written file; Gradle sanity; Kotlin style hints.
# Exit 2 surfaces findings to Claude (the edit already happened); exit 0 otherwise.
. "$(dirname "$0")/lib.sh"

f="$(json_get '.tool_input.file_path')"
[ -z "$f" ] && exit 0
[ -f "$f" ] || exit 0
findings=""
add() { findings="${findings}- $1"$'\n'; }

# 1. Secret patterns (skip docs/examples that intentionally show placeholders)
case "$f" in *.md|*.example|*.sample|*/config/security/*) ;; *)
  if grep -Eq '(AKIA[0-9A-Z]{16}|-----BEGIN (RSA |EC |OPENSSH )?PRIVATE KEY-----|AIza[0-9A-Za-z_-]{35}|ghp_[0-9A-Za-z]{36}|xox[baprs]-[0-9A-Za-z-]{10,}|(password|passwd|secret|api[_-]?key|token)[[:space:]]*[=:][[:space:]]*"[^"$%{][^"]{7,}")' "$f" 2>/dev/null; then
    add "possible hardcoded secret in $f. Move it to environment variables or local.properties (git-ignored)."
  fi ;;
esac

case "$f" in
  *.kt|*.kts)
    grep -Eq '!!' "$f" && add "'!!' operator found in $f; prefer safe calls or explicit error handling."
    grep -Eq 'GlobalScope\.' "$f" && add "GlobalScope usage in $f; use structured concurrency (viewModelScope / injected scope)."
    grep -Eq 'Thread\.sleep|runBlocking' "$f" && case "$f" in *src/test*|*src/androidTest*) ;; *) add "Thread.sleep/runBlocking in production code ($f) can block the main thread." ;; esac
    grep -Eq 'Log\.[dvi]\(.*(token|password|secret)' "$f" && add "possible sensitive value logged in $f."
    ;;
esac
case "$f" in
  *.gradle.kts|*.gradle|*libs.versions.toml)
    grep -Eq 'implementation\("[^"]+:[^"]+:[^"]+"\)' "$f" && add "hardcoded dependency version in $f; use the version catalog (gradle/libs.versions.toml)."
    grep -Eq '(storePassword|keyPassword)[[:space:]]*=[[:space:]]*"[^"]+"' "$f" && add "literal signing password in $f; read from env or git-ignored properties."
    ;;
  */AndroidManifest.xml)
    grep -Eq 'android:exported="true"' "$f" && add "exported component in $f: confirm it is intentional and protected (permission / intent filter validation)."
    grep -Eq 'usesCleartextTraffic="true"|android:allowBackup="true"' "$f" && add "cleartext traffic or allowBackup enabled in $f; justify or disable."
    ;;
esac

if [ -n "$findings" ]; then
  printf 'Post-edit checks for %s:\n%s' "$f" "$findings" >&2
  exit 2
fi
exit 0
