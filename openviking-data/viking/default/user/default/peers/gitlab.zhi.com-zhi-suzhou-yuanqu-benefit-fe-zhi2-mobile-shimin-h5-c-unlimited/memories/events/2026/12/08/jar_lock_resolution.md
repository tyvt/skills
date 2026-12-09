# Summary
On 2026-12-08, Spring Boot repackage failed because Windows could not rename `zhi2-maintenance-server.jar` to `.jar.original`. PID 11448, the old `zhi2-maintenance-server.jar` process listening on port 9605, was terminated; port 9605 was released and repackaging completed with BUILD SUCCESS.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
[INFO] BUILD FAILURE
EXIT=1
=== errors ===

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
[ERROR] Failed to execute goal org.springframework.boot:spring-boot-maven-plugin:2.6.3:repackage (default) on project zhi2-maintenance-server: Execution default of goal org.springframework.boot:spring-boot-maven-plugin:2.6.3:repackage failed: Unable to rename 'D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\target\zhi2-maintenance-server.jar' to 'D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\target\zhi2-maintenance-server.jar.original' -> [Help 1]
[ERROR]
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR]
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/PluginExecutionException
[ERROR]
[ERROR] After correcting the problems, you can resume the build with the command
[ERROR]   mvn <args> -rf :zhi2-maintenance-server

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: **编译已全部通过**，失败只是因为旧 jar 文件被占用（Windows 文件锁）。停掉旧进程后重新打包：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
11448 zhi2-maintenance-server.jar
38744 zhi2-autonomy-server.jar
=== kill maintenance 11448 ===
ERROR: Invalid argument/option - '//F'.
Type "TASKKILL /?" for usage.
  TCP    0.0.0.0:9605           0.0.0.0:0              LISTENING       11448
  TCP    [::]:9605              [::]:0                 LISTENING       11448
(空=已释放)

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
SUCCESS: The process with PID 11448 has been terminated.
(空=已释放)

[EXIT_CODE; effects: unknown; retry: after-input-change] Inspect the exit code and output, then correct the command or its inputs before retrying. Prior side effects may remain.
[exit code: 1]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 旧进程已停。现在只重新打包 maintenance-server：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
started background job bash-80d446ae4407411e ("Repackage maintenance server jar")
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
[INFO] BUILD SUCCESS
EXIT=0
-rwxrwxrwx 1 Administrators None 323151074 Dec  8 14:19 zhi2-maintenance/zhi2-maintenance-server/target/zhi2-maintenance-server.jar

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: **BUILD SUCCESS**，jar 323MB（园区分支是 fat jar，与惠山的 thin jar 不同）。重启 maintenance：

<!-- MEMORY_FIELDS
{
  "event_name": "jar_lock_resolution",
  "goal": "Resolve jar lock",
  "summary": "On 2026-12-08, Spring Boot repackage failed because Windows could not rename `zhi2-maintenance-server.jar` to `.jar.original`. PID 11448, the old `zhi2-maintenance-server.jar` process listening on port 9605, was terminated; port 9605 was released and repackaging completed with BUILD SUCCESS.",
  "ranges": "90-112",
  "source_extraction_id": "4252a95ee8594ebfb71a4bd88c5d67a5",
  "version": 1,
  "memory_type": "events"
}
-->