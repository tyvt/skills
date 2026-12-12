---
decision_id: -V3/zhi2-web-admin-c02a360a-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: c02a360af96b1153bbe25eec36c6ff508bf5eaba
created: 2026-10-29
dedup_key: config:c576a0f3d18f398f
memory_type: config
---

# feat(portal): 首页菜单跳转管理端携带目录名称(portalCategory)



- 入口 token 兼容 search 与 hash query 两种携带方式
- 未登录跳转登录页时带上当前板块名称，避免整页加载丢失门户上下文
- app store 抽出 utils/portalCategory 统一解析/持久化，路由变化后按 URL 同步
- 附带自测用例

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->