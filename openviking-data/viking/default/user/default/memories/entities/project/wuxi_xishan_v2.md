# Wuxi Xishan V2 zhi2-web-admin
Wuxi Xishan V2 zhi2-web-admin is a property-management admin submodule used to fix frontend/backend defects and write results back to Zentao.

## Build and Toolchain
- Backend compile command is `mvn -pl zhi2-autonomy/zhi2-autonomy-server -am compile -DskipTests`; environment has Maven 3.9.16 and Java 8; there is no `mvnw` wrapper; the build gate's `npm run build` maps to that Maven baseline.
- A production change requires a passing baseline first; the 2026-12-03 baseline was rc=0/BUILD SUCCESS at 10:09:32 and recheck was success with exitCode 0; there is no watchdog script, so use `pwsh run_in_background` with a self-written `.task-state` file.
- A modified `DecisionRangeMapper.xml` compiled with rc=0; the hop9 nginx configuration change needed no frontend rebuild because `dist` was already built and served statically.

## Verification Environment and Network
- agent-browser was recovered by clearing stale daemons and doctor became responsive; Chrome-related failures were irrelevant because the configuration uses Edge; `localhost:8193` and example.com were reachable, while `*.zhi.com` gateways were consistently `ERR_BLOCKED_BY_CLIENT` across sessions, routes, and allowlists.
- Local routing plan: the deployment panel's `backend_gateway` changed from the old test gateway to the new development gateway; because the generator parsing failed and would overwrite hand-tuned WAF `X-Forwarded-For ""`, nginx conf and Host headers were edited directly, nginx validated and reloaded, and `x-proxy-url` showed the development gateway proxying to `172.10.6.1:8080`.
- Login through `http://localhost:8193/` succeeded; the captcha was recognized with a vision tool after the solver's MSYS CLI auto-detection failed; the data URI declared GIF was actually JPEG; a JavaScript click was needed because the footer covered the login button.
- Backend requires Nacos at `192.168.1.110:18848`.

## Related Topics
- Zentao 7192 about fuzzy building-number search in vote details is stored separately in `zentao_bug_7192`.
- Zentao 7194 about double encryption of ID card numbers is stored separately in `zentao_bug_7194`.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "wuxi_xishan_v2",
  "source_extraction_id": "dc5d88a2ebaf46af9a178aaadf6bdbae",
  "version": 6,
  "memory_type": "entities"
}
-->