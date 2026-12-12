---
decision_id: -2-0/zhi2-web-admin-df68f9f1-bug_fix
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: df68f9f1291323ee9b2ad4d76729838c95a9570a
created: 2025-12-30
dedup_key: bug_fix:fd32acca1aa64b17
memory_type: bug_fix
---

# fix(样式): 修正表单项禁用时必填标记的显示逻辑



移除对.is-disabled的依赖，直接使用.has伪类判断表单项内容存在时隐藏必填标记和错误信息

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->