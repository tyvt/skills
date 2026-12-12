---
decision_id: -2-0/zhi2-web-admin-2801389a-bug_fix
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 2801389aa0aa871a1ccb3feb99e6eba1877094cf
created: 2026-07-24
dedup_key: bug_fix:55efc90dccff24c4
memory_type: bug_fix
---

# fix: 列表外框高度随内容收缩，左侧区域树保持撑满视口



普通列表页去掉 list-card 拉伸与容器固定高度，消除数据少时的大量留白；
带 region-tree-layout 的页面保留视口高度，左侧树面板与页面剩余高度一致。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->