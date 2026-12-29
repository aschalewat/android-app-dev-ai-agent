# ADR-002 Hooks are cheap, deterministic guardrails
- Status: accepted
- Context: Model instructions can be ignored; builds after each edit are too slow.
- Decision: PreToolUse blocks destructive/secret/signing/production actions; PostToolUse runs per-file regex checks only; expensive checks live in scripts/CI.
- Alternatives: no hooks (unsafe); full lint per edit (slow, flaky).
- Consequences: heuristics can be bypassed; defence in depth with `permissions.deny`, CI secret scanning and human review.
