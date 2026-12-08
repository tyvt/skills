# Maintenance Account Refund Feature
Product 2.0 built the maintenance fund account refund application feature according to existing specifications, including a list page, a detail page, and several components.

## File Structure
- `zhi2-web-admin/src/views/maintenance/accRefund/index.vue` is the list page.
- `detail.vue` is the detail/form page.
- `components/AccountRefundTable.vue` is the account refund list/refund details table.
- `components/HistoryRefundNoticeDialog.vue` selects a historical refund notice.

## Components
- `components/AccountRefundDialog.vue` edits or views an account refund.
- `components/TradeDetailTable.vue` shows refund accounting details.
- `components/TradeDetailDialog.vue` views accounting details.

## Functionality
- The list API is GET `/maintenance/accRefund/apply/page`, supporting keyword, refund application type, and business status queries; export is POST `/maintenance/accRefund/apply/export`.
- The detail page basic information includes the property management region, account type (owner basic account / elevator fire special fund account), disbursement account and automatically populated fields; refund application information includes refund type.

## Verification And Ownership
- Audit status was valid and last checked at 2026-11-27T00:14:25+08:00; the verdict confirmed that `AccountRefundTable.vue` and `HistoryRefundNoticeDialog.vue` exist under `src/views/maintenance/accRefund/` and that the refund file structure is true.
- Verification evidence was extracted from cursor, project Product 2.0; the source session was f23a2459-353c-41d6-93aa-1abf998360f7 and code baseline was none.
- Involved files are `index.vue`, `detail.vue`, `AccountRefundTable.vue`, and `HistoryRefundNoticeDialog.vue`; the project is Product 2.0.


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "maintenance_acc_refund_feature",
  "source_extraction_id": "9c19a35e18d1466bacb3d6991e801952",
  "version": 2,
  "memory_type": "entities"
}
-->