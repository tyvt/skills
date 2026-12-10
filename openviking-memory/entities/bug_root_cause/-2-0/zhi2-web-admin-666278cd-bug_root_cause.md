---
decision_id: -2-0/zhi2-web-admin-666278cd-bug_root_cause
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 666278cd77e3dd7f7b16524cb115006c10815391
created: 2026-08-10
dedup_key: bug_root_cause:488d4d140ae8cdf7
memory_type: bug_root_cause
changed_files: src/components/zs-table/zs-table.vue,src/styles/index.scss
---

# fix(列表表格): 修复区域树列表页数据较少时表格底部大面积空白



数据不足一页时禁用 fill-height 撑满，并修复挂载阶段计算缓存与 RAF 竞态导致高度回弹的问题。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->