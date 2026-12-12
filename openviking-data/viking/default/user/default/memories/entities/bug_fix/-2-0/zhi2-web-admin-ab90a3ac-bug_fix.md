---
decision_id: -2-0/zhi2-web-admin-ab90a3ac-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: ab90a3ac5d9375cc22b3d45dbf6e170bd075b785
created: 2026-08-07
dedup_key: bug_fix:689e4861522ab6af
memory_type: bug_fix
---

# fix: 修复带单位输入框后缀高度与输入框不一致



element-ui.css 后加载会覆盖 append 的 display，改用 flex 布局并加 !important 保证后缀与输入框等高。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->