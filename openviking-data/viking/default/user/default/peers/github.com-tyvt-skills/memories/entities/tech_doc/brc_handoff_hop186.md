# bug_root_cause消费层与小批提取 hop186 交接
这是 github.com-tyvt-skills 在 2026-12-10 接续 hop185 交接文档的会话；因 OpenViking 队列仍忙，未执行 extract，准备写 hop186 交接并排下一跳。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；本会话读取 hop185 交接，队列仍忙则写 hop186 并排程；不设 maxHops。
- 读取文档：`D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop185-20261210-2350.md`（LastWriteTime 2026/12/10 23:50:35）；前一跳 hop184 为 20261210-2349。
- 原始目标：20–30 条 bug_root_cause 小批；完成判定=7 条写入 + glob≥20 + find 改善（verify_failed=0；changed_files_ab improved>0）。
- 会话首步已回报 §2 原始目标与 §4 未完成项。

## 队列与 glob 证据
- `ov status`（约 2026-12-10 23:50 CST）：OpenViking Connected (Healthy)，Pending=7772、In progress=18、Errors=0；ov.exe=`C:\Program Files\Python310\Scripts\ov.exe`。
- `ov observer queue`：Embedding 34/2（processed=5462、total=5498）；Semantic 0/3；AddResource 0/2；Reindex 0/1；ContentWrite 7738/8（processed=1665、total=9411）；SessionCommit 0/2（processed=7503、requeued=7349、total=7505）；Semantic-Nodes 2250/8（processed=850、total=3108）；TOTAL 7772/18（processed=14630、requeued=7349、total=22420）。
- MCP glob `viking://user/default/memories/entities/` `**/*bug_root_cause*` → 18 个路径（低于 ≥20 阈值），位于 `entities/bug_root_cause/` 下 zhi2-web-admin、zhi1-web-admin、estate-manage/data-property 等节点。
- 因 Reindex in_progress=1、ContentWrite pending≈7738，判定队列 busy；written=0，未执行 extract/reindex/changed_files_ab。

## 未完成与约束
- 待办：Reindex in_progress=0 后 `extract_decisions.py --wait --limit 7 --cat bug_root_cause`（cwd=`D:\repository\skills`；written≥7、verify_failed=0）；再 reindex + `changed_files_ab.py` 使 improved>0；glob≥20。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241`、`:356-360`；`scripts/memory-pipeline/changed_files_ab.py`。
- 约束：探索先派 dsh-explore 只读子代理（未知根/跨模块/批量≥3 一律先派，主控只收 ≤30 行结论）；viking URI 用 MCP glob/search/read，勿 shell `ov glob` 当本地路径；grep/glob 必须指定具体子目录 path；队列忙勿重复写同一 URI。
- 下一步：仍 busy 则写 hop186 交接并排程 ≤30s；队列空闲则 extract→reindex→changed_files_ab。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "brc_handoff_hop186",
  "source_extraction_id": "57087c63e47e480dbc6fe7ba545e0c5b",
  "version": 1,
  "memory_type": "entities"
}
-->