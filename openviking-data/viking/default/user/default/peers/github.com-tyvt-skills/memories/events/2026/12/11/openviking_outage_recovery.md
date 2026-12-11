# 摘要
于 2026-12-10, OpenViking at 127.0.0.1:1933 was detected down with connection refused and MCP request failures; port 1933 was already listening, and /health later returned status ok with version 0.5.5, after which the A/B rerun completed with same=3.
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: rc 1 stdout_len 95 stderr ov find RLockUtil �ֲ�ʽ�� ���� redisson -u viking://user/default/memories/entities/ -n 12

�q�� Connection Error �������������������������������������������������������������������������������������������������������r
�� Could not reach OpenViking. Check the d
uris 0 []
**user [peer=github.com-tyvt-skills]**: Error: openviking: OpenViking MCP request failed. Check the configured URL (http://127.0.0.1:1933/mcp) and that the OpenViking server (`openviking-server`) is reachable.
**user [peer=github.com-tyvt-skills]**: Error: openviking: OpenViking MCP request failed. Check the configured URL (http://127.0.0.1:1933/mcp) and that the OpenViking server (`openviking-server`) is reachable.
**user [peer=github.com-tyvt-skills]**: <skill_content name="openviking-autostart">
<skill_resources>
Base directory for this skill: C:\Users\Administrator\.dsh\skills\openviking-autostart
Resolve relative paths mentioned by this skill against the base directory before using them. Load referenced resources only as needed.
</skill_resources>

<skill_instructions>
# openviking-autostart

会话内发现 OpenViking（127.0.0.1:1933）不可用时，立即按本流程恢复，不等待 OpenViking-Watchdog 计划任务（它依赖 dsh web 在线且延迟数分钟）。

## 1. 确认不可用（1 条命令）

```powershell
try { (Invoke-WebRequest -Uri http://127.0.0.1:1933/health -TimeoutSec 5 -UseBasicParsing).Content } catch { "OV_DOWN: $($_.Exception.Message)" }
```

- 返回含 `"status":"ok"` → 服务正常，结束。
- `OV_DOWN` → 记录 `detected_at = Get-Date`，进入第 2 步。

## 2. 互斥锁（防止与 Watchdog/其他会话双启动）

```powershell
$lock = [System.Threading.Mutex]::new($false, 'Global\OpenVikingAutostart')
if (-not $lock.WaitOne(0)) { "LOCKED: 他方正拉起，转入轮询 /health（第 4 步）后结束" }
```

获取失败时不启动，只轮询等待他人拉起。辅助锁文件（双保险）：`%USERPROFILE%\.openviking\.autostart.lock`，进入前创建，结束时删除。

## 3. 端口分支

```powershell
Get-NetTCPConnection -LocalPort 1933 -State Listen -ErrorAction SilentlyContinue
```

- **未监听** → 第 4 步启动。
- **已监听但 /health 连续 3 次失败（间隔 2s）→ 假死**：
  1. 留证：`Get-Content "$env:USERPROFILE\.openviking\server.log" -Tail 20`
  2. 受控重启：`taskkill /F /IM openviking-server.exe` → 第 4 步启动。
- **已监听且 /health 正常** → 不应到达（第 1 步已判）。

## 4. 启动与分阶段就绪等待

```powershell
$p = Start-Process cmd -ArgumentList '/c', "$env:USERPROFILE\.openviking\start-server.bat" -WindowStyle Hidden -PassThru
```

复用现有 `start-server.bat`（先保 Ollama 11434，再检查 1933 未监听才启动单实例；日志 `%USERPROFILE%\.openviking\server.log`）。`-PassThru` 句柄仅用于失败诊断，不主动 kill。

**阶段一**：等端口 Listen，每 2s 查一次，最多 60s（覆盖 Ollama 冷启动）。
**阶段二**：等 `/health` 返回 `status == "ok"`，每 2s 一次，最多 60s。

判定只用 `status == "ok"`；`auth_mode` 不是健康指标，忽略。

- 成功 → 第 5 步。
- 超时 → **报告人工处理，不重试**。报告必须附：Ollama 11434 状态、`$p.HasExited`/退出码、`server.log` 尾部 20 行。

## 5. 恢复记录

写 OpenViking event memory（try/catch 包裹）：

| 字段 | 含义 |
|---|---|
| `detected_at` | skill 发现不可用的时刻（ISO 8601） |
| `recovered_at` | `/health` 首次 ok 的时刻 |
| `duration_ms` | detected_at → recovered_at |
| `trigger` | `mcp_timeout` \| `health_fail` \| `context_probe` \| `zombie` |
| `version` | /health 返回的 version |

记录写入失败时降级追加到 `%USERPROFILE%\.openviking\.autostart-history.log`，并在结果中标注「记录未落库」。

## 边界

- 只操作健康检查与本机服务拉起，不改任何代码/配置。
- 假死重启前必先留存 server.log 尾部证据。
- 整个流程总耗时上限约 2 分钟，超时即上报，不做二次尝试。
</skill_instructions>
</skill_content>
**user [peer=github.com-tyvt-skills]**: OV_DOWN: 由于目标计算机积极拒绝，无法连接。 (127.0.0.1:1933)
**user [peer=github.com-tyvt-skills]**: LocalPort  State
---------  -----
     1933 Listen
**user [peer=github.com-tyvt-skills]**: {"status":"ok","healthy":true,"version":"0.5.5","auth_mode":"dev"}
**user [peer=github.com-tyvt-skills]**: {"improved": 0, "worse": 0, "same": 3, "anchor_not_in_pool": 1, "note": "rerank sort_key = baseline_rank - 4*path_bonus;...


<!-- MEMORY_FIELDS
{
  "event_name": "openviking_outage_recovery",
  "goal": "recover openviking service",
  "summary": "On 2026-12-10, OpenViking at 127.0.0.1:1933 was detected down with connection refused and MCP request failures; port 1933 was already listening, and /health later returned status ok with version 0.5.5, after which the A/B rerun completed with same=3.",
  "ranges": "72-105",
  "source_extraction_id": "6aef95c2295c48c4b1f75a4278e10cf3",
  "version": 1,
  "memory_type": "events"
}
-->