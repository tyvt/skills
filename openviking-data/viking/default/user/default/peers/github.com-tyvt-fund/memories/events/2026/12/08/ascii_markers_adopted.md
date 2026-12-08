# Summary
On 2026-12-08, a UnicodeEncodeError occurred because the GBK console could not encode the checkmark character in test output. The assistant decided to use ASCII markers consistent with append_signal_block in signal_format.py to avoid the crash.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...File "<stdin>", line 19, in <module>
UnicodeEncodeError: 'gbk' codec can't encode character '\u2713' in position 14: illegal multibyte sequence

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 数据隔离已验证：`close` 保持 99.0，`pct_below_high` 保持 0.0481；盘中推演值则写入 `_live` 键。另一个问题：在 GBK 控制台下，`✓/✗` 会崩溃；我正在改用与 `append_signal_block` 一致的 ASCII 标记。

<!-- MEMORY_FIELDS
{
  "event_name": "ascii_markers_adopted",
  "goal": "Use GBK-safe markers",
  "summary": "On 2026-12-08, a UnicodeEncodeError occurred because the GBK console could not encode the checkmark character in test output. The assistant decided to use ASCII markers consistent with append_signal_block in signal_format.py to avoid the crash.",
  "ranges": "132-133",
  "source_extraction_id": "ea5839cc127341e39879a8d492db8b8c",
  "version": 1,
  "memory_type": "events"
}
-->