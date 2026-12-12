---
decision_id: -C--87919ec4-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 87919ec41e8f41d405ab4dd75c94a600666a0b13
created: 2026-11-11
dedup_key: bug_fix:cea522c2f38af37e
memory_type: bug_fix
---

# fix(page-query): 修复迁移后页面连接服务器超时



- env/index 默认分支改用 VITE_API_BASE_URL(/api)，与 nginx /api 反代一致；原生产硬编码 /query/api 未被代理导致请求超时
- utils/index request 兼容本项目登录态(flood-token-v1)，并注入 zhi-project-id 头
- 补充 md5 依赖 crypt/charenc/is-buffer，修复 H5 运行时 'Failed to resolve module specifier crypt' 导致页面白屏超时

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->