---
decision_id: -2-0/zhi2-web-admin-39d5c783
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 39d5c783466968f3e6684157af52871ce2f320b4
created: 2026-01-27
dedup_key: bc50f73748c6d534
---

# fix(propertyContract): 修复项目ID判断错误的问题



将直接使用projectId改为使用this.projectId进行判断，确保正确获取组件实例中的项目ID值

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->