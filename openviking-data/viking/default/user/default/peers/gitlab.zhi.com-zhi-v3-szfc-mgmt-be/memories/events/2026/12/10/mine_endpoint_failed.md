# 摘要
On 2026-12-10, a POST curl to /leaseContract/c/mine returned HTTP 500 because the APPLICANT_USER_ID column was reported invalid or missing.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...16 | 4. 步骤1–7 源码全落地 + compile/package BUILD SUCCESS 4/4 + presale 重启注册 Nacos 9213 + `/mine` curl 500（根因缺列）——详见 hop50，勿重跑。...
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...55 | - curl `/mine`：❌ 500，根因 `无效的列名[APPLICANT_USER_ID]`。
56 | - DB 列：❌ dev 库（房地产监测V3）确认无 APPLICANT_USER_ID 列；...
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...库错→对正确的库核对列并重跑 Liquibase；或联系 DBA 手工补列（dbx DDL 全 SQL_BLOCKED，勿用 dbx 跑 DDL；无 disql）。
29 | 2. **curl `/mine` 复验**：列生效后重跑 `curl -X POST http://127.0.0.1:9213/leaseContract/c/mine -H 'Content-Type: application/json' -d '{"pageNum":1,"pageSize":10}'`，期望四态实数、list 非空、total>0。...


<!-- MEMORY_FIELDS
{
  "event_name": "mine_endpoint_failed",
  "goal": "Record endpoint failure",
  "summary": "On 2026-12-10, a POST curl to /leaseContract/c/mine returned HTTP 500 because the APPLICANT_USER_ID column was reported invalid or missing.",
  "ranges": "9,29,51",
  "source_extraction_id": "588c09c918ac4b39b242992efde2dded",
  "version": 1,
  "memory_type": "events"
}
-->