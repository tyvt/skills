---
decision_id: -2-0/zhi2-web-admin-8ce8b461
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 8ce8b46188389faa7ae0216dda5ef5af15cab815
created: 2026-01-27
dedup_key: 6e3ac1109c2e33e5
---

# refactor(表格计算): 使用mathjs库改进数值计算精度



将表格中的数值计算逻辑从原生reduce方法改为使用mathjs库的add和divide方法，提高计算精度并减少浮点数误差

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->