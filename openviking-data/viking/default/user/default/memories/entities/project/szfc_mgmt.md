# szfc-mgmt
szfc-mgmt 是 `com.zhishu` 组下的多模块 Maven 项目。

## 结构
- 根工件 `szfc-mgmt` 版本为 `3.0.0`，打包类型为 `pom`。
- 模块包括 `common-utils`、`common-api`、`zhi3-presale`，版本均为 `3.0.0-SNAPSHOT`，打包类型均为 `jar`。
- Reactor 构建顺序为 `szfc-mgmt`、`common-utils`、`common-api`、`zhi3-presale`。
- 仓库检出分支为 `wt-story1546-cend`。

## 构建
- 编译使用 javac 的 Java 21 release。
- 打包插件包括 resources `3.3.1`、compiler `3.11.0`、surefire `3.1.2`、jar `2.4`、spring-boot `3.2.4`。
- 打包构建跳过测试；`zhi3-presale` 没有测试源码需要编译。

## 打包
- `zhi3-presale` 会进入 `spring-boot-maven-plugin` `3.2.4` 的 `repackage` 阶段。
- Spring Boot 打包会把原 jar 重命名为 `.jar.original`，并把嵌套依赖放入 `BOOT-INF/`。


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "szfc_mgmt",
  "source_extraction_id": "bd80b28935f340fe98cea4fa41a6639c",
  "version": 2,
  "memory_type": "entities"
}
-->