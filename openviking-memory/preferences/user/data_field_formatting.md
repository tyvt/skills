---
audit_status: valid
last_checked: 2026-11-28T07:53:28+08:00
verdict_note: amountFormatter(大量)命中真实代码；记忆要求删除formatBillAmountColumn等自定义格式化，该符号真实代码0命中正符合描述。
---
- 申报明细表格普通字段（楼幢号、单元名称等）直接绑定后端字段，不加自定义格式化。
- 金额/面积字段（actualFloorArea、billAmount 等）统一使用 `formatters.amountFormatter`。
- 删除 `formatBillAmountColumn` 等自定义格式化方法与 `billAmountSum` 等字段兜底映射。

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "data_field_formatting",
  "source_extraction_id": "b2ccd8c8a7544a0a964a644555f9bb44",
  "version": 1,
  "memory_type": "preferences"
}
-->