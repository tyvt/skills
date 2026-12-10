---
decision_id: estate-manage/zhi2-benefit-server-a62ff822
source_repo: estate-manage/zhi2-benefit-server
commit_sha: a62ff8224e87bb854fc4b3feeb592c65f3bbd854
created: 2026-05-08
dedup_key: 72711e3f4bc7e874
---

# fix(pubAllotNotice): 修正查询条件匹配方式



- 将 allotNoticeNo 字段的查询条件从精确匹配改为模糊匹配
- 将 useMoneyApplyNo 字段的查询条件从精确匹配改为模糊匹配
- 保持其他查询条件的匹配逻辑不变
- 提高查询功能的灵活性和用户体验

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->