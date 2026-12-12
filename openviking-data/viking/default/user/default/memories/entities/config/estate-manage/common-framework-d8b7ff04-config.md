---
decision_id: estate-manage/common-framework-d8b7ff04-config
source_repo: estate-manage/common-framework
commit_sha: d8b7ff044962f76116806fdc392f2ab510502eb9
created: 2026-06-08
dedup_key: config:da1cfc8f98382eb9
memory_type: config
---

# feat(workOrder): 添加工单系统核心功能模块



- 新增预警状态枚举类 AlertStatus，定义绿、黄、红三种状态
- 创建工单分类相关DTO和VO，包括CategoryDto、CategoryListVo、CategoryQueryDto
- 实现工单领域模型，包含OrderDetailVo、OrderDto、OrderListVo、OrderQueryDto
- 添加工单状态枚举类OrderStatus，规范工单流转状态
- 集成评价状态枚举EvaluationStatus，支持工单评价功能
- 构建物业区域树形结构ComplexTreeBuilder，优化部门层级查询
- 完善节假日配置功能，新增Holiday实体及对应服务接口
- 实现节假日远程同步机制，集成外部节假日API服务
- 设计工单分类管理功能，支持报事报修分类业务场景
- 优化部门类型树构建逻辑，跳过COMPLEX_ROOT中间层级
- 添加节假日工作日判断服务，支持工单时效性计算需求
- 实现工单进度跟踪功能，提供完整的工单生命周期管理

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->