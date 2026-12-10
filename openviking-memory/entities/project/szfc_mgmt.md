# 摘要
# szfc-mgmt
A multi-module Maven project owned under the `com.zhishu` group ID.

## Structure
- Root artifact `szfc-mgmt` is version 3.0.0 with pom packaging.
- Modules are `common-utils`, `common-api`, and `zhi3-presale`, all version 3.0.0-SNAPSHOT with jar packaging.
- Reactor build order is `szfc-mgmt`, `common-utils`, `common-api`, `zhi3-presale`.
- Repository checkout branch is `wt-story1546-cend`.

## Build
- Compiled with javac using Java 21 release.
- Maven package plugins include resources 3.3.1, compiler 3.11.0, surefire 3.1.2, jar 2.4, and spring-boot 3.2.4.
- Tests are skipped in the package build, and `zhi3-presale` has no test sources to compile.
- `zhi3-presale` is repackaged as a Spring Boot jar with nested dependencies in `BOOT-INF/` and the original artifact renamed to `.jar.original`.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "szfc_mgmt",
  "source_extraction_id": "eb40d64555464553b511e1aa0731ae5f",
  "version": 1,
  "memory_type": "entities"
}
-->