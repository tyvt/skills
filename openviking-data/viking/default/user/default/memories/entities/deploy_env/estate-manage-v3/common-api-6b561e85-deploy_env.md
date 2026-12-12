---
decision_id: estate-manage-v3/common-api-6b561e85-deploy_env
source_repo: estate-manage-v3/common-api
commit_sha: 6b561e85d29ce1742f5aeac5df9b092744aa8f40
created: 2026-03-24
dedup_key: deploy_env:e9228c8426b9c01e
memory_type: deploy_env
---

# chore(build): 更新pom.xml优化依赖和构建配置



- 移除spring-cloud及相关依赖管理配置，简化依赖管理
- 调整内部工具类依赖artifactId为common-utils
- 新增Spring Boot Starter、Spring Cloud OpenFeign和Lombok依赖
- 删除Jakarta XML Bind和Activation相关依赖
- 配置Maven编译插件指定Java版本为21
- 添加Maven发布插件配置，启用Nexus发布功能
- 配置Maven Jar插件Manifest，设置classpathPrefix为lib/
- 新增Spring Boot Maven插件和Maven依赖插件配置
- 添加公共仓库和插件仓库的详细Nexus地址及名称
- 新增发布配置profile和distributionManagement配置用于Nexus发布

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->