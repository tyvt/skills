---
audit_status: valid
last_checked: 2026-11-29T13:28:34+08:00
verdict_note: 江阴 dataEntryDetail/index.vue 实机含 COUNT_PROPS 且已无 enterpriseEntryCount，与'移除该列及合计逻辑'一致。
---
# 物业企业录入情况统计前端移除表格列
江阴侧无法统计物业企业录入情况，前端移除 dataEntryDetail 表格列并清理合计逻辑。

## 问题背景
- 江阴侧无法统计物业企业录入情况，原 dataEntryDetail 表格列及合计逻辑失去意义
- 该页面此前已有 bug 4637 临时修复（注释隐藏列），本次改为正式删除并清理相关代码

## 修改内容
- 修改 zhi2-web-admin/src/views/property/dataEntryDetail/index.vue，删除该列及子列
- 从 COUNT_PROPS、RATE_CONFIG 移除 enterpriseEntryCount、enterpriseEntryRate
- 导出接口 /property/dataEntryDetail/export 若含该列需后端同步调整

## 验证与归属
- 验证证据：extracted source=cursor project=江阴公共收益
- 验证证据：src=江阴公共收益/001.md
- 涉及文件：zhi2-web-admin/src/views/property/dataEntryDetail/index.vue
- 所属项目：江阴公共收益；来源会话：b9b7af23-2eb0-46dd-a358-fe3486c2fad1；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "remove_dataentry_column",
  "source_extraction_id": "093c8be28c6a4c9988e8db5806ecd9bf",
  "version": 2,
  "memory_type": "entities"
}
-->