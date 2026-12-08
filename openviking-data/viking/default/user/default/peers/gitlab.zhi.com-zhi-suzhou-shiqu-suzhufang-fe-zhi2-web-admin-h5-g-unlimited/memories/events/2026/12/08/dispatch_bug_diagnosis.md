# Summary
On 2026-12-08, ZenTao bug 7357's blank page in src/views/maintenance/dispatch/index.vue was confirmed to share the same root cause: zs-table-column binds getSortOrder and handleRemoteSort, which are undefined in the mixin (including listMixins), causing a render-time error; remoteSort columns include surveyObjectNum, totalAmount, STAY_DAYS_PROP, and dispatchTime.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: The root cause pattern is confirmed: `getSortOrder`/`handleRemoteSort` bindings that don't exist in the mixin cause render errors → blank page. The dispatch page has the exact same pattern. Let me verify these are undefined and find all files with this pattern globally (the user's "全局排查").
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
===getSortOrder/handleRemoteSort defined in dispatch/index.vue?===
21:          :sort-order="column.remoteSort ? getSortOrder(column.prop) : null"
22:          :on-sort="handleRemoteSort">
155:        { type: 'text', label: '踏勘对象数', prop: 'surveyObjectNum', remoteSort: true },
157:        { type: 'text', label: '总金额(元)', prop: 'totalAmount', formatter: 'amountFormatter', remoteSort: true },
159:        { type: 'text', label: '派单滞留天数', prop: STAY_DAYS_PROP, remoteSort: true },
160:        { type: 'text', label: '踏勘派单时间', prop: 'dispatchTime', remoteSort: true },
===defined in listMixins?===
(none above = undefined)

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
===GLOBAL: files with sort-order=getSortOrder binding===
src/views/maintenance/budget/index.vue
src/views/maintenance/dispatch/index.vue

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: Two files remain with the buggy pattern: `dispatch/index.vue` (bug 7357) and `budget/index.vue`. Let me check budget and scan for any other variants of undefined sort bindings.
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: Root cause and global scope are now clear:
- **Bug 7357** (`dispatch/index.vue`): `:sort-order`/`:on-sort` bind undefined `getSortOrder`/`handleRemoteSort` → render-time ReferenceError → blank page. Same as prior fixes `final/index.vue` (bug 7329) and `fundAudit/index.vue`.
- **Global screen**: `budget/index.vue` has the identical broken binding. `BankAccountTable.vue` defines both methods legitimately → not affected.

Let me set up the work plan and attempt browser reproduction (required before writing the fix plan).

<!-- MEMORY_FIELDS
{
  "event_name": "dispatch_bug_diagnosis",
  "goal": "Diagnose dispatch blank page",
  "summary": "On 2026-12-08, ZenTao bug 7357's blank page in src/views/maintenance/dispatch/index.vue was confirmed to share the same root cause: zs-table-column binds getSortOrder and handleRemoteSort, which are undefined in the mixin (including listMixins), causing a render-time error; remoteSort columns include surveyObjectNum, totalAmount, STAY_DAYS_PROP, and dispatchTime.",
  "ranges": "21-27,38",
  "source_extraction_id": "6fb76251e7164122b58b60fbb2c2aceb",
  "version": 1,
  "memory_type": "events"
}
-->