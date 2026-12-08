# Summary
On 2026-12-08, a global screen found src/views/maintenance/budget/index.vue carries the same broken getSortOrder/handleRemoteSort binding, while BankAccountTable.vue defines both methods legitimately (getSortOrder at line 109, handleRemoteSort at line 112) and is not affected.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
===budget: methods defined?===
8:        <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
===GLOBAL on-sort bindings===
src/views/benefit/pubRegulatoryAccount/components/BankAccountTable.vue
src/views/maintenance/budget/index.vue
src/views/maintenance/dispatch/index.vue
===GLOBAL sort-order with getSortOrder===
src/views/benefit/pubRegulatoryAccount/components/BankAccountTable.vue
src/views/maintenance/budget/index.vue
src/views/maintenance/dispatch/index.vue

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: Cost is high; let me be surgical. Check whether `BankAccountTable` defines its sort methods (legit) and whether budget columns actually use `remoteSort`.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
===BankAccountTable methods defined?===
23:          :sort-order="getSortOrder('bankAccountBalance')"
29:          :sort-order="getSortOrder('queryTime')"
102:  methods: {
109:    getSortOrder(field) {
112:    handleRemoteSort(orderBy, sort) {
===budget remoteSort used in columns?===
8:        <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: Root cause and global scope are now clear:
- **Bug 7357** (`dispatch/index.vue`): `:sort-order`/`:on-sort` bind undefined `getSortOrder`/`handleRemoteSort` → render-time ReferenceError → blank page. Same as prior fixes `final/index.vue` (bug 7329) and `fundAudit/index.vue`.
- **Global screen**: `budget/index.vue` has the identical broken binding. `BankAccountTable.vue` defines both methods legitimately → not affected.

Let me set up the work plan and attempt browser reproduction (required before writing the fix plan).

<!-- MEMORY_FIELDS
{
  "event_name": "budget_sort_binding",
  "goal": "Screen remote sort bindings",
  "summary": "On 2026-12-08, a global screen found src/views/maintenance/budget/index.vue carries the same broken getSortOrder/handleRemoteSort binding, while BankAccountTable.vue defines both methods legitimately (getSortOrder at line 109, handleRemoteSort at line 112) and is not affected.",
  "ranges": "28-38",
  "source_extraction_id": "6fb76251e7164122b58b60fbb2c2aceb",
  "version": 1,
  "memory_type": "events"
}
-->