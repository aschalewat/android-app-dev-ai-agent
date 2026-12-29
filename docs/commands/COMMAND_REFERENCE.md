# Command reference

Commands are Markdown files in `.claude/commands/`; type `/` in Claude Code to discover them. They run in the main agent (the orchestrator), which delegates to specialists. Each file states purpose, inputs, execution steps, outputs and validation. This table is generated from the files.

| Command | Arguments | Purpose | Delegates to |
|---|---|---|---|
| `/android-api` | `<service/endpoint description or OpenAPI path>` | Design and implement an API integration | backend-integration-engineer, qa-engineer, security-engineer |
| `/android-architecture` | `<feature or 'review'>` | Design or review architecture and write ADRs | solution-architect |
| `/android-audit` | `[scope]` | Whole-project production-readiness audit | qa-engineer, security-engineer, code-reviewer, devops-release-engineer |
| `/android-build` | `[debug|release]` | Build the project and report real results | devops-release-engineer |
| `/android-database` | `<entity/schema change>` | Design or change Room schema with migrations | solution-architect, android-developer, qa-engineer |
| `/android-document` | `<scope>` | Create or update technical documentation | product-analyst or solution-architect as relevant; orchestrator |
| `/android-feature` | `<feature description>` | Implement a feature end-to-end through the full lifecycle | product-analyst, solution-architect, ui-ux-designer, android-developer, backend-integration-engineer, qa-engineer, security-engineer, code-reviewer |
| `/android-fix` | `<bug description or stack trace>` | Diagnose and fix a bug with a regression test | android-developer, qa-engineer, code-reviewer |
| `/android-init` | `<app name> [basic|production]` | Initialise a new Android project from a framework template | devops-release-engineer (build), android-developer |
| `/android-performance` | `<screen/flow or 'startup'>` | Analyse and improve performance | android-developer, code-reviewer |
| `/android-plan` | `<feature or epic>` | Create an implementation plan and task assignment | android-orchestrator (self), solution-architect for estimates |
| `/android-refactor` | `<target and goal>` | Refactor code safely | solution-architect (if structural), android-developer, qa-engineer, code-reviewer |
| `/android-release` | `<version>` | Prepare a release (never publishes) | devops-release-engineer, security-engineer, code-reviewer, qa-engineer |
| `/android-requirements` | `<business need or feature>` | Analyse requirements and produce specification and user stories | product-analyst |
| `/android-review` | `[branch|diff|path]` | Independent code review of current changes | code-reviewer |
| `/android-security` | `[scope]` | Security assessment of the project or a change | security-engineer |
| `/android-status` | `` | Show project and gate status | none (orchestrator) |
| `/android-test` | `<module/feature/path>` | Generate and run tests for a feature or module | qa-engineer |
| `/android-ui-design` | `<feature or screen list>` | Specify UI/UX screens with Material 3 | ui-ux-designer |

## Example
```
/android-feature Add user authentication using email and password
```
Runs: requirements (product-analyst) → architecture + UI spec in parallel → backend + developer → QA + security in parallel → independent code review → remediation loop → feature report. The sample in `examples/sample-android-app/docs/` was NOT produced by a live `/android-feature` run (the Claude CLI was not authenticated in the build sandbox); its feature report states what was done by whom.

## Notes
- Commands never publish releases; `/android-release` stops before upload and requires human approval for signed builds.
- If a command reports `NOT RUN` for a check (e.g. no Android SDK), that status is carried into the report; it is never converted to a pass.
