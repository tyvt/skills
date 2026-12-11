# bug_root_cause消费层与小批提取 hop47 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路 hop47 交接文档，确认队列仍忙、reindex CONFLICT、glob=18，extract 未执行。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop=47 接续；下一会话按 hop=48；busy 禁止假定 extract 写入成功。
- 原始目标：20–30 条 bug_root_cause 小批；完成判定：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab）。
- 待写 7 URI 同 hop45 文档 §4，完整列表见任务主卡。

## 状态证据
- `ov observer queue`：ContentWrite pending 8821、Reindex in progress 1、TOTAL pending 8838。
- `ov reindex viking://user/default/memories/entities/bug_root_cause/` → CONFLICT；MCP glob `**/*.md` count 18，仍 <20；extract 因队列 busy 未执行。
- 当前复核队列：ContentWrite pending 8811→8809、TOTAL pending 8831→8829、Reindex in progress 1，errors 0。

## 待办与步骤
- 队列缓解且无 CONFLICT 后，在 `D:/repository/skills/scripts/memory-pipeline` 运行 `python extract_decisions.py --cat bug_root_cause --limit 7 --wait`。
- reindex 无 CONFLICT 后执行子树 reindex、glob≥20、`changed_files_ab.py` 与 find/rerank。
- 新会话先读 §2/§4、按 hop=48 回报；仍 busy 则 ≤30 秒排 hop49。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py`、`changed_files_ab.py`；`ov.exe=C:\Program Files\Python310\Scripts\ov.exe`。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop47",
  "source_extraction_id": "bbd8107f31c745c1bbf7f806affa2bdf",
  "version": 1,
  "memory_type": "entities"
}
-->