# Security baseline (machine-checkable summary)
- cleartextTrafficPermitted=false; usesCleartextTraffic=false
- allowBackup=false or explicit data_extraction_rules excluding secrets
- No exported component except launcher without justification + permission
- Release: isMinifyEnabled=true, isDebuggable=false
- Tokens only Keystore-encrypted
- No secrets in repo (gitleaks in CI)
- Dependencies scanned (osv-scanner / dependency-check) before release
Rationale and procedures: docs/security/SECURITY_GUIDELINES.md
