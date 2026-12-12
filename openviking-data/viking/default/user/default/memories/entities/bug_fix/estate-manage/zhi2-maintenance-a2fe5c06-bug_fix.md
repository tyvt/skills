---
decision_id: estate-manage/zhi2-maintenance-a2fe5c06-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: a2fe5c06a5d2447b38e942e1933e0a10d591fc98
created: 2026-03-02
dedup_key: bug_fix:159337602bf4463c
memory_type: bug_fix
---

# fix(feeCustomType): 修复业务类型字段赋值错误



- 修正了FeeCustomTypeVo中businessType字段的赋值逻辑
- 使用feeCustomType.getBusinessType()替代了硬编码的businessType变量
- 确保返回的VO对象中业务类型字段值的准确性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->