---
decision_id: estate-manage/zhi2-maintenance-248f9e19-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 248f9e19717853b01e96f1f275e8c0ef140b0a8e
created: 2026-02-28
dedup_key: bug_fix:79e92c90613de628
memory_type: bug_fix
---

# fix(allocation): 修复冻结金额计算逻辑避免重复冻结



- 修改冻结金额计算方式，减去已支取金额
- 添加BigDecimal.ZERO作为默认值处理空值情况
- 使用max方法确保冻结金额不会为负数
- 避免因重复冻结导致的资金分配异常问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->