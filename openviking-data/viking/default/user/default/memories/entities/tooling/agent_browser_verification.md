# 记录：Agent Browser Verification
Browser automation CLI used for frontend 验证 evidence in DSH harness sessions, driving Chrome over CDP with accessibility-tree snapshots and compact `@eN` element refs.

## Sessions
- Get a dedicated session with `agent-browser session id --scope worktree --prefix task`, then pass `--session <name>` on every command.
- The default unnamed session is shared across agents and conversations and can take over another agent's page or a page the human left open.

## Verification Workflow
- Core loop: `open <url>`, `snapshot -i`, act on refs (`click @e3`, `fill`, `type`, `select`), then re-snapshot after each page change.
- Prefer snapshots over screenshots; take a screenshot only when asked or for content the DOM cannot represent, such as canvas.
- Screenshots default to the viewport; for CLI frontend 验证 evidence, always capture the full page with `agent-browser screenshot --full <path>`.
- For the `浏览器自动化_screenshot` tool, use `fullPage` for full-page capture; the `full` argument is rejected as unknown.
- Skill content comes from the CLI itself through `agent-browser skills get core`, so load it at runtime rather than relying on the discovery stub.

## Tool Arguments
- 于 2026-12-11, the `浏览器自动化_screenshot` tool rejected `full` as unknown; accepted screenshot arguments are annotate, format, fullPage, ifChanged, path, quality, screenshotDir, selector, and threshold.
- Shared arguments accepted by every tool are session, namespace, restore, restoreSave, restoreCheckUrl, restoreCheckText, restoreCheckFn, allowedDomains, capture, caCert, useSystemCa, clearCaCert, idleTimeout, relaunch, extraArgs, and timeoutMs.


<!-- MEMORY_FIELDS
{
  "category": "tooling",
  "name": "浏览器自动化_验证",
  "source_extraction_id": "d2134f559c664de69c961b2eb9b4413a",
  "version": 2,
  "memory_type": "entities"
}
-->