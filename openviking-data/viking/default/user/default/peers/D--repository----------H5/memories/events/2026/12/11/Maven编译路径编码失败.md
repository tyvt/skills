# Summary
2026-12-11 Maven compile 在 common-utils 失败：读取 common-utils/target/maven-status/maven-compiler-plugin/compile/default-compile/inputFiles 时报路径编码错误（lst: Input length = 1），非本次 Java 语法问题；需在 cend 仓清理 target 后重编，可用 mvn <args> -rf :common-utils 续跑。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: [ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.11.0:compile (default-compile) on project common-utils: Error reading old mojo status D:\repository\�����з��ز����V3��˲ֿ�-wt-story1546-cend\common-utils\target\maven-status\maven-compiler-plugin\compile\default-compile\inputFiles.lst: Input length = 1 -> [Help 1]
[ERROR]
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR]
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoExecutionException
[ERROR]
[ERROR] After correcting the problems, you can resume the build with the command
[ERROR]   mvn <args> -rf :common-utils
[status: completed, exit code: 1]

<!-- MEMORY_FIELDS
{
  "event_name": "Maven编译路径编码失败",
  "goal": "记录编译失败",
  "summary": "2026-12-11 Maven compile 在 common-utils 失败：读取 common-utils/target/maven-status/maven-compiler-plugin/compile/default-compile/inputFiles 时报路径编码错误（lst: Input length = 1），非本次 Java 语法问题；需在 cend 仓清理 target 后重编，可用 mvn <args> -rf :common-utils 续跑。",
  "ranges": "10-13",
  "source_extraction_id": "375ae3a2fe934554a47f6a089a95d0b1",
  "version": 1,
  "memory_type": "events"
}
-->