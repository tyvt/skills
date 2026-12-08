# Summary
On 2026-12-08, backtest_html.py was updated so save_backtest_html builds the chart payload with build_chart_payload(daily_tables), extracts the basis from the retained __ADVICE_INLINE__ daily block, and passes that basis into render_backtest_html, preserving existing daily advice conditions when the HTML is rewritten.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: 现在在 `save_backtest_html` 提取 basis 并透传。先看当前 `save_backtest_html` 完整尾部。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\backtest_html.py (Lines 1391-1416 of 1417) ===
[Notice: revision=bbbb7326bbc463a9820fff88851fbd342335d6dcc9352a2f42007e43e9e87cb9; bytes=55910.]
1391 |     daily_sections: list[dict] | None = None,
1392 | ) -> str:
1393 |     """写入 HTML 并返回路径；目标已存在时保留其当日建议卡片，避免回测重写覆盖。"""
1394 |     if daily_sections is None and Path(path).exists():
1395 |         old = Path(path).read_text(encoding="utf-8")
1396 |         match = _DAILY_ADVICE_RE.search(old)
1397 |         if match:
1398 |             # 复用旧区块（含卡片与生成时间），保持回测重写幂等
1399 |             daily_block = match.group(0)
1400 |         else:
1401 |             daily_block = render_daily_advice_block()
1402 |     else:
1403 |         daily_block = render_daily_advice_block(daily_sections)
1404 |
1405 |     html = render_backtest_html(
1406 |         title,
1407 |         daily_tables,
1408 |         start_date=start_date,
1409 |         end_date=end_date,
1410 |         subtitle=subtitle,
1411 |         return_pct_by_code=return_pct_by_code,
1412 |     )
1413 |     # render 内已插入占位/传入区块；此处把保留的旧区块替换回去
1414 |     html = _DAILY_ADVICE_RE.sub(lambda _m: daily_block, html, count=1)
1415 |     Path(path).parent.mkdir(parents=True, exist_ok=True)
1416 |     Path(path).write_text(html, encoding="utf-8")
[Notice: 26 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1417; omitted=1; matched=1417; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: `daily_block` 内含 `__ADVICE_INLINE__`。从中提取 basis。加一个正则常量与解析。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: 注意：`payload` 在 `save_backtest_html` 中未定义。需要在函数内构造。修正——用 `build_chart_payload(daily_tables)`。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "conditions_backfill_fix",
  "goal": "Restore HTML conditions",
  "summary": "On 2026-12-08, backtest_html.py was updated so save_backtest_html builds the chart payload with build_chart_payload(daily_tables), extracts the basis from the retained __ADVICE_INLINE__ daily block, and passes that basis into render_backtest_html, preserving existing daily advice conditions when the HTML is rewritten.",
  "ranges": "51-70",
  "source_extraction_id": "c090701ae0e64d0fa2a2025209881116",
  "version": 1,
  "memory_type": "events"
}
-->