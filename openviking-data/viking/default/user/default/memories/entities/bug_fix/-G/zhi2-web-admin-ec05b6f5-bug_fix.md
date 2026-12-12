---
decision_id: -G/zhi2-web-admin-ec05b6f5-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: ec05b6f5022d701a9cdd78d8ce0826a94e115b38
created: 2026-08-05
dedup_key: bug_fix:52051b830f040726
memory_type: bug_fix
---

# fix: 物业管理区域备案列表高度仅显示一行



调整 RegionTreeLayout 布局避免右侧列表被压缩裁剪，表格按每页条数稳定计算高度。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->