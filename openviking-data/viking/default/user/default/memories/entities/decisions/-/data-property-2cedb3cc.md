---
decision_id: -/data-property-2cedb3cc
source_repo: 苏住房后端/data-property
commit_sha: 2cedb3cc5638b7b570d926bfd50c3ea0c6eb565a
created: 2026-08-05
dedup_key: 791134ab20d24740
---

# perf(house): 优化房屋Excel导入性能和收入合同查询性能



- 房屋导入改为按不动产单元号分批查询现有数据，避免全表加载导致OOM
- 移除收入合同控制器中的部门服务远程调用依赖
- 在收入合同服务中添加数据范围属性配置注入
- 为收入合同分页查询添加性能监控日志
- 重构收入合同查询包装器实现部门树形结构查询逻辑
- 添加新的数据库变更脚本用于业务性能优化

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->