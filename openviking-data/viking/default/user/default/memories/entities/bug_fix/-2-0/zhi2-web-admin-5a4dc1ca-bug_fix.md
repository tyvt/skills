---
decision_id: -2-0/zhi2-web-admin-5a4dc1ca-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 5a4dc1ca642ff2a1f2e454cc8b050543209fe4be
created: 2026-08-11
dedup_key: bug_fix:d71cad85aec5165e
memory_type: bug_fix
---

# fix(complex): 修复物业管理区域列表仅显示一行的问题



改回 table-tr 按分页条数计算表格高度，并增强 fill-height 模式下的高度测量与重试逻辑。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->