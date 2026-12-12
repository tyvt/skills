---
decision_id: -2-0/zhi2-web-admin-ff3c0860-config
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: ff3c0860cacfcaec7c4692565f0a9d31e61564a0
created: 2026-01-07
dedup_key: config:b13819160bc746d9
memory_type: config
---

# refactor(table): 重构操作列按钮样式和权限控制逻辑



优化操作列按钮的显示样式，统一按钮大小和间距
修改权限控制字段从type变为permissionType
增加按钮属性配置，支持自定义按钮样式
重构操作按钮显示逻辑，简化权限判断代码

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->