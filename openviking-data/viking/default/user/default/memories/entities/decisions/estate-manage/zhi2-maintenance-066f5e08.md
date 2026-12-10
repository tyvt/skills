---
decision_id: estate-manage/zhi2-maintenance-066f5e08
source_repo: estate-manage/zhi2-maintenance
commit_sha: 066f5e088267197ea5e1edff1b7bab5b8a48fc69
created: 2026-08-12
dedup_key: 8baad8c457d5aea9
---

# fix(repair): 修复维修申请列表查询和删除逻辑



- 在查询维修申请列表时添加状态过滤条件，只返回有效状态的数据
- 将删除操作从更新状态改为物理删除，使用removeById方法
- 确保数据一致性，避免软删除导致的数据残留问题


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->