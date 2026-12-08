# Summary
On 2026-12-08, the empty conditions regression in the generated backtest HTML was traced to save_backtest_html not passing daily_sections to render_backtest_html; render_backtest_html therefore produced inline_by_code={} even though the preserved __ADVICE_INLINE__ block contained condition definitions for H30269, 000922, 930955, 399006, NDX, and SPX.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...1374 |   </script>
1375 | </body>
1376 | </html>
1377 | """
1378 |
1379 |
1380 | def save_backtest_html(
1381 |     path,
1382 |     title: str,
1383 |     daily_tables: list[dict],
1384 |     *,
1385 |     start_date: str | None = None,
1386 |     end_date: str | None = None,
1387 |     subtitle: str = "",
1388 |     return_pct_by_code: dict[str, float | None] | None = None,
1389 |     daily_sections: list[dict] | None = None,
1390 | ) -> str:
1391 |     """写入 HTML 并返回路径；目标已存在时保留其当日建议卡片，避免回测重写覆盖。"""
1392 |     if daily_sections is None and Path(path).exists():
1393 |         old = Path(path).read_text(encoding="utf-8")
1394 |         match = _DAILY_ADVICE_RE.search(old)
1395 |         if match:
1396 |             # 复用旧区块（含卡片与生成时间），保持回测重写幂等
1397 |             daily_block = match.group(0)
1398 |         else:
1399 |             daily_block = render_daily_advice_block()
1400 |     else:
1401 |         daily_block = render_daily_advice_block(daily_sections)
1402 |
1403 |     html = render_backtest_html(
1404 |         title,
1405 |         daily_tables,
1406 |         start_date=start_date,
1407 |         end_date=end_date,
1408 |         subtitle=subtitle,
1409 |         return_pct_by_code=return_pct_by_code,
1410 |     )
1411 |     # render 内已插入占位/传入区块；此处把保留的旧区块替换回去
1412 |     html = _DAILY_ADVICE_RE.sub(lambda _m: daily_block, html, count=1)
1413 |     Path(path).parent.mkdir(parents=True, exist_ok=True)
1414 |     Path(path).write_text(html, encoding="utf-8")
[Notice: 55 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1415; omitted=1; matched=1415; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: `conditions` 全空是核心回归。根因已定位：`save_backtest_html`（L1403-1410）调 `render_backtest_html` 时**未传 `daily_sections`**，导致 render 内 `inline_by_code={}`；而 `__ADVICE_INLINE__` 是渲染后被替换回的旧区块。取证 HTML 里的 `__ADVICE_INLINE__` 是否含条件定义。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
inline_match True
inline_len 6058
keys ['generated_at', 'schema_version', 'basis', 'config']
basis codes ['H30269', '000922', '930955', '000688', '399006', 'NDX', 'SPX']
H30269 conds 2
000922 conds 2
930955 conds 2
399006 conds 4
sample {"name": "PEG(��5������)", "passed": true, "detail": "1.56�����2.2������ 16.6%��", "tip": null}

[exit code: 0]
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\backtest_trade_signals.py (Lines 1294-1313 of 1412) ===
[Notice: revision=a01f2e986c33aa084e96a668896a6b9eb39385572e2ea95b91c7d52a38f38d1c; bytes=45053.]
1294 | def save_result(markdown, filename=None, write_html=True, **html_kwargs):
1295 |     from config import BACKTEST_PRESENT_LABEL
1296 |
1297 |     if filename is None:
1298 |         filename = f"{BACKTEST_PRESENT_LABEL}.md"
1299 |     BACKTEST_DIR.mkdir(parents=True, exist_ok=True)
1300 |     path = BACKTEST_DIR / filename
1301 |     path.write_text(markdown, encoding="utf-8")
1302 |     html_path = None
1303 |     if write_html and html_kwargs.get("daily_tables"):
1304 |         from backtest_html import save_backtest_html
1305 |
1306 |         stem = path.stem
1307 |         html_path = save_backtest_html(
1308 |             BACKTEST_DIR / f"{stem}.html",
1309 |             html_kwargs.get("title", "买卖信号回测"),
1310 |             html_kwargs["daily_tables"],
1311 |             start_date=html_kwargs.get("start_date"),
1312 |             end_date=html_kwargs.get("end_date"),
1313 |             subtitle=html_kwargs.get("subtitle", ""),
[Notice: 20 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1314; omitted=99; matched=1412; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: 根因确认：调用链未传 `daily_sections`，`render` 内 `inline_by_code={}`。修复：`save_backtest_html` 从最终确定的 `daily_block` 中提取 `__ADVICE_INLINE__` 的 `basis`，透传给 `render_backtest_html`。

<!-- MEMORY_FIELDS
{
  "event_name": "conditions_root_cause",
  "goal": "Trace empty conditions",
  "summary": "On 2026-12-08, the empty conditions regression in the generated backtest HTML was traced to save_backtest_html not passing daily_sections to render_backtest_html; render_backtest_html therefore produced inline_by_code={} even though the preserved __ADVICE_INLINE__ block contained condition definitions for H30269, 000922, 930955, 399006, NDX, and SPX.",
  "ranges": "8-24,40-50",
  "source_extraction_id": "c090701ae0e64d0fa2a2025209881116",
  "version": 1,
  "memory_type": "events"
}
-->