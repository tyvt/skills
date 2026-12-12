---
decision_id: estate-manage/zhi2-property-73a5f931-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: 73a5f9310813f4c211d9de497000d8d8e36db387
created: 2026-07-08
dedup_key: bug_fix:c62a79fb376e8705
memory_type: bug_fix
---

# fix: correct ORDER_STATUS column comment status codes



- 4: 已关闭 → 待评价
- 5: 已退回 → 已关闭
- 6: 待评价 → 已完成

Aligns with v2.6.1 status code reorganization.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->