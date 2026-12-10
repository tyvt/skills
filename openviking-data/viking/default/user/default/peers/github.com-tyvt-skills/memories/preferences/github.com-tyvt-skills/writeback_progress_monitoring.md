
- 当 apply 写回因为每一项都执行 `--wait` 写入和回读、且输出只在最后打印而变得静默时，应检查进程状态和状态文件，并使用审计日志跟踪进度，而不是假定任务卡死。
- 在后台运行长校验脚本和 apply 写回以避免超时；约 45 项时预计约 135 次 ov CLI 调用，单次调用超时接近 120 秒，可通过 grep `audit_status` 条目、批次 URI 的 frontmatter 时间戳、ov 服务健康和进程状态来定位进度。
- 若写入成功但报告 `post_persist_embedding_err`，在验证和简报中说明 frontmatter 未受影响，且不要重写记忆正文。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "writeback_progress_monitoring",
  "source_extraction_id": "9bf48861b41849d98e81eecfe00b81a7",
  "version": 1,
  "memory_type": "preferences"
}
-->