---
decision_id: -V3/zhi2-web-admin-2280bb89-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 2280bb89f31f27607221178870dac217843e1930
created: 2026-10-14
dedup_key: config:71ed669d516fd686
memory_type: config
---

# feat(operation-btn-group): enhance print functionality and add data-testid support



- Updated the OperationBtnGroup component to include a custom print button with a data-testid attribute for testing purposes.
- Modified the lease contract detail view to integrate the new print functionality, allowing users to print the lease record certificate directly.
- Implemented a method to handle the printing of the certificate, ensuring it only triggers when the certificate is available, improving user feedback and experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->