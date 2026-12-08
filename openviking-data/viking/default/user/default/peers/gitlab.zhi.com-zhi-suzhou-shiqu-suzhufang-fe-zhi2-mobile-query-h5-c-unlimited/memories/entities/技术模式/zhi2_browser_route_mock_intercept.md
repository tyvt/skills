# Suzhou Flood-Control C-End Browser Route Mock Interception
In 2026-11-14 and 2026-12-07 debugging sessions, Suzhou Flood-Control C-End H5 (zhi2-mobile-query-h5-c-unlimited) had its API requests intercepted by browser routes, so no real backend requests were sent; login can be bypassed with mocked APIs like the e2e tests.

## Observed Behavior
- A temporary login flow was started and the page waited for home data to appear.
- Captcha, login, home, and image requests were all intercepted by browser routes.
- No real backend requests or responses were present; a 2026-11-14 recheck found all 11 requests intercepted by browser fixtures with no runtime errors.
- On 2026-12-07, the agent-browser network route mock capability was explored: `route <url> --body <json>` responds with a custom body and `--allow-origin <origin>` lets a page read the mocked body cross-origin.
- On 2026-12-07, `setup-browser.sh` was created to set up routes and navigate; the browser launched at http://localhost:8150/#/ with login and routes marked done, and navigation to `#/pages/monthly-report/stats` was attempted but the command timed out after 120000ms and moved to background job bash-5349bfa3e9d64571.

## Impact
- Intercepted requests cannot verify API liveness, gateway connectivity, or login/authentication.
- The login flow stalled at waiting for home data and could not advance to real data display.

## Mock Login Blockers And Fixes (2026-11-14)
- Blocker 1: the agreement-area click center landed on the agreement link; fixed by clicking the checkbox icon instead.
- Blocker 2: the captcha interception response shape was not accepted by the app; fixed by using the app-accepted `code: 200`.
- After both fixes, local fake login and home screenshot were rerun.

## Tooling And Follow-Up
- agent-browser network also supports `requests` filtering (`--filter`, `--type`, `--method`, `--status`), `request <requestId>` detail view, and `har start|stop` recording/export.
- Confirm whether mock/route-interception mode is active; disable interception and retest through the real gateway.
- Retesting needs the real gateway address and a real login state (captcha + SMS three-factor verification).

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi2_browser_route_mock_intercept",
  "source_extraction_id": "7bd844f7a15e4c788b8ed4b160992b13",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 4,
  "memory_type": "entities"
}
-->