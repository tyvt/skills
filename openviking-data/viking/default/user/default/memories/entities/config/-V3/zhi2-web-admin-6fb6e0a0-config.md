---
decision_id: -V3/zhi2-web-admin-6fb6e0a0-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 6fb6e0a0d1374e65867b06b7f3b0853d73fb7cdd
created: 2026-09-23
dedup_key: config:a4c1b4f155291060
memory_type: config
---

# refactor: update house limit detail view and limit form mixin



- Enhanced the house limit detail view to include additional fields such as business type and limit removal number.
- Updated the API endpoint for fetching house limit data to filter by project ID.
- Improved the limit form mixin to support batch saving of house limit records with a structured payload.
- Revised form items to include new filtering options for business type and house status.
- Enhanced documentation for API interactions and form handling to ensure clarity and consistency.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->