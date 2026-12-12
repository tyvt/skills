---
decision_id: -V3/zhi2-web-admin-c655018d-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: c655018d8d9f63caf6e97e67daebd893c8c82413
created: 2026-10-21
dedup_key: config:a5800fb00a8d07e6
memory_type: config
---

# feat(institutionRegister): enhance registration form and appendix handling



- Updated the institution registration form to include a new platform usage agreement dialog, ensuring users acknowledge the terms before proceeding.
- Introduced validation for business scope input, limiting it to 200 characters and displaying a warning tip for user guidance.
- Refactored appendix upload logic to decouple file type and size constraints from backend configurations, improving flexibility and user experience.
- Enhanced test cases to reflect changes in the registration process, ensuring proper validation and visibility of required fields based on admin type.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->