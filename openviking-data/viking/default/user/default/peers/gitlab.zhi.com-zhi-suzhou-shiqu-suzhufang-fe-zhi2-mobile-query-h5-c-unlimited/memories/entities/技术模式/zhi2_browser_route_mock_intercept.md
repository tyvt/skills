
# 苏州防汛 C 端浏览器路由 Mock 拦截
2026-11-14 与 2026-12-07 调试中，苏州防汛 C 端 H5 (zhi2-mobile-query-h5-c-unlimited) 的 API 被浏览器 route 拦截, 未发出真实后端请求; 可像 e2e 一样用 mock API 绕过登录。

## 观察到的行为
- （要点）A temporary login flow was started and the page waited for home data to appear.
- （要点）Captcha, login, home, and image requests were all intercepted by browser routes.
- （要点）No real backend requests or responses were present; a 2026-11-14 recheck found all 11 requests intercepted by browser fixtures with no runtime errors.
- （要点）On 2026-12-07, the agent-browser network route mock capability was explored: `route <url> --body <json>` responds with a custom body and `--allow-origin <origin>` lets a page read the mocked body cross-origin.
- （要点）On 2026-12-07, `setup-browser.sh` was created to set up routes and navigate; the browser launched at http://localhost:8150/#/ with login and routes marked done, and navigation to `#/pages/monthly-report/stats` was attempted but the command timed out after 120000ms and moved to background job bash-5349bfa3e9d64571.

## 影响
- （要点）Intercepted requests cannot verify API liveness, gateway connectivity, or login/authentication.
- （要点）The login flow stalled at waiting for home data and could not advance to real data display.

## Mock 登录阻塞与修复（2026-11-14）
- （要点）Blocker 1: the agreement-area click center landed on the agreement link; fixed by clicking the checkbox icon instead.
- （要点）Blocker 2: the captcha interception response shape was not accepted by the app; fixed by using the app-accepted `code: 200`.
- （要点）After both fixes, local fake login and home screenshot were rerun.

## 工具与后续
- （要点）agent-browser network also supports `requests` filtering (`--filter`, `--type`, `--method`, `--status`), `request <requestId>` detail view, and `har start|stop` recording/export.
- （要点）Confirm whether mock/route-interception mode is active; disable interception and retest through the real gateway.
- （要点）Retesting needs the real gateway address and a real login state (captcha + SMS three-factor verification).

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
