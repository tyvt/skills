# szfc-mgmt（实体记录）


# szfc-mgmt
一个归属在 com.zhishu group ID 下的多模块 Maven 项目。

## 描述
- Group ID: com.zhishu
- 根 artifact szfc-mgmt 版本为 3.0.0，打包方式 pom
- 模块：common-utils、common-api 和 zhi3-presale
- 三个模块使用 3.0.0-SNAPSHOT 版本，打包方式 jar

## 技术事实
- 使用 javac 以 release 21（Java 21）编译
- 仓库检出分支：wt-story1546-cend
- Reactor 构建顺序：szfc-mgmt、common-utils、common-api、zhi3-presale
- Maven package 插件包括 resources 3.3.1、compiler 3.11.0、surefire 3.1.2、jar 2.4 和 spring-boot 3.2.4
- package 构建中跳过测试，且 zhi3-presale 没有可编译的测试源码
- zhi3-presale 被重新打包为 Spring Boot jar，嵌套依赖位于 BOOT-INF/，原 artifact 重命名为 .jar.original

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "szfc_mgmt",
  "source_extraction_id": "4a0c0e0a2fe64385bcbc54dddbdc9bd8",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 2,
  "memory_type": "entities"
}
-->