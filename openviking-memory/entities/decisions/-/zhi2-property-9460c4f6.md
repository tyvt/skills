---
decision_id: -/zhi2-property-9460c4f6
source_repo: 苏住房后端/zhi2-property
commit_sha: 9460c4f6f3460766866f8f97bb3a1bc2ab4bb840
created: 2026-06-17
dedup_key: 1c76a334541f2895
---

# feat(receiptVerification): 扩展支出类可核销通知书查询功能



- 在ReceiptVerificationExpenseNoticeQueryDto中新增用款申请名称、划拨通知书编号、通知书金额、表单状态、通知书状态字段
- 更新关键字搜索注释说明其与allotNoticeNo为二选一条件
- 修改删除逻辑从逐条检查明细改为批量删除相关明细数据
- 扩展查询条件支持按业务状态、通知书状态、用款申请名称、划拨通知书编号、通知书金额进行筛选
- 优化通知书查询逻辑增加多条件判断和过滤功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->