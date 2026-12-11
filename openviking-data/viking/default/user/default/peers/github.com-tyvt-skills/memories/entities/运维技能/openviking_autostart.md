# OpenViking 自启动技能（记录）
openviking-autostart 技能用于在本地 OpenViking 服务不可用时立即自动恢复，不等延迟的 OpenViking-Watchdog 计划任务。

## 位置与触发
- 基础目录：`C:\Users\Administrator\.dsh\skills\openviking-autostart`。
- 当 127.0.0.1:1933 的 OpenViking 不可用时触发，记录 detected_at 以计算恢复时长。
- 使用 `Global\OpenVikingAutostart` 互斥锁与 `%USERPROFILE%\.openviking\.autostart.lock` 防止与 Watchdog/其他会话双启动。

## 恢复流程
- 检查 `/health`；返回 OV_DOWN 进入恢复，健康则结束。
- 端口 1933 未监听 → 用 `start-server.bat` 启动；已监听但 /health 连续 3 次失败 → 留存 `server.log` 尾部证据后受控重启 `openviking-server.exe`。
- 分阶段等待：端口 Listen（最多 60s）后 `/health` 的 status == "ok"（最多 60s）；`auth_mode` 不作为健康指标。

## 恢复记录
- 成功时写 OpenViking event 记忆，含 detected_at、recovered_at、duration_ms、trigger（mcp_timeout/health_fail/context_probe/zombie）与 version。
- 超时则上报人工处理、不重试，并附 Ollama 11434 状态、进程退出状态与 server.log 尾部；记录失败降级追加到 `autostart-history.log` 并标注“记录未落库”。
- 边界：只做健康检查与本机服务拉起，总耗时约 2 分钟上限，不改代码/配置。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "运维技能",
  "name": "openviking_autostart",
  "source_extraction_id": "ebbb8e1d12d44c2db804b72af0d1d6db",
  "version": 1,
  "memory_type": "entities"
}
-->