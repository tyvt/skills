# 摘要
On 2026-12-10, the Liquibase investigation found that the Real Estate Monitoring V3 dev database d4e4e9b7-06e4-4487-b8bf-4c4270255c61 lacked APPLICANT_USER_ID while APPLICANT_TYPE existed; master.xml and V3.0.0-20261210-001.sql were correct, but DATABASECHANGELOG had no changelog-presale-20261210-001 record, so Liquibase had not recognized or executed it.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...17 | 5. **本跳（hop51）查清 Liquibase 未生效链路（关键进展）**：
18 |    - dev 库连接 `d4e4e9b7-06e4-4487-b8bf-4c4270255c61`（房地产监测V3，dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236）。
19 |    - `dbx_describe_table ZHISHU_PRESALE.T_LEASE_CONTRACT`：`APPLICANT_TYPE` 列在（历史已生效），**`APPLICANT_USER_ID` 列不存在**——确认 DDL 确实未在 dev 库执行。
20 |    - master.xml line 228 `changeSet id="changelog-presale-20261210-001" author="zhishu"` 存在且结构正确；SQL `V3.0.0-20261210-001.sql` line 12 `ALTER TABLE ... ADD APPLICANT_USER_ID VARCHAR(64 CHAR)` 写法正确。
21 |    - `dbx_query SELECT ... FROM ZHISHU_PRESALE.DATABASECHANGELOG WHERE ID LIKE '%2026121%' OR '%2026120%'`：仅 1 行 `changelog-presale-20261209-001 / liguiyong / MARK_RAN / 2026-12-09 15:43`。**新 changeSet `changelog-presale-20261210-001` 在 DATABASECHANGELOG 完全不存在**（既非 EXECUTED 也非 MARK_RAN）——即 Liquibase 根本没识别/执行它，不是守卫误判。
22 |    - 推断（待下一跳验证）：应用重启加载的 master.xml 未含新 changeSet（打包 classpath 旧/未刷新），或应用实际连接的库≠「房地产监测V3」这个 dev 库（Nacos `zhi3-presale....
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...55 | - curl `/mine`：❌ 500，根因 `无效的列名[APPLICANT_USER_ID]`。
56 | - DB 列：❌ dev 库（房地产监测V3）确认无 APPLICANT_USER_ID 列；DATABASECHANGELOG 无新 changeSet 记录。
57 | - 前端验证门：未进入可验证态；未提交/未回写。
58 |
59 | ## 已知坑与禁止重做
60 | - **build 配方**：`export JAVA_HOME='D:/sdk/apps/temurin21-jdk/21.0.13-9.0'` 再 mvn；...


<!-- MEMORY_FIELDS
{
  "event_name": "liquibase_blocker_found",
  "goal": "Record blocker cause",
  "summary": "On 2026-12-10, the Liquibase investigation found that the Real Estate Monitoring V3 dev database d4e4e9b7-06e4-4487-b8bf-4c4270255c61 lacked APPLICANT_USER_ID while APPLICANT_TYPE existed; master.xml and V3.0.0-20261210-001.sql were correct, but DATABASECHANGELOG had no changelog-presale-20261210-001 record, so Liquibase had not recognized or executed it.",
  "ranges": "10-16,29-30",
  "source_extraction_id": "588c09c918ac4b39b242992efde2dded",
  "version": 1,
  "memory_type": "events"
}
-->