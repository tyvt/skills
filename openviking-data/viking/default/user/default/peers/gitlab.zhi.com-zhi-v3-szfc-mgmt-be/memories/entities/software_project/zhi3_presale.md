# zhi3-presale（实体记录）
Java/Spring Boot presale business service in the Suzhou real estate detection V3 backend repository at D:\repository\苏州市房地产检测V3后端仓库.

## Build Configuration
- Maven artifact: com.zhishu:zhi3-presale version 3.0.0-SNAPSHOT
- Requires JDK 17+ because spring-boot-maven-plugin:3.2.4 build-info mojo is compiled for Java 17 (class file version 61.0); JDK 8 fails with UnsupportedClassVersionError and PluginContainerException
- No mvnw wrapper; uses system Maven 3.9.16 (D:\sdk\apps\maven\3.9.16); actual builds used JDK 21
- 2026-12-09 background rebuild in a worktree included C-side controllers; root pom writes build-info into each service jar
- story1546 的 worktree 路径为 D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend

## Local JDK Environment
- MSYS/bash builds must use Windows-style JAVA_HOME (e.g. D:\sdk\apps\temurin21-jdk\21.0.13-9.0); POSIX /d/... paths fail the Windows mvn.cmd %JAVA_HOME%\bin\java.exe check
- Installed JDKs: default D:\sdk\apps\temurin8-jdk\current (OpenJDK 1.8.0_504), JDK 8 at D:\sdk\apps\temurin8-jdk\8.0.504-1, JDK 17 at D:\sdk\apps\temurin17-jdk\17.0.20-101, JDK 21 at D:\sdk\apps\temurin21-jdk\21.0.13-9.0

## Runtime Configuration
- `spring.application.name` é `zhi3-presale`; Tomcat usa a porta 9213, com perfil ativo `dev`; título do springdoc "预售业务服务接口文档（zhi3-presale）" com knife4j habilitado
- Registro e centro de configuração Nacos em `nacos.dev.zhi.com`, usuário `nacos`, senha obtida da credencial `{{ov_privacy:default:viking://~/privacy/credential/nacos-taicang-dev#/values/password}}`, namespace `suzhou-shiqu-fangchanzonghe` e extensão de arquivo `yml`
- Nacos 配置接口 GET /nacos/v1/cs/configs 未鉴权时返回 403 Forbidden（unknown user!），直接读取配置需鉴权 token
- Shared configs: application, shared-druid, shared-redis, shared-seata, frontend-config, zhi3-presale; gateway routes live in Nacos shared application.yml, not local files
- multipart max-file-size 100MB, max-request-size 1000MB; allow-bean-definition-overriding true; seata.application-id = spring.application.name
- Logging file path logs/${spring.application.name}/debug.log

## Database
- Dev database connection "房地产监测V3": Dameng at dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236, schema ZHISHU_PRESALE
- Dameng DATABASECHANGELOG uses column DATEEXECUTED (not EXECDATE)
- story1546 的 Liquibase changeSet 新增 APPLICANT_USER_ID 列

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "zhi3_presale",
  "source_extraction_id": "b1fac1ed729b44ba98032bef4e9e37c4",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 5,
  "memory_type": "entities"
}
-->