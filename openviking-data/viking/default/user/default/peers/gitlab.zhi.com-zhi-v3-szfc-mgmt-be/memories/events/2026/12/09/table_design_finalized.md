# Summary
The user finalized the story1546 table design in the 2026-12-09 handoff: no new tables would be added, staging would use the main table with BIZ_STATE=0, fields would be extended in corresponding tables, the channel would use the Sufuban dictionary value 2, duplicate checks would follow section 3, and there would be no draft table or cleanup.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...原始目标=见第 2 节逐字；完成判定=接口迁移清单 + 细化方案（含两处注意项）写入 `story1546-后端设计方案.md` 并交付。
51 | - 表设计已由用户定稿：不新增表；暂存=主表 `BIZ_STATE=0`；字段在对应表扩展；渠道沿用字典「苏服办」=2；重复校验按第 3 节口径；无草稿表、不清理。
52 | - 旧仓只读：使用 `git -C <repo> show origin/<branch>:<path>` / `git grep`，**不要 checkout/切换分支**，不要修改旧仓。...

<!-- MEMORY_FIELDS
{
  "event_name": "table_design_finalized",
  "goal": "finalize table design",
  "summary": "The user finalized the story1546 table design in the 2026-12-09 handoff: no new tables would be added, staging would use the main table with BIZ_STATE=0, fields would be extended in corresponding tables, the channel would use the Sufuban dictionary value 2, duplicate checks would follow section 3, and there would be no draft table or cleanup.",
  "ranges": "28-29",
  "source_extraction_id": "bc1e1969e82f40d8ac13201b598fa767",
  "version": 1,
  "memory_type": "events"
}
-->