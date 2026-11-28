- apply 通过 `ov` CLI 逐条 read+write，每次触发 reindex（约 12 秒/条，45 条约 15 分钟）；长时间无输出时先查审计日志进度判断是卡死还是正常推进，不要提前终止。
- 超长记忆条目（如超长交接日志）会让单条 `ov write --wait` 处理显著变慢；脚本带 120s 超时保护会继续后续条目，按进度等待即可，不必提前终止。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "apply_timing",
  "source_extraction_id": "5d5beebf78c24e34bcdd7b93a68d7afe",
  "version": 1,
  "memory_type": "preferences"
}
-->