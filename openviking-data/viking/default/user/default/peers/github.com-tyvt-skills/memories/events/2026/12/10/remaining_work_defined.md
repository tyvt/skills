# Summary
On 2026-12-10, the outstanding work was defined as translating 1121 titles in batches of at most 20, translating 532 clean English bodies in batches of at most 20 while preserving 52 mojibake bodies, running batched vectors_only reindex, rescanning with ov_disk_scan.py against live store and API reads, synchronizing both snapshots, committing and pushing with GIT_EDITOR=true, and cleaning TEMP only after path-prefix validation.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...## 未完成
1. **剩余标题中文化（LLM）**：`titles_todo.json` 1121 条，产品名/标识符（OpenViking/DBX/zhi2-web-admin-h5/agent-guard 等）、代码/路径/命令、分支名与版本号 → 原样保留，只译自然语言。≤20/批。
2. **剩余正文中文化（LLM）**：`clean_english_todo.json` 532 篇全文翻译；`mojibake_keep.json` 52 条原样保留。保留 frontmatter/代码块/路径/命令/产品名/标识符（注意有些条目 frontmatter 的 verdict_note 已是 GBK mojibake，如 work_pattern.md，属白名单保留）。≤20/批。
3. **reindex**：全部写回后对 affected URI 跑 `/api/v1/content/reindex`（mode=vectors_only, wait=true）分批。
4. **复扫验收**：重跑 `%TEMP%\ov_disk_scan.py`，确认 CANDIDATES/SIDECAR_FOREIGN 降到 0 或仅剩白名单（产品名/标识符/mojibake）；分层抽样 API read。**注意 abstracts.json 是快照，验收以 live store 磁盘 + API read 为准**。
5. **快照同步**：own space `scripts/snapshot-openviking-memory.mjs`；peers 用 `scripts/snapshot-openviking-data.mjs`（输出到 skills/openviking-data/，覆盖 user/default 整树含 peers）。
6. **提交推送**：git 提交并推送（GIT_EDITOR=true）。
7. **清理 TEMP**：`ov_*` 脚本/logs/`ov_disk_scan/`，删前校验路径前缀。

## 关键决策与约束...

<!-- MEMORY_FIELDS
{
  "event_name": "remaining_work_defined",
  "goal": "Define remaining work",
  "summary": "On 2026-12-10, the outstanding work was defined as translating 1121 titles in batches of at most 20, translating 532 clean English bodies in batches of at most 20 while preserving 52 mojibake bodies, running batched vectors_only reindex, rescanning with ov_disk_scan.py against live store and API reads, synchronizing both snapshots, committing and pushing with GIT_EDITOR=true, and cleaning TEMP only after path-prefix validation.",
  "ranges": "15-21",
  "source_extraction_id": "59ffd1848e7e4fabbaa336e921a3beda",
  "version": 1,
  "memory_type": "events"
}
-->