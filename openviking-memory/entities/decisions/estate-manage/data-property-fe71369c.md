---
decision_id: estate-manage/data-property-fe71369c
source_repo: estate-manage/data-property
commit_sha: fe71369cca9b99bd82614c373c57d4a2a8b0cc5e
created: 2026-03-04
dedup_key: 13cacd2556b71cb0
---

# refactor(fundWithdraw): 优化资金提取范围查询逻辑



- 移除未使用的 FundWithdrawApplyService 导入
- 添加 MaintenanceApply 和 PageUtil 相关导入
- 重构 list 方法实现，改为先查询全部数据再内存处理
- 新增 listAllByQuery 方法用于获取所有有效分摊清册
- 新增 filterVoList 方法用于条件过滤 VO 列表
- 新增 HouseKey 内部类用于楼幢单元户室分组
- 实现 mergeVoList 方法合并相同楼幢单元户室数据
- 添加 mergeTwoVo 方法用于合并两个 VO 对象
- 优化 fillVoList 方法，增加设施名称信息填充
- 删除已废弃的 getPage 内存分页辅助方法
- 在 FundWithdrawScopeVo 中添加 facilityName 字段


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->