---
decision_id: -V3/zhi2-web-admin-1ae20227
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 1ae202272bb3f8ac04bf2dd250540e9eb7a3a810
created: 2026-10-20
dedup_key: f47473d4aadb3827
---

# fix(companyChangeManage): 对齐主键并修复分页列表数据解析



后端主键改为 companyChangeManageId，并兼容 data.rows 返回形态，避免有 total 无表格行。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->