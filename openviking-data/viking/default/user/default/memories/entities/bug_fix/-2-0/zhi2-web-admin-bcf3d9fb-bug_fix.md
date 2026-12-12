---
decision_id: -2-0/zhi2-web-admin-bcf3d9fb-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: bcf3d9fba76fa2ddc225a17c8022165095a239e2
created: 2026-08-07
dedup_key: bug_fix:97372c14700c73a4
memory_type: bug_fix
---

# fix: 回单核销删除单据后刷新详情页本次核销金额



删除单据列表成功后触发 refresh 事件，重新调用详情接口同步基本信息中的本次核销金额。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->