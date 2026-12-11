# bug_root_cause消费层与小批提取 hop157 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop157 接续、队列仍忙、未 extract、写 hop157 交接并排 hop158 的记录。

## 接续与队列
- chain_id=bug_root_cause消费层与小批提取；读交接文档回报 §2 原始目标与 §4 未完成；不设 maxHops；队列忙或 Reindex_in_progress>0 禁止 extract。
- 本会话 `ov status`（2026-12-10 23:01 CST，Connected/Healthy）：Pending=7987、In progress=18、Errors=0；VLM auto/hy4flash-free、Embedding bge-m3-ov。
- `ov observer queue`：Embedding 25/2、Semantic 0/3、AddResource 0/2、Reindex 0/1、ContentWrite 7962/8、SessionCommit 0/2（requeued 7349）、Semantic-Nodes 2353/8、TOTAL 7987/18。
- 队列仍忙（Reindex in_progress=1、ContentWrite≈7962），未达 extract 门槛；未跑 extract_decisions.py。

## 决策与排程
- 完成判定不变：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- MCP glob bug_root_cause：本地 `**/*bug_root_cause*` 未命中，`viking://resources/memories/events/bug_root_cause` 报 NOT_FOUND；改查 `viking://user/default/memories/entities/bug_root_cause/` 得 19 个文件（<20）。
- 交接落盘先被 orchestrator-gate 拦（需先 todo_write 出计划），补 todo_write 后写入成功。
- 已排 hop158：schedule-654d76e3-1e88-4ba9-85c2-7e04d6664154，DTSTART=20261210T230330（TZID=Asia/Shanghai），target new_once，cwd `D:\repository\skills`，标题“接续 bug_root_cause 消费层与小批提取（成本交接·hop158）”。

## 锚点与下一步
- 交接文档 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop157-20261210-2302.md`；脚本锚点 `scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`、`scripts/memory-pipeline/changed_files_ab.py`；`ov.exe=C:\Program Files\Python310\Scripts\ov.exe`。
- 验证状态：written=0；glob=19（<20）；improved 未测；extract/reindex 未跑（队列忙）；build 未执行（未改生产代码）。
- 新会话第一步：读交接回报 §2/§4；队列空闲（Reindex in_progress=0、ContentWrite 显著下降）才 extract --wait --limit 7 --cat bug_root_cause → 子树 reindex → changed_files_ab；仍 busy 继续写下一跳。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop157",
  "source_extraction_id": "e6ba86816d3d4b3cb39656928029053f",
  "version": 1,
  "memory_type": "entities"
}
-->