# bug_root_cause消费层与小批提取 hop156 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop156 的交接状态记录，确认队列仍忙、glob 复核为 18，并准备接续排程。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop=156；新会话按 hop=157 接续；maxHops 未设。
- 原始目标：20–30 条 bug_root_cause 小批；完成判定为 7 条写入、glob≥20、verify_failed=0、changed_files_ab 改善且 improved>0。
- 计划落盘路径：`D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop156-20261210-2301.md`；接续排程使用 DTSTART=20261210T230105（Asia/Shanghai）。

## 队列与验证
- 2026-12-10 会话中 `ov status` 显示 Connected/Healthy，Pending=7990、In progress=18、Errors=0。
- `ov observer queue` 显示 Reindex in_progress=1、ContentWrite pending=7965/in_progress=8、Semantic-Nodes pending=2354/in_progress=8、TOTAL pending=7990/in_progress=18；errors=0。
- MCP glob 在 `bug_root_cause` 下发现 18 个文件，仍低于 glob≥20 的完成阈值。
- 因 Reindex=1 且 ContentWrite≈7965，队列仍忙，未执行 extract、reindex 或 changed_files_ab。
- 验证状态：written=0、improved 未测、extract/reindex 未运行、build 未执行。

## 待办与约束
- 待 ContentWrite 明显下降且 Reindex in_progress=0 后，在 `D:\repository\skills` 运行 `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause`，要求 written≥7、verify_failed=0。
- reindex 空闲后再做子树 reindex，并运行 `changed_files_ab.py` 达到 improved>0；同时继续满足 glob≥20。
- 已知坑：本次直接 write hop156 交接被 orchestrator-gate 拦截，要求先用 `todo_write` 列出本轮改动计划再重试；探索前还需按 P0-2 先派只读子代理。
- 新会话第一步：读交接文档并回报原始目标与未完成项；仍 busy 则按 ≤30 秒排下一跳。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop156",
  "source_extraction_id": "e13b73a5d3694e50baaf622a767b4741",
  "version": 1,
  "memory_type": "entities"
}
-->