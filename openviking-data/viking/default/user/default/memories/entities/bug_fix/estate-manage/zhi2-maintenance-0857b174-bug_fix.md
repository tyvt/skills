---
decision_id: estate-manage/zhi2-maintenance-0857b174-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 0857b17440f7360062184474d71786b6362d0d39
created: 2026-01-29
dedup_key: bug_fix:505977763282a9f6
memory_type: bug_fix
---

# fix(allocation): 修正分摊金额计算逻辑和字段映射错误



- 移除业务类型分支中的多余冻结金额设置
- 在维护金额计算完成后统一设置冻结金额
- 将可用余额计算结果与零值比较确保非负数
- 修正维修费用明细ID字段注解从@TableId到@TableField

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->