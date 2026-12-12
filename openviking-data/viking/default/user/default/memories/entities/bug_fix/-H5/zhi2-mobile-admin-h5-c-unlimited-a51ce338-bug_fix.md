---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-a51ce338-bug_fix
source_repo: 惠山二期H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: a51ce3384d262adaca4f00ad3a8df207f07a1dc1
created: 2026-09-23
dedup_key: bug_fix:978a64391e2ff83c
memory_type: bug_fix
---

# fix: H5 表决附件 PDF 应用内预览，避免返回误落首页



在灵锡 WebView 中用 navigateTo 打开 pdfPreview/webView，替代 window.open，保留页面栈。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->