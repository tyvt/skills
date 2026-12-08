# agent-browser

A browser automation CLI and MCP tool for navigation, snapshots, interaction, waits, screenshots, JavaScript eval, tabs, and browser state management.

## Launch and scripts
- `open` with no URL gives a clean launch so interception rules and cookies take effect on the first real navigation.
- Pass `--init-script <path>` at launch to install a script before navigation, for SSR-only debug (`--resource-type script`), protected-origin auth, or fresh `react suspense`/`vitals` state without noise from a prior page.

## Output and secrets
- With `--json`, `--omit-command` replaces each `command` array with a stable zero-based `index` field on success, failure, or `--bail`; default output is unchanged.
- `--omit-command` only removes command arrays and does not make output safe for secrets; errors and response data are unchanged, `type` echoes typed text, and `get value`/`eval` may return input values.
- The MCP `agent_browser_batch` tool accepts `omitCommand: true`.

## JavaScript eval
- `agent-browser eval "document.title"` runs simple expressions, `eval -b "<base64>"` runs any JavaScript, and `eval --stdin` reads a script from stdin; prefer `-b`/`--stdin` because shell escaping with nested quotes and special characters is error-prone.
- When a top-level Chrome/CDP `eval` result is unrepresentable by JSON, plain output prints its exact JavaScript token (`NaN`, `Infinity`, `-Infinity`, `-0`, BigInt literals, `undefined`).
- With `--json`, `data.result` stays `null` and `data.unserializable` holds the token; MCP text prints the token and structured responses expose it at `structuredContent.response.data.unserializable`.

## Profiles and MCP tools
- Profiles: `core` (default: navigation, snapshots, interaction, waits, reads, screenshots, eval, close, tabs, profile discovery), `network` (routes, request inspection, HAR, headers, credentials, offline), `state` (cookies, storage, auth, saved state, sessions, profiles, skills), `debug` (console/errors, tracing, profiling, recording, a11y audit, clipboard, plugins, doctor, dashboard, install, upgrade, chat, diff, batch, confirm/deny), `tabs` (back/forward/reload, tabs, windows, frames, dialogs).
- MCP tools include `agent_browser_screenshot`, `agent_browser_get_url`, `agent_browser_eval`, and `agent_browser_close`; tool calls use the same config files and environment variables as the CLI by default.
- MCP tools accept typed arguments plus `extraArgs` for per-command options and display/emulation flags such as `--engine`, but `extraArgs` cannot set `--config` or global flags that change network, file, policy, or host access.
- Set host-wide options in the MCP server environment or selected config; a typed `allowedDomains` argument is available for domain rejection.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "cli_tool",
  "name": "agent_browser",
  "source_extraction_id": "c4137190335545699981437bd8aae6d8",
  "version": 1,
  "memory_type": "entities"
}
-->