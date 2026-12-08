# agent-browser
A browser automation CLI used from D:\repository\fund to capture screenshots, execute JavaScript, and inspect local HTML pages.

## Screenshot Basics
- `agent-browser screenshot [selector] [path]` captures the current page; without a path, screenshots are saved to a temporary directory with a generated filename.
- Headless Chromium screenshots hide native scrollbars for consistent output; pass `--hide-scrollbars false` when launching to keep native scrollbars visible.

## Screenshot Options
- `--full/-f` captures the full page; `--screenshot-dir <path>` sets the default output directory and can be set with `AGENT_BROWSER_SCREENSHOT_DIR`.
- `--if-changed` skips unchanged images; `--threshold <0-1>` sets the maximum changed-pixel ratio treated as unchanged, implies `--if-changed`, and defaults to `0`.
- `--annotate` overlays numbered labels on interactive elements; each `[N]` corresponds to ref `@eN` from snapshot, with a legend included in `--json`; supported on Chromium and Lightpanda.
- `--screenshot-quality <0-100>` sets JPEG quality and can be set with `AGENT_BROWSER_SCREENSHOT_QUALITY`; `--screenshot-format <fmt>` accepts png default or jpeg and can be set with `AGENT_BROWSER_SCREENSHOT_FORMAT`.

## Eval
- `agent-browser eval [options] <script>` executes JavaScript in the browser context and returns the result.
- For top-level Chrome results that JSON cannot represent, plain output prints the JavaScript token and JSON output includes `"unserializable"`.
- `-b/--base64` decodes a script from base64; `--stdin` reads a script from stdin for heredocs or multiline scripts.
- Examples include `agent-browser eval "document.title"`, `agent-browser eval "window.location.href"`, `agent-browser eval "document.querySelectorAll('a').length"`, and `agent-browser eval -b "ZG9jdW1lbnQudGl0bGU="`.

## Global Options
- `--json` outputs JSON; `--session <name>` sets a session name, allowing Unicode letters/numbers, hyphens, and underscores only.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "browser_automation",
  "name": "agent_browser",
  "source_extraction_id": "5bc73943486748a7b72207e8323ced92",
  "version": 1,
  "memory_type": "entities"
}
-->