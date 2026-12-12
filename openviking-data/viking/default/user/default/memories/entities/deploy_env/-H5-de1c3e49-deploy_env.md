---
decision_id: -H5-de1c3e49-deploy_env
source_repo: 无锡锡山业主决策H5
commit_sha: de1c3e4950ac11b1b2311f4fd9f0f00c146008c3
created: 2026-02-09
dedup_key: deploy_env:a87d23acd9ce9758
memory_type: deploy_env
---

# chore: 关闭生产环境中的调试工具



将 VITE_APP_VCONSOLE 设置为 0 以避免在生产环境中暴露调试信息

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->