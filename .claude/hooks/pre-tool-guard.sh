#!/usr/bin/env bash
# PreToolUse guard for Bash, Write, Edit, MultiEdit.
# Blocks destructive shell commands, edits to secrets/signing/production config.
# Exit 2 = block (message to Claude). Exit 0 = allow.
. "$(dirname "$0")/lib.sh"

tool="$(json_get '.tool_name')"
case "$tool" in
  Bash)
    cmd="$(json_get '.tool_input.command')"
    [ -z "$cmd" ] && exit 0
    # Protected paths via shell redirection/in-place edits/copies
    printf '%s' "$cmd" | grep -Eq '(>|>>|tee|sed[[:space:]]+-i|cp|mv|rm|chmod|truncate)[^|;&]*(\.claude/(settings(\.local)?\.json|hooks/)|config/environments/prod)' \
      && deny "shell modification of guard/production configuration is blocked."
    # Destructive filesystem / git / db operations require a human to run them.
    if printf '%s' "$cmd" | grep -Eiq '(^|[;&|[:space:]/])rm[[:space:]]+(-[a-z]*[rf][a-z]*[[:space:]]+)+(/|~/?|\$HOME/?|\.\.?/?|\*)([[:space:]]|$)'; then
      deny "recursive/forced delete of root, home, parent or wildcard. Ask the human to run it."
    fi
    printf '%s' "$cmd" | grep -Eiq 'git[[:space:]]+(push[^|;&]*(--force|-f|\+[A-Za-z0-9_/-]+)([[:space:]]|$)|reset[[:space:]]+--hard|clean[[:space:]]+-[a-z]*f|branch[[:space:]]+-D)' \
      && deny "destructive git operation requires explicit human approval."
    printf '%s' "$cmd" | grep -Eiq '(drop[[:space:]]+(table|database|schema)|truncate[[:space:]]+table|delete[[:space:]]+from[[:space:]]+[a-z_."]+[[:space:]]*(;|$))' \
      && deny "destructive database statement requires explicit human approval."
    printf '%s' "$cmd" | grep -Eiq '(curl|wget)[^|]*\|[[:space:]]*(sudo[[:space:]]+)?(ba|z)?sh' \
      && deny "piping downloaded content into a shell is not allowed."
    printf '%s' "$cmd" | grep -Eiq '(mkfs|dd[[:space:]]+if=|:\(\)\{|chmod[[:space:]]+-R[[:space:]]+777|shutdown|reboot)' \
      && deny "dangerous system command."
    printf '%s' "$cmd" | grep -Eiq '(publish[A-Za-z]*|promoteArtifact|ToPlayStore|fastlane[[:space:]]+(supply|deploy)|bundletool[^|]*upload)' \
      && deny "publishing a release requires explicit human approval (see rules/release-management.md)."
    printf '%s' "$cmd" | grep -Eiq '(cat|less|more|head|tail|cp|mv|base64|xxd|strings)[^|;&]*(\.jks|\.keystore|\.p12|\.pfx|keystore\.properties|signing\.properties|\.env([[:space:]]|$|\.[a-z]+))' \
      && deny "reading or copying signing material / env files via shell is blocked."
    exit 0 ;;
  Write|Edit|MultiEdit)
    f="$(json_get '.tool_input.file_path')"
    [ -z "$f" ] && exit 0
    base="$(basename "$f")"
    case "$base" in
      *.jks|*.keystore|*.p12|*.pfx|keystore.properties|signing.properties|google-services.json.prod|service-account*.json)
        deny "$base is signing/credential material. Humans must manage it." ;;
      .env|.env.*)
        case "$base" in .env.example|.env.sample|.env.template) ;; *) deny "$base may hold secrets; edit .env.example instead." ;; esac ;;
    esac
    case "$f" in
      *config/environments/production*|*config/environments/prod.*)
        deny "production environment configuration requires human approval." ;;
      */.claude/settings.json|*/.claude/hooks/*)
        deny "framework guard configuration is protected; propose the change to the human instead." ;;
    esac
    exit 0 ;;
esac
exit 0
