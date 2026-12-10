# 记录 ZS Table Column Width Pattern（记录）

---
audit_status: valid
last_checked: 2026-11-27T17:26:17+08:00
verdict_note: 榆林G depositNotice/company/components/AddDialog.vue存在且用zs-table-column+prop、无固定width，与自适应列宽模式一致。
---
# ZS Table Column Width Pattern
Writing a fixed width on zs-table-column bypasses the component's automatic column width calculation.
## Behavior
- Without explicit width, zs-table-column uses flexible layout, auto-computing min-width from header and content and distributing remaining width equally.
- Manual fixed width overrides the adaptive sizing.
## Usage
- Reference depositNotice/company/components/AddDialog.vue: keep only label and prop to fill dialog and adapt.
- Apply this pattern to avoid unexpected column sizing in maintenance module dialogs.
## Affected Files
- d:/repository/榆林G/zhi2-web-admin/src/views/maintenance/depositRegister/detail.vue
- d:/repository/榆林G/zhi2-web-admin/src/views/maintenance/guaranteeDepositAgreement/detail.vue
- d:/repository/榆林G/zhi2-web-admin/src/views/maintenance/accountSplit/components/accountNameDialog.vue
- d:/repository/榆林G/zhi2-web-admin/src/views/maintenance/guaranteeDepositAccount/index.vue
- d:/repository/榆林G/zhi2-web-admin/src/views/maintenance/guaranteeDeposit/deposit/detail.vue
- d:/repository/榆林G/zhi2-web-admin/src/views/maintenance/guaranteeDeposit/components/detail.vue
- d:/repository/榆林G/zhi2-web-admin/src/views/maintenance/guaranteeDeposit/components/AddDialog.vue
- d:/repository/榆林G/zhi2-web-admin/src/components/zs-select-dialog/zs-select-dialog.vue
## References
- Verification: src=榆林G/002.md
- Source session: ca119077-96d7-4634-b180-497cbdf98617

## 验证与归属
- 所属项目：榆林G
- 验证证据：extracted source=cursor project=榆林G
- 来源会话：ca119077-96d7-4634-b180-497cbdf98617

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zs_table_width",
  "source_extraction_id": "e1c3fbfa59ed434c814aef9091c76c5a",
  "version": 1,
  "memory_type": "entities"
}
-->