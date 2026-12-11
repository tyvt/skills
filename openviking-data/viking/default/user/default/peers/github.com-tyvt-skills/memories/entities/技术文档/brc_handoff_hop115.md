# bug_root_cause消费层与小批提取 hop115 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop115 接续时队列仍忙、只交接未执行 extract/reindex/changed_files_ab 的记录。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop=115 接续 hop114；不设 maxHops；写 hop115 交接并排下一跳。
- 完成判定不变：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- 首次探索前未派只读子代理被 P0-2 拦截；hop113 交接文件读取报 not found，改读 hop114。

## 队列与判定
- hop114（约 2026-12-10 21:59 CST）：Pending=8269（hop113 8293→8282→8269 缓降）、ContentWrite pending≈8253/in_progress=8、Reindex in_progress=1、Semantic-Nodes pending=2472/in_progress=8。
- 本会话 `ov status`（Server http://127.0.0.1:1933，Connected/Healthy）：Pending=8259、In progress=17、Errors=0；VLM auto/hy4flash-free、Embedding bge-m3-ov。
- `ov observer queue`：Embedding 17/2、Reindex 0/1、ContentWrite 8242/8（processed 1161,total 9411）、SessionCommit 0/1（processed 7478,requeued 7349）、Semantic-Nodes 2469/8（processed 631,total 3108）、TOTAL 8259/17（processed 12730,requeued 7349,total 21006）。
- MCP glob bug_root_cause=23 文件（glob≥20 已达成）；Reindex in_progress=1 且 ContentWrite pending 高，队列仍忙，未达 extract 门槛。

## Reindex 探针与交接
- `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait false` → [CONFLICT] already has a reindex in progress（exit code 1）。
- 判定队列仍忙，未 extract/reindex/changed_files_ab；加载 session-handoff 技能撰写 hop115 交接（DTSTART ≤30s 排下一跳）。
- 新会话第一步：读交接文件并回报 §2/§4；队列空闲（Reindex in_progress=0、ContentWrite 可写）才 extract --wait --limit 7 --cat bug_root_cause → 子树 reindex → changed_files_ab；仍 busy 继续写下一跳。

## 约束与锚点
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`、`scripts/memory-pipeline/changed_files_ab.py`；工作区 `D:\repository\skills`。
- 约束：先 observer/`ov status`/`ov task list` 再 extract；entities bug_root_cause 用 MCP glob/read，勿 shell 直读 viking URI；勿重跑 141 全量或 405 retrofit。
- 验证状态：written=0；glob=23（≥20）；improved 未测；reindex 未新启；build 未执行（无生产代码改动）。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop115",
  "source_extraction_id": "98d9a19063b74efd91b50bce9e3ed6d8",
  "version": 1,
  "memory_type": "entities"
}
-->