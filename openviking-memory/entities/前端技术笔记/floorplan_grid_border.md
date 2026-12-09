# 楼盘表网格边框补全
合同签订页与楼盘表应用页的 UnifiedFloorPlanGrid 网格边框曾不可见且出现重复双线，已修基础格线、签字态覆盖色、网格外框并消除重复边框；2026-12-02 又补项目名称行下分隔线与整体外框连接。

## 结构与根因
- 楼盘表应用页 buildingTable 与预售合同签订页 contractMainInfo 都经 UnifiedFloorPlanGrid → .fp-room 渲染；合同页实际是 FloorPlanPanel 的 sign 状态，不是 buildingTable。
- 格线由 unified-floor-plan.scss 的 .fp-room / .fp-floor-cell 控制，基础色 #eef0f4 近白导致「没有边框线」；格子仅有 border-right + border-bottom，天然缺上框与左框，整表外框需给 .fp-grid 容器补 border-top/border-left。
- 2026-12-02 双线根因：.floor-plan-scroll 四边 border + .fp-grid 的 top/left + 格子 right/bottom 三层叠加，四条边全成双线；用户明确「不是深浅的问题，是边框线重复」。
- 消除双线：删除 .floor-plan-scroll 四边 border（仅留 border-radius），让 .fp-grid 的 top/left + 格子的 right/bottom 闭合成唯一一圈线。

## 签字态与色值
- 合同签订页 mode="sign" → isSignMode=true → 格子带 .fp-room--sign.is-available/.is-sold；其 border-color #7fd8a4（绿底 #c9f2da）/#d3d8df（灰底 #e4e7ec）优先级更高，掩盖基础色改动，需同步调深为 #5fb98a / #b8c0cb。
- 合同页 mode="sign" 的高特异性 border-color 覆盖是第一次改基础边框「看着没变化」的原因；2026-12-02 已将 .fp-room/.fp-floor-cell 及 .fp-room--sign.is-available/.is-sold 状态边框加深，避免近背景色看不见。
- 网格线色 #dcdfe6 → 按用户反馈调浅到 #e4e7ed（用户称太深）→ #e9ecf2；#e9ecf2 时用户只纠正焦点为「重复」未再评深浅，颜色保留 #e9ecf2 并经实机确认通过。
- 工具栏/按钮的 #eef0f4 保持不变；所属项目：苏州市房地产监测V3（zhi2-web-admin）。

## 外层与分隔线
- 早期用户新需求「外层整体的边框线也要加一下」：给包裹工具条+表格/格子整块的外层容器加边框，须与内层 .fp-grid 外框留 padding 避免贴边双线；疑似落点 .list-card.is-floorplan（index.scss:1586，现为极浅 #f0f0f0），最终保留 `.fp-outer-frame` 整体外框。
- 2026-12-02 用户澄清整体外框已存在，真正缺的是「项目名称」行下方横线；该行含下拉、楼幢按钮、统计、图例，设计图中横线位于其下、「一单元」标题上方；早期参考设计图中格子为独立小卡片、格子间有间隙。
- 像素取样：设计图 y=378 与 y=418 均为 rgb(229,230,235)=#e5e6eb；y=378 是项目名称行下分隔线，y=418 是一单元标题下/格子顶部线，用户要的是 y=378。
- 已给 .floorplan-toolbar 加 border-bottom:1px solid #e5e6eb；产物 contractMainInfo-BXJKHG84.css count=1。用户反馈线未接外框后，因工具条在 .fp-outer-frame 14px padding 内两端缩进，改负 margin 抵消 padding 并等量加回 padding，产物 contractMainInfo-CscSGAxC.css count=1，eslint/build 均 0；用户选择「还要调整」但未说明现象，助手停止猜测并询问当前状态。

## UI 对齐与交接
- 2026-12-02 需求升级为整个楼盘表单元格 UI（含背景色、按钮色）与设计稿完全一致，用户发来两张新截图。
- 取样：当前实机 bd3e 与最初参考图 8978 均为可售格 #f4f8ff、签订按钮 #1e69df、不可售/已售 #f2f3f5；带「房信通测试」水印的第二张为可售格 #c9f2da、签订按钮 #0ca059、不可售/已售 #e4e7ec 且有「已售」字。
- 用户澄清绿色图是现在的实现效果、预售状态用绿色正确；三张图在主题/色值/布局上冲突，方向未定前不能再猜色号。
- P0 硬交接：本会话成本 1.03M 越过交接档位，未完成项非空且 hop=6<10；已写 HANDOFF-CHAIN-zentao3021-floorplan-ui100-hop6-20261202-1819.md（9 节，第 5 节含 chain_id/hop=6/maxHops=10，第 4 节列未完成项），下一跳 hop=7 已排程到新会话 session-387d251c（target=new_once，DTSTART 18:20:10 本地，schedule id schedule-7bf61dbe…，prompt 只保留四项；首个 18:19:42 因写文档耗时被拒 not_future）。
- 本跳已落地的 .fp-outer-frame 与 .floorplan-toolbar 下边框是否保留待新方向确认；用户豁免截图/提交/推送/禅道回写未执行。

<!-- MEMORY_FIELDS
{
  "category": "前端技术笔记",
  "name": "floorplan_grid_border",
  "source_extraction_id": "8e60999a88644e878e169c9ebe1bdff2",
  "version": 3,
  "memory_type": "entities"
}
-->