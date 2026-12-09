# Summary
On 2026-12-09, an attempt to kill old PID 19240 with MSYS `taskkill //PID` failed because `//PID` was an invalid option, and the old Java process remained active.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...class
=== kill old PID 19240 ===
ERROR: Invalid argument/option - '//PID'.
Type "TASKKILL /?" for usage.
kill failed/gone
=== start worktree jar detached ===
Microsoft Windows [Version 10.0.19045.6466]
(c) Microsoft Corporation。保留所有权利。

D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend>=== probe after 22s ===
mine HTTP=400
--- body ---
{"code":500,"msg":"服务器异常","data":null}
=== java procs now ===
"D:\sdk\apps\temurin21-jdk\21.0.13-9.0\bin\java.exe" -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar                                                                                                                                                                                                                                                                                                                                                                                                                19240      

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 上一原子动作未闭环：`jar tf` 确认含 C 端控制器 ✅，但 `taskkill //PID` 因 MSYS 双斜杠失败，旧 PID 19240 未死、仍占 9213 → 新 jar 未起来，探活仍是旧兜底 500。改用 PowerShell `Stop-Process` + `Start-Process` 闭环重启，然后探活。

<!-- MEMORY_FIELDS
{
  "event_name": "taskkill_failed",
  "goal": "Record failed process termination",
  "summary": "On 2026-12-09, an attempt to kill old PID 19240 with MSYS `taskkill //PID` failed because `//PID` was an invalid option, and the old Java process remained active.",
  "ranges": "57-62",
  "source_extraction_id": "7506456dcbe84fcb92fc4d7c8d45243e",
  "version": 1,
  "memory_type": "events"
}
-->