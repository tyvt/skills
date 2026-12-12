---
decision_id: estate-manage/data-property-b5a7dafa-config
source_repo: estate-manage/data-property
commit_sha: b5a7dafa57bfcbedd816e600d2e09da5e378a3e4
created: 2026-04-24
dedup_key: config:e656f7ebc8071cba
memory_type: config
---

# 35603【物管V2.6.X】【技术需求】模块精简 data-property



refactor(data-property): 更新依赖配置

- 在 data-property-api 模块中添加 common-framework-api 依赖
- 移除 service-expand-server 模块中的 data-property-api 依赖
- 统一依赖管理结构，优化模块间依赖关系
- 调整版本号配置以确保依赖一致性
- 重构项目架构以提高模块独立性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->