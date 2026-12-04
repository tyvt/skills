# 汛前检查主体路由匹配修复（component 全路径）
超管账号汛前检查工作台无入口、表单回退 property 的问题，根因为前端匹配字段用错，2026-12-04 修复并推送到 origin/dev。

## 现象与根因
- 超管返回 JSON 为 `{code:200, data:[...]}`，五类菜单（物业/街镇/社区/区县/市住建）全部存在，非后端权限缺失
- 每个节点 `path="propertyPre"`（短名），`component="flood/inspection/propertyPre"`（全路径）
- `flattenPaths()`（floodSubject.ts:51）只收 `node.path`、不收 `component`；白名单 `routePath` 是 `flood/inspection/propertyPre`（:23-27）
- `"propertyPre".includes("flood/inspection/propertyPre")` 恒 false → `subjectsFromRouters()` 恒 null → admin 角色不命中 roleKeys 兜底 → 空集合 → 工作台无卡、表单写死 property
- 证据：用户提供的超管路由 + DB `SYS_MENU` 双证

## 修复方式
- 位置：`src/utils/floodSubject.ts`，`flattenPaths()` 同时收集 `node.component`（接口加 `component` 字段简化类型断言），匹配改用 component 全路径
- 给超管零命中兜底；includes 误命中经核对不成立（详情节点 component 为 `flood/inspection/detail`，不含五类全路径）
- 已批准计划只覆盖 `/v2.0` 前缀 + 工作台动态入口，属不同改动点，另出精简计划送审；审核 PASS（84 分，0 阻断），补单测因该仓无测试框架取消

## 验证与落地
- 用真实超管数据 node 校验：五类命中 5/5（原先 0），无需源码测试框架
- build exit 0（`DONE Build complete.`）
- 2026-12-04 提交推送 `bcc2471`（`fix(flood): 汛前主体路由匹配改用component全路径修复超管无入口`）到 origin/dev，本地=远端，工作区干净，临时产物已清理
- 待办：禅道 7252/7253 附图回写——用户重新部署自测确认五类入口正常后发截图，回写两单

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "flood_subject_route_fix",
  "source_extraction_id": "03cbe2301ffe49a6842e94b754873a0b",
  "version": 1,
  "memory_type": "entities"
}
-->