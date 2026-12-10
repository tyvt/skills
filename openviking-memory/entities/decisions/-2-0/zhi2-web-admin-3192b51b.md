---
decision_id: -2-0/zhi2-web-admin-3192b51b
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 3192b51bd7d40c43aa47921594bf698d0513521a
created: 2026-01-23
dedup_key: 6749f98b94d61d93
---

# fix(attachmentDraw): 修复标签页显示条件并调整z-index值



修复标签页显示条件从showForm/showAudit/showFile改为基于activeName的判断，避免不必要的渲染
将附件抽屉的z-index从2000调整为3000以确保正确显示层级

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->