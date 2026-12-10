---
decision_id: estate-manage/data-property-f576f3d9
source_repo: estate-manage/data-property
commit_sha: f576f3d9b847ee130d6e8ccf86c25d0548ae230f
created: 2026-02-10
dedup_key: 4975f49f07097328
---

# fix(fundWithdraw): 修复最终维护费用设置错误的问题



- 修正了fundWithdrawApply.setMaintainFeeFinal方法的参数
- 将feeCustomType.getCostJ()更改为feeCustomType.getAmountJ()
- 确保最终维护费用使用正确的金额字段进行设置


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->