---
decision_id: -G-cfe3d5e0-bug_fix
source_repo: 昆山G
commit_sha: cfe3d5e07a50aca21e2e17fe7efd202b73ea79f7
created: 2026-09-23
dedup_key: bug_fix:d5c20b51c67778a6
memory_type: bug_fix
---

# fix: 物业费申报详情空面积显示为 0.00 m²



已缴/未缴面积为 null 时与总面积为 0 的展示保持一致，避免显示为「-」。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->