- apply 通过 ov CLI 逐条写入并回读，输出只在末尾打印且循环无超时保护，中途无输出属正常。
- 带 --wait 等 embedding 时很慢（约 12 秒/条，45 条约 9 分钟），应转后台继续推进，不要干等。
- 每次 ov CLI 调用有 120 秒超时，逐条回写约 45 条会耗时较长；用 audit.jsonl 跟踪进度，不重复触发同一操作。
- MSYS/Git Bash 中 ps 看不到 Windows 进程，不要用 ps 判断后台脚本是否存活；直接查审计日志已追加行数。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "ov回写进度跟踪",
  "source_extraction_id": "cc13039ba82347c09a495f045a7f97a4",
  "version": 1,
  "memory_type": "preferences"
}
-->