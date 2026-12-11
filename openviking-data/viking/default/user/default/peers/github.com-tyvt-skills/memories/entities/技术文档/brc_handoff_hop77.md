# bug_root_cause消费层与小批提取 hop77 交接
这是 github.com-tyvt-skills 的 bug_root_cause 消费层与小批提取链路在 hop77 因队列仍忙而只交接、未执行 extract/reindex/changed_files_ab 的记录。

## 交接元信息
- chain_id=bug_root_cause消费层与小批提取；hop=77 接续 hop76 队列门，本跳仍为 queue gate；排定 hop78；不设 maxHops。
- 交接原因：hop=77 schedule 接续；队列门未解除，完成判定不变。
- 原始目标：20–30 条 bug_root_cause 小批；完成判定为 7 条写入 + glob≥20 + find 改善，要求 verify_failed=0、changed_files_ab improved>0。

## 队列与判定
- ov observer queue（2026-12-10 约 21:01 CST hop77）：ContentWrite pending=8540、in_progress=8；Reindex in_progress=1；TOTAL pending=8556。
- 未达 ContentWrite pending 显著下降且 Reindex in_progress=0 的阈值，因此未运行 extract、reindex 或 changed_files_ab。

## 已完成与未完成
- 已完成：读 hop76 交接并回报 §2+§4；复核队列；写 hop77 交接并排 hop78。
- 未完成：队列缓解后运行 `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause`，要求 written≥7 且 verify_failed=0。
- 未完成：Reindex 空闲后做子树 reindex、glob≥20、changed_files_ab improved>0；建议处理 `_write_with_retry` 的 CONFLICT/busy defer 和提交失败不 bump state（`extract_decisions.py:356-360`）。

## 约束与验证
- 关键约束：队列忙时勿反复 write 同一 URI；entities 下 bug_root_cause 用 MCP glob/search/read，勿用 shell cat viking URI；勿重跑 141 全量或 405 retrofit。
- 文件锚点：`scripts/memory-pipeline/extract_decisions.py:223-241`、`scripts/memory-pipeline/extract_decisions.py:356-360`、`scripts/memory-pipeline/changed_files_ab.py`、`ov.exe=C:\Program Files\Python310\Scripts\ov.exe`、工作区 `D:\repository\skills`。
- 验证状态：written=0（本会话未 extract）；hop67 基准 glob=18、improved=0；reindex 未尝试；build 未执行（本跳无源码改动）。
- 新会话第一步：读本文件并回报 §2/§4；队列空闲则 extract→reindex→changed_files_ab；仍 busy 则写 hop78 交接并排下一跳，DTSTART ≤30 秒。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "brc_handoff_hop77",
  "source_extraction_id": "6992e0c0bbcf42878405da5f447b95b4",
  "version": 1,
  "memory_type": "entities"
}
-->