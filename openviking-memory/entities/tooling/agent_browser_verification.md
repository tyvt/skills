# 摘要
# Agent Browser Verification
Browser automation CLI used for frontend verification evidence in DSH harness sessions, driving Chrome over CDP with accessibility-tree snapshots and compact `@eN` element refs.

## Sessions
- Get a dedicated session with `agent-browser session id --scope worktree --prefix task`, then pass `--session <name>` on every command.
- The default unnamed session is shared across agents and conversations and can take over another agent's page or a page the human left open.

## Verification workflow
- Core loop: `open <url>`, `snapshot -i`, act on refs (`click @e3`, `fill`, `type`, `select`), then re-snapshot after each page change.
- Prefer snapshots over screenshots; take a screenshot only when asked or for content the DOM cannot represent, such as canvas.
- Screenshots default to the viewport; for frontend verification evidence always capture the full page with `agent-browser screenshot --full <path>`.
- Skill content comes from the CLI itself through `agent-browser skills get core`, so load it at runtime rather than relying on the discovery stub.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "tooling",
  "name": "agent_browser_verification",
  "source_extraction_id": "29e4257b41f842d5be6941754d17ec0c",
  "version": 1,
  "memory_type": "entities"
}
-->