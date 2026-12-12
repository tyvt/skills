---
decision_id: -V3-ff9560c7-deploy_env
source_repo: 苏州市房地产监测V3
commit_sha: ff9560c79b88a40515191c50893a9fa8757d8909
created: 2026-10-30
dedup_key: deploy_env:f7828713cab5aba9
memory_type: deploy_env
---

# chore(build): 升级 Vite 8 构建链、关闭生产加密并更新子模块



- 关闭生产环境前端加密(VITE_CRYPTO_ENABLED=false)

- 新增 @unocss/core 依赖以兼容 Vite 8

- 更新子模块 zhi2-web-admin 至 1d1e4f879(Vite8+构建优化)

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->