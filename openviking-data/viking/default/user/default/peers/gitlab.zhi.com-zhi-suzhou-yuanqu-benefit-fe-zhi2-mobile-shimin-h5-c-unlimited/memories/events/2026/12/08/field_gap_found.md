# Summary
As of 2026-12-08, hop6 found that MaintenanceApply lacked displayState and applyTime fields required by frontend mapApplyRow, so hop7 had to source those fields from MaintenanceApplyDto or dictionary/calculation logic and align VO field names with the frontend rather than hop4 suggestions.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...62 | - **字段缺口（本会话新发现，hop7 必须处理）**：前端 `mapApplyRow` 读 `row.displayState→status`、`row.applyTime||row.createTime→applyTime`，但 `MaintenanceApply` 实体**无 displayState/applyTime 字段**（全模块 grep 仅 `TMfAccountSplit.java:413 applyTime`、`MaintenanceApplyListDto.java:437 createTime`）。需查 `MaintenanceApplyDto` 或字典/计算逻辑补这两个字段，否则卡片 status/applyTime 空白。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...68 | - **VO 字段契约冲突（事实 8）**：务必对齐前端 `mapApplyRow` 原始字段名（maintenanceApplyNo→id、maintenanceName→applyName、sortName→objectType、facilityName→objectName、displayState→status、applyTime||createTime→applyTime），勿照抄 hop4 建议的 applyNo/applyName/objectType/objectName。...

<!-- MEMORY_FIELDS
{
  "event_name": "field_gap_found",
  "goal": "Track VO field gap",
  "summary": "As of 2026-12-08, hop6 found that MaintenanceApply lacked displayState and applyTime fields required by frontend mapApplyRow, so hop7 had to source those fields from MaintenanceApplyDto or dictionary/calculation logic and align VO field names with the frontend rather than hop4 suggestions.",
  "ranges": "36-38,42",
  "source_extraction_id": "18da1e89446b4a50af46f77a51f625b8",
  "version": 1,
  "memory_type": "events"
}
-->