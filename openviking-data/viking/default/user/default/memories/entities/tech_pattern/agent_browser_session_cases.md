# Agent Browser Session Cases
Dated agent-browser session and verification cases where CLI attachment, job handling, captcha behavior, or tool guards affected browser work.

## 2026-12-01 Session Attachment
- CLI could hang after output because of CDP keepalive; `timeout` could kill it before output flushed, so commands needed background jobs with early `job_output`.
- In MSYS Bash, `.cmd` wrappers could swallow output while native `.exe` worked, and a daemon kept the shell attached, so open, wait, and snapshot were chained in one shell.
- Killing the browser process tree required reopening the session; a silent exit code 0 with no screenshot meant the tool was unavailable and blocked commit, push, and Zentao writeback.

## Bug7153 Notes
- In bug7153, the process stayed attached after snapshot and needed status checking; `network requests` could be counted; captcha `0/6=?` resolved to 0; cost limits could require static evidence.

## 2026-12-07 Incidents
- `job_kill` killed the browser daemon because the CLI stayed attached; batch commands may have executed, so use `run_in_background` plus early `job_output`, never kill the browser-holding job, and use `doctor` for stale sessions.
- `job bash-43c6bfd3e2ee4aa2 belongs to another session` was not takeoverable and was reopened with a fixed session; `job_kill` on nginx killed attached `nginx.exe`, the site returned 000, and nginx was restarted detached with a port probe.

## 2026-12-08 And 2026-12-09 Runs
- On 2026-12-08, a lightweight worktree-scoped CLI check exited 0 before mocking; timeout-wrapped sessions failed, so login used chained open plus snapshot in one shell and a background job (session v3).
- The captcha gateway returned HTTP 429 insufficient_quota (reset 2026-12-09 11:26:04 UTC+8); the GIF captcha was solved with vision after stripping quotes, "6" produced a verification-code-error dialog, and "1" succeeded.
- On 2026-12-09, token-guard truncated the skill body to its first 2500 characters and instructed following given steps without re-reading; browser commands produced snapshots/evidence but stayed running after 120000ms, moved to background jobs, and cancellation was requested after output/screenshot capture.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "agent_browser_session_cases",
  "source_extraction_id": "4777dec1e87b4400836b48ff1bd01732",
  "version": 1,
  "memory_type": "entities"
}
-->