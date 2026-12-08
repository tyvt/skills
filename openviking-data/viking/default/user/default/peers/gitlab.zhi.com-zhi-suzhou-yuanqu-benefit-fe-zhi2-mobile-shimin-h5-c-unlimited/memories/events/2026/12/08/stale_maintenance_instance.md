# Summary
On 2026-12-08, Nacos namespace `suzhou-yuanqu-benefit` listed `zhi2-autonomy` as `192.168.1.129:9606` and `zhi2-maintenance` as both `172.10.12.20:9605` and `192.168.1.129:9605`; source showed `MiniAppController.java:112` defines `/owner/listProjectApplyByProjectId` under `/v2.0/maintenance/miniapp/`. The stale remote instance `172.10.12.20:9605` lacked that endpoint, so Feign load balancing produced intermittent 404 system exceptions and network-error page states, while some calls returned HTTP 400 with code 500 and `data:null`; the local instance served the endpoint successfully.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...java:112:    @GetMapping("/owner/listProjectApplyByProjectId")
D:/repository/estate-manage/zhi2-maintenance/zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/miniapp/controller/MiniAppController.java:113:    public JsonResult<List<OwnerProjectApplyVo>> listProjectApplyByProjectId(@RequestParam("projectId") Long projectId) {

[exit code: 0]

(Omitted 2222 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-2d8acfc94022\e27c8ce6286e-ops_bash.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Local maintenance runs on 9605 and the endpoint exists in source (`MiniAppController.java:112`). Let me verify the class-level mapping and test the endpoint directly on local maintenance to isolate whether Feign hit a stale instance.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== MiniAppController class mapping ===
56:@RestController
57:@RequestMapping("/v2.0/maintenance/miniapp/")
112:    @GetMapping("/owner/listProjectApplyByProjectId")
=== port 9605 ===
  TCP    0.0.0.0:9605           0.0.0.0:0              LISTENING       23852
  TCP    192.168.1.129:9605     192.168.1.129:56122    CLOSE_WAIT      23852...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== path variants with status ===
[000] /v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId?projectId=64162 ->
[000] /v2.0/maintenance/miniapp//owner/listProjectApplyByProjectId?projectId=64162 ->
[000] /v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId?projectId=64162&x=1 ->
=== maintenance debug log 17:10:32 context ===
=== maintenance application.log 404 ===
[stderr]
head: cannot open '/tmp/mout' for reading: No such file or directory
head: cannot open '/tmp/mout' for reading: No such file or directory
head: cannot open '/tmp/mout' for reading: No such file or directory

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The 404 is from a Spring Boot error page but local maintenance's debug log shows no hit at 17:10:32 — suggesting Feign routed to a **remote stale maintenance instance** without this endpoint. Local maintenance (9605) has the endpoint in source. Let me test direct connectivity properly (curl returned 000 — likely proxy/MSYS issue) and check Nacos.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== direct call, no proxy ===
HTTP=000
BODY:

=== unregister/instance list via autonomy actuator? ===
15:    nacos:
16:      username: nacos
17:      password: {{ov_privacy:default:viking://~/privacy/credential/nacos-taicang-dev#/values/password}}
20:        server-addr: nacos.${spring.profiles.active}.zhi.com
25:        server-addr: nacos.${spring.profiles.active}.zhi.com
32:          - data-id: application.${spring.cloud.nacos.config.file-extension}
33:          - data-id: shared-druid.${spring.cloud.nacos.config.file-extension}
34:          - data-id: shared-redis.${spring.cloud.nacos.config.file-extension}
35:          - data-id: shared-seata.${spring.cloud.nacos.config.file-extension}

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Found Nacos creds in `bootstrap.yml`. Let me query the actual instance lists for autonomy and maintenance.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
TOKEN_LEN=108
=== zhi2-autonomy (namespace suzhou-yuanqu-benefit) ===
192.168.1.129:9606 healthy=True enabled=True weight=1.0
=== zhi2-maintenance (namespace suzhou-yuanqu-benefit) ===
172.10.12.20:9605 healthy=True enabled=True weight=1.0
192.168.1.129:9605 healthy=True enabled=True weight=1.0

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: **Root cause confirmed** — different from the handoff's assumption:
- Autonomy: only `192.168.1.129:9606` (local, good).
- Maintenance: **two** instances — `172.10.12.20:9605` (remote stale, lacks the endpoint → 404) AND `192.168.1.129:9605` (local, has endpoint). Feign load-balanced to the stale remote one → 404 → wrapped as "系统异常".

Let me retry the page load a few times — with two equal-weight instances, Feign should sometimes hit the good local one and show data.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
TRY 1: "维修申请\n请选择维修申请查看预算信息"
TRY 2: "维修申请\n请选择维修申请查看预算信息\n网络异常，请点击重试"
TRY 3: "维修申请\n请选择维修申请查看预算信息"
TRY 4: "维修申请\n请选择维修申请查看预算信息\n网络异常，请点击重试"
TRY 5: "维修申请\n请选择维修申请查看预算信息"
TRY 6: "维修申请\n请选择维修申请查看预算信息\n网络异常，请点击重试"

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
--- 1 STATUS 400 len 38
{"code":500,"msg":"�������쳣","data":null}
--- 2 STATUS 200 len 35
{"code":200,"msg":"�����ɹ�","data":[]}
--- 3 STATUS 400 len 38
{"code":500,"msg":"�������쳣","data":null}
--- 4 STATUS 200 len 35
{"code":200,"msg":"�����ɹ�","data":[]}
--- 5 STATUS 200 len 35
{"code":200,"msg":"�����ɹ�","data":[]}
--- 6 STATUS 200 len 35
{"code":200,"msg":"�����ɹ�","data":[]}
TOTAL listProjectApply calls: 6

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "stale_maintenance_instance",
  "goal": "diagnose intermittent maintenance errors",
  "summary": "On 2026-12-08, Nacos namespace `suzhou-yuanqu-benefit` listed `zhi2-autonomy` as `192.168.1.129:9606` and `zhi2-maintenance` as both `172.10.12.20:9605` and `192.168.1.129:9605`; source showed `MiniAppController.java:112` defines `/owner/listProjectApplyByProjectId` under `/v2.0/maintenance/miniapp/`. The stale remote instance `172.10.12.20:9605` lacked that endpoint, so Feign load balancing produced intermittent 404 system exceptions and network-error page states, while some calls returned HTTP 400 with code 500 and `data:null`; the local instance served the endpoint successfully.",
  "ranges": "24-30,33-52,59-62",
  "source_extraction_id": "e1f7dac799844477bb4f5221767d6ccc",
  "version": 1,
  "memory_type": "events"
}
-->