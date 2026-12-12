---
decision_id: estate-manage/data-property-eb9a9fd1-config
source_repo: estate-manage/data-property
commit_sha: eb9a9fd12855b74b6cd3c06bbaeb2a3c1871f556
created: 2026-04-23
dedup_key: config:d4a60045270e3d97
memory_type: config
---

# 35603【物管V2.6.X】【技术需求】模块精简 data-property



refactor(data-property): 统一Feign客户端服务名称配置

- 将所有Remote Service中的硬编码服务名称替换为FeignConstants常量
- 新增FeignConstants类统一管理数据属性服务的服务名称配置
- 所有楼幢、企业、维护等远程调用接口均使用统一的数据属性服务常量
- 提高代码可维护性并减少配置重复
- 避免服务名称不一致导致的潜在问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->