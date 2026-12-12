---
decision_id: -V3/zhi2-web-admin-04cfc6ba-deploy_env
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 04cfc6ba488d20589d0da5e0f9c0d1899f139bdb
created: 2026-11-02
dedup_key: deploy_env:fb171a4b0b4dc128
memory_type: deploy_env
---

# fix(todo): 待办项目变更跳转按 busCode 优先，避免落到变更审核页缺审核按钮 (#6013)



客测环境额外配置「项目变更审核」详情菜单(标题命中审批启发式、meta.busCode 为空)，
待办解析 pickRouteByComponents 的审核标题启发式无条件优先，落到 busCode 为空的审核页，
详情页流程查看(busCode)与审核(zs-approval effectiveBusCode)按钮均不显示。

- pickRouteByComponents 新增 preferredBusCode：命中中存在 meta.busCode 与待办 busCode
  一致的路由时优先取其(同 busCode 内仍按审批页启发式);无命中保持原逻辑,不影响预售多阶段。
- pickBackendMenuRoute(menuRoutes, busCode)/pickRegisteredTodoRoute 纳入注册表组件并传
  preferredBusCode,优先落到「项目变更管理」页(busCode=050200)。
- 补 e2e 纯逻辑用例覆盖三类落点并守护留存行为(12 passed)。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->