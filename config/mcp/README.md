# MCP configuration

- `/.mcp.json` (repo root, committed): **only Context7**, the one server with no credentials. Nothing is required for the framework to start.
- `config/mcp/optional-servers.json`: opt-in servers. To enable one, copy its entry into `.mcp.json` (or run `claude mcp add ...`), export its environment variables in your shell (never in committed files), then approve it on first use.
- `enableAllProjectMcpServers` is `false` in `.claude/settings.json`; each project server needs your approval.

Full per-server setup, agents, tools, auth, permissions and verification: `docs/mcp/MCP_SETUP_GUIDE.md`.
Verification date and sources are recorded there; re-verify before relying on a server.
