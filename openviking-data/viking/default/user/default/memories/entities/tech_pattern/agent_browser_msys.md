# Agent Browser MSYS Notes
Windows MSYS/Bash introduces command, output, and browser-state pitfalls when running agent-browser for real-device verification.

## Commands And Output
- Piping agent-browser output through `head -c` can trigger SIGPIPE and disturb or terminate the browser process; redirect output to a file and read the file instead.
- The MSYS `timeout` command is not executable here (exit code 126); do not wrap agent-browser commands with it.
- `JSON.stringify` expressions inside eval are prone to MSYS quoting syntax errors; reading the captcha from a screenshot is more reliable.

## Blocking And Recovery
- `ERR_BLOCKED_BY_CLIENT` on dev domains usually means a browser extension or whitelist block; curl is not affected by that browser block.
- When the browser daemon is in a bad state, the CLI can still generate a session id while operations silently return empty output; switch to a new session or carefully close and clean up.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "agent_browser_msys",
  "source_extraction_id": "4777dec1e87b4400836b48ff1bd01732",
  "version": 2,
  "memory_type": "entities"
}
-->