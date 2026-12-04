# agent-browser CLI
agent-browser is the browser-automation CLI used for real-device verification of the shimin H5 portal-login flows in this workspace.

## Invocation Quirks
- The `.cmd` shim fails with exit 126; invoke the `.exe` binary directly instead.
- Do not use `job_kill` on browser sessions: it kills the browser daemon and leaves later CLI calls returning empty output with exit 0.
- Use a single `batch` process or wrap commands in `timeout`, because the shell can hang waiting on the browser process.

## Selector and Eval Rules
- `type` accepts only a selector, not a ref.
- `eval` uses the `script` argument and needs an IIFE when there is no top-level return.
- `snapshot` does not take a `tab` argument.
- `network route` supports delayed or mocked responses, useful for verifying slow ticket exchange and the no-login-flash behavior.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "tool",
  "name": "agent_browser_cli",
  "source_extraction_id": "4937457cf3a74e2491bb2d1416f465ff",
  "version": 1,
  "memory_type": "entities"
}
-->