---
decision_id: -H5-95923ac7-deploy_env
source_repo: 江阴H5
commit_sha: 95923ac7c19e19ff8a88428eb2d9b5de27e42c45
created: 2026-02-11
dedup_key: deploy_env:68d7cc4053490fde
memory_type: deploy_env
---

# fix(env): 在生产环境中启用删除console功能



将VITE_DELETE_CONSOLE设置为true以优化生产环境性能，减少控制台输出

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->