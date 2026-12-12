---
decision_id: estate-manage-v3/data-property-f42b9f96-deploy_env
source_repo: estate-manage-v3/data-property
commit_sha: f42b9f96974655bb2960f7e8be093b145f42151b
created: 2026-03-20
dedup_key: deploy_env:5acc2cfbd6991c86
memory_type: deploy_env
---

# chore(build): 优化项目配置与初始化脚本



- 修改服务端口号从9211到9212
- 调整SpringBoot扫描包路径及相关配置
- 删除company模块的Liquibase变更日志，合并进主Liquibase配置
- Liquibase初始化SQL新增company和maintenance模块的初始化脚本加载
- 修正Mybatis Mapper XML中返回类型包路径
- 升级common-framework版本至2.5.0-SNAPSHOT
- 移除并重构Spring Cloud Alibaba和Seata相关依赖配置
- 新增Git Commit ID Maven插件配置，集成Git信息到构建产物
- 新增maintenance模块数据库初始化SQL脚本，添加多张表及字段定义
- 添加完整的application.yml和备份配置文件，完善项目配置管理
- 新增Maven仓库地址和发布仓库配置，支持内部私服依赖管理

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->