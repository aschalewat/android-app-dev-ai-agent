---
description: Analyse and improve performance
argument-hint: "<screen/flow or 'startup'>"
---

# /android-performance

**Purpose:** Measure, optimise, re-measure.

**Required inputs:** Target flow; device info.
**Arguments received:** $ARGUMENTS

**Delegation:** android-developer, code-reviewer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Review per `.claude/rules/performance.md` and skill performance-optimisation.
2. Record baseline numbers (or state they cannot be measured here).
3. Apply targeted fixes; re-measure; review.

## Expected outputs
docs/reports/performance-*.md.

## Validation
Claims backed by measurements or flagged as static analysis only.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.
