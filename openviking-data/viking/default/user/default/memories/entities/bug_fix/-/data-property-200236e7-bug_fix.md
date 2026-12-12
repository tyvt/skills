---
decision_id: -/data-property-200236e7-bug_fix
source_repo: 苏住房后端/data-property
commit_sha: 200236e7051d5e72b7927f2f317ae743226e65e6
created: 2026-02-11
dedup_key: bug_fix:6458767b2164dd00
memory_type: bug_fix
---

# feat(allocation): 添加项目分摊处理功能



- 在 AllocationService 接口中新增 processProjectAllocation 方法定义
- 实现项目预算和决算的分摊处理逻辑
- 添加维修费类型验证确保至少包含一条维修费构成
- 集成 FeeTypeEnum 枚举用于费用类型判断
- 修复服务调用方式确保正确的依赖注入使用

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->