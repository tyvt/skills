# Summary
On 2026-12-09, the pre-change baseline Maven build for estate-manage failed with EXIT=1 in zhi2-autonomy-server during maven-dependency-plugin copy-dependencies. The cause was a file lock on common-flowable-api-2.6.1-SNAPSHOT.jar in target/lib held by service 9606, not a compile error, so the service had to be stopped before rebuilding.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoExecutionException
[ERROR]
[ERROR] After correcting the problems, you can resume the build with the command
[ERROR]   mvn <args> -rf :zhi2-autonomy-server
EXIT=1
--- gate meta ---
2:status: draft

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 基线构建 EXIT=1（失败）——必须先查清是预存错误还是环境问题，否则无法区分本次改动影响。读错误尾部：
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
1:[ERROR] Failed to execute goal org.apache.maven.plugins:maven-dependency-plugin:3.1.1:copy-dependencies (copy-dependencies) on project zhi2-autonomy-server: Error copying artifact from D:\repository\estate-manage\common-flowable\common-flowable-api\target\common-flowable-api-2.6.1-SNAPSHOT.jar to D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\target\lib\common-flowable-api-2.6.1-SNAPSHOT.jar: D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\target\lib\common-flowable-api-2.6.1-SNAPSHOT.jar: ��һ����������ʹ�ô��ļ��������޷����ʡ� -> [Help 1]
2:[ERROR]
3:[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
4:[ERROR] Re-run Maven using the -X switch to enable full debug logging.
5:[ERROR]
6:[ERROR] For more information about the errors and possible solutions, please read the following articles:
7:[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoExecutionException
8:[ERROR]
9:[ERROR] After correcting the problems, you can resume the build with the command
10:[ERROR]   mvn <args> -rf :zhi2-autonomy-server

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 基线失败是**文件占用**（9606 服务锁住 target/lib 的 jar），不是编译错误——正好也要停服务重建。先停服务、把计划置 approved，再干净重跑基线。

<!-- MEMORY_FIELDS
{
  "event_name": "baseline_build_failed",
  "goal": "Diagnose baseline build failure",
  "summary": "On 2026-12-09, the pre-change baseline Maven build for estate-manage failed with EXIT=1 in zhi2-autonomy-server during maven-dependency-plugin copy-dependencies. The cause was a file lock on common-flowable-api-2.6.1-SNAPSHOT.jar in target/lib held by service 9606, not a compile error, so the service had to be stopped before rebuilding.",
  "ranges": "10-22",
  "source_extraction_id": "d1feebaea1c144249f4937f859f0beff",
  "version": 1,
  "memory_type": "events"
}
-->