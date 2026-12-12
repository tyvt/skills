---
decision_id: -V2/zhi2-web-admin-1e183b23-bug_fix
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: 1e183b230ff515c1b46a2a2457aef68c03fe14b6
created: 2026-07-27
dedup_key: bug_fix:d0fd74cb189ac3de
memory_type: bug_fix
---

# fix(credit): 检查记录列表操作人显示流水号问题



将操作人列字段从 evaluator 改回 recordUser，避免显示用户ID流水号。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->