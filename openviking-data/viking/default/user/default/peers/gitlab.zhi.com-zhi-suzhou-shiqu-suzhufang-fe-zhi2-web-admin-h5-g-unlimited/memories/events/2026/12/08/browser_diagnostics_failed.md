# Summary
On 2026-12-08, agent-browser diagnostics returned inconsistent results: example.com testing and snapshot produced no output, session list exited with 126, reference docs had size 0, and close all reported no active sessions.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
=== test example.com ===
=== snapshot ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: No output at all — session may be in a bad state. Let me check running sessions/daemons and look at the `agent-browser.json` config keys to verify `executablePath` is actually honored.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
=== sessions list ===
=== config keys ref ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: Commands returning empty is suspicious. Let me check whether these are hanging silently and capture exit codes explicitly.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
--- session list ---
EXIT=126
--- skills commands size ---
0
EXIT=0

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: Commands are behaving inconsistently (exit 126 on `session list`, empty ref docs). The hung `open` left stale daemons. Let me clean up daemons and inspect available flags/help for the block.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
=== open help ===
agent-browser open - Launch the browser, optionally navigate

Usage: agent-browser open [url]

On macOS, installed browsers are searched in /Applications, then ~/Applications.

Without a URL, launches the browser but stays on about:blank. This lets
you stage state (network routes, cookies, init scripts) before the first
real navigation — useful for SSR debug, auth setup, and capturing fresh
`react suspense` / `vitals` state without noise from a prior page.

With a URL, launches and navigates. If no protocol is provided, https://
is automatically prepended. WebMCP tools are announced as brief, untrusted
summaries only on discovery or change. Fetch a selected schema with
`agent-browser webmcp list <tool> --frame <frame-id> --json`. Pages without
tools and unchanged catalogs add no context or discovery polling.

The `goto` and `navigate` aliases still require a URL.

Global Options:
  --json               Output as JSON
  --session <name>     Session name: Unicode letters/numbers, hyphens, and underscores only
  --headers <json>     Set HTTP headers (scoped to this origin)
  --headed             Show browser window
  --enable react-devtools   Inject the React DevTools hook before any page JS
  --init-script <path>      Register a page init script (repeatable)

Examples:
  agent-browser open                     # Launch, no nav
  agent-browser open example.com
  agent-browser open https://github.com
  agent-browser open localhost:3000
  agent-browser open api.example.com --headers '{"Authorization": "Bearer token"}'
    # ^ Headers only sent to api.example.com, not other domains

  # Pre-navigation setup in one turn:
  agent-browser batch \
    "open" \
    "network route * --abort --resource-type script" \
    "navigate http://localhost:3000/target"
=== close all ===
No active sessions
EXIT=0

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "browser_diagnostics_failed",
  "goal": "Diagnose browser failures",
  "summary": "On 2026-12-08, agent-browser diagnostics returned inconsistent results: example.com testing and snapshot produced no output, session list exited with 126, reference docs had size 0, and close all reported no active sessions.",
  "ranges": "48-68",
  "source_extraction_id": "ca9e94f3138d46e0862f526507e2a71e",
  "version": 1,
  "memory_type": "events"
}
-->