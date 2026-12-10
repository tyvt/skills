---
decision_id: -2-0/zhi2-web-admin-8d348c02
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 8d348c02f3cdbde50748aea0a0395e1937adc867
created: 2026-02-10
dedup_key: 2044e1dce8076d34
---

# fix(OperationBtnGroup): 移除冗余的id条件检查



在created钩子中，this.id的检查是多余的，因为this.getId()已经可以获取到id值

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->