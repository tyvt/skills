---
decision_id: -/zhi2-web-admin-98b9de7a-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 98b9de7a4f5318f0236d89cab747e05f3d39df6d
created: 2026-08-03
dedup_key: bug_fix:86ca9290202fe99d
memory_type: bug_fix
---

# 修复弹窗及表单在缩放分辨率下内容被截断无法滚动的问题



限制 zs-dialog 最大高度为 88vh 并启用内容区滚动，同时修复相关单位备案、忘记密码等页面的溢出处理。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->