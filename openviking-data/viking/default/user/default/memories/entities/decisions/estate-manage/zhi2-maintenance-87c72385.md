---
decision_id: estate-manage/zhi2-maintenance-87c72385
source_repo: estate-manage/zhi2-maintenance
commit_sha: 87c723857f6140e9326b00b886fcf9988c2983cb
created: 2026-04-23
dedup_key: d6630cf6a5cc6fc9
---

# 35603【物管V2.6.X】【技术需求】模块精简 data-property



refactor(facility): 重构设施设备模块为远程服务调用

- 移除本地 FacilityService 依赖，改为使用 RemoteFacilityService 远程服务
- 移除本地 FacilityDefinitionService 依赖，改为使用 RemoteFacilityDefinitionService 远程服务
- 移除本地 FacilityFundAllotService 依赖，改为使用 RemoteFacilityFundAllotService 远程服务
- 更新区块链上传服务中的设施设备相关接口调用方式
- 移除合同保障服务中的本地设施设备查询逻辑
- 优化设施设备领域模型结构，简化数据传输对象
- 删除冗余的 ElevatorAllotRangeDto 和 ElevatorFacilityDto 类
- 调整数据库查询方法为远程服务接口调用方式
- 更新设施设备实体类字段定义，统一数据结构标准

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->