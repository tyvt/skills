---
audit_status: valid
last_checked: 2026-11-28T10:25:53+08:00
verdict_note: border-top- 1px solid #f0f0f0 命中10处，list-card .el-table 表头顶边线可核。
---
- 在 `src/styles/index.scss` 的 `.list-card .el-table` 添加 `border-top: 1px solid #f0f0f0` 补全表头顶边线
- 底边由分页或 `--bottom-spacing` 处理避免重复
- 涉及文件：pubCommunityBook/index.vue、ListTemplate.js、fix-list-card.cjs、zs-table.vue、zs-pagination.vue、main.js、index.scss、element-ui.scss
- 验证证据：extracted source=cursor session=8f0041b7-35e6-4421-924f-f18b978da4be

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "el_table_top_border",
  "source_extraction_id": "dbe48acde65445a887f08359a50f0418",
  "version": 1,
  "memory_type": "preferences"
}
-->