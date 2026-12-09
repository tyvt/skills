# Summary
On 2026-12-09, phase 1 implementation added a "自定义列表显示" button to the ListTemplate.js toolbar with a deduplication guard, and vue-template-compiler reported 0 errors.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited]**: ...`components/global-table-config/global-table-config.vue`；`App.vue:4,10` 挂载；`utils/tableColumnConfig.js` + store table 模块。
16 | - 阶段1 中心注入：改 `mixins/ListTemplate.js:5` 工具栏，加 configButton 渲染且带去重 guard（label==='自定义列表显示' 时不重复）；vue-template-compiler 编译 0 error。
17 | - `mixins/table.js` tableId() 加路由兜底（缺 moduleName/businessName 时按 $route....

<!-- MEMORY_FIELDS
{
  "event_name": "config_button_injected",
  "goal": "Record central button change",
  "summary": "On 2026-12-09, phase 1 implementation added a \"自定义列表显示\" button to the ListTemplate.js toolbar with a deduplication guard, and vue-template-compiler reported 0 errors.",
  "ranges": "13-15",
  "source_extraction_id": "febbda48a4024642a6462bd661e76c5a",
  "version": 1,
  "memory_type": "events"
}
-->