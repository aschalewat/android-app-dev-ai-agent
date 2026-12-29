---
description: Implement a feature end-to-end through the full lifecycle
argument-hint: "<feature description>"
---

# /android-feature

**Purpose:** Full lifecycle: requirements → design → implementation → test → security → independent review → remediation.

**Required inputs:** Feature description. Example: `/android-feature Add user authentication using email and password`.
**Arguments received:** $ARGUMENTS

**Delegation:** product-analyst, solution-architect, ui-ux-designer, android-developer, backend-integration-engineer, qa-engineer, security-engineer, code-reviewer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Create/refresh docs/PROGRESS.md for this feature; write pending gates to .claude/state/pending-gates.txt.
2. Phase 1: product-analyst (skip if requirements exist).
3. Phase 2: solution-architect and ui-ux-designer IN PARALLEL (disjoint docs paths).
4. Phase 3: write task table and briefs.
5. Phase 4: backend-integration-engineer for remote/data work first if API is involved, then android-developer (serial unless modules are disjoint).
6. Phase 5: qa-engineer and security-engineer IN PARALLEL.
7. Phase 6: code-reviewer (fresh invocation, independent).
8. Phase 7: loop developer fixes → re-verify until no Critical/High.
9. Summarise to the user with evidence; do not run release unless asked. Clear pending gates only when evidenced.

## Expected outputs
Code + tests, docs/requirements, design, architecture, reviews, security report, final feature report in docs/reports/.

## Validation
Definition of Done in CLAUDE.md satisfied or each unmet item reported as NOT VERIFIED.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.
