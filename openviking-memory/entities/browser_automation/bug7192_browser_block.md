# Browser Gateway ERR_BLOCKED_BY_CLIENT Diagnosis（记录）


# Browser Gateway ERR_BLOCKED_BY_CLIENT Diagnosis
Gateway `*.zhi.com` domains fail in agent-browser with ERR_BLOCKED_BY_CLIENT or silent timeout even though curl returns HTTP 200; the local-route proxy was adopted as the working form.

## Environment Facts
- Gateway DNS resolves to 192.168.1.30 and curl returns HTTP 200 instantly; no hosts entry and no Windows URLBlocklist policy.
- agent-browser config uses Edge (`msedge.exe`); doctor's Chrome-binary failures are irrelevant to this config; the CLI launch test ignores `executablePath`; Chrome processes/binaries now exist, and `timeout` is unavailable (RC=126), so use `timeoutMs`.
- Stale session `bug7192-1c38ac477320` stayed alive and two stuck open jobs were killed in hop6; later a stuck daemon (pid 14212) with empty doctor output required killing agent-browser processes/session and restarting the daemon cleanly.
- In hop9 no daemon process remained except `msedgewebview2`; doctor became responsive after stale-daemon cleanup, `get url` returned `about:blank`, and only two Chrome-specific doctor checks failed; earlier failures came from the daemon-stuck state.
- A background job can stay running because the agent-browser daemon inherited stdout; do not kill that job while it holds the daemon.

## Diagnosis Findings
- Edge launched example.com successfully; `open` remaining attached to the daemon is normal, and Playwright Chromium also launched, but the daemon relaunched with Edge because config `executablePath` takes precedence.
- ERR_BLOCKED_BY_CLIENT persisted with Edge after clean daemon restarts, so the block is not just the daemon; Windows proxy/PAC is disabled.
- HTTP returns 307 to HTTPS; the HTTPS request is blocked/unreachable locally (`curl -k` HTTP=000 after 21s), supporting the direction that the gateway forces HTTPS to an unreachable endpoint rather than an extension or daemon issue.
- Dedicated sessions and the standard advice to pass `--session` on every command did not fix it; `localhost:8193` and example.com worked, while only the specific `*.zhi.com` gateway was blocked across sessions, routes, and allowlist attempts.
- Shell redirection caused an `open data:` failure and MSYS broke inline JS; use stdin/temp eval scripts instead of treating these as browser failures.

## Failed Attempts (Do Not Redo)
- Fresh session and fresh profile (two paths), HTTPS with explicit `--allowed-domains`, IP plus Host header, and network unroute before open all remained blocked.
- Clearing routes and retrying did not help; the domain block persisted even with a dedicated session.
- The older conclusion "stuck daemon plus Edge-side blocking" was superseded after the daemon was fixed and the block persisted.

## Current Workaround And Pending Work
- Local route is the new working form: deploy-panel registry `backend_gateway` was repointed from the old test gateway to the new dev gateway, nginx conf/Host header were edited directly because the generator had a parse error and would overwrite WAF `X-Forwarded-For ""`, and nginx was validated and reloaded.
- The browser never contacts the blocked domain through this route; `http://localhost:8193/` reached the login page, logged in successfully, and `x-proxy-url` confirmed the dev gateway proxied to backend `172.10.6.1:8080`.
- Earlier handoff docs were hop7 `D:/plan/无锡锡山V2/HANDOFF-CHAIN-bug7192-表决详情楼幢号模糊搜索-hop7-20261203-1023.md` and hop8 `D:/plan/无锡锡山V2/HANDOFF-CHAIN-bug7192-表决详情楼幢号模糊搜索-hop8-20261203-1029.md`; hop8 schedule was `schedule-d693e27c-deb9-4ff4-8acb-cbdf8dbfb5cb`, DTSTART 2026-12-03 10:30:12 +08:00, created only at delivery, status needed 验证 after 10:30:12, background open attached daemon cleaned with job_kill, and a todo list was required before landing handoff.
- Hop9 then handed off to hop10 with doc `D:/plan/无锡锡山V2/HANDOFF-CHAIN-bug7192-表决详情楼幢号模糊搜索-hop10-20261203-1048.md` and schedule `schedule-2c329b83-c0ee-4f0c-8414-1cd39ed62a24` for 2026-12-03 10:49:05 +08:00, `new_once`.
- Next hop should verify the fixed backend path (run local fixed backend or deploy gateway), search `10` to show `10幢` with API/SQL evidence, close stale dialogs in the UI, capture screenshots and get user confirmation, then 提交/push, write back ZenTao 7192 with images and panel, and clean artifacts; plan approval and compile rc=0 are already done. Earlier direct-route ideas such as checking panel frontend_url/port, intercepting the 307 Location, and confirming 443 reachability are diagnosis options only.


<!-- MEMORY_FIELDS
{
  "category": "browser_automation",
  "name": "bug7192_browser_block",
  "source_extraction_id": "49a25ce9de2d4a2d9624fee7b4f38a55",
  "version": 3,
  "memory_type": "entities"
}
-->