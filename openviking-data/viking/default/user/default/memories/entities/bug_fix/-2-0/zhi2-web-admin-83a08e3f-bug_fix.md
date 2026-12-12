---
decision_id: -2-0/zhi2-web-admin-83a08e3f-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 83a08e3f5410b7fe79f33b50719a03ab5c77c3ac
created: 2026-01-15
dedup_key: bug_fix:783a31716b344b9d
memory_type: bug_fix
---

# fix: 修复申报选项和分值打分的条件渲染问题



修复了在detail.vue中申报选项和分值打分的条件渲染逻辑错误，确保在不同inputType下正确显示对应的表单控件。同时调整了verifiedItemListTransfored的赋值逻辑，使其与itemList保持同步。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->