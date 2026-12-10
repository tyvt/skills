# Zentao 3021 实现
本记录记载了任务 3021 的 floorplan padding 和 public grid 统一相关的审计与代码重构。

## 审计
- 在 6 个 floorplan 条目中，已有 5 个使用 `UnifiedFloorPlanGrid`：BuildingTableGrid.vue 用于项目 floorplan，FloorPlanPanel.vue 用于预售签约，chooseHouseDialog 用于选房，PayFloorPlan.vue 同时用于 contractView 和资金监管通知。
- 唯一的例外是 Analytics → Developer Archive → Contract Signing 下的 `ProcessFloorPlan.vue`，它使用自写的 `.fp-table`/`.room` 标记（注释：“Zentao 2749 prototype table style”），没有 `unified-floor-plan.scss`，并且用 180px×92px 的房间卡片而不是 CSS Grid；这是 P1 遗留项“ProcessFloorPlan SCSS 统一未完成”。
- 贴边问题的根因是 `index.scss:1589` 处的全局 `.list-card { padding: 0 }`；列表视图必须保持 edge-to-edge，因此修复仅应用于 floorplan mode。
- 统一基础 `src/views/components/floorPlan/`（UnifiedFloorPlanGrid.vue、unified-floor-plan.scss、floorPlanLayout.js）接受带有 floorNo/unitId/unitName/roomNo/houseId 的扁平 rooms，以及 cell slot 和 cell-class-fn；ProcessFloorPlan 最初嵌套为 floors→unitHouses→tlpHouses，并具有 price/contract/fund modes。

## 重构
- 三个页面给 `.list-card` 添加了 `is-floorplan` 和 `padding:14px`；列表视图和共享 grid SCSS 未改动，以避免重复 padding。
- ProcessFloorPlan 的 template/script 使用 `flatRooms` computed property 展平嵌套数据，同时保留 row+house，使现有 slots 和 methods 保持不变。
- ProcessFloorPlan 的旧表格样式被替换为 `::v-deep .fp-room` grid 样式，并保留了原型中的全部三种 mode 状态颜色。
- `UnifiedFloorPlanGrid.vue:128-129` 已在 scoped styles 中导入 `./unified-floor-plan.scss`；父级导入会产生无法命中 child-scoped `.fp-room` 的 dead rules，因此状态颜色被放在 `::v-deep .fp-room` 上，与 PayFloorPlan 和 BuildingTableGrid 保持一致，该偏差已记录在交接第 5 节。
- 逐文件 eslint 已通过，ESLINT_EXIT=0，4 个文件中没有新增命中；`vite.config.js` 和 `public/version.json` 已干净还原，子模块中仅剩 4 个任务改动文件；audit/Zentao 检查、计划评审/确认、3 个文件的 padding 修改、ProcessFloorPlan 重构和 4 个文件的 eslint 未重新运行。

<!-- MEMORY_FIELDS
{
  "category": "event_record",
  "name": "zentao3021_implementation",
  "source_extraction_id": "9fc4bc9c4099418fb3cbee9369aedd7b",
  "version": 1,
  "memory_type": "entities"
}
-->