---
decision_id: estate-manage-v3/common-api-66f9c2e8-config
source_repo: estate-manage-v3/common-api
commit_sha: 66f9c2e8b3a60c92ef246816db0e34f387da4ab7
created: 2026-03-25
dedup_key: config:9fea860ac73e7f80
memory_type: config
---

# config(autoconfigure): 添加消息配置类到自动配置导入列表



- 将 MsgConfig 配置类添加到 Spring Boot 自动配置导入文件中
- 确保消息模块的配置能够在应用启动时正确加载
- 维护自动配置依赖的完整性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->