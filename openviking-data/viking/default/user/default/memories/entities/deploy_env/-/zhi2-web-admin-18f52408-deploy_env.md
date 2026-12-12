---
decision_id: -/zhi2-web-admin-18f52408-deploy_env
source_repo: 门户/zhi2-web-admin
commit_sha: 18f524081d6ca3dd0c6ee54858b3e8566a0b5b78
created: 2026-11-02
dedup_key: deploy_env:e69d873f95848873
memory_type: deploy_env
---

# fix(portal): 网关前缀清洗首尾引号，修复请求 URL 中出现 '/api/v3.0' 的问题



.env 之外的来源（系统环境变量/容器/CI）取值时会保留单双引号，导致 baseURL
与 dev 代理上下文被拼成 '/api/v3.0'，最终请求变成
http://host/'/api/v3.0'/portal/platformConfig/getInfo。统一在
portalApiRewrite.js 与 vite.config.js 的 normalizeProxyContext 中清洗。

Co-Authored-By: DeepSeek Harness <noreply@deepseek.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->