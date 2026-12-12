---
decision_id: -2-0/zhi2-web-admin-fa00918c-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: fa00918cc2bdc7ebc6f8706263bf655db3f5fad8
created: 2026-08-10
dedup_key: bug_fix:470c0f1ce8e55632
memory_type: bug_fix
---

# fix(整改通知书): 修复整改问题表格分页文案与数据行重叠问题



接口返回全量数据时正确设置 total 并启用 auto-height，分页仅展示记录总数。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->