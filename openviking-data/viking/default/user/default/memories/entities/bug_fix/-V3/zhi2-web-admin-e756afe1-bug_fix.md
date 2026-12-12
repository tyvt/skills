---
decision_id: -V3/zhi2-web-admin-e756afe1-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: e756afe15a6ba9730f2ea05ac76117481743c50d
created: 2026-11-02
dedup_key: bug_fix:30234fe4e6d1dfc0
memory_type: bug_fix
---

# fix(projectManagement): 项目备案总投资/国有投资金额只保留两位小数



- 移除 planinvesTment、prjCountryFee 上的 :dot=6，回落 AmountInput 默认两位小数
- 补充 twoDecimalNumber 校验，拦截超过两位小数的输入与粘贴
- 新增 normalizeInvestmentAmounts，在 getProportion/getForm/detailCallback 归一化模型值
  修复 v-money 只格式化显示值不回写 v-model 导致入库仍为多位小数的问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->