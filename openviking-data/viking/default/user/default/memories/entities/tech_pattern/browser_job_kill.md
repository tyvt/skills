# Agent Browser Job Kill Risk
When using agent-browser for real-device verification, job_kill can terminate Chrome and corrupt the browser session.

## Root Cause
- Agent-browser background job process trees include Chrome started by the CLI, so job_kill kills the entire tree.
- After each job_kill, pages returned to about:blank, which can be mistaken for session errors, dark blank screens, or lost login state.
- The handoff instruction "do not kill the open background job" refers to this problem.
- job_kill generally terminates a whole background process tree, including daemons it started and left attached, such as adb servers or dev-server watchers.

## Correct Handling
- Do not kill agent-browser jobs; let Chrome stay alive, and when output prints but the handle does not exit, only read the output in the background.
- If `open` is slower than the 25s timeout, it is cut off before taking effect; use a background job and run open, wait, and snapshot in the same shell.
- The login button text is "登 录" with a space, so `wait --text "登录"` does not match.
- The captcha is `.login-code-img` as a data URI; saving it to disk and recognizing it is more reliable than screenshot cropping.
- Stop attached daemons on their own channel first, or start them detached, so later job_kill commands cannot reach them.
- Start daemon-like or long-lived work in `run_in_background` from the beginning.

## Time And Audit Notes
- Bash `TZ` did not take effect (`date` showed UTC while local time was UTC+8); use PowerShell `Get-Date` for current local time.
- Audit status is valid; last checked 2026-11-28T03:14:13+08:00; the verdict says this is valid experience memory, not project code.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "browser_job_kill",
  "source_extraction_id": "4777dec1e87b4400836b48ff1bd01732",
  "version": 3,
  "memory_type": "entities"
}
-->