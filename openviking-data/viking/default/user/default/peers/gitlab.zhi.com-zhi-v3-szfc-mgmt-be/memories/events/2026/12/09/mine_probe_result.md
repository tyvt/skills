# Summary
On 2026-12-09 after the restart, probing `/leaseContract/c/mine` returned HTTP 400 with code 1104 and a request-parameter format or type mismatch message, showing that the C-end controller was reached and parameter validation was active.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...=== probe ===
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
  "event_name": "mine_probe_result",
  "goal": "Record endpoint probe result",
  "summary": "On 2026-12-09 after the restart, probing `/leaseContract/c/mine` returned HTTP 400 with code 1104 and a request-parameter format or type mismatch message, showing that the C-end controller was reached and parameter validation was active.",
  "ranges": "64-67",
  "source_extraction_id": "7506456dcbe84fcb92fc4d7c8d45243e",
  "version": 1,
  "memory_type": "events"
}
-->