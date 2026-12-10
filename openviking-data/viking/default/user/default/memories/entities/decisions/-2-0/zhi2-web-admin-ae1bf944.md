---
decision_id: -2-0/zhi2-web-admin-ae1bf944
source_repo: 产品2.0/zhi2-web-admin
commit_sha: ae1bf9441a068d945d22b4eb3f534d03515ed38b
created: 2026-03-02
dedup_key: a5bd33c965d12fa7
---

# fix(权限): 修改信用评价和物业服务项目评价的权限校验条件



将信用评价申报得分明细和物业服务项目评价检查得分明细的权限校验从'credit:companyEvaluation:auth'改为'evaluation:evaluationPlan:list'，以匹配最新的权限配置要求

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->