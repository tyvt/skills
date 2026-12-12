---
decision_id: estate-manage/data-property-2eae4205-bug_fix
source_repo: estate-manage/data-property
commit_sha: 2eae42056eddc2b9a09f4f721f42f6fbb200f6fe
created: 2026-03-04
dedup_key: bug_fix:01d34f878d4f09f7
memory_type: bug_fix
---

# fix(fundWithdraw): 优化资金提取申请的状态校验逻辑



- 添加了对currentstate=08且bizState=2状态的特殊处理
- 实现了状态比较逻辑以支持currentstate大于08的情况
- 替换了原有的固定状态列表校验方式
- 确保进度款以外的费用申请在正确的项目阶段进行校验

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->