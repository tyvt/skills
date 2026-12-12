---
decision_id: estate-manage-v3/common-api-bd854ac6-deploy_env
source_repo: estate-manage-v3/common-api
commit_sha: bd854ac6e722ff11301a59831e29980fa6fc4b19
created: 2026-03-23
dedup_key: deploy_env:1ba3febf8a0097cd
memory_type: deploy_env
---

# chore(deps): 删除多余依赖版本定义和禁用maven-deploy-plugin



- 移除pom.xml中多个无用的依赖版本属性声明
- 删除maven-deploy-plugin及其跳过配置
- 添加maven-dependency-plugin插件配置
- 精简并规范依赖版本管理部分内容

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->