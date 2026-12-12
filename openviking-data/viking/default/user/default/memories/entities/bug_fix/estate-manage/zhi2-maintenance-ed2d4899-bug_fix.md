---
decision_id: estate-manage/zhi2-maintenance-ed2d4899-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: ed2d4899fd52ca5438265e254f73be327f4450a1
created: 2026-01-29
dedup_key: bug_fix:205111672eab3d85
memory_type: bug_fix
---

# feat(feeCustomType): 添加业务类型字段并实现分页查询功能



- 在FeeCustomType实体类中新增businessType字段用于存储业务状态
- 创建FeeCustomTypePageDto数据传输对象用于分页查询返回
- 修改控制器中的分页接口返回类型为FeeCustomTypePageDto
- 实现基于业务类型的条件查询逻辑，支持概算、预算、决算三种模式
- 完善服务层分页方法，根据不同业务类型映射相应字段数据
- 修复合同信息关联查询中的字段引用错误
- 在创建新记录时设置业务类型字段值

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->