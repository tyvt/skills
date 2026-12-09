# Summary
On 2026-12-09, curl probes against gateway 8080 found that POST /leaseContract/c/mine and POST /leaseContract/c/user/loginByTicket returned HTTP 404 with message 'No static resource', indicating the gateway was not forwarding /leaseContract/c/* routes to the presale service; C-end API integration remained blocked pending route and controller mapping checks.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...dist/build/h5/assets/leaseContract.L4AlWXrv.js
=== curl mine ===
{"code":404,"msg":"404 NOT_FOUND \"No static resource leaseContract/c/mine.\"","data":null}
HTTP=404
=== curl loginByTicket ===
{"code":404,"msg":"404 NOT_FOUND \"No static resource leaseContract/c/user/loginByTicket.\"","data":null}
HTTP=404

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
=== 8080 ===
HTTP=404...

<!-- MEMORY_FIELDS
{
  "event_name": "lease_api_blocked",
  "goal": "Probe lease contract APIs",
  "summary": "On 2026-12-09, curl probes against gateway 8080 found that POST /leaseContract/c/mine and POST /leaseContract/c/user/loginByTicket returned HTTP 404 with message 'No static resource', indicating the gateway was not forwarding /leaseContract/c/* routes to the presale service; C-end API integration remained blocked pending route and controller mapping checks.",
  "ranges": "16-17,118",
  "source_extraction_id": "155970f26de044c0a0a267e9c72652e0",
  "version": 1,
  "memory_type": "events"
}
-->