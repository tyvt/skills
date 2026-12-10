---
decision_id: estate-manage/zhi2-property-251f9b8a
source_repo: estate-manage/zhi2-property
commit_sha: 251f9b8a3ce67134cc4a742fcd6f97adc18e6540
created: 2026-07-06
dedup_key: a006e2527e6d1977
---

# feat(satisfaction): 添加满意度评价明细查询功能



- 在SatisfactionRecordListVo中新增metricScores字段存储各指标评分明细
- 修改数据库查询排序规则从降序改为升序排列
- 实现在分页查询中批量获取满意度明细数据并关联到记录
- 添加按指标ID升序排列的满意度明细查询逻辑
- 优化详情查询接口增加指标排序功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->