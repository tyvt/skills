---
decision_id: -G/zhi2-web-admin-dbc0d094-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: dbc0d0945d3b0728f16dfa9cd157204f770ecdbf
created: 2025-12-01
dedup_key: bug_fix:c18e1624ac21f813
memory_type: bug_fix
---

# fix: 修复图片路径问题并添加图片前缀处理功能



修改多处图片引用路径为相对路径，确保在不同环境下正确加载
添加imgPrfix.js用于自动处理图片路径前缀，支持动态插入的图片

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->