---
decision_id: -H5-e6082211-deploy_env
source_repo: 无锡锡山业主决策H5
commit_sha: e60822117cb1d473897108aa61733130009a1d01
created: 2025-12-26
dedup_key: deploy_env:0c2c6f6a7077568b
memory_type: deploy_env
---

# fix: 根据VITE_APP_OUT_LOGIN环境变量调整登录逻辑



修改house.vue和home.vue文件中的登录验证逻辑，使用VITE_APP_OUT_LOGIN环境变量控制外部登录流程

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->