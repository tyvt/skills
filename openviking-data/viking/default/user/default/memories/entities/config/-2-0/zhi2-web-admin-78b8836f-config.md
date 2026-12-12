---
decision_id: -2-0/zhi2-web-admin-78b8836f-config
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 78b8836f69bac7e3df5877cbbfcc580be0830284
created: 2026-10-14
dedup_key: config:d81c9aa3d7d0bcd4
memory_type: config
---

# feat: enhance contract type display in VerificationReceipt components



- Updated contractTypeText method to support multi-value dictionaries, allowing for better representation of contract types.
- Modified VerificationReceiptDetailTable to utilize the new contractTypeText method for displaying 'relBusinessType'.
- Improved user experience by ensuring contract types are displayed in a more readable format, separated by commas.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->