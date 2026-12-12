---
decision_id: -C--828c2619-config
source_repo: 苏住房防汛C端
commit_sha: 828c26199dde136d05d74aa0617f25289cc5e483
created: 2026-11-03
dedup_key: config:e1294e8c0892fbd6
memory_type: config
---

# refactor: 对齐 main 分支统一 /api 网关与登录



- VITE_API_BASE_URL=/api，登录与业务共用 request（authRequest 别名）
- vite dev 代理 /api 到苏住房 test 网关
- 更新 E2E 与联调文档

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->