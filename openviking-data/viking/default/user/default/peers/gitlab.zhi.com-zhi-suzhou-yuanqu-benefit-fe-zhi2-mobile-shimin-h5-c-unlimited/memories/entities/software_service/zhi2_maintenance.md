# zhi2-maintenance（实体记录）


# zhi2-maintenance
一个基于 Nacos 实现服务发现与配置管理的 Spring Boot 服务。

## 配置
- Tomcat 端口为 9605。
- Spring 应用名为 zhi2-maintenance。
- 当前激活的 Spring profile 为 dev。
- 允许 Bean 定义覆盖。
- 本地启动需要 `-Dfile.encoding=UTF-8`，以避免 Nacos 中文 YAML 的 `MalformedInputException`。
- MSYS 下的 Maven 需要 `cmd.exe /c`，因为通过 nohup 启动 `mvn` 会因 Win32 错误失败。

## Nacos
- Nacos 服务发现与配置服务器地址为 nacos.${spring.profiles.active}.zhi.com。
- 服务发现与配置的 Nacos 命名空间在分支 `develop/v2.6.2-yuanqu-wg` 上均为 `suzhou-yuanqu-benefit`；分支 `develop/v2.6.2-huishan` 使用 `wuxi-huishan-product`，这对苏州园区福利链是不正确的。
- Nacos 用户名为 nacos；密码以隐私凭据引用的形式存储。
- 配置文件扩展名为 yml。

## 构建与依赖
- 父级设置 `spring-cloud.version=2021.0.0` 和 `spring-cloud-alibaba.version=2021.1`；Nacos 配置/发现 starter 解析为 2021.1，`nacos-client` 解析为 2.0.4。
- maven-jar-plugin 添加 Class-Path 清单，设置 `classpathPrefix=lib/` 和 `useUniqueVersions=false`；spring-boot-maven-plugin 只包含占位用的 `nothing`，排除常规 JAR 依赖；maven-dependency-plugin 在 `prepare-package` 期间将依赖复制到 `${project.build.directory}/lib`。

## 共享配置与日志
- 共享配置 data ID 为 application.${spring.cloud.nacos.config.file-extension}、shared-druid.${spring.cloud.nacos.config.file-extension}、shared-redis.${spring.cloud.nacos.config.file-extension}、shared-seata.${spring.cloud.nacos.config.file-extension} 和 shared-sms.${spring.cloud.nacos.config.file-extension}。
- io.seata.core.rpc 的 Seata RPC 日志级别为 error。
- 调试日志路径为 logs/${spring.application.name}/debug.log。

<!-- MEMORY_FIELDS
{
  "category": "software_service",
  "name": "zhi2_maintenance",
  "source_extraction_id": "9a56a01a82df4750888e0d5049ca0443",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->