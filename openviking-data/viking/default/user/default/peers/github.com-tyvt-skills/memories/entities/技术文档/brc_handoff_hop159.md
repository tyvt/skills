# bug_root_cause消费层与小批提取 hop159 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop159 接续时队列仍忙、未执行 extract、写交接并排 hop160 的记录。

## 接续与队列
- chain_id=bug_root_cause消费层与小批提取；hop158 交接接续 hop159；不设 maxHops；完成判定：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- 本会话 `ov status`（2026-12-10 23:04 CST，Server http://127.0.0.1:1933，Connected/Healthy）：Pending=7972、In progress=17、Errors=0。
- `ov observer queue`：Embedding 22/2、Semantic 0/3、AddResource 0/2、Reindex 0/1、ContentWrite 7950/8（processed 1453,total 9411）、SessionCommit 0/1（processed 7497,requeued 7349）、Semantic-Nodes 2350/8（processed 750,total 3108）、TOTAL 7972/17。
- hop158 交接：Pending=7975、ContentWrite pending=7955/in_progress=8、Reindex in_progress=1、Semantic-Nodes pending=2351/in_progress=8；glob=19（<20）。
- Reindex in_progress=1 且 ContentWrite pending≈7950，队列仍忙未达门槛，未执行 extract_decisions.py。

## glob 与交接落盘
- 首轮 shell glob `**/bug_root_cause*.md` 报 No files found；改用 MCP glob 返回 31 个文件，覆盖 user/entities/bug_root_cause 下实体 .md 与 peers 下 task/tech_doc/events 文件。
- orchestrator-gate 拦截首次落盘：须先 todo_write 列计划；随后创建 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop159-20261210-2305.md`。
- 已排 hop160：schedule-7ab0f282-2a18-4078-8459-b06b0bbc00d3，DTSTART=20261210T230606（TZID=Asia/Shanghai），title=接续 bug_root_cause 小批提取 hop160，target=new_once，cwd `D:\repository\skills`。

## 约束、锚点与下一步
- 先 observer/`ov status` 再 extract；entities bug_root_cause 用 MCP glob/read，勿 shell 直读 viking URI；勿重跑 141 全量或 405 retrofit；队列忙禁止 extract。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`、`scripts/memory-pipeline/changed_files_ab.py`；`ov.exe=C:\Program Files\Python310\Scripts\ov.exe`；工作区 `D:\repository\skills`。
- 验证状态：written=0；MCP glob=31（实体 .md 未单独核数，hop158 为 19）；improved 未测；extract 未跑（队列忙）；build 未执行（仅 plan 交接文档）。
- 新会话第一步：读交接回报 §2/§4；队列空闲（Reindex in_progress=0、ContentWrite 可写）才 extract --wait --limit 7 --cat bug_root_cause → reindex → changed_files_ab；仍 busy 继续写下一跳。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop159",
  "source_extraction_id": "cbe4d7e0bf3e4c8e97d47c9b9e3080a6",
  "version": 1,
  "memory_type": "entities"
}
-->