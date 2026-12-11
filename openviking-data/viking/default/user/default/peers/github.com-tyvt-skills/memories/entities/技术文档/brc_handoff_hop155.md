# bug_root_cause消费层与小批提取 hop155 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop155 的队列观测、glob 计数、写交接与下一跳排程记录。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop154 接续，hop=155 接续并安排 hop156；不设 maxHops。
- 原始目标：20–30 条 bug_root_cause 小批；完成判定：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- 队列忙或 Reindex in_progress>0 时禁止 extract；ContentWrite≈8k 时 extract 首 URI 易失败。
- 新会话第一步：读 hop155 交接并回报 §2+§4；queue 空闲后 extract→reindex→changed_files_ab；仍 busy 则继续写下一跳。

## 队列与校验
- hop154 记录（2026-12-10 22:57）：Pending=7999、In progress=18、Errors=0；ContentWrite pending=7980/in_progress=8、Reindex in_progress=1、Semantic-Nodes pending=2357/in_progress=8、TOTAL pending=7999；未执行 extract。
- 本会话 `ov status`（2026-12-10 22:58 CST，Server http://127.0.0.1:1933）：Connected/Healthy；Pending=7996、In progress=18、Errors=0；VLM auto/hy4flash-free、Embedding bge-m3-ov；retrieval 817 queries、5.6% zero-result；filesystem 3 mounts、14.1M ops。
- `ov observer queue`：Embedding 22/2（processed 4832,total 4856）、Semantic 0/3、AddResource 0/2、Reindex 0/1、ContentWrite 7974/8（processed 1429,total 9411）、SessionCommit 0/2（processed 7493,requeued 7349,total 7495）、Semantic-Nodes 2356/8（processed 744,total 3108）、TOTAL 7996/18（processed 13754,requeued 7349,total 21768）。
- MCP glob `bug_root_cause` 的 `**/*.md` 找到 18 个文件（<20），覆盖 `-/`、`-2-0/`、`-G/`、`-V3/`、`estate-manage/` 子树及 `删除_ID_不匹配.md`。

## 结果与排程
- 队列仍忙（Reindex=1、ContentWrite≈8k），未执行 extract/reindex/changed_files_ab；written=0，improved 未测，build 未执行（未改代码）。
- 因 orchestrator-gate，先用 todo_write 列计划后写入 `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop155-20261210-2258.md`，文件已创建。
- 排定任务 `接续 bug_root_cause 提取 hop156`：DTSTART=20261210T230005（Asia/Shanghai），RRULE:FREQ=DAILY;COUNT=1，target=new_once，投递会话 session-8cb65b4c-3ac2-4b7c-b72e-0972c69f2cf9，任务 id=schedule-38bedaf7-e60e-4949-8180-6fabf02d9eb2，scheduledAtLocal=2026-12-10 23:00:05+08:00。
- 排程 prompt 要求读取上述 hop155 交接并按「新会话第一步」接续；目标为队列空闲后 extract 写 7 条、reindex 与 changed_files_ab improved>0；新会话 cwd=`D:\repository\skills`，agentPreset=standard。

## 约束与锚点
- 已知坑与禁止重做：先 observer/`ov status` 再 extract；viking:// 用 MCP glob/read，勿当本地路径；勿重跑 141 全量或 405 retrofit。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241、:356-360`、`scripts/memory-pipeline/changed_files_ab.py`；`ov.exe=C:\Program Files\Python310\Scripts\ov.exe`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop155",
  "source_extraction_id": "b3a558062c9844a58e544aa1ca79c048",
  "version": 1,
  "memory_type": "entities"
}
-->