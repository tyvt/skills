---
decision_id: estate-manage/common-framework-8a58d299-config
source_repo: estate-manage/common-framework
commit_sha: 8a58d2994b3bb258e9267c31edd9c5603c402ddf
created: 2026-04-24
dedup_key: config:73dbd9babaf0f82f
memory_type: config
---

# 35603【物管V2.6.X】【技术需求】模块精简 data-property



refactor(dependencies): 重构项目依赖结构并新增房产数据模型

- 将多个服务中的 zhi2-company-api 和 zhi2-building-api 依赖替换为 data-property-api
- 更新 data-property-api 版本至 2.6.1-SNAPSHOT
- 移除 zhi2-unified-api 的重复依赖
- 在 data-property-api 中将 common-utils 和外部 API 依赖设置为 provided 作用域
- 删除 data-property-api 中不必要的 Spring 和 Redisson 版本定义
- 新增 BuildHouseVo、BuildingTree、ComplexDto、UnitHouseVo 等房产相关数据模型类
- 为新实体类添加相应的注解和验证规则配置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->