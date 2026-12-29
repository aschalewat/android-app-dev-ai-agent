# Login screen (ui-ux-designer role)
Components: `OutlinedTextField` email (keyboard Email, autofill hint EmailAddress, IME Next), password (Password, autofill, visibility toggle, IME Done submits), filled `Button` "Sign in", inline form-error text (error colour role).
| State | Behaviour |
|---|---|
| Idle | Fields empty (email restored after process death); button enabled |
| Loading | Fields disabled, button shows progress with content description "Signing in", double-submit ignored |
| Field error | `supportingText` under the field, `isError` styling |
| Form error | Error text above the button; clears when the user edits |
| Success | Navigate to dashboard via session flow |
| Offline | Form error "No connection..." with the same Sign in button as retry |
Accessibility: 48dp targets (Material defaults), labels via `label`, errors in `supportingText` (announced by TalkBack), contrast from Material roles, scrollable column for 200% font and landscape.
Tokens: Spacing `lg` page padding, `md` between elements; typography `headlineMedium` title.
