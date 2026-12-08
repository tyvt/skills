# Agent Browser Workflow
Reusable agent-browser reproduction and frontend-verification tactics for Zentao UI work.

## Reproduction Gates
- For browser-reproducible bugs, load `agent-browser skills get core` first, follow Zentao steps, and use a11y snapshots or `@eN` refs to lock page/component/interface; re-snapshot after navigation or page changes; use `agent-browser screenshot --full <path>` for frontend evidence because default screenshots capture only the viewport.
- Find browser addresses from deployment config first, then project `.env`; do not hardcode ports or key names.
- Save screenshots/recordings to `$env:TEMP/zentao-<id>/`, not project dirs; delete them after use; write reproduction conclusions with five fields: symptom, page, component, interface, evidence path.
- 2026-11-25: login reproduction blocked by arithmetic captcha and login POST not firing; record "login failed" (non-blocking per skill) and continue with code and screenshot evidence.
- 2026-11-26 devel tasks need no browser reproduction; locate via `index.php?m=task&f=view&id=<id>`, query `zt_task` and `zt_action` comments; task table has no `steps` column.

## UI Interaction Techniques
- 2026-11-26: `data-testid="login-submit"` covered by a span can be clicked directly via JS; sidebar collapse/expand uses `.hamburger-svg`.
- Registry `frontend_url` may be stale, so probe ports; screenshot OCR may misread occluded titles, so crop precisely.
- If element DOM geometry has no overlap but visual obstruction remains, inspect parent fixed height and overflow.
- 2026-12-01 bug7153: `/code` captcha and login API reachable; token can be injected into localStorage `user`; full reproduction still lacked a real complexId for areas A/B.
- 2026-12-07: For uni-app captcha inputs, `fill` does not trigger `v-model`; use `type` to enter the captcha answer.

## CLI And Session Pitfalls
- CLI may hang after output because of CDP keepalive and `timeout` may kill before output flush; run in the background and collect via `job_output`. Pipes/timeout cause RC=126 while raw commands work; the CLI is at `D:/nvm/nodejs/agent-browser.cmd`.
- Before the first command, run `agent-browser session id --scope worktree --prefix task` and pass `--session` on every command because the default unnamed session is shared and persistent.
- Killing the browser process tree requires reopening the session; a silent exit code 0 with no screenshot in another session means the tool is unavailable, so the verification gate blocks commit/push/Zentao writeback.
- 2026-12-01: `.cmd` wrappers swallow output in MSYS Bash but native `.exe` works; a daemon keeps the shell attached, so sessions cannot survive across `ops_bash`; chain open+wait+snapshot in one shell. In bug7153 the process stayed attached after snapshot and needed status checking; `network requests` could be counted and captcha `0/6=?` resolved to 0. Cost limits may require static evidence instead of full reproduction.
- 2026-12-07: `job_kill` on an agent-browser command kills the browser daemon because the CLI stays attached in the same process tree; batch commands may already have executed even though the CLI does not exit. Use `run_in_background` plus early `job_output` reads and never kill the browser-holding job; `doctor` then shows no active daemons and cleans stale session files.
- 2026-12-07: A background job error said `job bash-43c6bfd3e2ee4aa2 belongs to another session`; the workflow treated the previous-session job as not takeoverable and reopened with a fixed session.
- 2026-12-07: `job_kill` on an nginx start command also terminated the attached `nginx.exe` and the site returned 000; restart nginx detached so it survives shell cleanup, then verify with a port probe.
- 2026-12-08: agent-browser exposes MCP tool profiles core (33 tools), network (9), state (27), debug (40), tabs (13), react (8), mobile (15), webmcp (4), all (160); switch with `agent-browser mcp --tools <profile>` or comma-combined profiles such as `core,network`.
- 2026-12-08: verify CLI responsiveness with a lightweight worktree-scoped session command before browser mocking because a prior handoff reported hangs; the check exited 0 in this session.
- 2026-12-08: session persistence again failed when commands were wrapped in `timeout`, so login was completed by chaining open+snapshot in one shell and running the sequence as a background job (session v3); the captcha-solving gateway returned HTTP 429 insufficient_quota (reset 2026-12-09 11:26:04 UTC+8), so the base64 GIF captcha was saved and solved with the vision tool after stripping JSON quotes that caused base64 'Incorrect padding'; captcha '6' produced a '验证码错误' dialog while '1' succeeded.

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "agent_browser_workflow",
  "source_extraction_id": "91bcafb41ade42058ed945114771d645",
  "version": 9,
  "memory_type": "entities"
}
-->