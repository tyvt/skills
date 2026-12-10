# Agent Browser CLI（记录）


# Agent Browser CLI
Fast browser automation CLI for AI agents using Chrome or Chromium via CDP with accessibility-tree snapshots and compact `@eN` element refs.

## Access
- Install with `npm i -g agent-browser && agent-browser install`.
- Before running commands, load the core workflow with `agent-browser skills get core`; load specialized skills only when needed.
- For frontend 验证 evidence, capture a full-page screenshot rather than only the viewport.
- `agent-browser skills list` shows all available skills for the installed version.

## Common Tools
- Common tools include `agent_browser_open`, `agent_browser_snapshot`, `agent_browser_click`, `agent_browser_fill`, `agent_browser_eval`, `agent_browser_screenshot`, `agent_browser_tab_new`, `agent_browser_tab_list`, and `agent_browser_close`.
- `agent_browser_read` fetches a URL as agent-readable text, preferring text/markdown.
- `agent_browser_get_text`, `agent_browser_get_url`, and `agent_browser_get_title` inspect the active page.
- `agent_browser_wait_for_selector`, `agent_browser_wait_for_text`, and `agent_browser_wait_for_load` support explicit waits.

## Invocation Notes
- Commands are invoked by passing `tool=<name>` and `arguments=<object>`.
- The installed CLI exposed 33 tools in this session; `browser_navigate` is not a valid tool.
- `agent_browser_open` accepts `headed`, `url`, `webgpu`, and `webmcp`; viewportWidth and viewportHeight are not accepted.
- `agent_browser_click` accepts `human`, `newTab`, and `selector`; `ref` is not a top-level argument in this session.
- Shared arguments include `session`, `namespace`, `restore`, `allowedDomains`, `capture`, `relaunch`, `extraArgs`, and `timeoutMs`.


<!-- MEMORY_FIELDS
{
  "category": "tooling",
  "name": "agent_browser_cli",
  "source_extraction_id": "84e76a93c3a946c89f81463862ec158a",
  "version": 1,
  "memory_type": "entities"
}
-->