---
decision_id: -2-0/zhi2-web-admin-af80542e
source_repo: 产品2.0/zhi2-web-admin
commit_sha: af80542e6d92fbc194cb13a6c35cd83d4ec21352
created: 2026-03-16
dedup_key: d0e571a2739a5011
---

# fix(注册): 修改公司注册验证逻辑并优化提交流程



将验证接口从/validateAndImport更改为/saveCompanyRegister，并添加完整的表单数据提交
验证成功后直接跳转至登录页并提示用户，不再存储表单数据到sessionStorage

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->