（技术记忆摘要。）

- Workspace is `D:\repository\skills`; scan artifacts are under `%TEMP%\ov_disk_scan` (`clean_english_todo.json`, `titles_todo.json`, `abstracts.json`); anchors are `trans_status.jsonl`, `clean_english_todo.json`, and `skills\.tmp-ov-b23\ov_write_b23.py`; process scripts in `skills\.tmp-*` are deleted after handoff; cleanup removes `ov_*` scripts/logs and `ov_disk_scan` after path-prefix validation.
- Agent-guard rejects grep when the path is unspecified or points to the workspace root; use a narrowed path such as `src/views/<module>`, a keyword pattern, and one include glob such as `*.{ts,vue}`; if the target directory is unknown, use `mcp__openviking__search` with `mode=context` and `detail=abstract` before grepping.
- Agent-guard 也会拒绝未指定 path 或指向工作区根的 glob；应把 path 收窄到具体子目录（如 `src/views/<模块>`），pattern 填扩展名（如 `**/*.vue`）；目录未定时先用 `mcp__openviking__search` 定位文件再 glob。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "workspace_layout",
  "source_extraction_id": "a8a785b0fd034538a6fec8b101a16592",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "preferences"
}
-->