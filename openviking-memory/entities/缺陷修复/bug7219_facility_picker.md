# 禅道 7219 报修设施设备占位点击无响应
这是禅道 7219 关于报修提交页「报修设施设备」占位文案点击无响应的缺陷修复记录。

## 问题与根因
- 2026-12-03 禅道 7219：报修提交页点「报修设施设备」占位文案无响应、箭头可点。
- 根因 `.facility-picker` 带 `@tap="chooseFacility"` 却包裹 `disabled` 的 `<input>`，H5 下 disabled input 吞 tap，而「所在房屋」用 `<span>` 可点。
- 页面从 localStorage 读 `repair_category`、从 URL 读 `complexId`；本地后端 127.0.0.1:8080 不可用，test 8182 用远端网关且共享同一 dist。

## 修复与构建
- 计划经 plan_review 通过（84/100）、用户确认；修复落地 `submit.vue` 模板/样式，占位改为 `<span class="facility-placeholder">` 并移除 `facility-input`（仅目标文件 3 处）。
- 基线及改后 `npm run build` 均通过、无残留。

## 验证情况
- 实机验证（390x844 视口）点占位已触发 `chooseFacility`（弹「请先选择您所在的房屋」toast 证明 tap 到达父级）；因已 seed localStorage，`complexId` 分支未走、真实跳转未验证。
- 状态：已修复并构建、部分验证通过；未提交推送、未回写禅道、未出全页截图、未经用户最终确认，待下一跳续做。

## 交接
- 达 1.00M 硬交接，hop=1/10、chain_id=`bug7219报修设施设备占位文案点击无响应`。
- 交接文档 `D:\plan\物业手持B端\HANDOFF-CHAIN-bug7219报修设施设备占位文案点击无响应-hop1-20261203-1345.md`，下一跳 `new_once` 于 2026-12-03 13:40:32 +08:00。


<!-- MEMORY_FIELDS
{
  "category": "缺陷修复",
  "name": "bug7219_facility_picker",
  "source_extraction_ids": [
    "c8bbf425d48247e496d0f81cbbf93354",
    "d8e6401ac0de4bcda940b88f5e81ecbf"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->