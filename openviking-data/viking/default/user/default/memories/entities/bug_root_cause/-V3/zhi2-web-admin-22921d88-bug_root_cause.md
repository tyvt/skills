---
decision_id: -V3/zhi2-web-admin-22921d88-bug_root_cause
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 22921d88a3ea3fb830ecf63aa354b731848a1f6f
created: 2026-10-30
dedup_key: bug_root_cause:a07f7677e6f6090c
memory_type: bug_root_cause
changed_files: src/router/index.js,src/store/modules/permission.js,src/store/modules/user.js,src/views/login.vue
---

# fix(router): 消除登录路由接口与跳转菜单竞态，避免偶现无菜单权限卡死



- GenerateRoutes 补 reject/.catch，接口失败不再让守卫 await 永久 pending
- 路由缓存仅当非空数组才复用，空/非法 JSON 回退接口
- 守卫新增 ensureAuthBootstrap 单飞，避免并发 GetInfo/GenerateRoutes 竞态
- LogOut/FedLogOut 与登录成功清理 sessionStorage.routers，防跨账号串菜单

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->