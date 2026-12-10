---
decision_id: estate-manage/zhi2-property-9ba6818e
source_repo: estate-manage/zhi2-property
commit_sha: 9ba6818e4ed4ec85906af4b763f472b8822e456b
created: 2026-06-16
dedup_key: b83fe8672a84706e
---

# feat(work-order): 添加工单来源字段并修正状态码定义



- 在OrderListVo中添加orderSource字段用于标识工单来源
- 更新WorkOrderMapper.xml映射文件以支持orderSource字段
- 修正工单分类表和满意度指标表的状态码注释，统一为1-启用0-禁用
- 初始化数据中的工单分类状态从0改为1以确保功能正常启用
- 满意度指标初始数据状态也相应调整为启用状态

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->