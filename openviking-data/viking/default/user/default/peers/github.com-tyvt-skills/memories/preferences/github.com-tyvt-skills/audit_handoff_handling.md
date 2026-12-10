
- 当强制交接在审计 apply 任务仍在运行时触发，先加载 handoff skill，并在写交接文档前用一次调用捕获当前任务状态与时间.
- 交接前先检查后台任务在做什么，让下一跳掌握准确状态；不要假定长时间运行的 apply 已失败，因为收集其输出往往显示它随后不久就完成了.
- 后台 apply 结束后，用任务的真实结果更新交接文档，再用现算的未来 DTSTART 排定下一跳.
- 在交接文档中把简报标记为已投递，这样没有待办项时下一跳可干净终止.
- 当后台 apply 任务没能延续到下一会话时，用 audit.jsonl 对账 result.json 以恢复真实完成数，只重放剩余 URI，因为 apply 脚本是幂等的.
- 交接文档在运行中写入时可能过时；用 audit.jsonl skip 事件等实时日志核对其数字，并按交接文档自身指示以实时证据为准，同时报告差异.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_handoff_handling",
  "source_extraction_id": "21391c5f35e94c64a61cf6fcb5bacbbb",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->