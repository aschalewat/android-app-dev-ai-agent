# Accessibility
- Touch targets ≥ 48dp; text contrast ≥ 4.5:1 (UI components 3:1).
- Every non-decorative image/icon has `contentDescription`; decorative ones use `null`.
- Use `semantics {}` (role, stateDescription, heading) and `Modifier.clearAndSetSemantics` sparingly; merge descendants for composite items.
- Support font scaling up to 200% and display size changes without clipping.
- Never convey meaning by colour alone; support TalkBack navigation order; test with Compose accessibility checks (`enableAccessibilityChecks`).
- Provide captions/alt text for media.
