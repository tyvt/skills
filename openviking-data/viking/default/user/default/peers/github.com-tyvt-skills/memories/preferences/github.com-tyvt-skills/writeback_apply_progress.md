- For large writebacks, use apply with `--wait` and then collect the result; it can run long. After completion, confirm final applied and skipped counts and no concurrent changes before reporting.
- Apply performs an ov write plus readback for each item and is slow, roughly 11-12 seconds per item, with embedding timeout cases up to 120 seconds; expect slow cases to move to the background.
- The apply script can shell out to the ov CLI multiple times per memory, so a 45-item batch can take a long time even when each individual call is normal.
- Large writebacks should run in the background while verification continues; do not wait idly, and do not guess or splice job ids when background execution is slow.
- Use job_list to obtain the real job id and poll until completion; if progress is slow but stable, use a blocking wait to avoid high-frequency polling overhead.
- Stdout redirection output files and job_output may only become visible when the process ends; lack of intermediate stdout is normal, so do not diagnose a hang prematurely.
- During execution, judge progress from audit-log growth rather than repeatedly reading output files that are not yet written.
- audit.jsonl appends one line per apply; its line count indicates progress, and if the path is uncertain, use just-completed apply output to identify it instead of spending time searching.
- If apply runs for many minutes with no output or appears stuck, stop repeating waits and inspect process state and the apply script logic, including network retries, interactive waits, OpenViking health, Ollama health, and the autostart skill.
- 新会话恢复时若上一轮 apply 后台作业已随会话切换中断（job_list 查不到该 job），按交接文档数 audit.jsonl 当日 apply 事件；不足当轮条数就重跑 apply（脚本幂等，已写入的 audit_status 复查不改语义），不要误判为已完成。
- audit.jsonl 原始行数会混入非 apply 事件导致口径偏宽；用 python 按 action 分布和时间戳过滤后再统计本轮 apply 实际进度，并核对 result.json 里全部 uri 是否已被覆盖。
- 后台 apply 的输出会缓冲到进程结束才一次性写入日志；读日志尾部取最终汇总，确认 applied + skipped 等于当轮条数即满足完成判定。
- 含中文或空格的 uri 被判 write_failed_or_unverified 时，detail 里 write 实际为 ok=True，属路径规范化导致回读未匹配，不算任务失败，按本轮规则不重试。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "writeback_apply_progress",
  "source_extraction_id": "5999d6e8971d419899c4e9a6efd87a57",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->