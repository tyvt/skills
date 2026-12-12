---
decision_id: -/zhi2-web-admin-cf0005ff-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: cf0005ff7f430c150e9502953fc939a6693e569c
created: 2026-10-30
dedup_key: bug_fix:e35d26883e9fd5f5
memory_type: bug_fix
---

# fix(portal): 管理端顶栏显示门户目录名称(portalCategory)



- app store 新增 portalCategory 状态与解析/持久化，路由变化后按 URL 同步

- 未登录跳登录页时携带板块名称，避免整页刷新丢失上下文

- Navbar 标题渲染为「平台名称（板块）」

- 补充解析/持久化自测用例

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->