---
decision_id: estate-manage/zhi2-property-4293977b-config
source_repo: estate-manage/zhi2-property
commit_sha: 4293977bcf0547684e5b66f6be566054d4d76d83
created: 2026-07-06
dedup_key: config:f772522ae1e41b4d
memory_type: config
---

# feat(workOrder): 添加工单处理中预警功能支持已完成状态



- 在AlertStatus枚举中新增GRAY状态表示已完成
- 为处理中状态的工单添加独立的预警天数配置
- 实现对已关闭、已退回、待评价工单的灰色状态标记
- 扩展预警逻辑以支持处理中工单的独立预警计算
- 更新定时任务以处理新的工单状态和预警规则

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->