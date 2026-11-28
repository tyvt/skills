---
audit_status: valid
last_checked: 2026-11-28T20:26:39+08:00
verdict_note: dayjs 经 index.html script 以 UMD 加载，与禁用 SFC import dayjs、改用全局实例的规则一致
---
- Forbid `import dayjs` in Vue SFCs; Rollup bundles it into an ESM chunk that overrides the UMD `dayjs.min.js` loaded via `<script>` in index.html.
- Use the global `Vue.prototype.dayjs` instance mounted in main.js instead of importing dayjs locally.
- Applies to the Xinghua property management (兴化物管) zhi1-web-admin project.

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "dayjs_import_ban",
  "source_extraction_id": "dfed095b4ba749ebb4b9c32e8aad66f8",
  "version": 1,
  "memory_type": "preferences"
}
-->