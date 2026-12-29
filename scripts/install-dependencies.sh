#!/usr/bin/env bash
# Prints (and with --yes performs) user-level installs. Never uses sudo. Default is dry-run.
. "$(dirname "$0")/_common.sh"
yes=0; [ "${1:-}" = "--yes" ] && yes=1
run(){ echo "+ $*"; [ $yes -eq 1 ] && "$@"; }
[ $yes -eq 0 ] && warn "dry run; pass --yes to execute"
if ! command -v java >/dev/null 2>&1; then
  case "$(uname -s)" in
    Darwin) echo "Install JDK 17: brew install --cask temurin@17" ;;
    Linux) echo "Install JDK 17 with your package manager (e.g. apt install openjdk-17-jdk) - requires admin; run manually." ;;
    *) echo "Install JDK 17 from https://adoptium.net" ;;
  esac
fi
command -v claude >/dev/null 2>&1 || echo "Install Claude Code: see https://docs.claude.com/en/docs/claude-code/setup"
command -v jq >/dev/null 2>&1 || echo "Install jq (optional if python3 exists)."
echo "Android SDK: install Android Studio or cmdline-tools from https://developer.android.com/studio and set ANDROID_HOME."
echo "Then: sdkmanager \"platform-tools\" \"platforms;android-35\" \"build-tools;35.0.0\" (accept licences yourself)."
chmod +x "$ROOT"/.claude/hooks/*.sh "$ROOT"/scripts/*.sh 2>/dev/null && ok "script permissions set" || true
exit 0
