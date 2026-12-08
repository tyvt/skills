# zhi2-autonomy
A Spring Boot service configured with Nacos-based discovery and configuration.

## Configuration
- Tomcat port is 9606.
- Spring application name is zhi2-autonomy.
- Active Spring profile is dev.
- Bean definition overriding is allowed.

## Nacos
- Nacos discovery and config server address is nacos.${spring.profiles.active}.zhi.com.
- Nacos namespace for both discovery and config is suzhou-yuanqu-benefit.
- The local repository checked on 2026-12-08 was on branch `develop/v2.6.2-yuanqu-wg`.
- Nacos username is nacos; password is stored as a privacy credential reference.
- Config file extension is yml.

## Build
- The Maven build includes git-commit-id-plugin with execution `get-the-git-infos`, goal `revision`, and phase `compile` to generate `git.properties`.

## Shared Configuration And Logging
- Shared config data IDs are application.${spring.cloud.nacos.config.file-extension}, shared-druid.${spring.cloud.nacos.config.file-extension}, shared-redis.${spring.cloud.nacos.config.file-extension}, and shared-seata.${spring.cloud.nacos.config.file-extension}.
- Debug log path is logs/${spring.application.name}/debug.log.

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