---
decision_id: -C--51d5b1c9-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 51d5b1c9d297aafddae33827e0274bd1ad7f6781
created: 2026-11-18
dedup_key: bug_fix:adc05a6994b4aafb
memory_type: bug_fix
---

# fix(project-check): 修复H5移动端查看整改通知书白屏



移动端 WebView 不支持新窗口顶层 blob: PDF 导航导致白屏；previewFileWithAuth 在移动端改用已有 <a download> 鉴权下载，PC 分支保持 window.open blob 预览不变。补 UA 判定纯函数单测与平台分支 e2e。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->