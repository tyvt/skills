# agent-browser
agent-browser is the local browser automation CLI used to open pages, capture snapshots, and save frontend screenshots during H5 verification.

## Invocation Details
- It is installed as `D:/nvm/nodejs/agent-browser.cmd`, reported version 0.43.0, and used `C:\Users\ADMINI~1\AppData\Local\Temp` as TEMP in the 2026-12-08 session.
- Wrapping the `.cmd` with GNU `timeout` caused RC=126; several empty RC=0 outputs were shell/redirect artifacts rather than valid browser results.
- Killed browser jobs could leave sessions unstable; launching a fresh session reported `[agent-browser] launched browser`.

## URLs and Outputs
- An ampersand in URLs broke the `.cmd` and produced errors such as `stage` not being recognized and `OPEN_RC=1`; using a single query parameter worked.
- A quoted URL navigation produced `net::ERR_NAME_NOT_RESOLVED`, while `http://localhost:8201/#/` and `http://localhost:8201/#/pages_sinking_fund/apply-list?projectId=1` opened successfully in later steps.
- A screenshot saved to `C:/Users/ADMINI~1/AppData/Local/Temp/zt1497-applylist-20261208-115939.png` was confirmed as a valid PNG of 1256x988 pixels and 48292 bytes.

## Authentication
- Import auth by launching Chrome with `--remote-debugging-port=9222` and saving its cookies + localStorage via `agent-browser --auto-connect state save ./my-auth.json`; reuse with `--state ./my-auth.json` at launch or `agent-browser state load ./my-auth.json`, which works for complex OAuth/SSO/2FA when Chrome already has valid session cookies.
- Combine imported auth with `--session <id> --restore` (id from `agent-browser session id --scope worktree --prefix <name>`) to auto-persist it across restarts; `--restore` with a stable `--session` auto-saves/restores cookies + localStorage.
- `--profile <dir>` points to a Chrome user data directory, persisting cookies, IndexedDB, service workers and cache across restarts; use different paths per project/test user or set `AGENT_BROWSER_PROFILE`.
- Saved localStorage/sessionStorage are written through Chrome DevTools and only while the page is on the saved origin; skipped origins appear under `skippedOrigins` (state load) or `restoreSkippedOrigins` (--state/--restore at launch).
- Security: `--remote-debugging-port` exposes full browser control on localhost (trusted machines only); state files contain session tokens in plaintext, so add to `.gitignore`, delete when done, and set `AGENT_BROWSER_ENCRYPTION_KEY` for encryption at rest.

<!-- MEMORY_FIELDS
{
  "category": "tool",
  "name": "agent_browser",
  "source_extraction_id": "6c0d3f072947465ba2cd8090aeead91b",
  "version": 2,
  "memory_type": "entities"
}
-->