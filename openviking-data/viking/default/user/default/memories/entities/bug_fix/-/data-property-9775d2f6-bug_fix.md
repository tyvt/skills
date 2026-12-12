---
decision_id: -/data-property-9775d2f6-bug_fix
source_repo: 苏住房后端/data-property
commit_sha: 9775d2f694a776be79460e4d87fde4af5548c8d7
created: 2026-02-25
dedup_key: bug_fix:9fb82286ab5bfb1c
memory_type: bug_fix
---

# fix(fundWithdraw): 解决资金提取申请中的支付类型验证和查询逻辑问题



- 添加了StringUtils工具类导入以支持空字符串检查
- 为不支持的payType添加了ServiceException异常抛出处理
- 重构了申请类型项目的查询逻辑，使用LambdaQueryWrapper构建更清晰的查询条件
- 为维修费类型添加了特殊的合同编号非空验证条件
- 优化了查询条件过滤，确保只有有效状态的数据被检索

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->