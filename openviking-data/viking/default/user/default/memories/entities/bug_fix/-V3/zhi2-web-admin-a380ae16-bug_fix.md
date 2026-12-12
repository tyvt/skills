---
decision_id: -V3/zhi2-web-admin-a380ae16-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: a380ae1612bfd3c9cf7397f464f77b24f4b80756
created: 2026-11-02
dedup_key: bug_fix:8db7561d80881c9d
memory_type: bug_fix
---

# fix(projectManagement): 修复国有投资占比在金额带千分位时错误显示 0.00



v-money 格式化后模型值为带逗号字符串(如 1,314.68)，直接相除被 Number() 解析为 NaN，
导致占比显示 0.00。getProportion 先剔除逗号再计算，并四舍五入两位小数；
项目变更(changeDetail)同步对齐并补齐金额两位小数归一化。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->