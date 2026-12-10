---
audit_status: valid
last_checked: 2026-12-10T15:13:53+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# 楼盘表应用 UI 恢复（hop11）
2026-12-03 在 zhi3-web-admin 的 floorplan-hop8-ui-align 链路 hop11 中恢复被 2026-12-02 reset 冲掉的楼盘表 UI，涉及三个文件，最终提交前验证卡在用户未说明的问题。

## 范围与口径
- 链路 floorplan-hop8-ui-align 的 hop11 于 2026-12-03 继续；文档记录 hop=10、maxHops=10，但因未完成项非空且用户诉求未达成而继续。
- 目标是恢复 2026-12-02 被 reset 冲掉的三处 UI，仅提交 buildingTable/index.vue、PayFloorPlan.vue、BuildingTableGrid.vue 三个文件。
- 更早合同签订楼盘表 grid 改动 commit 3e2c387ed 已完成并推送，不重做。
- 约束：站点仅 localhost:8103，路由 #/xsht/contractMainInfo/pre，验证门为截图→自检→present+内联→用户确认→提交推送。

## 实现要点
- buildingTable/index.vue：项目名称无 projectName 时隐藏，有时显示 zs-select 下拉，选项形状为 {dictValue, dictLabel}，并新增 .fp-proj-select 样式。
- buildingTable/index.vue：右侧总结 buildingCountText 改为 “N#楼 · 共 N 套”，楼幢筛选工具条补边框与内边距。
- buildingTable/index.vue：列表视图补 14px padding 与边框；PayFloorPlan.vue 工具条补边框与内边距并去底部 margin，使工具条与网格连体。
- BuildingTableGrid.vue：房号改为蓝色 #1349ae 并加粗。

## 验证与未决
- 2026-12-03 计划审核打分 88/100、P0=0；提交命令取消 core.hooksPath=/dev/null，改为正常 hooks，权限异常先修复，不可修复再取豁免留痕。
- 三文件 eslint 0 命中，npm run build exit 0；构建仅有与基线一致的 Sass @import 弃用告警。
- 8103 实机从 /buildingTableQuery 的“查看”进入 #/projectmanage/buildingTable?id=...&projectId=990000000000000200；项目信息接口报“服务器异常”但工具条渲染出 1#楼、1#楼 · 共 1 套和 2 个 .fp-room。
- 截图 C:/Users/ADMINI~1/AppData/Local/Temp/floorplan-verify-hop11-clean-20261203-105608.png 自检显示工具条边框、总结新文案、房号 101/102 蓝色加粗、项目名隐藏和 tab 边框。
- 用户选择“还有问题”与“其它”但未给出具体问题；截至 2026-12-03 未 commit/push，也未回写禅道 #3021。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "floorplan_ui_recovery",
  "source_extraction_id": "995f683ca1a44d3f99fe22d418dd58f6",
  "version": 1,
  "memory_type": "entities"
}
-->