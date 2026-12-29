---
description: Specify UI/UX screens with Material 3
argument-hint: "<feature or screen list>"
---

# /android-ui-design

**Purpose:** Produce screen specs, tokens and navigation flow.

**Required inputs:** Requirements, journeys.
**Arguments received:** $ARGUMENTS

**Delegation:** ui-ux-designer. Delegate through the Agent tool with a written brief in `docs/handoffs/`; subagents do not share your context.

## Execution
1. Brief designer with journeys and acceptance criteria.
2. Require all five UI states, a11y spec, light/dark.
3. Cross-check navigation with architecture.

## Expected outputs
docs/design/*.

## Validation
Every screen has loading/empty/error/success/offline states.
Never report a command or gate as passed unless you ran it and saw the result; otherwise write NOT RUN / NOT VERIFIED with the reason. Human approval is required for destructive operations, signing, production config and publishing.
