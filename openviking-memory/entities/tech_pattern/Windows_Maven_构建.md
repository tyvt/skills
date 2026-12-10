# Windows Maven 构建
在 Windows 上，estate-manage 的 Java 构建需要 cmd 包装器，因为 mvn 是 .cmd shim，而不是 Unix 可执行文件。

## 失败模式
- 2026-12-08，在 `D:\repository\estate-manage` 中执行 `nohup mvn ...` 会写入 `maint-build.log`（95 字节）："nohup: ignoring input"，然后是 "nohup: failed to run command 'mvn': %1 is not a valid Win32 application."
- `jps` 中未出现 Maven/JVM 进程（只有 sun.tools.jps.Jps），确认构建从未启动。

## 可行方法
- Maven bin 目录包含 `mvn`、`mvn.cmd`、`mvnDebug`、`mvnDebug.cmd`、`mvnyjp` 和 `m2.conf`；使用 `cmd /c` 或 `.cmd` 批处理脚本（`maint-build.cmd`）。
- 一次 `cmd /c` echo 测试打印了 `HELLO_FROM_BATCH`，rc=0，确认 cmd 执行正常。
- 后台任务 `bash-10370f6e813d4a3f`（“Run maintenance maven build in background”）运行构建，并将日志重定向到 `task-state/maint-build.log`。

## 结果
- 2026-12-08T14:04:55+08:00，`BUILD SUCCESS`，`EXIT=0`，总耗时 25.648 s。
- Reactor 模块全部 SUCCESS：common-utils、common-framework、common-framework-api、zhi2-external、zhi2-external-api、data-property、data-property-api、zhi2-maintenance、zhi2-maintenance-api 和 zhi2-maintenance-server。

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "windows_maven_build",
  "source_extraction_id": "ee1d50125ce847adb56f2a9d1c0c3a0e",
  "version": 1,
  "memory_type": "entities"
}
-->