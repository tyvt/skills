---
decision_id: -/zhi2-web-admin-6b59d312-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 6b59d312d3b435e11fd707f4457daeaedcf17596
created: 2026-09-14
dedup_key: bug_fix:aa768d5a9b181b06
memory_type: bug_fix
---

# fix(zs-dialog): optimize height adjustment logic to prevent unnecessary updates



Enhanced the height adjustment logic in the zs-dialog component to avoid redundant style updates when the target height and scrollable state remain unchanged. This change improves performance by preventing oscillation in the ResizeObserver during content height changes. Additionally, fixed a syntax error in the surveyDialog component's selection change handler for better functionality.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->