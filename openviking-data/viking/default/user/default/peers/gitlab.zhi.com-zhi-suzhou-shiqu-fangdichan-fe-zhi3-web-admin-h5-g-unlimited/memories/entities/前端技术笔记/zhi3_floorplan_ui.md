# zhi3 楼盘表 UI100% 对齐规格与房号字号落点
zhi3-web-admin-h5 楼盘表按 code.html 原型做 UI100% 对齐，房号字号分散在三套独立组件；以下规格均经用户实机确认。

## 已确认 UI 规格
- 房号主题色 `#1349ae`；格子 124px 等高。
- tab 为分段控件，激活字用主题色（用户已验证 OK）。
- 工具条去掉项目名，楼幢汇总显示 `1#楼 · 一单元 · 共 3 套`（用户截图确认）。
- 房号字号统一 34px + font-weight:700，用户确认「可以了」。

## 房号字号三套组件
- 楼盘表应用页：`BuildingTableGrid.vue:101-105` 的 `.grid-room-no`，原本无 font-size 继承 14px，补 34px。
- 网签合同查询页（`contractView`）：`PayFloorPlan.vue:497-503` 的 `.rno`，从 28px 调到 34px；曾误加到 40px，后回滚干净（40px 残留为 0）。
- 合同签订主信息页（`contractMainInfo`）：`FloorPlanPanel.vue` 的 `.fp-room-no`，原本无 font-size 继承 14px，补 34px。

## 易混淆点与验证
- 用户说「合同签订那里字小」指 `contractMainInfo`，不是 `contractView`（网签合同查询），两者用不同房号组件，改错会「看着没变化」。
- `.grid-room-no`、`.rno`、`.fp-room-no` 是三套独立 class，改一个不影响其他；合同签订页房号无独立 class 覆盖，scoped 样式补 font-size 即可命中。
- 验证：eslint EXIT=0、`npm run build` EXIT=0、`dist/assets/*.css` 确认 34px 生效；仅存量 Sass @import 弃用告警。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "前端技术笔记",
  "name": "zhi3_floorplan_ui",
  "source_extraction_id": "6cd2ef148c3a4620b6e2b20c45f1d4fb",
  "version": 1,
  "memory_type": "entities"
}
-->