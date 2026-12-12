---
decision_id: -2-0/zhi2-web-admin-3391fbb0-config
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 3391fbb01f246df342fb1c8238257cc3d60298d4
created: 2026-08-07
dedup_key: config:689e4861522ab6af
memory_type: config
---

# fix: 修复带单位输入框后缀高度与输入框不一致



element-ui.css 后加载会覆盖 append 的 display，改用 flex 布局并加 !important 保证后缀与输入框等高。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->