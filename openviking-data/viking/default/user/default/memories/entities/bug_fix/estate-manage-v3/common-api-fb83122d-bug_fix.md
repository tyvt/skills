---
decision_id: estate-manage-v3/common-api-fb83122d-bug_fix
source_repo: estate-manage-v3/common-api
commit_sha: fb83122d3ec6838c85f03a241c390bdd0472ca34
created: 2026-03-19
dedup_key: bug_fix:5dbe9d2b82a09cca
memory_type: bug_fix
---

# feat(company): 新增企业机构授权查询功能



- 添加 CompanyRecordAuthPageQuery 查询对象类
- 集成 Swagger API 文档注解支持
- 添加日期时间格式化注解配置
- 定义企业名称、表单状态、时间范围等查询字段
- 配置关键词、分支机构、企业类型等筛选条件
- 添加行政区域代码查询参数

fix(fallback): 修复外部统一业务服务降级工厂配置

- 将 RemoteExternalUnifiedBusinessService 的 fallback 工厂
- 从 RemoteExternalBlockchainFallbackFactory 替换为
- RemoteExternalUnifiedBusinessFallbackFactory
- 更新 spring.factories 中的自动配置导入列表
- 确保服务降级机制正确绑定到对应的服务接口

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->