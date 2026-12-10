
# zhi.com 网关浏览器访问
agent-browser 访问 *.zhi.com 网关失败 with ERR_BLOCKED_BY_CLIENT or silent timeout despite curl HTTP 200; 可行方案为本地路由代理。

## 环境
- （要点）Gateway DNS resolves to 192.168.1.30 and curl returns HTTP 200 instantly; no hosts entry and no Windows URLBlocklist policy.
- （要点）agent-browser config uses Edge (msedge.exe); Chrome-binary doctor failures are irrelevant because executablePath takes precedence; timeout is unavailable (RC=126), so use timeoutMs.
- （要点）HTTP returns 307 to HTTPS, but HTTPS is blocked locally (curl -k HTTP=000 after 21s), so the gateway forces HTTPS to an unreachable endpoint rather than an extension or daemon issue.
- （要点）localhost:8193 and example.com work; only the specific zhi.com gateway is blocked across sessions, routes, and allowlist attempts.

## 失败尝试
- （要点）Fresh session and fresh profile, HTTPS with explicit --allowed-domains, IP plus Host header, and network unroute before open all remained blocked.
- （要点）Clearing routes and retrying did not help; the block persisted even with a dedicated session.
- （要点）An older conclusion blaming a stuck daemon plus Edge-side blocking was superseded after the daemon was fixed and the block persisted.
- （要点）Stale sessions and stuck daemons required killing agent-browser processes and restarting cleanly; a background job holding daemon stdout should not be killed while it owns the daemon.

## 可行绕行
- （要点）Deploy-panel registry backend_gateway was repointed from the old test gateway to the new dev gateway; nginx conf and Host header were edited directly because the generator had a parse error and would overwrite WAF X-Forwarded-For, and nginx was validated and reloaded.
- （要点）The browser never contacts the blocked domain through this route; http://localhost:8193/ reached the login page, logged in successfully, and x-proxy-url confirmed the dev gateway proxied to backend 172.10.6.1:8080.
- （要点）Shell redirection caused an open data: failure and MSYS broke inline JS; use stdin or temp eval scripts instead of treating these as browser failures.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "browser_automation",
  "name": "gateway_access_workaround",
  "source_extraction_id": "7d7a3e5f81b54918928df01e6ed8c9a6",
  "version": 1,
  "memory_type": "entities"
}
-->