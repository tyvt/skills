---
decision_id: estate-manage/data-property-856e2bc2
source_repo: estate-manage/data-property
commit_sha: 856e2bc2a5be4a2008d993f2487faa097bfe54cc
created: 2026-02-28
dedup_key: e34387ce23d3a7bb
---

# fix(allocation): 修复资金支用申请的幂等性和金额校验问题

决策背景：命中决策信号 幂等。

- 添加幂等性校验，避免重复支取操作
- 实现支用申请清册金额一致性校验
- 验证分摊清册金额合法性，防止负数金额
- 校验支取清册各项金额计算逻辑
- 确保总金额、专户金额、自筹金额、本金利息金额匹配验证


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->