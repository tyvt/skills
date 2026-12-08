# agent-browser
agent-browser is a command-line browser automation tool that drives Chrome over CDP.

## Usage
- A snapshot returns the page accessibility tree with compact `@eN` refs, and actions are taken on those refs.
- Use `read` for documentation and text pages; a read with a URL fetches over HTTP without launching Chrome.
- When several sessions share one Chrome over `--cdp <port>`, add `--pin-tab` so each session keeps its own tab.
- Detailed flags, edge cases, and specialized workflows live in references and other skills; `Load more when you need it` says which one to load.

## References
- `references/commands.md` covers commands and flags, global options, environment variables, command JSON keys, MCP server profiles, eve integration, network mocking and HAR, accessibility audits, React and Web Vitals, the dashboard, WebMCP commands, and `doctor`.
- `references/proxy-support.md` covers proxies and CA certificates.
- `references/webgpu.md` covers Linux and Windows WebGPU guidance.

## Troubleshooting
- Run `agent-browser doctor` first for unexpected failures such as `Unknown command`, `Failed to connect`, stale daemon, version mismatch after `upgrade`, or missing Chrome; `doctor --fix` runs destructive repairs.
- `page_wedged` means the page stopped responding; if agent-browser launched the browser and the tab times out twice, it is replaced by a blank tab, so navigate again and snapshot.
- With `--cdp`, `--auto-connect`, or policy-gated `tab_new`/`tab_close`, a wedged tab is left alone; close it or switch tabs manually.
- `Target closed: CDP session ... detached` means the tab closed while a command ran, for example after `window.close()`; run `agent-browser tab`, switch to a remaining tab, and snapshot.
- For black WebGPU screenshots, relaunch with `--webgpu`, wait for the first rendered frame, then capture.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "browser_tool",
  "name": "agent_browser",
  "source_extraction_id": "120580729bfa429ab635b2536303b136",
  "version": 1,
  "memory_type": "entities"
}
-->