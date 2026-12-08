# Agent Browser
Agent Browser is a fast browser automation CLI for AI agents.

## Capabilities
- Provides browser control commands for open, read, click, type, fill, press, hover, focus, select, drag, upload, download, scroll, wait, screenshot, PDF, snapshot, and eval.
- Supports navigation, element lookup, mouse actions, cookies, auth profiles, Chrome profiles, network routes, request inspection, HAR recording, proxies, and ignore-HTTPS-errors settings.

## Skills And Setup
- Ships version-matched skills; the core guide is loaded with `agent-browser skills get core` and specialized skills cover Electron, Slack, exploratory testing, Vercel deployments, and cloud browser providers.
- `agent-browser open` launches a browser, optionally navigates to a URL, prepends `https://` when no protocol is provided, and supports staging state before navigation.

## Configuration
- A discovered configuration file is `C:\Users\Administrator\.agent-browser\config.json`.
- Browser engines include chrome, lightpanda, and experimental obscura.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "software_tool",
  "name": "agent_browser",
  "source_extraction_id": "d83c0ece80de4d93a808042d67461f4d",
  "version": 1,
  "memory_type": "entities"
}
-->