---
decision_id: estate-manage/data-property-09315421
source_repo: estate-manage/data-property
commit_sha: 0931542187cbec001265300b2e06f1139d1ccbbf
created: 2026-01-29
dedup_key: 5393a78f808be193
---

# feat(feeCustomType): 添加费用类型名称字段并重构服务层接口



- 在 FeeCustomDto 中新增 feeTypeName 字段用于存储合同费用类型名称
- 将服务层方法参数从 FeeCustomType 实体改为 FeeCustomDto 数据传输对象
- 实现自定义动用金额费用类型的新增和修改功能重构
- 添加 updateProject 方法到接口并实现循环依赖注入
- 更新项目金额计算逻辑并添加延迟加载注解支持
- 优化代码结构提高可维护性和扩展性


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->