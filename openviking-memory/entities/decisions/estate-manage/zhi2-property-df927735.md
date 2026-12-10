---
decision_id: estate-manage/zhi2-property-df927735
source_repo: estate-manage/zhi2-property
commit_sha: df92773543aa82511a13f6027b796c06500e5ed7
created: 2026-07-03
dedup_key: dfefb056e4a4bbc9
---

# feat(workorder): 扩展工单分类初始化功能



- 将初始化线程名称从"category-icon-upload"改为"category-init"
- 添加设施设备定义ID分配功能到工单分类初始化
- 新增needsMoreInit方法统一检查初始化条件
- 实现applyFacilityDefinitionIds方法为维修类工单分配设施设备ID
- 更新初始化完成日志消息为更准确的描述
- 修改错误日志消息适配扩展的初始化功能
- 在初始化过程中同时处理分类图标和设施设备ID配置
- 添加resolveRepairFacilityDefinitionIds调用参数优化

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->