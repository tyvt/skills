# Summary
On 2026-12-09, a Maven compile of zhi3-prefund using OpenJDK 21.0.13 LTS Temurin-21.0.13+9 failed at maven-compiler-plugin:3.11.0 after finishing at 2026-12-09 11:56:55 +08:00; the error was "Error reading old mojo status D:\repository\苏州市房地产监测V3\zhi3-prefund\target\maven-status\maven-compiler-plugin\compile\default-compile\inputFiles.lst: Input length = 1", and MVN_JDK21_EXIT=1.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: openjdk version "21.0.13" 2026-10-20 LTS
OpenJDK Runtime Environment Temurin-21.0.13+9 (build 21.0.13+9-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.13+9 (build 21.0.13+9-LTS, mixed mode, sharing)
=== COMPILE_JDK21_START ===
[INFO] found property git.closest.tag.name
[INFO] found property git.build.time
[INFO] Reading existing properties file [D:\repository\�����з��ز����V3��˲ֿ�\zhi3-prefund\target\classes\git.properties] (for module zhi3-prefund)...
[INFO] Properties file [D:\repository\�����з��ز����V3��˲ֿ�\zhi3-prefund\target\classes\git.properties] is up-to-date (for module zhi3-prefund)...
[INFO]
[INFO] --- spring-boot:3.2.4:build-info (build-info) @ zhi3-prefund ---
[INFO]
[INFO] --- resources:3.3.1:resources (default-resources) @ zhi3-prefund ---
[INFO] Copying 0 resource from src\main\resources to target\classes
[INFO] Copying 100 resources from src\main\resources to target\classes
[INFO]
[INFO] --- compiler:3.11.0:compile (default-compile) @ zhi3-prefund ---
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  3.288 s
[INFO] Finished at: 2026-12-09T11:56:55+08:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.11.0:compile (default-compile) on project zhi3-prefund: Error reading old mojo status D:\repository\�����з��ز����V3��˲ֿ�\zhi3-prefund\target\maven-status\maven-compiler-plugin\compile\default-compile\inputFiles.lst: Input length = 1 -> [Help 1]
[ERROR]
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR]
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoExecutionException
MVN_JDK21_EXIT=1
[status: completed, exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "maven_compile_failed",
  "goal": "Record compile failure cause",
  "summary": "On 2026-12-09, a Maven compile of zhi3-prefund using OpenJDK 21.0.13 LTS Temurin-21.0.13+9 failed at maven-compiler-plugin:3.11.0 after finishing at 2026-12-09 11:56:55 +08:00; the error was \"Error reading old mojo status D:\\repository\\苏州市房地产监测V3\\zhi3-prefund\\target\\maven-status\\maven-compiler-plugin\\compile\\default-compile\\inputFiles.lst: Input length = 1\", and MVN_JDK21_EXIT=1.",
  "ranges": "0-13",
  "source_extraction_id": "aa1614ad062e4fe08d1df8dffd7e98ed",
  "version": 1,
  "memory_type": "events"
}
-->