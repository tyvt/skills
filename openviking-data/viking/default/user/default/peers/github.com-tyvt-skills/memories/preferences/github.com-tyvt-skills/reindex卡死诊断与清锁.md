- 判断 reindex 是否卡死时查任务真实状态：status=running 但 stage 长期停在 queued、updated_at 长时间不变，说明 reindex 根本没推进。
- 只看 server.log 中的 [Reindex] 日志（如 Failed to release cancelled lock handoff: token_unavailable）确认是否卡死，不要让它挂着。
- 确认卡死后按 hop200 清锁流程处理：停服、将任务 JSON 标为 cancelled、删除 .exact.ovlock 锁文件、重启服务并确认 isLocked=false；清理后不主动再发起 ov reindex 以免再次 CONFLICT/queued。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "reindex卡死诊断与清锁",
  "source_extraction_id": "7119d86f49074f3eae674e4ce3027648",
  "version": 1,
  "memory_type": "preferences"
}
-->