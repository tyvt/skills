---
decision_id: estate-manage/zhi2-maintenance-5ed9472c-config
source_repo: estate-manage/zhi2-maintenance
commit_sha: 5ed9472c9f78db71a7512a8b1abfe78affdff6b9
created: 2026-01-15
dedup_key: config:469d1a5cb70e10d5
memory_type: config
---

# feat(database): 添加维修费用明细相关表结构并实现分摊功能



- 新增 MAINTENANCE_FEE_DTL 表存储维修费用明细信息
- 新增 TRIPARTITE_FEE 表存储三方费用数据
- 新增 SHARE_SCOPE 表存储业主分摊清册信息
- 新增 FUND_DECLARE 表存储资金申报审核数据
- 新增 FEE_CUSTOM_TYPE 等相关配置表
- 在 FacilityService 中添加 getByFacilityCode 方法
- 在 TMfAccountService 中添加 selectTMfAccountListByAccountNoList 方法
- 新增 AccountFrozenService 接口用于账户冻结操作
- 新增 AllocationService 及其实现类用于分摊逻辑处理
- 实现维修申请概算阶段的分摊计算功能
- 添加分摊金额分配和账户余额校验逻辑

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->