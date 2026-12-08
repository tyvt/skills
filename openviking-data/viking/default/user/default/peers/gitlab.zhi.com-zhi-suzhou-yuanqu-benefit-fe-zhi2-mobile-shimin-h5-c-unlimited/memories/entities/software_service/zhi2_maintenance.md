# zhi2-maintenance
A Spring Boot service configured with Nacos-based discovery and configuration.

## Configuration
- Tomcat port is 9605.
- Spring application name is zhi2-maintenance.
- Active Spring profile is dev.
- Bean definition overriding is allowed.
- Local startup requires `-Dfile.encoding=UTF-8` to avoid Nacos Chinese YAML `MalformedInputException`.
- Maven under MSYS requires `cmd.exe /c` because launching `mvn` through nohup failed with a Win32 error.

## Nacos
- Nacos discovery and config server address is nacos.${spring.profiles.active}.zhi.com.
- Nacos namespace for both discovery and config is `suzhou-yuanqu-benefit` on branch `develop/v2.6.2-yuanqu-wg`; branch `develop/v2.6.2-huishan` uses `wuxi-huishan-product`, which is wrong for the Suzhou Yuanqu benefit chain.
- Nacos username is nacos; password is stored as a privacy credential reference.
- Config file extension is yml.

## Build And Dependencies
- Parent sets `spring-cloud.version=2021.0.0` and `spring-cloud-alibaba.version=2021.1`; Nacos config/discovery starters resolve to 2021.1 and `nacos-client` to 2.0.4.
- maven-jar-plugin adds a Class-Path manifest with `classpathPrefix=lib/` and `useUniqueVersions=false`; spring-boot-maven-plugin includes only dummy `nothing`, excluding normal JAR dependencies; maven-dependency-plugin copies dependencies to `${project.build.directory}/lib` during `prepare-package`.

## Shared Configuration And Logging
- Shared config data IDs are application.${spring.cloud.nacos.config.file-extension}, shared-druid.${spring.cloud.nacos.config.file-extension}, shared-redis.${spring.cloud.nacos.config.file-extension}, shared-seata.${spring.cloud.nacos.config.file-extension}, and shared-sms.${spring.cloud.nacos.config.file-extension}.
- Seata RPC logging level is error for io.seata.core.rpc.
- Debug log path is logs/${spring.application.name}/debug.log.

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