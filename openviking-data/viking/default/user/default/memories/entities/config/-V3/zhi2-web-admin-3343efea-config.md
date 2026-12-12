---
decision_id: -V3/zhi2-web-admin-3343efea-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 3343efea352c9fd4c8c0418daf3fb28bcb619b4d
created: 2026-10-30
dedup_key: config:090b9b6504b5fdc0
memory_type: config
---

# feat(register): 开发企业注册页隐藏资质附件要件



资质附件(company_register_qualification)改由入网认证环节采集，注册页 visibleAppendixConfigs 按编码过滤隐藏；
过滤仅限本页，不下沉到 utils/registerAppendixAdminType.js，以免入网/开业 checkRequiredAppendix 失去必传校验。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->