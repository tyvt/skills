# bug_root_cause消费层与小批提取 hop136 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop135 接续、队列仍忙、未 extract、写 hop136 交接并排 hop137 的记录。

## 接续与队列
- chain_id=bug_root_cause消费层与小批提取；hop=136（接续 hop135）；不设 maxHops。
- 本会话 `ov status`（2026-12-10 约 22:29 CST，Connected/Healthy）：Pending=8127、In progress=17、Errors=0；VLM auto/hy4flash-free、Embedding bge-m3-ov。
- `ov observer queue`：Embedding 16/2、Semantic 0/3、AddResource 0/2、Reindex 0/1、ContentWrite 8111/8（processed 1292,total 9411）、SessionCommit 0/1（processed 7486,requeued 7349）、Semantic-Nodes 2412/8、TOTAL 8127/17。
- hop135 交接：队列仍 busy、Reindex in_progress=1、未 extract；已排 hop136（schedule-10cc8415）。
- MCP glob bug_root_cause=23 节点（≥20 已达成）；Reindex in_progress=1 且 ContentWrite pending≈8111，队列仍忙，未达 extract 门槛，未执行 extract/reindex/changed_files_ab。

## 决策与排程
- 完成判定不变：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）；glob≥20 已达成。
- 加载 session-handoff 技能写 hop136 交接稿；落盘 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop136-20261210-2230.md` 被 orchestrator-gate 拦截，要求先用 todo_write 出计划。
- 已排 hop137：schedule-8f7da9ca-22a2-4536-a77f-0359580a97eb，title=接续 bug_root_cause 消费层小批提取，DTSTART=20261210T223015（TZID=Asia/Shanghai），target new_once，cwd D:\repository\skills。

## 约束、锚点与验证
- 约束：先 observer/ov status 再 extract；队列 busy / Reindex in_progress>0 禁止 extract；viking:// 用 MCP glob/read，勿当本地路径 ov glob；勿重跑 141 全量或 405 retrofit。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`（建议 `_write_with_retry` CONFLICT/busy defer）、`scripts/memory-pipeline/changed_files_ab.py`；工作区 `D:\repository\skills`。
- 验证状态：written=0（本链累计未达 7）；glob MCP=23；improved 未测；reindex 未新启；build 未执行（本跳仅观测+写交接，无生产代码改动）。
- 新会话第一步：读交接回报 §2/§4；队列空闲（Reindex in_progress=0、ContentWrite 显著下降）才 extract --wait --limit 7 --cat bug_root_cause → reindex → changed_files_ab；仍 busy 则写 hop137 交接并排下一跳（DTSTART ≤30s）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop136",
  "source_extraction_id": "f6202d50741a4f9b8f3ab3ee62e6e670",
  "version": 1,
  "memory_type": "entities"
}
-->