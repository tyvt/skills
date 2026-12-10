---
decision_id: estate-manage/data-property-0cc5ecf0
source_repo: estate-manage/data-property
commit_sha: 0cc5ecf05284778cd70a6ea07f0fd26796253fe7
created: 2026-02-03
dedup_key: f2427bb0d73d6705
---

# feat(fundWithdraw): 新增维修项目支用申请功能



- 在ContractGuardListDto中新增feeTypeName字段
- 移除多余导入的QueryWrapper和Facility类
- 在FundWithdrawApplyController中添加权限注解并实现可提支用维修项目列表查询接口
- 更新FundWithdrawApplyMapper.xml中的字段映射和关联查询
- 在FundWithdrawApplyService中定义新的分页查询方法
- 添加项目状态枚举、资金申报服务等必要依赖注入
- 实现资金申报审核备案校验和不同付款类型的阶段限制逻辑
- 完善质保金申请的特殊校验规则，确保为项目最后一笔申请
- 在MaintenanceProjectQueryDto中增加付款类型和申请类型字段
- 修正付款类型枚举值，将首付款改为进度款


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->