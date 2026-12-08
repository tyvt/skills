# Summary
On 2026-12-07, the assistant proposed option A to remove :sort-order and :on-sort from zhi2-web-admin/src/views/maintenance/fundAudit/index.vue line 22 so the template matches the shared ListTemplate.js. The assistant stated that queryParams currently had no orderBy or sort fields and remote sorting was not wired, so this option would avoid calls to undefined getSortOrder and handleRemoteSort.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
cleaned
session closed

[exit code: 0]
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ...**修复方案（二选一，需你定）**
- A（最小、推荐）：删掉 [L22](<zhi2-web-admin/src/views/maintenance/fundAudit/index.vue#L22>) 的 `:sort-order` 与 `:on-sort`，与共享 `ListTemplate.js` 保持一致——当前 `queryParams` 本就无 `orderBy/sort`，远程排序未接线。
- B（启用远程排序）：按 benefit 模块实现补 `getSortOrder`/`handleRemoteSort` 并给 `queryParams` 加 `orderBy/sort`，需先确认后端支持排序参数。...

<!-- MEMORY_FIELDS
{
  "event_name": "sort_bindings_removal",
  "goal": "Offer binding removal option",
  "summary": "On 2026-12-07, the assistant proposed option A to remove :sort-order and :on-sort from zhi2-web-admin/src/views/maintenance/fundAudit/index.vue line 22 so the template matches the shared ListTemplate.js. The assistant stated that queryParams currently had no orderBy or sort fields and remote sorting was not wired, so this option would avoid calls to undefined getSortOrder and handleRemoteSort.",
  "ranges": "0,9-10",
  "source_extraction_id": "81189b4efa3e4792861448d6ddb4f9d3",
  "version": 1,
  "memory_type": "events"
}
-->