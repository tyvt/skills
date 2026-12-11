# bug_root_cause消费层与小批提取 hop83 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop82→hop83 续接时的队列、glob、reindex 状态与 hop84 排程记录。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop=83 接续；下一跳 hop=84；不设 maxHops。
- 完成判定不变：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- hop82 交接：队列仍为 queue gate；ContentWrite pending 8503/in_progress 8、Reindex in_progress 1、Semantic-Nodes pending 2539/in_progress 8、TOTAL pending 8519。

## 队列与状态
- hop83 `ov observer queue` (healthy) 仍忙：Embedding 17/2、Semantic 0/3、AddResource 0/2、Reindex 0/1、ContentWrite 8495/8（processed 908,total 9411）、SessionCommit 0/1（processed 7468,requeued 7349）、Semantic-Nodes 2538/8；TOTAL pending 8512/in progress 17；errors 0。
- MCP glob `**/*bug_root_cause*.md` under entities=17（仍<20）；未跑 extract/changed_files_ab。
- `ov reindex viking://user/default/memories/entities/` → [CONFLICT] lock acquire timed out after 41ms。

## 交接与排程
- 首次写 hop83 文档被 orchestrator-gate 拦截（须先 todo_write 列计划），列计划后成功继续。
- 排定 hop84（schedule-e24929fe-7dc1-4a7a-bd91-d9ba800d574d）：DTSTART;TZID=Asia/Shanghai:20261210T211125，RRULE:FREQ=DAILY;COUNT=1，target=new_once。
- 新会话第一步：读 hop83 文档、回报 §2+§4；队列空闲才 extract→reindex→changed_files_ab，仍 busy 继续写下一跳交接（DTSTART ≤30s）。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`、`changed_files_ab.py`；ov.exe=C:\Program Files\Python310\Scripts\ov.exe；工作区 D:\repository\skills。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop83",
  "source_extraction_id": "0860db25f9994bc2899fa63c2d55952d",
  "version": 1,
  "memory_type": "entities"
}
-->