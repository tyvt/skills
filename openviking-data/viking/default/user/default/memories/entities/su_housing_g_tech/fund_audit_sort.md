# Fund Audit Sort Bug
The Su Housing G fund audit list page failed to render because its inline table template called undefined remote-sort methods.

## Symptoms
- On 2026-12-07, http://localhost:8167/index.html?t=1796613145#/maintenance/maintainanceProject/fundDeclareManagament/fundAudit showed the maintenance menu but the fund audit list did not render.
- The console repeatedly reported TypeError: t.getSortOrder is not a function and also Error: There are no steps defined to iterate.
- The chunk index-C7f2zCe3.js, ListTemplate/listMixins assets, dictionary APIs contract_cost_type and fund_declare_audit_state, and GET /api/v2.0/maintenance/fundDeclare/approval/page?pageNum=1&pageSize=10 all returned 200.

## Root Cause
- zhi2-web-admin/src/views/maintenance/fundAudit/index.vue line 22 binds :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" and :on-sort="handleRemoteSort".
- The component imports template from @/mixins/ListTemplate.js and sets template: template, but the SFC inline template is compiled and wins in Vue 2; ListTemplate.js itself has no sort bindings.
- The component declares mixins: [listMixins] only; getSortOrder and handleRemoteSort are referenced only in the template and are not defined in fundAudit or any mixin in src.
- fundAudit displayColumns set remoteSort: true on multiple columns, while queryParams contains pageNum/pageSize/keyWord/costType/date fields/bizState/auditState but no orderBy or sort.

## Reference Pattern
- A benefit-page implementation defines getSortOrder(field) as queryParams.orderBy === field ? queryParams.sort : null.
- Its handleRemoteSort(orderBy, sort) sets queryParams.orderBy, queryParams.sort, resets pageNum to 1, and calls getList().
- Sibling maintenance pages budget, final, and dispatch use the same template bindings with only listMixins; no equivalent method definitions were found in their mixins during the investigation.
- The href typos maintainanceProject and fundDeclareManagament were identified as menu-path typos, not the runtime bug.

## Status
- The shown conversation established the root cause; no code fix was applied in the conversation.


<!-- MEMORY_FIELDS
{
  "category": "su_housing_g_tech",
  "name": "fund_audit_sort",
  "source_extraction_id": "344dca4aeaeb47ad830a5a8f1f0b743a",
  "version": 1,
  "memory_type": "entities"
}
-->