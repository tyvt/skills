---
decision_id: estate-manage/zhi2-maintenance-91738f0d
source_repo: estate-manage/zhi2-maintenance
commit_sha: 91738f0d0c025f9829639d1c91af79e17608693c
created: 2026-04-28
dedup_key: 53ce0629c18ab446
---

# fix(mapper): 修复统计查询中totalNum字段计算问题 43769



- 将count(*)改为nvl(sum(total_num), 0)以正确处理空值情况
- 确保totalNum字段在无数据时返回0而不是null


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->