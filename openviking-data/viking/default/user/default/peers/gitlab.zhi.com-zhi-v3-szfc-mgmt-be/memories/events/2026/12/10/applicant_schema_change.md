# 摘要
On 2026-12-10, a new Liquibase changeSet changelog-presale-20261210-001 was added in V3.0.0-20261210-001.sql and master.xml to add APPLICANT_USER_ID VARCHAR(64 CHAR) with a comment, guarded by columnExists. The implementation deliberately did not append the column to V3.0.0-20261209-001.sql because that guarded changeSet had already applied and would mark the sqlFile as MARK_RAN.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...17 | 4. **步骤1 补列已落地**：新建 `zhi3-presale/src/main/resources/liquibase/presale/dm/sql/changelog/V3.0.0-20261210-001.sql`（APPLICANT_USER_ID VARCHAR(64 CHAR) + COMMENT）+ `liquibase/master.xml` 新增 changeSet `changelog-presale-20261210-001`（columnExists 守卫 APPLICANT_USER_ID）。
18 |    - **偏离文档说明**：hop48 文档建议追加到 `V3.0.0-20261209-001.sql`，但该 changeSet 守卫 APPLICANT_TYPE 已应用→MARK_RAN→sqlFile 永不执行；...


<!-- MEMORY_FIELDS
{
  "event_name": "applicant_schema_change",
  "goal": "Record schema migration",
  "summary": "On 2026-12-10, a new Liquibase changeSet changelog-presale-20261210-001 was added in V3.0.0-20261210-001.sql and master.xml to add APPLICANT_USER_ID VARCHAR(64 CHAR) with a comment, guarded by columnExists. The implementation deliberately did not append the column to V3.0.0-20261209-001.sql because that guarded changeSet had already applied and would mark the sqlFile as MARK_RAN.",
  "ranges": "9-10",
  "source_extraction_id": "59bb1de78caf4d37acbb85810200745e",
  "version": 1,
  "memory_type": "events"
}
-->