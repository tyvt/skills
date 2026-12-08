# Summary
On 2026-12-07, backtest_html.py was updated to remove the head SQL WASM and engine references, embed the advice payload inline inside advice_block, and place the engine script after advice_block with an updated src.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 已改 `export_advice_sqlite.py`。成本已超预算，我加速批量完成剩余代码 edit（不再探索），然后交接验证门给下一跳。

批量改 `backtest_html.py`（内联 script + engine 移位/改 src）、`advice_engine.js`（读内联）、`daily_sync_and_regen.py`（删导出调用）。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: 改模板：删 head 的 sql-wasm/engine 引用，engine 移到 `{advice_block}` 之后并改 src。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: 现在把 engine 引用加在 `{advice_block}` 之后（内联 script 已在该 block 内，确保在 engine 之前）。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "html_inline_template",
  "goal": "inline advice data",
  "summary": "On 2026-12-07, backtest_html.py was updated to remove the head SQL WASM and engine references, embed the advice payload inline inside advice_block, and place the engine script after advice_block with an updated src.",
  "ranges": "66-71",
  "source_extraction_id": "45c98b3230aa45e5b4c5d3a8a49b3726",
  "version": 1,
  "memory_type": "events"
}
-->