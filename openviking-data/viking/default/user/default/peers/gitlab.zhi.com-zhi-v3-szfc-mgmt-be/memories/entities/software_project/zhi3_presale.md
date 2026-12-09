# zhi3-presale
Java/Spring Boot backend project for the Suzhou real estate detection V3 system, located at D:\repository\苏州市房地产检测V3后端仓库.

## Build Configuration
- Maven artifact: com.zhishu:zhi3-presale version 3.0.0-SNAPSHOT
- Building requires JDK 17 because spring-boot-maven-plugin:3.2.4 build-info mojo is compiled for Java 17 (class file version 61.0)
- Building under JDK 8 (class file version 52.0) fails with UnsupportedClassVersionError and PluginContainerException
- 无 mvnw 包装脚本，使用系统 Maven 3.9.16（Maven home D:\sdk\apps\maven\3.9.16）；实际用 JDK 21 构建（满足插件 ≥JDK17 要求）
- 2026-12-09 在 worktree 后台重编 zhi3-presale 纳入 C 端控制器；根 pom 的 spring-boot-maven-plugin 的 build-info 写入各服务 jar

## Local JDK Environment
- MSYS/bash 下构建必须用 Windows 风格 JAVA_HOME（如 D:\sdk\apps\temurin21-jdk\21.0.13-9.0），POSIX 路径 /d/... 传给 Windows mvn.cmd 会因 %JAVA_HOME%\bin\java.exe 检查失败（即使 java -version 已走 JDK21）
- Default JAVA_HOME was D:\sdk\apps\temurin8-jdk\current running OpenJDK 1.8.0_504
- JDK 17 is installed at D:\sdk\apps\temurin17-jdk\17.0.20-101 (JAVA_VERSION 17.0.20.1)
- JDK 21 is installed at D:\sdk\apps\temurin21-jdk\21.0.13-9.0
- JDK 8 is installed at D:\sdk\apps\temurin8-jdk\8.0.504-1

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "zhi3_presale",
  "source_extraction_id": "8d054e2dc7a44b958954aea01eee31f8",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 2,
  "memory_type": "entities"
}
-->