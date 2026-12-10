---
decision_id: -2-0/zhi2-web-admin-0219d683
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 0219d683ddfd7ba0d955e85fc07c4bb637d8e180
created: 2025-12-05
dedup_key: bfcc15b9a5cf78c9
---

# fix(人员记录表): 添加人员记录ID验证并修正路由路径



在查看人员记录时添加对personnelRecordId的验证，若不存在则提示错误。同时修正路由路径和参数名称，从operator/detail改为personnelRecord/detail，参数从companyRecordId改为personnelRecordId以保持一致性。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->