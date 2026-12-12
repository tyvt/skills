---
decision_id: -V3/zhi2-web-admin-ad2319ce-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: ad2319ce437f35ed7e372e61f08ee0512ae0cafc
created: 2026-11-03
dedup_key: bug_fix:c058770ab67b0dfd
memory_type: bug_fix
source_issue: 6078
---

# fix(priceFiling): 市级价格备案备案记录去掉「已阅」选项 (bug 6078)



已阅操作不在后端允许范围内，仅支持通过/退回；按需求去掉该选项及对应处理分支。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->