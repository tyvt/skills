---
decision_id: -2-0/zhi2-web-admin-93547371-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 935473712997038322cac5454674f5b24ad48201
created: 2026-08-12
dedup_key: bug_fix:286d3ec24fdb6fd5
memory_type: bug_fix
---

# fix(feeBill): 修复计费标准选项的dictValue取值问题



调整计费标准下拉选项的dictValue获取逻辑，优先使用feeStandardId，回退使用id，并且将值转为字符串类型

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->