# Code review
- Severity: **Critical** (data loss, security hole, crash on main path, architecture rule broken), **High** (wrong behaviour in common cases, missing auth/validation, major perf issue), **Medium** (maintainability, edge-case bug, test gap), **Low** (style, naming), **Info**.
- Verdict REJECT if any Critical/High is open; APPROVE WITH CONDITIONS for Medium items with owners.
- Each finding: ID, severity, `file:line`, evidence, impact, fix.
- Reviewer is independent of the author and reads code, not summaries.
- Re-review is required after remediation of Critical/High.
