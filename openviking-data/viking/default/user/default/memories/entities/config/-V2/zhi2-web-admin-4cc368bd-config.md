---
decision_id: -V2/zhi2-web-admin-4cc368bd-config
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: 4cc368bdf2291d45315a8bb40d4bff1ac2198369
created: 2026-07-22
dedup_key: config:b61dc6f3bc9de679
memory_type: config
---

# Refactor payment channel handling and enhance discount dialog functionality



- Updated `vite.config.js` to enable proxy configuration for the payment API.
- Introduced `paymentChannelIcon.js` to manage payment channel icons based on type and name.
- Modified `PaymentDialog.vue` and `collectionDialog.vue` to utilize the new payment channel icon logic.
- Enhanced `discountDialog.vue` to improve user experience with clearer discount input handling and validation.
- Updated various components to ensure consistent handling of payment and discount functionalities across the application.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->