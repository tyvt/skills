---
decision_id: -2-0/zhi2-web-admin-85b65903
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 85b65903d5e546472c46fe368bf2cdf35c6bf8e5
created: 2026-02-27
dedup_key: d6c94bffcf8140dd
---

# refactor(store): 将projectId从环境变量移至store管理



统一项目ID管理方式，从环境变量VITE_APP_PROJECT_ID改为通过Vuex store中的platformConfig.projectId获取，提高配置灵活性和可维护性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->