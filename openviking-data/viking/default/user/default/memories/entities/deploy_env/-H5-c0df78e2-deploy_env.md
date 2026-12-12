---
decision_id: -H5-c0df78e2-deploy_env
source_repo: 无锡锡山业主决策H5
commit_sha: c0df78e2788ae2cf46f9224204082a26e2603854
created: 2025-12-31
dedup_key: deploy_env:ce81dbf206356903
memory_type: deploy_env
---

# feat: 添加房屋页面地址环境变量并更新跳转逻辑



将房屋页面地址配置为环境变量，便于不同环境使用不同的地址
更新 house.vue 文件中的跳转逻辑以使用环境变量中的地址

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->