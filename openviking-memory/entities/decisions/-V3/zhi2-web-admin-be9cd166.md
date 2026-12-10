---
decision_id: -V3/zhi2-web-admin-be9cd166
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: be9cd1669b53dd8a5e91cbcaa0592a31119e01fe
created: 2026-10-30
dedup_key: 0f2d06f35ff4246e
---

# feat(flowable): 待办跳转按详情组件族解析，补分支机构变更详情页



问题：待办行的 path 是提交时写入流程变量的一次性快照，永远指向发起菜单；
busCode 是流程业务编码，一条流程配置覆盖整条审批链，而审批页常是另一个菜单
且 BUS_CODE 为空。A 菜单提交、B 菜单审批时，审批人点待办只能落到无权限的发起页。

- 新增 src/constants/todoRouteRegistry.js：busCode -> 详情页组件族（94 条，
  按 SYS_FLOW_CONFIG.BUS_CODE 与 SYS_MENU.BUS_CODE 生成），导出纯函数
  pickRouteByComponents，只在已授权路由里取，同组件多菜单优先审批页。
- src/utils/ruoyi.js：resolveTodoTaskNavigation 保留原 busCode/历史 path 解析，
  解析不到时按注册表兜底；无动态参数段的详情菜单补 query.id。
- 预售许可 / 现售备案详情页：审批按钮不再被菜单页签 nodeType 过滤，改由详情
  接口返回的 currentNode 决定（按钮权限码不变），否则从待办进来看不到审批按钮。
- 新增 institution/agencyBranchChange/detail.vue（菜单 component 指向但仓库缺文件，
  打开即白屏），复用备案详情组件；AgencyBranchDetail 的 changeActive 补 isChangeRoute，
  独立变更路由（主键在 :tableid）不再被当成备案详情加载。
- 新增 e2e/utils/todo-route-resolution.spec.js：7 条纯逻辑用例。
- public/version.json：构建产物。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->