# 记录 Refactor owner committee worker detail and index views to use account type instead of business type（记录）

---
decision_id: -/zhi2-web-admin-f9684ad3
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: f9684ad369010be5841cb2f77122181c1bda789f
created: 2026-06-29
dedup_key: ad2184172d497aae
---

# Refactor owner committee worker detail and index views to use account type instead of business type

决策背景：命中决策信号 instead of。

- Updated form fields and logic to replace 'businessType' with 'accountType' for improved clarity and consistency.
- Adjusted data fetching and filtering to accommodate new account type definitions.
- Enhanced organization dialog configuration to align with the new account type structure.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->