# Summary
On 2026-12-10, the peer warned not to rerun recursive fs/ls or HTTP tree scans and to use ov_disk_scan.py instead. The peer also required the main session not to add pure reasoning steps and to advance deterministic or batch actions; the completed sidecar and Summary-title work was explicitly not to be redone.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...- 剩余标题/正文翻译、reindex 全量、复扫、快照同步、提交推送：未执行。
- 构建：未执行（本链仅数据写回，无源码改动，计划已注明）。

## 已知坑与禁止重做
- **不要重跑 sidecar 写回**（2536/2536 已完成）；不要用 abstracts.json 快照判断当前 sidecar 状态。
- 不要重跑 `fs/ls recursive`/HTTP 树递归扫描；用磁盘 `ov_disk_scan.py`。
- 不要向 write 发送含 MEMORY_FIELDS 的正文；API 用 `wait=False`。
- 不要把 mojibake 当错误"修复"；原样保留（含 frontmatter 里的 GBK verdict_note）。
- 不要对 sessions/ 子树或非 ASCII URI 走 API（400）；直接磁盘改 live store。
- reindex `vectors_only` 安全；whole-tree 会 cursor 早停，分批。
- 主会话不要叠加纯推理步；推进下一个确定性/批量动作。...

<!-- MEMORY_FIELDS
{
  "event_name": "known_pitfalls_recorded",
  "goal": "Record task pitfalls",
  "summary": "On 2026-12-10, the peer warned not to rerun recursive fs/ls or HTTP tree scans and to use ov_disk_scan.py instead. The peer also required the main session not to add pure reasoning steps and to advance deterministic or batch actions; the completed sidecar and Summary-title work was explicitly not to be redone.",
  "ranges": "40-43",
  "source_extraction_id": "59ffd1848e7e4fabbaa336e921a3beda",
  "version": 1,
  "memory_type": "events"
}
-->