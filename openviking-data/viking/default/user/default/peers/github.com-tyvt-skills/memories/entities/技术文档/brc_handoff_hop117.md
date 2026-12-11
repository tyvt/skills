# bug_root_cause消费层与小批提取 hop117 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop116 接续、队列仍忙、未 extract、写 hop117 并排 hop118 的记录。

## 接续与队列
- chain_id=bug_root_cause消费层与小批提取；hop116 接续 hop115，读交接并回报 §2 原始目标与 §4 未完成；不设 maxHops。
- 本会话 `ov status`（约 22:03 CST，Connected/Healthy）：Pending=8249、In progress=17、Errors=0；VLM auto/hy4flash-free、Embedding bge-m3-ov。
- `ov observer queue`：Embedding 19/2、Semantic 0/3、AddResource 0/2、Reindex 0/1、ContentWrite 8230/8（processed 1173,total 9411）、SessionCommit 0/1（processed 7479,requeued 7349）、Semantic-Nodes 2466/8（processed 634,total 3108）、TOTAL 8249/17（processed 12777,requeued 7349,total 21043）。
- hop116 交接（约 22:02 CST）：Pending=8256（hop115 8259→8256）、ContentWrite pending=8234/in_progress=8、Semantic-Nodes pending=2468/in_progress=8；MCP glob bug_root_cause=23（≥20 已达成）。
- Reindex in_progress=1 且 ContentWrite pending≈8230，队列仍忙，未达 extract 门槛。

## 决策与排程
- 队列 busy，本跳不执行 extract/reindex/changed_files_ab；完成判定不变：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- 加载 session-handoff 技能写 hop117 交接稿；orchestrator-gate 要求先 todo_write 出计划再落盘。
- 已排 hop118：schedule-e67a736a-cace-414a-85dd-513c8f4a0e6c，DTSTART=20261210T220405（TZID=Asia/Shanghai），target new_once，sessionId=session-45c714cc-223f-4a8d-9609-606aea61778f。

## 环境、约束与锚点
- 构建基线尝试失败：D:\repository\skills 下 package.json not found；结构化执行需绝对 workdir 与安全 program/args，shell 元字符须走 orchestrate 授权。
- 约束：先 observer/ov status/ov task list 再 extract；entities bug_root_cause 用 MCP glob/read，勿 shell 直读 viking URI；勿重跑 141 全量或 405 retrofit。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`、`scripts/memory-pipeline/changed_files_ab.py`；工作区 `D:\repository\skills`。
- 验证状态：written=0；glob=23（≥20）；improved 未测；reindex 未新启；build 未执行（package.json 缺失、无生产代码改动）。
- 新会话第一步：读交接回报 §2/§4；队列空闲（Reindex in_progress=0、ContentWrite 可写）才 extract --wait --limit 7 --cat bug_root_cause → 子树 reindex → changed_files_ab；仍 busy 继续写下一跳。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop117",
  "source_extraction_id": "04333490ab5f4a8d8f04b950ec90cf8d",
  "version": 1,
  "memory_type": "entities"
}
-->