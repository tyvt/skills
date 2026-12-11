# bug_root_cause消费层与小批提取 hop45 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路 hop45 交接文档，记录队列阈值未达、glob=18 和待写 7 条 URI 的状态。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop=45；新会话按 hop=46 接续；链路不设 maxHops，§4 未清空继续排程。
- 原始目标：20–30 条 bug_root_cause 小批；完成判定：7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab）。
- 触发证据：ContentWrite pending 8838、Reindex in progress 1、TOTAL pending 8865，未达 pending 明显低于约 8000 且无 CONFLICT。

## 状态与约束
- 已读 hop44 并回报目标与待办；`ov reindex viking://user/default/memories/entities/bug_root_cause/` 返回 CONFLICT；MCP glob count 18，仍 <20。
- extract 未执行；build 未执行（无源码改动）；changed_files_ab 未跑；busy 禁止 extract。
- 7 条待写 URI 与 hop26 一致，完整列表见任务主卡；`ov.exe=C:\Program Files\Python310\Scripts\ov.exe`。

## 待办
- 队列缓解后，在 `D:/repository/skills/scripts/memory-pipeline` 执行 `python extract_decisions.py --cat bug_root_cause --limit 7 --wait`。
- reindex 无 CONFLICT 后执行子树 reindex、glob≥20、`changed_files_ab.py` 与 find/rerank。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py`、`changed_files_ab.py`。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop45",
  "source_extraction_id": "bbd8107f31c745c1bbf7f806affa2bdf",
  "version": 1,
  "memory_type": "entities"
}
-->