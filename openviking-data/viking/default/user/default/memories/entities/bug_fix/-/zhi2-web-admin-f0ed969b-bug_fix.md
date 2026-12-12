---
decision_id: -/zhi2-web-admin-f0ed969b-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: f0ed969b99b08bc1bb78355e4acc87b6837d83ab
created: 2026-10-27
dedup_key: bug_fix:a7eceb72ebddc62f
memory_type: bug_fix
---

# fix(autonomy): 修正“是否必答”字段的归一化逻辑



- 调整normalizeRequiredFlag函数逻辑
- 明确仅字符串'1'被视为必答
- 其他值（包括'0'、空和NULL）均视为非必答
- 解决T_DECISION公共表库默认值为'0'与历史数据兼容问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->