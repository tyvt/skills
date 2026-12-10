# decisionRangeBuildingSelectMixins 住户与全选一致性
Huishan Phase II G 的业主自治全选楼栋 mixin 存在三个一致性缺陷，并记录了针对 `exist` 住户和全选状态的修复约定，适用于共享该 mixin 的多个 RangeTable 组件。

## 审计与范围
- 审计状态有效；最后检查时间为 2026-11-28T14:02:42+08:00；结论：`decisionRangeBuildingSelectMixins.js` 第 250 行包含 `initHouseChecked`，并被混入多个 `DecisionRangeTable` 组件，因此描述为真。
- 项目：Huishan Phase II G；来源会话：da4d5f02-fc36-4e8c-8717-0c4503f50d5e；代码基线：289cc30；验证证据：已提取 source=cursor project=Huishan Phase II G。
- 受影响文件：`autonomy/mixins/decisionRangeBuildingSelectMixins.js`、`zs-select-dialog.vue`、`autonomy/general/components/DecisionRangeTable.vue`、`autonomy/multiply/components/DecisionRangeTable.vue`、`autonomy/election/components/apply/RangeTable.vue`、`autonomy/preparatoryApply/components/preparatoryRangeTable.vue`。
- 评审发现：会话 da4d5f02 评级为 HIGH：“子组件内部状态驱动父组件 computed”、HIGH：“`exist` 住户被标记为选中并进入提交集合”、MEDIUM：“当不存在可选住户时按钮语义不清晰”；`009.md` 也指出同类 `exist` 和 `$refs.treeData` 风险。

## 提交集合问题
- `initHouseChecked` 曾对 `exist==1` 强制设置 `checked='1'`，而 `setData`/`handlePick` 在收集 `checked==1/'1'` 时未排除 `exist`；用户切换某个楼栋后，已在范围内的住户可能再次进入 `batchAdd`。
- 修复：在收集结果的位置添加 `if (house.exist == 1) return`，并且不要为了全选语义将 `exist` 住户标记为选中。

## 全选标签问题
- `isAllBuildingsSelected` 读取 `$refs.dialog?.treeData` 并深层读取 `house.checked`；Vue 2 中子级树的变化可能不会触发父组件 computed 重新渲染，因此标签可能滞后。
- 修复：在 `toggleSelectAllBuildings` 末尾或选择回调中调用 `$forceUpdate()`，或者让对话框 `$emit('selection-change')` 后重新计算，或者将该状态提升到父组件 data。

## 无可选住户
- 当所有住户均为 `exist==1` 或树为空时，computed 值返回 false，但按钮仍显示“全选楼栋”，点击后没有任何效果。
- 修复：添加 `hasSelectableBuildings`，并在没有可选住户时禁用或隐藏按钮。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "decision_range_building_mixin",
  "source_extraction_id": "1fab334e53d746d896da232fe863285e",
  "version": 2,
  "memory_type": "entities"
}
-->