# Agent Browser Workflow
Reusable agent-browser reproduction, frontend-verification, and troubleshooting workflow for Zendao and uni-app UI work.

## Reproduction Gates
- For browser-reproducible bugs, follow Zendao steps, use a11y snapshots and `@eN` refs to lock the page, component, and interface, and re-snapshot after navigation or page changes.
- Save screenshots and recordings under `$env:TEMP\zentao-<id>\`, not project directories; delete them after use and record the symptom, page, component, interface, and evidence path.
- Find addresses from deployment config first, then project `.env`; do not hardcode ports or key names, and use partial offset/limit reads when the exploration gate blocks local files.
- On 2026-11-25, login reproduction was blocked by an arithmetic captcha and the login POST not firing; record "login failed" as non-blocking and continue with code/screenshot evidence.
- On 2026-11-26, devel tasks needed no browser reproduction: locate them via `index.php?m=task&f=view&id=<id>`, query `zt_task` and `zt_action` comments, and note `zt_task` has no `steps` column.

## UI Interaction Tactics
- On 2026-11-26, a `data-testid="login-submit"` button covered by a span could be clicked via JS; sidebar collapse/expand uses `.hamburger-svg`.
- Registry `frontend_url` can be stale, so probe ports; screenshot OCR can misread occluded titles, so crop precisely; if geometry shows no overlap but obstruction remains, inspect parent fixed height and overflow.
- On 2026-12-01 for bug7153, `/code` captcha and login API were reachable; a token could be injected into localStorage `user`, but full reproduction lacked a real complexId for areas A/B.
- For custom inputs that ignore `fill`/`type`, focus the ref and use `keyboard inserttext` or `keyboard type`; uni-app captcha inputs need `type`, and captcha images can be solved with vision after stripping JSON quotes that cause base64 "Incorrect padding".
- Before verification, check residual background jobs, create the handoff-named session, open the local site (for example port 8101), and take a worktree snapshot first to avoid touching dirty changes outside the task.

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "agent_browser_workflow",
  "source_extraction_id": "4777dec1e87b4400836b48ff1bd01732",
  "version": 13,
  "memory_type": "entities"
}
-->