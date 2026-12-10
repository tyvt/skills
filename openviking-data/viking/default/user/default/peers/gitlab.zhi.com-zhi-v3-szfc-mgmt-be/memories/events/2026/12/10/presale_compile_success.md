# 摘要
On 2026-12-10 09:03:32, mvn -pl zhi3-presale -am -DskipTests compile, after exporting JAVA_HOME to D:/sdk/apps/temurin21-jdk/21.0.13-9.0, produced BUILD SUCCESS 4/4 for szfc-mgmt, common-utils, common-api, and zhi3-presale with exit code 0. A baseline package run only failed during Spring Boot repackage jar renaming because of the Windows environment, not because of code.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...Controller `/mine` 空壳桩→`service.mine(dto)`。
21 | 7. **步骤7 编译通过**：`mvn -pl zhi3-presale -am -DskipTests compile` → BUILD SUCCESS 4/4（szfc-mgmt/common-utils/common-api/zhi3-presale），exit=0，09:03:32。
22 |    - 精确命令：`export JAVA_HOME='D:/sdk/apps/temurin21-jdk/21.0.13-9.0'; export PATH="$JAVA_HOME/bin:$PATH"; cd <worktree>; mvn -pl zhi3-presale -am -DskipTests compile`
23 |    - 基线 `package` 曾 FAILURE：仅 spring-boot repackage 重命名 ....
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...sh`）。
54 |
55 | ## 已知坑与禁止重做
56 | - **build 配方**：先 `export JAVA_HOME='D:/sdk/apps/temurin21-jdk/21.0.13-9.0'`（Windows 格式），再 mvn；`package` 的 repackage 重命名失败可先停 9213 旧进程/删 `*.jar.original` 或 `-DskipTests compile` 起 spring-boot:run，勿反复原样重跑 package。...


<!-- MEMORY_FIELDS
{
  "event_name": "presale_compile_success",
  "goal": "Record compile result",
  "summary": "On 2026-12-10 09:03:32, mvn -pl zhi3-presale -am -DskipTests compile, after exporting JAVA_HOME to D:/sdk/apps/temurin21-jdk/21.0.13-9.0, produced BUILD SUCCESS 4/4 for szfc-mgmt, common-utils, common-api, and zhi3-presale with exit code 0. A baseline package run only failed during Spring Boot repackage jar renaming because of the Windows environment, not because of code.",
  "ranges": "16-18,31-32",
  "source_extraction_id": "59bb1de78caf4d37acbb85810200745e",
  "version": 1,
  "memory_type": "events"
}
-->