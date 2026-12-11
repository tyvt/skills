---
name: openviking-recall-consumer
description: bug_root_cause 与组件级查询时，用 memory-pipeline CLI 做 changed_files 重排与召不回诊断，再 mcp read。auto-recall 并行，不替代。
---

# openviking-recall-consumer

## 触发
- 用户问根因、历史 bug、`bug_root_cause`、或查询含 `XxxTable.vue` / 组件名片段。

## 流程（一期）
1. `pwsh`：`Set-Location D:\repository\skills\scripts\memory-pipeline`
2. `python agent_recall_rerank.py "<用户意图>" --json`（宽池加 `--wide`）
3. 对 `uris_top` 调用 `mcp__openviking__read`
4. 若怀疑「永远召不回」：`python recall_diagnose.py --json` 看 `SCOPE_GAP` / `FIND_GAP` / `ABSENT`

## 引用
- 细节：`scripts/memory-pipeline/README-recall-consumer.md`
