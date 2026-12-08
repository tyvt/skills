# Summary
On 2026-12-07, export_advice_sqlite.py was refactored to expose build_inline_payload(sections=None), stop writing SQLite and copying assets, and act as a lightweight validation entry.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 事实齐全，决策已定，开始实施。先改 `export_advice_sqlite.py`：抽出 `build_inline_payload(sections=None)`。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\export_advice_sqlite.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: 继续改 `main()`：去写库、去复制，改为轻量校验入口。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\export_advice_sqlite.py has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "export_advice_refactor",
  "goal": "refactor advice export",
  "summary": "On 2026-12-07, export_advice_sqlite.py was refactored to expose build_inline_payload(sections=None), stop writing SQLite and copying assets, and act as a lightweight validation entry.",
  "ranges": "62-65",
  "source_extraction_id": "45c98b3230aa45e5b4c5d3a8a49b3726",
  "version": 1,
  "memory_type": "events"
}
-->