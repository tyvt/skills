---
decision_id: estate-manage/common-framework-2b5308ad-config
source_repo: estate-manage/common-framework
commit_sha: 2b5308ad272b37ba595951986efb96baa3d079ff
created: 2026-06-08
dedup_key: config:defe56232c98c272
memory_type: config
---

# feat(workorder): 添加工单管理和预警配置数据库脚本



- 创建工单分类、主表、进度记录、转办记录、催办记录等8张核心表
- 实现工单满意度评价相关表结构设计
- 添加工单预警配置项到系统配置表
- 初始化工单来源、状态、角色等字典数据
- 配置工单预警受理和处理时限配置项
- 定义工单满意度评价指标配置功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->