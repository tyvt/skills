---
decision_id: estate-manage/zhi2-maintenance-50ac615b
source_repo: estate-manage/zhi2-maintenance
commit_sha: 50ac615ba662fdb872f38cddc5b5bb6488722b43
created: 2026-10-25
dedup_key: 8069678cd7ca4da5
---

# fix(fund): 修复结算款申请付款账户银行账号显示为账户ID的问题



- updatePayOutAccount 保存付款账户时，PAY_OUT_ACCOUNT 改为取结算账户的银行账号，不再写入结算账户ID
- 结算账户不存在时抛出业务异常提示，避免空指针

禅道 BUG #5655


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->