---
decision_id: -G/zhi2-web-admin-6fc3bb94
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 6fc3bb94dac8b2e77943344f655e220480bf2a36
created: 2026-11-13
dedup_key: 552cd3ad8ecc9456
---

# fix(benefit): bug 6559 资金拨付详情查看态补充「本次支取合同金额」并保留合同维度金额



查看态 contentInfo 的合同分支漏 push noticeAmount，导致编辑时填写的本次支取金额保存后整行消失；
getDetail 用 response.data 整体覆盖表单，未对 haveWithdrawAmount/remainWithdrawAmount/remainExcludeSelf 兜底，导致累计/剩余可用合同金额显示为空。

- contentInfo: 合同分支新增「本次支取合同金额」
- getDetail: 改为合并表单，三字段判空时保留选合同带回的值


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->