# 记录 refactor(RangeHouseDialog): update buildingIds handling for improved data structure（记录）

---
decision_id: -G/zhi1-web-admin-68202d4b
source_repo: 太仓G/zhi1-web-admin
commit_sha: 68202d4b804e3cea8de5d6a8dfdbda1f16fb6c10
created: 2026-07-29
dedup_key: 51c9cea26099e11b
---


# refactor(RangeHouseDialog): update buildingIds handling for improved data structure



- 在 `RangeHouseDialog.vue` 中调整数据载荷，使 `buildingIds` 以数组形式传递而非逗号分隔字符串，以提升 API 请求的数据完整性与一致性。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->