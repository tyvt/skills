# Summary
On 2026-12-09, table.js was changed so tableId falls back to a unique route-path id when moduleName or businessName is missing, and operationButtons defaults to adding configButton for inherited inline pages.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited]**: ...js` + store table 模块。
16 | - 阶段1 中心注入：改 `mixins/ListTemplate.js:5` 工具栏，加 configButton 渲染且带去重 guard（label==='自定义列表显示' 时不重复）；vue-template-compiler 编译 0 error。
17 | - `mixins/table.js` tableId() 加路由兜底（缺 moduleName/businessName 时按 $route....

<!-- MEMORY_FIELDS
{
  "event_name": "table_fallback_added",
  "goal": "Record table helper changes",
  "summary": "On 2026-12-09, table.js was changed so tableId falls back to a unique route-path id when moduleName or businessName is missing, and operationButtons defaults to adding configButton for inherited inline pages.",
  "ranges": "14-15",
  "source_extraction_id": "febbda48a4024642a6462bd661e76c5a",
  "version": 1,
  "memory_type": "events"
}
-->