# 摘要
于 2026-08-10, commit 666278cd77e3dd7f7b16524cb115006c10815391 in repository 产品2.0/zhi2-web-admin was recorded as decision_id -2-0/zhi2-web-admin-666278cd-bug_root_cause with dedup_key bug_root_cause:488d4d140ae8cdf7. The change, titled "fix(list table): Fix large blank area at the bottom of the table when the area tree list page has little data", listed changed files src/components/zs-table/zs-table.vue and src/styles/index.scss. It disabled fill-height stretching when data did not fill a page and fixed a mount-stage calculation cache and requestAnimationFrame race that caused height rebound. Co-authored-by: Cursor <cursoragent@cursor.com>.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...=== viking://user/default/memories/entities/bug_root_cause/-2-0/zhi2-web-admin-666278cd-bug_root_cause.md ===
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

=== viking://user/default/memories/entities/bug_root_cause/-G/zhi1-web-admin-0ae4ef90-bug_root_cause....


<!-- MEMORY_FIELDS
{
  "event_name": "table_blank_fix",
  "goal": "Record table blank fix",
  "summary": "On 2026-08-10, commit 666278cd77e3dd7f7b16524cb115006c10815391 in repository 产品2.0/zhi2-web-admin was recorded as decision_id -2-0/zhi2-web-admin-666278cd-bug_root_cause with dedup_key bug_root_cause:488d4d140ae8cdf7. The change, titled \"fix(list table): Fix large blank area at the bottom of the table when the area tree list page has little data\", listed changed files src/components/zs-table/zs-table.vue and src/styles/index.scss. It disabled fill-height stretching when data did not fill a page and fixed a mount-stage calculation cache and requestAnimationFrame race that caused height rebound. Co-authored-by: Cursor <cursoragent@cursor.com>.",
  "ranges": "6-11",
  "source_extraction_id": "974fcc05cd9743458db00175cf8aaba2",
  "version": 1,
  "memory_type": "events"
}
-->