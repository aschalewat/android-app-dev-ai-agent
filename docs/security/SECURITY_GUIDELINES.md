# Security guidelines

Aligned with OWASP MASVS areas (STORAGE, CRYPTO, AUTH, NETWORK, PLATFORM, CODE, RESILIENCE). Authoritative rules: `.claude/rules/security.md`. Baseline: `config/security/security-baseline.md`.

## Framework controls
| Control | Mechanism |
|---|---|
| Least-privilege tools | agent `tools:`; `permissions` allow/ask/deny |
| Destructive/secret/signing protection | PreToolUse guard hook + deny rules |
| Secret detection | PostToolUse patterns; gitleaks in CI (`config/security/gitleaks.toml`) |
| Human approval | `ask` rules, release environment in CI, rules in CLAUDE.md |
| Independent review | security-engineer + code-reviewer separate from author |
| MCP | opt-in, env-var credentials, read-only tokens first |

## Android controls (templates)
No cleartext, `allowBackup=false` + extraction rules, only launcher exported, R8 on in release, tokens AES-GCM encrypted with a non-exportable Keystore key, no token/password in `toString`/logs (tested), user-enumeration-safe error mapping, password never saved in SavedStateHandle.

## Handling secrets
`KEYSTORE_PATH/PASSWORD/KEY_ALIAS/KEY_PASSWORD` only as env vars/CI secrets. Keystores live outside the repo. If a secret is committed: rotate it first, then clean history (human operation).

## Limitations
Hooks are heuristics; scans only count when run; certificate pinning is documented but not enabled by default (requires backend rotation plan). See `docs/reviews/security-review-framework-and-sample.md` for the assessment of this repository.
