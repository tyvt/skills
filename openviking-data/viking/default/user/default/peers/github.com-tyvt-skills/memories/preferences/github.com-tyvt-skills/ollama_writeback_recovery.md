
- 当 apply 因 OllamaException - Server disconnected 失败时，保留已写入 result.json 的判定结果；用 openviking-autostart skill 恢复 Ollama/1933 embedding 服务，只重跑 apply 步骤。
- 恢复挂起的 apply 时不要重跑 select 或重新校验记忆；已完成的判定在 result.json 中仍然有效。
- 先停止任何挂起的后台 apply 任务（job_kill），确认无残留后再恢复服务。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "ollama_writeback_recovery",
  "source_extraction_id": "2e185498dbae441cac0baa26f09957cb",
  "version": 1,
  "memory_type": "preferences"
}
-->