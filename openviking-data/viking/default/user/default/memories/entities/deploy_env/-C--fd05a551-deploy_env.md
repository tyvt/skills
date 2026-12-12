---
decision_id: -C--fd05a551-deploy_env
source_repo: 苏住房防汛C端
commit_sha: fd05a55178112de666f11da56f7f2beb1ad3af3a
created: 2026-11-09
dedup_key: deploy_env:1ee8775dd560cf84
memory_type: deploy_env
---

# chore(build): 关闭 test 环境打包的 mock 数据，改走真实接口



- .env.test: VITE_DATA_MODE=remote、VITE_FLOOD_MOCK/VITE_EVALUATION_MOCK=false、VITE_API_BASE_URL=/api

- 显式 false 使演示工单与评价 mock 分支在构建期被移除，产物不再含 demo 种子数据

- vitest.config.ts 固定单测 VITE_DATA_MODE=demo，解除单测对 .env.test 的隐式依赖

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->