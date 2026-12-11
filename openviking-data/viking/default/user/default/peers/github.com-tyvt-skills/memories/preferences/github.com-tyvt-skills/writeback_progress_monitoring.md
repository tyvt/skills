- 当 apply 写回因为每一项都执行 `--wait` 写入和回读、且输出只在最后打印而变得静默时，应检查进程状态和状态文件，并使用审计日志跟踪进度，而不是假定任务卡死。
- 在后台运行长校验脚本和 apply 写回以避免超时；约 45 项时预计约 135 次 ov CLI 调用，单次调用超时接近 120 秒，可通过 grep `audit_status` 条目、批次 URI 的 frontmatter 时间戳、ov 服务健康和进程状态来定位进度。
- 若写入成功但报告 `post_persist_embedding_err`，在验证和简报中说明 frontmatter 未受影响，且不要重写记忆正文。
- During long writeback or reindex tasks, monitor queue health from the queue status table (Reindex, ContentWrite, TOTAL; columns Pending, In Progress, Processed, Requeued, Errors, Total) and summarize it as "queue healthy <pending> pending, <running> running, <errors> errors"; zero errors with active pending or running work indicates a healthy queue.
- 判断健康需结合时间维度：若 content_write 长时间 pending 无推进、admin_reindex 处于 queued 超过 30 分钟且 find 池命中不增长，应判定为队列卡住（即使 errors 为 0）；此时继续 --wait 批量写入只会堆积更多 pending，应先解阻塞。
- 查询任务队列可用 `tasks?status=running`、`tasks?limit=50`、`tasks?state=running`（返回任务数组）；`embedding/tasks`、`vector/tasks`、`queue`、`admin/tasks` 均返回 404，实际 API 路由为 `/api/v1/tasks`（见 server/auth/plugins/api_key.py）。
- REST 取消接口不可用：对 `tasks/<id>/cancel`、`tasks/cancel`、`admin/tasks/cancel`、`queue/clear` 发 POST/DELETE/PATCH 均返回 403/405/404；队列卡住时不要依赖 REST 取消来解阻塞。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "writeback_progress_monitoring",
  "source_extraction_id": "41d642c6ac4143548036320457810c18",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "preferences"
}
-->