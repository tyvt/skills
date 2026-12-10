---
decision_id: -V3/zhi2-web-admin-0fd25ef1-bug_root_cause
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 0fd25ef1554410100f3a615f8081c0f4ad087351
created: 2026-10-27
dedup_key: bug_root_cause:5c5b8d67630a7597
memory_type: bug_root_cause
source_issue: 5756
changed_files: src/router/index.js,src/utils/ruoyi.js
---

# fix(router): 消息中心注册固定隐藏路由，修复门户铃铛提示没有授权



禅道 bug 5756：门户首页消息铃铛可见但点击后提示「没有授权相关菜单」。
根因是铃铛显示只看 findRouterByFilePath，而跳转走 buildNavigationByFilePath
还要经 isRoutableNamedRoute/isRoutablePath 二次校验，两者判定不一致；
且门户首页的后端菜单未必下发 msg/msg/index 这条菜单。

- constantRoutes 增加 /msgCenter 隐藏路由（meta.menuFilePath=msg/msg/index），
  页面复用 views/msg/msg/index.vue，不再依赖后端菜单下发
- routeMatchesFilePath/getRouteFilePath 支持 meta.menuFilePath，
  使按菜单路径查找能命中本地兜底路由

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->