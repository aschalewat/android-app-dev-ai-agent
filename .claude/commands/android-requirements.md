---
description: Analyse requirements and produce specification and user stories
argument-hint: "<business need or feature>"
---

# /android-requirements

**Purpose:** Produce a testable requirements spec and backlog.

**Required inputs:** Business need; constraints; users.
**Arguments received:** $ARGUMENTS

**Delegation:** product-analyst. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Write brief to docs/handoffs/.
2. Delegate to product-analyst.
3. Review output for traceable IDs and negative acceptance criteria.
4. Ask the user the open questions the analyst lists.

## Expected outputs
docs/requirements/*.

## Validation
Each story has acceptance criteria and an ID; open questions listed.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.
