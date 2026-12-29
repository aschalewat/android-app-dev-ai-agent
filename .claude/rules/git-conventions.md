# Git conventions
- Branches: `feature/<id>-<slug>`, `fix/<id>-<slug>`, `chore/<slug>`, `release/<semver>`; trunk = `main`.
- Conventional Commits: `type(scope): subject` (feat, fix, refactor, test, docs, build, ci, chore, perf, security). Subject ≤ 72 chars, imperative.
- Small, reviewable commits; no secrets, keystores, `local.properties`, build outputs.
- Release tags `vMAJOR.MINOR.PATCH` created only with human approval.
- Never force-push shared branches, rewrite published history, or `reset --hard` without human approval.
- PRs: use the template; link requirements/ADRs; include test evidence; agent-authored changes are labelled in the PR description with the agents involved.
