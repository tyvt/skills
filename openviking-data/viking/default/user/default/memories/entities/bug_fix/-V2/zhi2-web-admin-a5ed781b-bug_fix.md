---
decision_id: -V2/zhi2-web-admin-a5ed781b-bug_fix
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: a5ed781bc918a7cbec7c1e47ba2203a2fa864899
created: 2026-08-03
dedup_key: bug_fix:58acb350d9f4c30a
memory_type: bug_fix
---

# fix: 恢复业委会/监委会选举申请筹建申请编号必填校验



重构合并共用详情页时遗漏了 preparatoryApplyCode 的 required 规则，导致可跳过筹建链路直接新增选举申请。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->