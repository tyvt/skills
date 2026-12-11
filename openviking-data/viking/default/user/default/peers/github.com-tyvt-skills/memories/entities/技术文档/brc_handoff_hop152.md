# bug_root_cause消费层与小批提取 hop152 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop152 的队列、glob、阻塞原因与 hop153 续接记录。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop=152，下一跳 hop=153；不设 maxHops。
- 排程指向 hop151 文件未落盘，实际读取 `HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop150-20261210-2251.md`。
- 完成判定：7 条写入 + glob≥20 + find 改善，且 verify_failed=0、changed_files_ab improved>0。
- 已完成：读 hop150、回报 §2/§4、观测 ov status/observer queue、MCP glob 和 reindex 探测。

## 队列与验证
- 2026-12-10 22:54，ov status：Pending=8014、In progress=16、Errors=0；observer queue：ContentWrite pending=7993/in_progress=8，Reindex in_progress=1，Semantic-Nodes pending=2363/in_progress=8，TOTAL pending=8014。
- `ov reindex viking://user/default/memories/entities/bug_root_cause/` 返回 CONFLICT：子树 reindex 进行中。
- MCP glob `bug_root_cause/**/*.md` 得到 18 个文件，低于 glob≥20。
- 验证：written=0，find 改善未测，reindex CONFLICT，未改代码所以 build 未执行。

## 待办与约束
- ContentWrite pending 显著下降且 Reindex in_progress=0 后，运行 `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause`，目标 written≥7、verify_failed=0。
- reindex 空闲后重跑子树 reindex 与 `changed_files_ab.py`，目标 improved>0、glob≥20。
- 建议为 `_write_with_retry` 增加 CONFLICT/busy defer，锚点 `scripts/memory-pipeline/extract_decisions.py:223-241,356-360`。
- 约束：队列忙或 Reindex in_progress>0 禁止 extract；不重跑 141 全量或 405 retrofit；viking:// 用 MCP glob/read；工作区 `D:\repository\skills`，`ov.exe=C:\Program Files\Python310\Scripts\ov.exe`。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop152",
  "source_extraction_id": "15f251df2b034feb8c8c07017419a560",
  "version": 1,
  "memory_type": "entities"
}
-->