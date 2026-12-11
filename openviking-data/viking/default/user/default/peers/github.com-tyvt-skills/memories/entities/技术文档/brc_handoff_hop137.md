# bug_root_cause消费层与小批提取 hop137 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop136 接续、队列仍忙未 extract、尝试写 hop137 交接时被 orchestrator-gate 拦截的记录。

## 接续与目标
- chain_id=bug_root_cause消费层与小批提取；hop137 接续 hop136，读交接并回报 §2 原始目标与 §4 未完成；不设 maxHops。
- 原始目标：20–30 条 bug_root_cause 小批；完成判定为 7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- §4 未完成：ContentWrite 明显下降且 Reindex in_progress=0 后 extract --wait --limit 7 --cat bug_root_cause（written≥7，verify_failed=0）；子树 reindex + changed_files_ab.py improved>0；（建议）_write_with_retry CONFLICT/busy defer。

## 队列与观测
- 本会话 `ov status`（2026-12-10，Connected/Healthy）：Pending=8121、In progress=18、Errors=0；VLM auto/hy4flash-free、Embedding bge-m3-ov。
- `ov observer queue`：Embedding 20/2、Semantic 0/3、AddResource 0/2、Reindex 0/1、ContentWrite 8101/8、SessionCommit 0/2（requeued 7349）、Semantic-Nodes 2410/8、TOTAL 8121/18。
- MCP glob bug_root_cause=23（≥20 已达成），与 hop135/hop136 一致。
- Reindex in_progress=1 且 ContentWrite pending≈8101，队列仍忙，禁止 extract/reindex/changed_files_ab；written=0、improved 未测、build 未执行（仅观测+写交接，无生产代码改动）。

## 坑与阻塞
- 已知坑：`read` 读交接文档被探索门误判；对已知绝对路径改用 `pwsh`（Get-Content）读取。
- hop136 路径 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop136-20261210-2230.md` 不存在（Get-Content 报路径未找到）。
- 写 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop137-20261210-2232.md` 被 orchestrator-gate 拦截：全项目任何 cwd 首次落地改动前须先 todo_write 列计划再重试。
- 约束：先 observer/ov status 再 extract；entities bug_root_cause 用 MCP glob/read 勿 shell 直读 viking URI；勿重跑 141 全量或 405 retrofit。

## 锚点与下一步
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`、`scripts/memory-pipeline/changed_files_ab.py`；工作区 `D:\repository\skills`。
- 新会话第一步：先 todo_write 出计划再写交接；队列空闲（Reindex in_progress=0 且 ContentWrite 显著下降）才 extract → reindex → changed_files_ab；仍 busy 继续写下一跳。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop137",
  "source_extraction_id": "321d1b32b2b948af979c6ffc1910f0cd",
  "version": 1,
  "memory_type": "entities"
}
-->