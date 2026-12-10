---
decision_id: -2-0/zhi2-web-admin-c01e8a90
source_repo: 产品2.0/zhi2-web-admin
commit_sha: c01e8a90aadb9e0c50101d5503c4553fc8667dd8
created: 2026-02-10
dedup_key: c065c3285bc3a89e
---

# fix(maintenance): 修复费用申请对话框中费用类别显示问题



- 将费用类别字段从feeTypeName改为feeType并添加字典配置
- 更新费用名称字段为feeTypeName以正确显示费用类型名称
- 保持付款类型字段的字典配置功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->