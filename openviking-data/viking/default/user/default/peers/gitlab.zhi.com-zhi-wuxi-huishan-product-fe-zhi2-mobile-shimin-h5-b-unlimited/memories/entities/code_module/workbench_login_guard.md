# workbench login guard（实体记录）


# workbench_login_guard
workbench_login_guard 是 2026-12-08 在 `src/pages/workbench/index.vue` 中的一个修复，当用户未登录时阻止选定的 workbench 操作。

## 实现
- `ensureLogin()` 复用 `useAuthPage` 导出的 `LOGIN_PAGE`。
- 该守卫返回 `true` 以允许操作，当导航已经拦截时返回 `false`。
- 入口处理函数 `handleSwitchArea`、`openH5` 和 `handleMenu` 都以 `if (!ensureLogin()) return` 开头。

## 范围
- 该修复关联 bug 7335，物业手持端 B 端 workbench。
- 批准的实现方案是 `bug7335-workbench-guard-20261208.md`。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "code_module",
  "name": "workbench_login_guard",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "version": 1,
  "memory_type": "entities"
}
-->