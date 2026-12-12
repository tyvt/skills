---
decision_id: estate-manage/zhi2-maintenance-3612e211-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 3612e211fc47eb671dfabf503e628006639e9a63
created: 2026-01-21
dedup_key: bug_fix:93d1403e16be0950
memory_type: bug_fix
---

# refactor(allocation): 重构分配服务中的费用计算逻辑



- 将维修申请编号替换为维修对象ID进行费用统计
- 使用映射表关联维修对象ID与申请编号
- 更新费用构成查询条件，使用维修项目编码替代业务编码
- 在费用分组对象查询中使用维修对象ID替代申请编号
- 添加空值检查避免NPE异常
- 优化数据去重逻辑
- 调整费用合并逻辑使用正确的应用编号

refactor(contractGuard): 调整合同担保服务中的费用更新逻辑

- 注释掉备案时费用构成信息更新逻辑
- 修复维修项目编码查询条件
- 根据项目当前状态分别设置预算或决算金额
- 添加概算、预算、决算三个阶段的金额字段处理

refactor(feeCustomType): 重构费用构成类型实体结构

- 移除业务类型和业务编码字段
- 添加维修项目编码字段
- 新增是否决算数据标识字段
- 添加概算、预算、决算三个阶段的金额相关字段
- 扩展结算方式、分摊方式等配置字段
- 重构费用金额存储结构

refactor(feeCustomTypeGrpObj): 调整费用构成分组对象实体

- 将维修申请编号字段替换为维修对象ID
- 添加合同金额扩展字段
- 实现基于费用构成类型ID的批量删除方法
- 添加业务类型过滤的删除功能

feat(constants): 添加维修资金使用相关常量定义

- 定义结算方式常量（全部、不使用、部分使用维修资金）
- 添加分摊方式常量（按面积、按金额、平均、自定义）
- 定义不动用金额分摊方式
- 添加项目当前状态新常量定义
- 实现费用类型中文枚举及查询功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->