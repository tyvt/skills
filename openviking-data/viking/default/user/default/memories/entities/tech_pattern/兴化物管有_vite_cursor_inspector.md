# 记录 Vite Cursor Vue Inspector（记录）

---
audit_status: valid
last_checked: 2026-11-27T15:11:49+08:00
verdict_note: 兴化物管 package.json 有 vite-plugin-vue-inspector，vite.config.js 有 launchEditor，描述属实
---
# Vite Cursor Vue Inspector
在 vite.config.js 的 dev 模式下，添加 vite-plugin-vue-inspector，并将 launchEditor 设置为 cursor，使 Vue DevTools Open in editor 能在 Cursor 中定位 .vue 源文件。需要预先安装 Cursor CLI 工具。

## 配置
- 在 dev 模式下添加 vite-plugin-vue-inspector 中间件
- 配置 Inspector({ vue: 2, launchEditor: 'cursor' })
- 预先安装 Cursor 命令行工具，用于定位源文件

## 验证与归属
- 验证：提取自 source=cursor session=201b4044-01f8-481f-b99a-865806fff350
- 文件：zhi1-web-admin/vite.config.js, zhi1-web-admin/package.json
- 项目：兴化物管 zhi1-web-admin；代码基线：无

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "vite_cursor_inspector",
  "source_extraction_id": "2df6cf0a466f49eb8a7ddc9e7c5b735d",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "vite_cursor_inspector",
  "source_extraction_id": "2df6cf0a466f49eb8a7ddc9e7c5b735d",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "vite_cursor_inspector",
  "source_extraction_id": "2df6cf0a466f49eb8a7ddc9e7c5b735d",
  "version": 1,
  "memory_type": "entities"
}
-->