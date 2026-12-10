# Refund Interest Dialog Refactor（记录）
The refund interest dialog was refactored so calculation and confirmation are separate steps and the result table shows multi-column information.

## Interaction Flow
- Parameters: refund interest date and annual interest rate (`annualInterestRate`).
- Calculation: calls `/maintenance/accRefund/detail/calAmountRefund` and shows the result in the dialog table.
- Confirmation: calls `/maintenance/accRefund/detail/refundAmountInterest` to save interest.

## Result Table
- Columns: index, business account, property location, current account balance (yuan), current-year interest (yuan), and post-interest balance (yuan).
- Property location prefers `position`; otherwise it is concatenated from building, unit, and room.

## Related Changes And Diagnosis
- Dialog width changed from 480px to 900px.
- “Interest date” was renamed to “Refund interest date”.
- Calculation and confirmation are no longer a single click that calculates and saves at once.
- Source file: `AccountRefundTable.vue`; validation source was cursor project Product 2.0; source session ID was `fa1e34a2-4bd1-44f4-88bc-016e3ac401d3`.
- Bug 7300 investigation on 2026-12-07 found the dialog wrapper could collapse to width 0 when `fit-content` was set, making the 900×341 content invisible; `zs-dialog.vue` handling of `fit-content`/`zsSize` from commit `089b59e61` was suspected.


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "refund_interest_dialog",
  "source_extraction_id": "bb6d834bfb5a4ce98ea25992a85c3c5a",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "refund_interest_dialog",
  "source_extraction_id": "bb6d834bfb5a4ce98ea25992a85c3c5a",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "refund_interest_dialog",
  "source_extraction_id": "bb6d834bfb5a4ce98ea25992a85c3c5a",
  "version": 2,
  "memory_type": "entities"
}
-->