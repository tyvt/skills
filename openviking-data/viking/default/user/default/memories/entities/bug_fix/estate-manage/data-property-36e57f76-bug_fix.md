---
decision_id: estate-manage/data-property-36e57f76-bug_fix
source_repo: estate-manage/data-property
commit_sha: 36e57f76cd3c8a31a2072d7727d7890f58e02ee7
created: 2026-02-03
dedup_key: bug_fix:7797107c9b7d7f5c
memory_type: bug_fix
---

# fix(data): 修复数据查询中缺少状态过滤条件的问题



- 在FeeCustomTypeGrpObjServiceImpl中为分页查询和详情查询添加有效状态过滤
- 在FeeCustomTypeGrpServiceImpl中为分页查询和详情查询添加有效状态过滤
- 在FeeCustomTypeServiceImpl中为分页查询添加有效状态过滤
- 在FundWithdrawApplyMapper.xml的多个SQL查询中添加THE_STATE = '0'条件
- 在FundWithdrawApplyServiceImpl中为各类查询添加有效状态过滤条件
- 在FundWithdrawScopeServiceImpl中为分页查询和详情查询添加有效状态过滤
- 修复FundWithdrawApplyServiceImpl中的注释错误（费用类型实际用动金额）
- 在所有新增方法中设置实体状态为有效状态

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->