---
decision_id: -2-0/zhi2-web-admin-a6a02990
source_repo: 产品2.0/zhi2-web-admin
commit_sha: a6a02990cf90d924018a05a598ff8dc2dc946536
created: 2026-01-29
dedup_key: 67d31673db8920be
---

# refactor(property): 重构开发企业选择对话框为函数式组件



将原有的zs-select-dialog组件调用方式改为使用SelectDialog函数式组件
移除模板中的对话框声明和showCompanyDialog状态
新增openCompanyDialog方法处理对话框逻辑

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->