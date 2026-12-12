---
decision_id: -/zhi2-maintenance-c3c32728-bug_fix
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: c3c32728dfb1e4895c9362c2d45b0f7fbc7b2000
created: 2026-02-05
dedup_key: bug_fix:0d3acfcb5ab6d34b
memory_type: bug_fix
---

# fix(fee): 修复维修资金动用验证逻辑并移除最终数据标识字段



- 移除了合同查询相关的注释代码
- 修复了部分动用维修资金时的验证逻辑，添加不动用金额必须大于0的检查
- 添加了结算方式选择的错误提示信息
- 移除了费自定义类型实体中的isFinalData字段设置逻辑

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->