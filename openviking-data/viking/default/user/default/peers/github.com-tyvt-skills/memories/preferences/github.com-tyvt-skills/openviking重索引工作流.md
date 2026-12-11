- 使用 `ov reindex <uri> --mode <vectors_only|semantic_and_vectors>` 重建索引：`vectors_only` 只重建向量，`semantic_and_vectors` 先重建语义产物再重建向量；用 `--wait true` 阻塞或 `--wait false` 后台执行，`--recursive=false` 仅刷新目标目录。
- 对已有 reindex 的 URI 再次重建会失败并报 CONFLICT “reindex in progress”。
- 写入处于 reindex 覆盖的 URI 可能失败并报 CONFLICT “resource is busy and cannot be written now”；等 reindex 完成后重试。
- 写入冲突后目标文件可能被报告 NOT_FOUND，应通过重新写入或 reindex 再验证。
- 若 reindex 任务失败后锁长期处于僵尸状态，应有控制地重启 OpenViking，并用 `ov health` 确认健康后再重试写入。
- 批量写入后倾向补一次 reindex 来缓解召回问题；若 reindex 后仍召不回，则把 grep 兜底作为可控解法。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "OpenViking重索引工作流",
  "source_extraction_id": "c6d962f3ab2c47b094defedfd3afcb9b",
  "version": 1,
  "memory_type": "preferences"
}
-->