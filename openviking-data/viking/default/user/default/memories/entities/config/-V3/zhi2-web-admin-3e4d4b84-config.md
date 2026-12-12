---
decision_id: -V3/zhi2-web-admin-3e4d4b84-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 3e4d4b840c55d8368683f4c2318d82974f42ce1b
created: 2026-08-24
dedup_key: config:58b266c8a8fd4fb8
memory_type: config
---

# feat(security): implement SM2/SM4/HMAC-SM3 encryption for API communication



- Introduced a new security configuration to enable encryption for all API requests except those in the whitelist.
- Added utilities for key exchange and request/response encryption/decryption.
- Updated HTTP request interceptor to handle encryption for non-whitelisted endpoints, ensuring sensitive data is securely transmitted.
- Created a comprehensive checklist for non-JSON API endpoints requiring encryption adjustments.
- Updated versioning information to reflect the latest changes.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->