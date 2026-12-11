# 记录：Agent Browser Tool API
Correct invocation details for the agent-browser CLI in this harness.

## Tool Names
- Use `浏览器自动化_open` to launch the browser; the bare name `open` is not a valid tool and returns "Unknown tool: open".
- The CLI exposes about 33 tools, including `浏览器自动化_snapshot`, `浏览器自动化_click`, `浏览器自动化_fill`, `浏览器自动化_screenshot`, `浏览器自动化_eval`, and tab helpers.

## Arguments
- `浏览器自动化_open` accepts `headed`, `url`, `webgpu`, and `webmcp`, plus shared arguments such as `session`, `namespace`, `timeoutMs`, and `allowedDomains`.
- `viewportHeight` and `viewportWidth` are not accepted by `浏览器自动化_open` and cause an "Unknown argument" error.

## Verification
- Load `agent-browser skills get core` before running commands; the installed skill file is only a discovery stub.
- Frontend 验证 screenshots should use `agent-browser screenshot --full` to capture content below the fold.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "浏览器自动化_tool_api",
  "source_extraction_id": "d037682bd89a4492b51bc7e5b831172d",
  "version": 1,
  "memory_type": "entities"
}
-->