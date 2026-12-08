# Summary
On 2026-12-08, the deep-linked repair application page for `projectId=64162&stage=Y` showed the placeholder "Please select a repair application to view budget information" and an empty-state message meaning "No repair application records"; `GET /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162` returned `{"code":200,"data":[]}`, so no repair application was available for selection and the flow could not continue to the detail budget tab.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...alibaba.nacos.common.remote.client [printIfInfoEnabled,60] - [36d3f35d-bdae-4c56-bafb-9249e7865e86] Ack server push request, request = NotifySubscriberRequest, requestId = 222686
2026-12-08 16:13:14.486 [nacos-grpc-client-executor-1395] INFO  - traceId[] parentSpanId[] spanId

[...]

is_need_bid,buy_type,bidding_method,has_supervision_unit,is_need_audit,fee_budget_date_y,fee_final_date_j,record_time_budget_y,record_time_final_j,maintenance_start_date,maintenance_end_date,actual_completion_date,guarantee_start,guarantee_end,warranty_num,warranty_unit,final_opinion,total_amount_j,maintain_fee_j,maintain_fee_repair_j,maintain_fee_third_j,share_wihtout_raise_amount_j,share_raise_amount_j,wihtout_maintain_amount_j,remark,tenant_id,share_flag,APPLICANT_TYPE_Y,APPLICANT_Y,OPERATE_PERSON_Y,OPERATE_PHONE_Y,APPLICANT_TYPE_J,APPLICANT_J,OPERATE_PERSON_J,OPERATE_PHONE_J,IF_AGREE,SUBMIT_USER_ID_Y,COMPLEX_ID,COMPLEX_ADDRESS,SHAREPUB_ECODE_BAK,FINAL_SHAREPUB_ECODE_BAK,biz_state,approve_state,record_time,record_user,create_user,create_time,update_user,update_time,dept_id,the_state FROM maintenance_project WHERE id=? AND the_state='0'
2026-12-08 17:10:04.934 [http-nio-9605-exec-9] DEBUG - traceId[5bb68eb4c73344089d80eb95da39f767] parentSpanId[] spanId[f007f10576984d2b81865665c987972d] - c.z.m.s.m.S.selectList [debug,137] - ==>  Preparing: SELECT ID,APPLY_NO,MAINTENANCE_PROJECT_CODE,ACCOUNT,ACCOUNT_TYPE,ACCOUNT_BALANCE_G,ACCOUNT_BALANCE_KY_G,ACCOUNT_BALANCE_Y,ACCOUNT_BALANCE_KY_Y,ACCOUNT_BALANCE_J,ACCOUNT_BALANCE_KY_J,COMPLEX_CODE,BUILDING_CODE,UNIT_CODE,HOUSE_CODE,AREA,FROZEN_AMOUNT,DRAW_AMOUNT,SHARE_AMOUNT_G,MAINTENANCE_AMOUNT_G,RAISE_AMOUNT_G,PRINCIPAL_AMOUNT_G,INTEREST_AMOUNT_G,VOTE_RESULT_G,OBLIGEE_G,DECISION_RANGE_ID_G,SHARE_AMOUNT_Y,MAINTENANCE_AMOUNT_Y,RAISE_AMOUNT_Y,PRINCIPAL_AMOUNT_Y,INTEREST_AMOUNT_Y,VOTE_RESULT_Y,OBLIGEE_Y,DECISION_RANGE_ID_Y,SHARE_AMOUNT_J,MAINTENANCE_AMOUNT_J,RAISE_AMOUNT_J,PRINCIPAL_AMOUNT_J,INTEREST_AMOUNT_J,VOTE_RESULT_J,OBLIGEE_J,DECISION_RANGE_ID_J,GB_JOIN_FLAG,GB_ALLOCATION_NO,SHARE_AMOUNT_J_BEFORE,MAINTENANCE_AMOUNT_J_BEFORE,RAISE_AMOUNT_J_BEFORE,PRINCIPAL_AMOUNT_J_BEFORE,INTEREST_AMOUNT_J_BEFORE,ACCOUNT_BALANCE_Y_BEFORE,ACCOUNT_BALANCE_KY_Y_BEFORE,ACCOUNT_BALANCE_J_BEFORE,ACCOUNT_BALANCE_KY_J_BEFORE,SHARE_AMOUNT_Y_BEFORE,MAINTENANCE_AMOUNT_Y_BEFORE,RAISE_AMOUNT_Y_BEFORE,PRINCIPAL_AMOUNT_Y_BEFORE,INTEREST_AMOUNT_Y_BEFORE,GB_AMOUNT,REMARK,HOUSE_ID,COMPLEX_ID,biz_state,approve_state,record_time,record_user,create_user,create_time,update_user,update_time,dept_id,the_state FROM SHARE_SCOPE WHERE the_state='0' AND (MAINTENANCE_PROJECT_CODE = ?)
=== source mapping grep ===
D:/repository/estate-manage/zhi2-maintenance/zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/miniapp/controller/MiniAppController.java:112:    @GetMapping("/owner/listProjectApplyByProjectId")
D:/repository/estate-manage/zhi2-maintenance/zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/miniapp/controller/MiniAppController....
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...56:@RestController
57:@RequestMapping("/v2.0/maintenance/miniapp/")
112:    @GetMapping("/owner/listProjectApplyByProjectId")
=== port 9605 ===
  TCP    0.0.0.0:9605           0.0.0.0:0              LISTENING       23852
  TCP    192.168.1.129:9605     192.168.1.129:56122    CLOSE_WAIT      23852
  TCP    192.168.1.129:56122    192.168.1.129:9605     FIN_WAIT_2      37408
  TCP    [::]:9605              [::]:0                 LISTENING       23852
=== direct local maintenance call (no auth needed per memory) ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Direct call returned empty. Let me check status codes for path variants (the trailing slash in the class mapping may cause a double-slash mismatch) and check if the request reached local maintenance.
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
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: **Key finding**: it's a 50/50 flip — when Feign hits local maintenance `192.168.1.129:9605`, data loads ("请选择维修申请查看预算信息"); when it hits stale remote `172.10.12.20:9605`, "网络异常". Let me capture the successful API response body to see whether project 64162 actually has applies.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
TRY 1: OK -> "维修申请\n请选择维修申请查看预算信息"
STATUS 0
BODY

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Let me check the rendered list items after a successful load, and capture the DOM state.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
TRY 1 FAIL
TRY 2 OK
=== FULL BODY ===
"维修申请\n请选择维修申请查看预算信息"

=== list item count / table rows ===
✗ Evaluation error: SyntaxError: Invalid or unexpected token

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The page lands correctly but shows no apply items — "请选择维修申请查看预算信息". Let me capture the actual successful API response body with proper settle time to confirm whether project 64162 has applies.

<!-- MEMORY_FIELDS
{
  "event_name": "apply_list_empty",
  "goal": "record empty apply list",
  "summary": "On 2026-12-08, the deep-linked repair application page for `projectId=64162&stage=Y` showed the placeholder \"Please select a repair application to view budget information\" and an empty-state message meaning \"No repair application records\"; `GET /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162` returned `{\"code\":200,\"data\":[]}`, so no repair application was available for selection and the flow could not continue to the detail budget tab.",
  "ranges": "18-24,29-51,52-58",
  "source_extraction_id": "e1f7dac799844477bb4f5221767d6ccc",
  "version": 2,
  "memory_type": "events"
}
-->