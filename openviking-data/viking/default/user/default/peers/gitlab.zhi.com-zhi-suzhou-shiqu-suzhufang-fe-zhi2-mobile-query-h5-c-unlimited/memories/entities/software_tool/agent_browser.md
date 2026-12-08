# Agent Browser CLI
The agent-browser CLI provides browser automation commands, including network interception, mocking, monitoring, and HAR export.

## Core Commands
- `read [url]` fetches agent-readable text, `eval <js>` runs JavaScript, and `network <action>` invokes network interception and monitoring.
- `route <url> [options]` intercepts requests matching a URL pattern; `unroute [url]` removes one route, or all routes when no URL is supplied.
- `pushstate <url>` performs SPA client-side navigation and auto-detects `window.next.router.push`, triggering an RSC fetch on Next.js.

## Mock Options
- `route --abort` aborts matching requests; `--resource-type <csv>` filters matching resource types.
- `route --body <json>` responds with a custom body, and `--allow-origin <origin>` lets a page on that origin read the mocked body cross-origin.
- Examples show `route "**/api/*" --abort` and `route "**/data.json" --body '{"mock": true}'`.

## Monitoring and Export
- `requests [options]` lists captured requests; `request <requestId>` views full request/response detail including body.
- `--clear` clears the request log; `--filter <pattern>` filters by URL pattern; `--type <types>` filters comma-separated resource types such as `xhr`, `fetch`, and `document`.
- `--method <method>` filters by HTTP method such as `GET` or `POST`; `--status <code>` filters statuses such as `200`, `2xx`, or `400-499`.
- `har <start|stop> [path]` records and exports a HAR file; `har start --content <mode>` embeds response bodies as `text` (default), `all`, or `none`; failed export leaves recording and captured requests available for a retry after fixing the destination.

## Global and Environment Options
- `--json` outputs as JSON, and `--session <name>` accepts Unicode letters, numbers, hyphens, and underscores only.
- `--allowed-domains <list>` restricts network domains, with `AGENT_BROWSER_ALLOWED_DOMAINS` as the environment variable.
- The CLI rejects CDP, auto-connect, profiles, restore/state replay, direct-page providers, unsafe startup args, and iOS/Safari.
- `AGENT_BROWSER_NO_VERSION_CHECK` skips the outdated-Chrome CVE check, which fetches `chromereleases.googleblog.com`; `OBSCURA_ALLOW_PRIVATE_NETWORK` allows Obscura to access local/private pages when set before launch.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "software_tool",
  "name": "agent_browser",
  "source_extraction_id": "d62c306d0f2241cd8f3fb163848c6e5c",
  "version": 1,
  "memory_type": "entities"
}
-->