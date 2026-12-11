# 月报统计多标签页可输入标记映射（苏住房G）
苏住房G 月报统计在 bug#5494 隐藏「本年新增」后只保留 monthValue/historyValue 两列，并通过 STAT_VALUE_TO_EDITABLE 映射取当前列的可输入标记。

## 映射与取值实现
- `monthlyReport.js` 定义 `STAT_VALUE_TO_EDITABLE = { monthValue: 'monthEditable', historyValue: 'historyEditable' }`，注释标明 bug#5494「本年新增」已隐藏、不再有 yearValue。
- `buildStatTableRows(items, valueKey = 'monthValue')` 按 `valueKey` 取列：`editableKey = STAT_VALUE_TO_EDITABLE[valueKey] || 'monthEditable'`，局部 `extractValue` 以 `obj ? obj[valueKey] ?? null : null` 解包 `regionValues` 与 `total`。
- 返回行用 `monthEditable` 字段承载「当前 tab 对应列」的可输入标记（`toBool(leaf[editableKey], true)`），供单元格渲染与列宽计算复用。
- `validateLeafValues` 用 fieldConfig 校验 `monthValue`（本月数据/monthEditable/monthRequired）与 `historyValue`（历史累计/historyEditable/historyRequired）；`remark` 超过 1000 字符报错。
- `formatStatMonthCell(value, monthEditable)` 在值为空且 `monthEditable === false` 时返回 `/`。

## 关联文件与用法
- `zhi2-web-admin/src/utils/monthlyReport.js`：`validateLeafValues`、`formatStatCell`、`formatStatMonthCell`、`STAT_VALUE_TO_EDITABLE`、`buildStatTableRows`、`resolveFillInstruction`、`formatItemNameWithUnit`、`buildHierarchyCells`。
- `src/pages/monthly-report/form.vue`：校验处判断 `leaf.monthEditable !== false && leaf.monthRequired !== false` 及 `leaf.historyEditable !== false && leaf.historyRequired !== false`；渲染处用 `v-if="g.leaf.monthEditable !== false"` 与 `v-if="g.leaf.historyEditable !== false"` 控制字段显示。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "monthly_report_tabs",
  "source_extraction_id": "283aacc83d564733b8a60cd54176064d",
  "version": 1,
  "memory_type": "entities"
}
-->