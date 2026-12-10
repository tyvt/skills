---
decision_id: estate-manage/zhi2-benefit-server-ad80cf92
source_repo: estate-manage/zhi2-benefit-server
commit_sha: ad80cf920f9616d4d52e623d7d6e3f30ace4caa3
created: 2026-05-08
dedup_key: c0ae31ef225419c0
---

# fix(pubBankReceiptApply): 修正监管账户查询条件匹配方式



- 将监管账户查询条件从精确匹配(eq)改为模糊匹配(like)
- 保持与其他账户相关查询条件的一致性
- 解决因精确匹配导致的查询结果不完整问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->