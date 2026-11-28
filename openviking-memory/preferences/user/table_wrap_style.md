---
audit_status: invalid
last_checked: 2026-11-28T18:13:33+08:00
verdict_note: 无具体项目/文件锚点的样式偏好；white-space-nowrap 与 min-width-140px 无对应源码证据，AGENTS.md 亦无，无法证明。
---
- Prefers data rows and total rows to use `white-space:nowrap` while table header retains wrapping.
- Prefers jurisdiction column to have `min-width:140px` with tooltip single-line display, fixing data row wrapping caused by global `white-space:normal` and `word-break:break-all` on all cells.

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "table_wrap_style",
  "source_extraction_id": "75f0953d723c4431871c6b13366ef0f3",
  "version": 1,
  "memory_type": "preferences"
}
-->