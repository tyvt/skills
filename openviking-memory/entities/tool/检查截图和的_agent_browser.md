# Agent 浏览器
Agent Browser is a browser automation CLI used in this workspace for H5 E2E checks, screenshots, network mocking, local UI validation, login, navigation, snapshots, and artifact validation.

## Sessions And Diagnostics
- When the daemon is not running, each command starts a new instance, so page state, focus, and refs do not persist across calls; use one persistent daemon instance for multi-step flows to preserve login and navigation state.
- Observed sessions include `zt-login` and `zt-nav2`; get a stable per-worktree session name with `agent-browser session id --scope worktree --prefix task` and pass it as `--session <name>` on every command, because the default unnamed session is shared across agents and persists across conversations.
- Run `agent-browser doctor` first after Unknown command, Failed to connect, a stale daemon, or missing Chrome; `doctor --fix` also performs destructive repairs.
- The daemon socket directory is `C:\Users\Administrator\.agent-browser`.
- When several sessions share one Chrome over `--cdp <port>`, add `--pin-tab` so each session keeps its own tab.

## Core Workflow
- Core loop: `agent-browser open <url>` → `agent-browser snapshot -i` → `agent-browser click @eN` → re-snapshot after each page change; refs stay valid for same-document updates.
- Element refs (`@eN`) belong to the tab active when the snapshot ran, so snapshot again after page changes; tab labels are never auto-generated and must be unique within a session.
- Snapshot flags: `snapshot` full tree, `-i` interactive elements (preferred), `-u` link hrefs, `-c` compact, `-s "<selector>"` CSS-scoped, `--delta` changes only, `--json` machine-readable.
- Prefer snapshots over screenshots; take a screenshot only when asked or for content the DOM cannot represent, such as a canvas; use `agent-browser read` for text/doc pages, `read <url>` fetches over HTTP without launching Chrome, and `get` supports text, attr, url, title, value, html, count.
- Extra skills load via `agent-browser skills get <name>`: electron, slack, dogfood, derive-client, webmcp-gen, modern-web-guidance, vercel-sandbox, protected-vercel-deployments, agentcore.

## Network Mocking
- `agent-browser network route <url>` intercepts requests; add `--abort` to block them or `--body '{}'` to mock a response.
- When mocking cross-origin APIs, use `--allow-origin <origin>`.
- `agent-browser network requests` lists tracked requests; `--filter api` filters API traffic.
- `open` without a URL starts cleanly so interception rules and cookies take effect on the first real navigation.

## Init Scripts And Waiting
- `agent-browser --init-script <path> open <url>` registers a script before first navigation and can be reused.
- Init-script identifiers are session-wide; `removeinitscript` removes scripts from every open tab and prevents replay in future tabs.
- Put global flags such as `--init-script` and `--enable` in the outer batch call; keep command-specific options and literal command arguments in each item.
- Do not use `wait --load networkidle` as a general SPA wait because SSE, WebSockets, and polling keep the network busy; use it only for pages known to become quiet.
- Waits time out after 25 seconds by default; `--timeout` or `AGENT_BROWSER_DEFAULT_TIMEOUT` changes the default, and the `network` MCP tool profile covers network routes, request inspection, HAR, headers, credentials, and offline.


<!-- MEMORY_FIELDS
{
  "category": "tool",
  "name": "agent_browser",
  "source_extraction_id": "61a47ba07888422db221139b4155cf56",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "tool",
  "name": "agent_browser",
  "source_extraction_id": "61a47ba07888422db221139b4155cf56",
  "version": 2,
  "memory_type": "entities"
}
-->