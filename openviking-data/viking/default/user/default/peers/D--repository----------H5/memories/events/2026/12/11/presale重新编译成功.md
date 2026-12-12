# Summary
2026-12-11，旧 presale 进程 PID=21204 占用 jar 导致 repackage 失败（BUILD_EXIT=1），用户确认 kill 该进程后，用 JDK21 后台重编译，BUILD_EXIT=0，szfc-mgmt、common-utils、common-api、zhi3-presale 四个模块均构建成功，耗时 20.970 秒，完成于 2026-12-11T18:32:12+08:00。
# 2026-12-11 (Friday) ChatLog:
**assistant [peer=D--repository----------H5]**: 确认：BUILD_EXIT=1（repackage 无法 rename jar，因 PID=21204 占用），Java 编译本身已过；PID=21204 确实在跑 presale jar。先 kill 释放占用。
**user [peer=D--repository----------H5]**: KILLED 21204
CONFIRMED DEAD
...
**user [peer=D--repository----------H5]**: started background job pwsh-5dc3d6a2cd11485f
...
**user [peer=D--repository----------H5]**: ...[INFO]
[INFO] szfc-mgmt 3.0.0 .................................... SUCCESS [  0.003 s]
[INFO] common-utils 3.0.0-SNAPSHOT ........................ SUCCESS [  6.214 s]
[INFO] common-api 3.0.0-SNAPSHOT .......................... SUCCESS [  5.538 s]
[INFO] zhi3-presale 3.0.0-SNAPSHOT ........................ SUCCESS [  8.883 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  20.970 s
[INFO] Finished at: 2026-12-11T18:32:12+08:00
[INFO] ------------------------------------------------------------------------
BUILD_EXIT=0
[status: completed, exit code: 0]

(Omitted 48797 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-E61XIZ\session-a7f460bec7c1\0088977b6d4e-job_output.txt. Use read with offset/limit, or grep this path to search within it.)

<!-- MEMORY_FIELDS
{
  "event_name": "presale重新编译成功",
  "goal": "确认编译成功",
  "summary": "2026-12-11，旧 presale 进程 PID=21204 占用 jar 导致 repackage 失败（BUILD_EXIT=1），用户确认 kill 该进程后，用 JDK21 后台重编译，BUILD_EXIT=0，szfc-mgmt、common-utils、common-api、zhi3-presale 四个模块均构建成功，耗时 20.970 秒，完成于 2026-12-11T18:32:12+08:00。",
  "ranges": "0-1,5,49-55",
  "source_extraction_id": "c48be3a388444a829f2bfed2f2778896",
  "version": 1,
  "memory_type": "events"
}
-->