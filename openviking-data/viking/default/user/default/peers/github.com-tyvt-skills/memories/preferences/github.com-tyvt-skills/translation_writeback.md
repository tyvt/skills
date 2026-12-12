（技术记忆摘要。）

- Write back with `ov_apply_trans.py`: run a dry run first, then `--apply`; the API path POSTs `{uri, content, mode:"replace", wait:false}` to `/api/v1/content/write`, while URIs containing `/sessions/` or non-ASCII characters are written directly to the live store on disk; `trans_status.jsonl` records done URIs for resume.
- Write back with body text and no `MEMORY_FIELDS`; API writes use `wait=False` per URI followed by one final reindex; API reads use GET with content in the `result` field and no more than 5 consecutive pages.
- Avoid forced reindex when a lock conflict exists; rely on write auto-indexing and retry reindex when the lock is free.
- For writebacks where semantic processing may falsely time out, submit `ov write --from-file` without `--wait`, collect pending URIs, and confirm landing by readback instead of blocking on the submit call.
- 写回前可用 `_ov_search_dup` 做语义查重：执行 `ov(["search", f"dedup_key:{ck}", "--limit", "3"])`，命中 `dedup_key` 视为重复；查重失败时保守返回 False，不阻断写入。
- `_write_with_retry` 写回时不带 `--wait`，提交即返回，落库交给 `verify_written` 校验；遇到 `subprocess.TimeoutExpired` 视为待定（返回 False）交回读判定，不视为成功也不中断。
- `_write_with_retry` 遇到 `RuntimeError` 时，仅当消息含 "OpenViking API Error" 或 "timeout" 才当作瞬时错误有限重试（retries=3、delay=2），否则或达到上限即抛出，避免吞掉真实参数/权限错误。
- `verify_written` 每批 20 个 URI 回读校验：`out = ov(["read", uri])`，输出非空且不含 "NOT_FOUND"/"not found" 视为成功；失败项有限重试，最终失败记入 `verify_failed` 返回。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "translation_writeback",
  "source_extraction_id": "963c9fd6805e4d5d8177c28be67ec96f",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "preferences"
}
-->