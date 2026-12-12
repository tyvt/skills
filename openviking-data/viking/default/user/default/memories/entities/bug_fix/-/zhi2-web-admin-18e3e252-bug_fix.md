---
decision_id: -/zhi2-web-admin-18e3e252-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: 18e3e252ba1f9acd201481b1de528cf3b818d2f9
created: 2026-11-02
dedup_key: bug_fix:9cb2d280fda39639
memory_type: bug_fix
---

# fix(portal): 操作指引存量房合同签约附件替换为《苏州市存量房买卖合同》示范文本



红框处「存量房买卖合同示范文本.pdf」原指向 2016 版商品房合同（2016-commercial-housing-sales-contract.pdf），
内容与存量房场景不符。新增 public/assets/files/stock-housing-sales-contract.pdf（苏州市存量房买卖合同 2016 版，18 页），
operationGuideContent.js 的 CONTRACT_ATTACHMENT 改指向新文件；商品房合同范本仍供 UnifiedLogin「网签合同文本」入口使用。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->