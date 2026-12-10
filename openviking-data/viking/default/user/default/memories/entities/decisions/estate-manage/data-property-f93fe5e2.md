---
decision_id: estate-manage/data-property-f93fe5e2
source_repo: estate-manage/data-property
commit_sha: f93fe5e29c761dfe13a8d841ebe9400ea4ce226a
created: 2026-01-31
dedup_key: cbdb67a91604c5f1
---

# fix(allocation): 修复三方费用结算模式查询逻辑



- 修改查询条件从等于全部使用改为不等于不使用
- 确保概算费用计算包含正确的结算模式数据
- 解决部分使用场景下的费用统计问题


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->