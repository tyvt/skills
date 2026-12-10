---
decision_id: estate-manage/data-property-247e7ec4
source_repo: estate-manage/data-property
commit_sha: 247e7ec4a7c0768b0b4426bc65b4e9ef0d066152
created: 2026-01-31
dedup_key: e48cffee6bf4b6e4
---

# refactor(fee): 优化费用自定义类型删除逻辑并更新相关服务



- 将物理删除改为逻辑删除，使用 DELETED 状态标记
- 添加审计字段更新（updateUser、updateTime）
- 重构删除方法参数，统一使用 feeCustomTypeIds
- 在概算和预算阶段同时删除分组及对象记录
- 更新项目代码获取方式，支持批量处理
- 修正备注字段映射，使用正确的业务字段
- 添加公司信息字段的业务类型区分存储


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->