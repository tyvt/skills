# zhi2-autonomy（实体记录）


# zhi2-autonomy
一个配置了基于 Nacos 的发现与配置的 Spring Boot 服务。

## 配置
- Tomcat 端口为 9606。
- Spring 应用名为 zhi2-autonomy。
- 激活的 Spring profile 为 dev。
- 允许覆盖 Bean 定义。

## Nacos
- Nacos 发现与配置服务端地址为 nacos.${spring.profiles.active}.zhi.com。
- 发现与配置的 Nacos 命名空间均为 suzhou-yuanqu-benefit。
- 2026-12-08 检查的本地仓库位于 `develop/v2.6.2-yuanqu-wg` 分支。
- Nacos 用户名为 nacos；密码以隐私凭据引用方式保存。
- 配置文件扩展名为 yml。

## 构建
- Maven 构建包含 git-commit-id-plugin，其 execution 为 `get-the-git-infos`、goal 为 `revision`、phase 为 `compile`，用于生成 `git.properties`。

## 共享配置与日志
- 共享配置 data ID 为 application.${spring.cloud.nacos.config.file-extension}、shared-druid.${spring.cloud.nacos.config.file-extension}、shared-redis.${spring.cloud.nacos.config.file-extension} 和 shared-seata.${spring.cloud.nacos.config.file-extension}。
- 调试日志路径为 logs/${spring.application.name}/debug.log。

<!-- MEMORY_FIELDS
{
  "category": "software_service",
  "name": "zhi2_autonomy",
  "source_extraction_id": "9a56a01a82df4750888e0d5049ca0443",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->