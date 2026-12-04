# 楼盘表 UI 对齐（code.html 基准）
2026-12-02 以 `code.html` 为唯一基准推进苏州市房地产监测V3楼盘表 UI100% 对齐；房号与页签细节另见独立前端任务记忆。

## 目标与当前状态
- 目标：边框线、单元格背景色、间距和房号主题色 UI 100% 对齐 `code.html`；用户豁免截图验证，完成后仅口头回报，不主动提交/推送/部署。
- 用户后续反馈「楼盘表没有边框线」；当前 `.fp-room` 有 `1px solid #eef0f4` 右/下边框但颜色极浅、几乎不可见，待按 `code.html` 原型确认基准色/线型后加深或补全，改完 build 并请用户实机确认。
- 交接文档第4节待办含定位「网签合同-楼盘表」页（1102验证小区，房号301/302仍灰色）改 `#1349ae`、复核 `.list-card{padding:14px}`；新增所有单元格高度统一诉求，合同网签页红箭头指向23层/22层高度差异。
- On 2026-12-02 the user provided the `code.html` design mockup as the sole UI-alignment baseline: `C:/Users/Administrator/Documents/WXWork/1688857831856144/Cache/File/2026-12/code.html` (474KB / 10394 lines). It is outside the repo but available locally, resolving the earlier uncertainty that the prototype might have been deleted.

## 关键改动
- 2026-12-02 08:46 hop=2 接手后完成房号空卡 `#1349ae`、`min-height:124px`、tab 分段样式与激活色 `:deep` 提权、ProcessFloorPlan.vue 回滚、eslint/build EXIT=0。
- 行高根因：`unified-floor-plan.scss:54` 的 `.fp-row{grid-auto-rows:minmax(48px,auto)}` 让有金额行高、仅房号行矮；`PayFloorPlan` 的 `min-height:124px` 只约束下限；改公共 scss 会让选房/签订页小格子一起变大，用户确认实施并明确「所有统一组件入口」改公共 scss。
- 行高方案评审结果为 PASS 82、0 个 P0、3 个 P1（buildingSummary 兜底、124px 含义、公共样式影响范围）；`unified-floor-plan.scss:52-56` 改为 `124px`，保留 `.fp-row-head` 44px 与 `.is-fill` 100% 特例；`PayFloorPlan.vue:452-455` 同步 124px，消除编译产物残留。
- `projectManagement/buildingTable/index.vue:21-22,33` 删除「项目名称」标签与项目名，追加 `<span class="fp-bld-summary">`；`buildingSummary` 按当前楼幢 label、去重单元名、共 M 套派生并随切楼幢更新，格式为 `N#楼 · 一单元 · 共 M 套`（单元名为空时只显示楼幢+套数，多单元用顿号连接）。
- 用户确认激活 tab 主题色已在本地 vite 验证通过；接手待办还包括不重启 vite 在 localhost:8082 确认激活 tab 色、工具条去项目名并追加楼幢汇总、改动后 `npx eslint` + `npm run build`。

## 验证与工具限制
- eslint 对相关 `.vue` 运行通过、`npm run build` EXIT=0；编译产物中 `minmax(48px,auto)` 消失、`124px` 出现 2 处；仅存量 Sass @import 弃用告警。
- ESLint 不能直接解析 `.scss` 的报错属用法问题非代码缺陷；task-watchdog 脚本不在仓库内，build 改后台 job 跑；新浏览器会话为未登录 about:blank，未重复开浏览器。
- 本次未出验证图、未提交、未推送、未禅道回写；实机确认由用户在 localhost:8082（vite 未重启）进行。

## 外层整体边框（hop5 完成）
- 2026-12-02 hop=5 完成新需求「外层整体的边框线也要加一下」：在 `contractMainInfo/index.vue` 预售合同签订页新增 `.fp-outer-frame` wrapper，只包裹「项目名称工具条 `.floorplan-toolbar` + 楼盘表格子 `.floor-plan-panel`」，不含页签，与列表视图 `v-if="isListView"` 互斥。
- 样式：`.fp-outer-frame` 加 `padding:14px` + `border:1px solid #e9ecf2` + `border-radius:6px`；内层 14px 留白避免与 `.fp-grid` 外框贴边成双线；`#e9ecf2` 与网格边框同色、低调可见。
- 落点修正：前两次误把边框加在 `.list-card.is-floorplan`（含页签），并把色号从 `#e9ecf2` 改成 `#dcdfe6`（后者是用户此前嫌深、记忆中明确否掉的回头路）；用户「没有线、逻辑不对」的反馈点破落点错误，改为新增 wrapper 只包目标区域。
- 验证：eslint 单文件 EXIT=0、`npm run build` EXIT=0；产物 `contractMainInfo-C9WEzL-Z.css` 含 `.fp-outer-frame[data-v-03a09d29]{padding:14px;border:1px solid #e9ecf2;border-radius:6px}`；用户 localhost:8082 实机确认可见。按交接文档豁免未截图/提交/推送/禅道回写，链路终止。

## Column Layout Decision (2026-12-02)
- The user changed the core assumption: column count is not fixed; at most 4 columns per row, restoring dynamic layout by actual households per floor with an upper limit of 4, and auto-wrapping when a floor has more than 4 households.
- The user confirmed "implement" and explicitly added "auto-wrap when more than 4 households"; this requires changing `floorPlanLayout.js`, so it was added to the plan for a quick re-review.
- Current-state check: `.fp-row` already uses CSS Grid and `.fp-room` is a flex vertical single cell, structurally matching the mockup; the "card whitespace" comes from some padding/gap, so column count and row-height sources still need confirmation.
- `floorColWidth` consumers checked: only `PayFloorPlan.vue:36` explicitly passes `64px`, the other 3 use defaults; PayFloorPlan keeps its 64px unchanged to avoid affecting the payment page's existing look.

<!-- MEMORY_FIELDS
{
  "category": "前端任务",
  "name": "楼盘表UI对齐",
  "source_extraction_id": "691816989bf14e079030d9890bab7b7a",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 8,
  "memory_type": "entities"
}
-->