# Summary
2026-12-11 的 JDK21 重编译在 spring-boot:repackage 阶段失败（BUILD_EXIT=1），无法把 zhi3-presale-3.0.0-SNAPSHOT.jar 重命名为 .jar.original，原因是旧 presale 进程 PID=21204 占用该 jar；Java 编译本身已通过，处置为先 kill PID=21204 再重跑同一 mvn package。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: ...**编译结果已确认：`BUILD_EXIT=1`（失败）——但非代码错误**：失败在 `spring-boot:repackage`，无法把 `target\zhi3-presale-3.0.0-SNAPSHOT.jar` 重命名为 `.jar.original`，原因是**旧 presale 进程 PID=21204 正占用该 jar**。Java 编译本身已过（`Compiling 564 source files ... release 21` 成功）。→ **hop25 处置：先 kill PID=21204 释放 jar 占用，再重跑同一条 mvn package 即应成功**（无需改代码）。
  - 起服现状：旧 presale 进程 PID=21204（`temurin21-jdk\current\bin\java.exe -jar ...\zhi3-presale\target\zhi3-presale-3.0.0-SNAPSHOT.jar`）仍在跑，重启前须 kill 它。jar 路径同上（约 320MB）。...
...
**user [peer=D--repository----------H5]**: === LOG TAIL (C:\Users\ADMINI~1\AppData\Local\Temp\cend-hop24-build.log) ===
[INFO] --- spring-boot:3.2.4:repackage (repackage) @ zhi3-presale ---
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Summary:
[INFO]
[INFO] szfc-mgmt 3.0.0 .................................... SUCCESS [  0.002 s]
[INFO] common-utils 3.0.0-SNAPSHOT ........................ SUCCESS [  7.741 s]
[INFO] common-api 3.0.0-SNAPSHOT .......................... SUCCESS [  5.909 s]
[INFO] zhi3-presale 3.0.0-SNAPSHOT ........................ FAILURE [  8.135 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  22.185 s
[INFO] Finished at: 2026-12-11T18:28:38+08:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.springframework.boot:spring-boot-maven-plugin:3.2.4:repackage (repackage) on project zhi3-presale: Execution repackage of goal org.springframework.boot:spring-boot-maven-plugin:3.2.4:repackage failed: Unable to rename 'D:\repository\�����з��ز����V3��˲ֿ�-wt-story1546-cend\zhi3-presale\target\zhi3-presale-3.0.0-SNAPSHOT.jar' to 'D:\repository\�����з��ز����V3��˲ֿ�-wt-story1546-cend\zhi3-presale\target\zhi3-presale-3.0.0-SNAPSHOT.jar.original' -> [Help 1]
[ERROR]
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR]
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/PluginExecutionException
[ERROR]
[ERROR] After correcting the problems, you can resume the build with the command
[ERROR]   mvn <args> -rf :zhi3-presale
BUILD_EXIT=1

<!-- MEMORY_FIELDS
{
  "event_name": "重编译因jar占用失败",
  "goal": "确认重编译失败原因",
  "summary": "2026-12-11 的 JDK21 重编译在 spring-boot:repackage 阶段失败（BUILD_EXIT=1），无法把 zhi3-presale-3.0.0-SNAPSHOT.jar 重命名为 .jar.original，原因是旧 presale 进程 PID=21204 占用该 jar；Java 编译本身已通过，处置为先 kill PID=21204 再重跑同一 mvn package。",
  "ranges": "30-33,70-83",
  "source_extraction_id": "34d52c4bef4f4863a7b46d00830c9055",
  "version": 1,
  "memory_type": "events"
}
-->