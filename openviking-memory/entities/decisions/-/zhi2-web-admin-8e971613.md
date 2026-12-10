# 记录 Refactor routing and enhance component interactions for building management（记录）

---
decision_id: -/zhi2-web-admin-8e971613
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 8e9716137c4ec9c4b241040ad58c1f971e600e0e
created: 2026-06-23
dedup_key: 9970185a90336596
---

# Refactor routing and enhance component interactions for building management



- Updated routing to redirect to the new '待办任务' (Todo Tasks) component instead of the previous home route.
- Enhanced the `goBack` method in the OperationBtnGroup component to improve navigation logic.
- Added new dialogs for unit and house scope management, improving user interaction for building details.
- Refactored table components to support new dialog functionalities and ensure proper data handling.
- Improved form handling in building detail views to ensure accurate data representation and user experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->