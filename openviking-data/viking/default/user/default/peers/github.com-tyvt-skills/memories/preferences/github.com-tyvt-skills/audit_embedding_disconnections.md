
- 应报告 frontmatter 回读得到的 `verify:ok`，而不是假定写入失败。
- 本地 embedding 服务是 Ollama；断连可能导致个别回读校验失败和条目被跳过，但判定仍然有效，写入返回 ok。
- 审计回写期间，对于仅由环境引起的 Ollama 断连，避免在同一轮自动重试或要求用户确认；将其视为不影响其他回写的环境问题。
- 将 `post_persist_embedding_err` 条目报告为写入后的 embedding 重建错误；若 frontmatter 回读通过，说明它们不改变审计判定。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_embedding_disconnections",
  "source_extraction_id": "9ce121b2a5dc4ab9a0e617ec8a66685a",
  "version": 1,
  "memory_type": "preferences"
}
-->