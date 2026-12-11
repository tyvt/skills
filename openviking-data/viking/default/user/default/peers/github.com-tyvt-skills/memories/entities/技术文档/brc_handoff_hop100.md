# bug_root_cause消费层与小批提取 hop100 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop99→hop100 续接时队列仍忙、只交接未执行 extract/reindex/changed_files_ab 的记录。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop=100 接续 hop99；排定 hop101；不设 maxHops。
- 完成判定不变：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- hop99 交接：queue gate 仍阻塞 extract/reindex；ov observer queue（2026-12-10 21:29 CST）ContentWrite pending=8400/in_progress=8、Reindex in_progress=1、Semantic-Nodes pending=2510/in_progress=8；ov status Pending=8416/in_progress=16；glob=17。

## 队列与判定
- 本会话 `ov observer queue` (healthy)：ContentWrite pending=8394/in_progress=8（processed 1009,total 9411）、Reindex 0/1、Semantic-Nodes pending=2509/in_progress=8、Embedding 16/2、TOTAL pending=8410/in_progress=16；errors 0。
- MCP glob `**/*bug_root_cause*.md` under entities=17（仍<20）；未达 ContentWrite 显著下降且 Reindex in_progress=0 的门槛，未运行 extract、reindex 或 changed_files_ab。

## 交接与排程
- 写 hop100 交接文档先被 orchestrator-gate 拦截（须先 todo_write 列计划），列计划后于 2026-12-10 创建 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop100-20261210-2132.md`。
- 排定 hop101：DTSTART;TZID=Asia/Shanghai:20261210T213137，RRULE:FREQ=DAILY;COUNT=1，target=new_once。
- 新会话第一步：读本文件并回报 §2/§4；队列空闲才 extract→reindex→changed_files_ab，仍 busy 继续写下一跳交接（DTSTART ≤30s）。

## 验证状态与约束
- 验证状态：written=0（本会话未 extract）；glob=17、improved 未测（仍 busy）；reindex 未新启；build 未执行（无源码改动，仅 D:\plan 交接文档）。
- 约束：队列忙勿反复 write 同 URI；entities 下 bug_root_cause 用 MCP glob/search/read，勿 shell cat viking URI；勿重跑 141 全量或 405 retrofit。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`、`scripts/memory-pipeline/changed_files_ab.py`；ov.exe=C:\Program Files\Python310\Scripts\ov.exe；工作区 D:\repository\skills。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop100",
  "source_extraction_id": "28233631487f42408bff8c68350f1b9f",
  "version": 1,
  "memory_type": "entities"
}
-->