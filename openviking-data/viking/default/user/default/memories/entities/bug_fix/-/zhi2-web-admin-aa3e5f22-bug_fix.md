---
decision_id: -/zhi2-web-admin-aa3e5f22-bug_fix
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: aa3e5f2234ba12a11bd8c24a0ff95b1dd5d8fb86
created: 2025-12-24
dedup_key: bug_fix:ad2c89a1e933cfa8
memory_type: bug_fix
---

# fix(zs-dialog): 修复弹窗内存泄漏并优化高度计算逻辑



添加timerIds数组存储定时器ID，在组件销毁和关闭时清除所有定时器
使用setInterval替代多个setTimeout优化高度计算逻辑
记录最后计算的高度值避免重复计算

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->