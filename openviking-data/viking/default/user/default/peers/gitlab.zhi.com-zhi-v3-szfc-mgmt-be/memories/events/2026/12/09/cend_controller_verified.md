# Summary
On 2026-12-09, `jar tf` output listed BOOT-INF/classes/com/zhishu/presale/leaseContract/contract/controller/LeaseContractCendController.class, confirming that the C-end controller was packaged in the worktree jar.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
=== jar contains Cend controller? ===
BOOT-INF/classes/com/zhishu/presale/leaseContract/contract/controller/LeaseContractCendController.class
=== kill old PID 19240 ===
ERROR: Invalid argument/option - '//PID'.
Type "TASKKILL /?" for usage....
...
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 上一原子动作未闭环：`jar tf` 确认含 C 端控制器 ✅，但 `taskkill //PID` 因 MSYS 双斜杠失败，旧 PID 19240 未死、仍占 9213 → 新 jar 未起来，探活仍是旧兜底 500。改用 PowerShell `Stop-Process` + `Start-Process` 闭环重启，然后探活。

<!-- MEMORY_FIELDS
{
  "event_name": "cend_controller_verified",
  "goal": "Record controller packaging check",
  "summary": "On 2026-12-09, `jar tf` output listed BOOT-INF/classes/com/zhishu/presale/leaseContract/contract/controller/LeaseContractCendController.class, confirming that the C-end controller was packaged in the worktree jar.",
  "ranges": "55-57,62",
  "source_extraction_id": "7506456dcbe84fcb92fc4d7c8d45243e",
  "version": 1,
  "memory_type": "events"
}
-->