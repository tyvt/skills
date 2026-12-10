# 资金审核排序 Bug
Su Housing G 的资金审核列表页未能渲染，因为其内联表格模板调用了未定义的 remote-sort 方法。

## 症状
- 2026-12-07，http://localhost:8167/index.html?t=1796613145#/maintenance/maintainanceProject/fundDeclareManagament/fundAudit 显示了 maintenance 菜单，但资金审核列表未渲染。
- 控制台反复报告 TypeError: t.getSortOrder is not a function，并且还报告 Error: There are no steps defined to iterate.
- chunk index-C7f2zCe3.js、ListTemplate/listMixins 资源、字典 API contract_cost_type 和 fund_declare_audit_state，以及 GET /api/v2.0/maintenance/fundDeclare/approval/page?pageNum=1&pageSize=10 都返回了 200。

## 根本原因
- zhi2-web-admin/src/views/maintenance/fundAudit/index.vue 第 22 行绑定了 :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" 和 :on-sort="handleRemoteSort"。
- 该组件从 @/mixins/ListTemplate.js 导入 template，并设置 template: template，但在 Vue 2 中 SFC 内联模板会被编译并优先生效；ListTemplate.js 本身没有排序绑定。
- 该组件只声明了 mixins: [listMixins]；getSortOrder 和 handleRemoteSort 仅在模板中被引用，并未在 fundAudit 或 src 中的任何 mixin 里定义。
- fundAudit 的 displayColumns 在多个列上设置了 remoteSort: true，而 queryParams 包含 pageNum/pageSize/keyWord/costType/date fields/bizState/auditState，但没有 orderBy 或 sort。

## 参考模式
- 一个 benefit-page 实现将 getSortOrder(field) 定义为 queryParams.orderBy === field ? queryParams.sort : null。
- 它的 handleRemoteSort(orderBy, sort) 会设置 queryParams.orderBy、queryParams.sort，将 pageNum 重置为 1，并调用 getList()。
- 同级的 maintenance 页面 budget、final 和 dispatch 仅使用 listMixins 时也采用了相同的模板绑定；调查期间未在其 mixins 中找到对应的方法定义。
- href 拼写错误 maintainanceProject 和 fundDeclareManagament 被判定为菜单路径拼写错误，而不是运行时 bug。

## 状态
- 所示对话确认了根本原因；对话中未应用代码修复。

<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "fund_audit_sort",
  "source_extraction_id": "344dca4aeaeb47ad830a5a8f1f0b743a",
  "version": 1,
  "memory_type": "entities"
}
-->