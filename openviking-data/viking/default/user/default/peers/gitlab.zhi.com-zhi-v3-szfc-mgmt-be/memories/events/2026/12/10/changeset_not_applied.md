# 摘要
On 2026-12-10, investigation of zhi3-presale's dev database (Dameng connection 房地产监测V3, schema ZHISHU_PRESALE) found Liquibase changeSet changelog-presale-20261210-001 absent from DATABASECHANGELOG, so T_LEASE_CONTRACT lacked the APPLICANT_USER_ID column while APPLICANT_TYPE was present. changelog-presale-20261209-001 had run as MARK_RAN by liguiyong on 2026-12-09 15:43:34 from liquibase/master.xml, showing the Liquibase mechanism worked but the new changeSet was not recognized, likely because the running jar's master.xml lacked it or the app connected to a different database.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...| BDC_VERIFY_TIME | TIMESTAMP | YES |  | 提交备案时三方产权核验时间 |
| APPLICANT_TYPE | VARCHAR(128 BYTE) | YES |  |  |
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 确认硬证据：**dev 库 `ZHISHU_PRESALE.T_LEASE_CONTRACT` 无 `APPLICANT_USER_ID` 列**（`APPLICANT_TYPE` 已在，说明 20261209 changeSet 曾生效，Liquibase 机制本身在跑）。查 DATABASECHANGELOG 看新 changeSet 是否被记录——区分「守卫误判 MARK_RAN」还是「根本没扫到」。
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: | ID | AUTHOR | EXECTYPE | FILENAME | DATEEXECUTED |
|---|---|---|---|---|
| changelog-presale-20261209-001 | liguiyong | MARK_RAN | liquibase/master.xml | 2026-12-09 15:43:34.530278 |
(1 rows, 3ms)
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 决定性证据：**新 changeSet `changelog-presale-20261210-001` 在 DATABASECHANGELOG 中完全不存在**（不是 MARK_RAN，是根本没被 Liquibase 识别/执行）；而 20261209 是 `liguiyong` 在 12-09 跑的。说明重启的应用跑的 jar 里 master.xml 可能没含新 changeSet，或连错库。先验证 jar 内 master.xml。


<!-- MEMORY_FIELDS
{
  "event_name": "changeset_not_applied",
  "goal": "Trace unapplied Liquibase changeSet",
  "summary": "On 2026-12-10, investigation of zhi3-presale's dev database (Dameng connection 房地产监测V3, schema ZHISHU_PRESALE) found Liquibase changeSet changelog-presale-20261210-001 absent from DATABASECHANGELOG, so T_LEASE_CONTRACT lacked the APPLICANT_USER_ID column while APPLICANT_TYPE was present. changelog-presale-20261209-001 had run as MARK_RAN by liguiyong on 2026-12-09 15:43:34 from liquibase/master.xml, showing the Liquibase mechanism worked but the new changeSet was not recognized, likely because the running jar's master.xml lacked it or the app connected to a different database.",
  "ranges": "81-82,94-95",
  "source_extraction_id": "e3003fbf241d465093bb873a801aa242",
  "version": 1,
  "memory_type": "events"
}
-->