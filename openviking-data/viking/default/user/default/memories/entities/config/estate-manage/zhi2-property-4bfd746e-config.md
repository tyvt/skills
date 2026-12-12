---
decision_id: estate-manage/zhi2-property-4bfd746e-config
source_repo: estate-manage/zhi2-property
commit_sha: 4bfd746e753083b4993b7f039ce4f9c3e58cb7ff
created: 2026-07-07
dedup_key: config:03fdd67e23a3d8c0
memory_type: config
---

# feat(workOrder): 添加工单分类默认设施定义ID映射



- 在BuiltInWorkOrderCategories中新增DEFAULT_FACILITY_DEFINITION_IDS静态常量
- 为共用部分、共用设备、共用设施配置默认ID映射关系
- 在工单分类初始化器中实现默认ID查找逻辑
- 当设施定义ID不存在时优先使用默认映射值
- 添加相应的日志记录以追踪默认值使用情况

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->