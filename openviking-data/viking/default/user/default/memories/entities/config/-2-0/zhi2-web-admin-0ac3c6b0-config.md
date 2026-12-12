---
decision_id: -2-0/zhi2-web-admin-0ac3c6b0-config
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 0ac3c6b0f8cb39e61af00c2323e86e477a679b7a
created: 2026-10-16
dedup_key: config:9812cbe939c03f7a
memory_type: config
---

# refactor: enhance dictionary initialization in VerificationReceipt components



- Improved the initialization logic for contract type dictionaries by adding support for the PUB_LEASE_CONTRACT_TYPE.
- Merged data from multiple sources to streamline the handling of contract types.
- Updated the isIncome method to trigger dictionary initialization when income status changes.
- Ensured loading state management for dictionary data to prevent redundant requests.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->