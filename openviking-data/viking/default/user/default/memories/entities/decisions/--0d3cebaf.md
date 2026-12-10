---
decision_id: --0d3cebaf
source_repo: 昆山市民
commit_sha: 0d3cebaf9b5d5e0d029c6049c53c0c9937952602
created: 2026-11-11
dedup_key: 5cfbfc9b3b498738
---

# fix(contract): 合同附件下载兼容手机非小程序环境



- 小程序桥接 downloadFile 改用绝对地址，避免 H5 相对路径导致移动端下载失败
- 非小程序（手机浏览器/App 内嵌 web-view）下合同 PDF 改为应用内预览页加载（带鉴权），避免 blob 下载在 Android 空白、iOS 无法跳转

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->