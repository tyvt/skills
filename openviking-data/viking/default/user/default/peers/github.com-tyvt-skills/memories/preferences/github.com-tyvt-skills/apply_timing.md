- apply 通过 `ov` CLI 逐条 read+write，每次触发 reindex（约 12 秒/条，45 条约 15 分钟）；长时间无输出时先查审计日志进度判断是卡死还是正常推进，不要提前终止。
- 超长记忆条目（如超长交接日志）会让单条 `ov write --wait` 处理显著变慢；脚本带 120s 超时保护会继续后续条目，按进度等待即可，不必提前终止。
- 若 apply 回写时 Ollama embedding 服务瞬时断连（Server disconnected，端口 11434），先查服务状态并等待其自恢复（bge-m3-ov 模型重新在线）后重试 apply；瞬时断连通常可自愈，不必中止或改流程。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "apply_timing",
  "source_extraction_id": "858b6206b045442cb2b2246103ccf777",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->