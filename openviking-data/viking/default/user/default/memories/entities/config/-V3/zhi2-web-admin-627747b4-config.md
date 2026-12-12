---
decision_id: -V3/zhi2-web-admin-627747b4-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 627747b4bc8e797049fabb1746286aa1625a3ec9
created: 2026-09-20
dedup_key: config:e543f809718df5b5
memory_type: config
---

# feat: enhance institution registration flow with API response validation and new lease registration option



- Updated institution registration tests to validate API responses for steps 1 to 4, ensuring correct organType and busCode are checked.
- Introduced a new lease registration option in the OrgTypeDialog component, allowing users to select '租赁机构注册'.
- Refactored institution registration components to utilize a centralized organType context for improved consistency across the registration process.
- Enhanced the institution registration page to support dynamic busCode handling based on the selected organ type.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->