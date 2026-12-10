# zhi2-web-admin-64eb6ac4（实体记录）

---
decision_id: -G/zhi2-web-admin-64eb6ac4
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 64eb6ac49c8432fe7ee4182b525f5a8b8de9fb8f
created: 2026-08-13
dedup_key: 23bcc22b0ed425e6
---


# zhi2-web-admin-64eb6ac4

技术记忆（zhi2-web-admin-64eb6ac4）。

# fix(regionBankAuth): update region handling in detail view



- Changed input binding for region name to use `:value` instead of `v-model` for better control.
- Updated validation rules for region code to depend on form state.
- Refactored region synchronization logic from route query parameters to ensure proper initialization of region fields.
- Enhanced data merging to maintain existing region values when updating the form.


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->