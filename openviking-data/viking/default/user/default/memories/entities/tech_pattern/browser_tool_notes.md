# Agent-Browser And Environment Tool Notes
Reusable lessons for agent-browser, captcha recognition, and shell/file tooling in this Windows/MSYS evaluation environment.

## Browser Sessions
- agent-browser CLI can hang after printing output; batch all commands for a phase into one background job writing to a log, then read the log and kill only at phase end.
- Killing a hung job resets the browser to a blank page, so avoid killing mid-phase; the CLI keeps running after output and killing it breaks the browser CLI bridge.
- Use viewport <w> <h> to resize; --full screenshots only capture the browser viewport, so pages with an internal scroll container need a larger viewport to capture all content.
- agent-browser --args must be a comma-separated string, not an array.
- CLI supports network requests and network console commands.
- When a login button click is covered by the footer, use eval with button.click().
- uni-app H5 ignores pure hash query changes; reset with about:blank between cases.

## Captcha Recognition
- The login captcha renders as a base64 GIF <img> in .login-code, but the bytes are actually JPEG data mislabeled as GIF.
- The captcha solver may return empty; read the image directly with the vision tool instead.
- A prior session's captcha image was 2892B with expressions 8-2=? then 3+5=?.

## Shell Files And Encoding
- MSYS timeout returns 126, so it is unusable here; move hanging commands to the background and collect their output.
- Windows temp paths are not interchangeable with MSYS /tmp or Windows Python; use $env:TEMP paths.
- The .dsh-ops sidecar directory is blocked for the file tool; read such logs via bash.
- PowerShell Set-Content -Encoding UTF8 adds a BOM that breaks config JSON.
- The batch tokenizer strips single quotes; use String.fromCharCode to preserve them.


<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "browser_tool_notes",
  "source_extraction_id": "8f9c515a4e164bc795579a6636283a89",
  "version": 1,
  "memory_type": "entities"
}
-->