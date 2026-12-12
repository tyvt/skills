---
decision_id: -G/zhi2-web-admin-1565abd2-bug_fix
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: 1565abd21b8bfeee1c288aa9210ab2f57e0fe6c7
created: 2026-07-21
dedup_key: bug_fix:f4d77cd2fc79ff89
memory_type: bug_fix
---

# fix: 移除巡检程序编号列固定宽度以启用自适应列宽



去掉 width="160"，交由 zs-table-column 根据内容自动计算列宽。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->