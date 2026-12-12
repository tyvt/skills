---
decision_id: -/zhi2-web-admin-21f4435d-bug_fix
source_repo: 江阴公共收益/zhi2-web-admin
commit_sha: 21f4435d5135ae328c674ae256303b56ef2fa9f2
created: 2026-03-02
dedup_key: bug_fix:44cbb771cb84566b
memory_type: bug_fix
---

# fix(formatters): 修复当value为null或undefined时货币格式化错误



当传入的value为null或undefined时，直接转换为字符串会导致显示异常。现在默认将其转换为0处理，保证格式化结果正确。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->