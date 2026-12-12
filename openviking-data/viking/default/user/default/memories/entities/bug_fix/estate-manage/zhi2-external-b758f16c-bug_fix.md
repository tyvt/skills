---
decision_id: estate-manage/zhi2-external-b758f16c-bug_fix
source_repo: estate-manage/zhi2-external
commit_sha: b758f16cc45e34c1daf7ea0d0a9641cbcff54cd3
created: 2026-06-01
dedup_key: bug_fix:e25de409b3a2ba36
memory_type: bug_fix
---

# fix(maintenance): 修复房屋编码空值检查错误



- 将错误消息从"外部主键ID为空"更正为"房屋编码为空"
- 保持原有的空值验证逻辑不变

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->