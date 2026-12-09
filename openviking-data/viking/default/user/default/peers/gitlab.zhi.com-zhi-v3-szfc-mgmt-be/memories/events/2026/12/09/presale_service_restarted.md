# Summary
On 2026-12-09, PowerShell Stop-Process and Start-Process restarted the worktree presale jar, replacing old PID 19240 with new PID 21976.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 上一原子动作未闭环：`jar tf` 确认含 C 端控制器 ✅，但 `taskkill //PID` 因 MSYS 双斜杠失败，旧 PID 19240 未死、仍占 9213 → 新 jar 未起来，探活仍是旧兜底 500。改用 PowerShell `Stop-Process` + `Start-Process` 闭环重启，然后探活。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
NEW_PID=21976
=== wait 30s ===
=== probe ===
mine HTTP=400
--- body ---
{"code":1104,"msg":"请求参数格式错误或类型不匹配","data":null}
=== presale procs ===
"D:\sdk\apps\temurin21-jdk\21.0.13-9.0\bin\java.exe" -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar                                                                                                                                                                                                                                                                                                                                                                                                                21976      

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: **根因已打通**：新 PID 21976（worktree jar，含 C 端控制器）已替代旧 19240；`/leaseContract/c/mine` 从「全局 500 兜底」变为 `{"code":1104,"请求参数格式错误或类型不匹配"}` HTTP=400 —— 控制器**已命中、进入参数校验**，说明端点加载成功。这是本跳核心成果。

成本已触顶（154k），重启+探活原子动作已闭环，现处于步骤边界。第 4 节未完成项仍非空（3.1–3.11 联调未跑完、未提交、未回写、前端 build:h5 未重跑），按 P0 必须交接 hop33（不设 maxHops）。先取时间戳 + 更新进度。

<!-- MEMORY_FIELDS
{
  "event_name": "presale_service_restarted",
  "goal": "Record service restart",
  "summary": "On 2026-12-09, PowerShell Stop-Process and Start-Process restarted the worktree presale jar, replacing old PID 19240 with new PID 21976.",
  "ranges": "62-67",
  "source_extraction_id": "7506456dcbe84fcb92fc4d7c8d45243e",
  "version": 1,
  "memory_type": "events"
}
-->