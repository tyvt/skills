# Summary
On 2026-12-09, verification of the fund backtest repository showed that for NDX and SPX the embedded HTML buy amounts were a flat 50 per buy (NDX: 1006 buys totaling 50300; SPX: 824 buys totaling 41200), while the report showed 54935 and 42121, unlike the other indices whose HTML and report amounts matched. The assistant confirmed the concrete mismatch and began tracing the root cause, noting that the chart data path (collect_trade_chart_tables through get_chart_buy_amount) may skip the change-scaling applied by the report's main simulation for US indices.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
=== A) embedded HTML trade data vs report ����ͳ�� ===
code     buys_html  buys_md sells_html sells_md  invest_html  invest_md  match
H30269        1049     1049          0        0        52825      52825  OK
000922        1148     1148          0        0        57803      57803  OK
930955         660      660          0        0        33305      33305  OK
000688         320      320          1        1        39302      39302  OK
399006         764      764          2        2        80625      80625  OK
NDX           1006     1006          0        0        50300      54935  DIFF
SPX            824      824          0        0        41200      42121  DIFF

=== B) report ���յ������� ���س� (Python/unitized) ===
| �ƴ�50 | 000688 | ��64% | �� | ��7% | ��38% | ��ֵ+���� |
| ��ҵ��ָ | 399006 | �� | PEG��2.2 | ��6% | �� | ��ֵ��λ(PE/PB��85%)+PEG��3.0+��ֵ�� |
| ��˹���100 | NDX | �� | Fwd PE��87% | �� | ��68% | �ƶ�ֹӯ+��ֵ |
| ����500 | SPX | �� | Fwd PE��87% | �� | ��68% | �ƶ�ֹӯ+��ֵ |
| ��֤�����Ͳ��� | H30269 | ������ | 1049 | 0 | 52,825 | ��Ƶ��ÿ���������� |
| ��֤���� | 000922 | ������ | 1148 | 0 | 57,803 | ��Ƶ��ÿ���������� |
| �����Ͳ�100 | 930955 | ������ | 660 | 0 | 33,305 | ��Ƶ��ÿ���������� |
| �ƴ�50 | 000688 | ���� | 320 | 1 | 39,302 | ��Ƶ��ÿ���������� |
| ��ҵ��ָ | 399006 | ���� | 764 | 2 | 80,625 | ��Ƶ��ÿ���������� |
| ��˹���100 | NDX | ���� | 1006 | 0 | 54,935 | ��Ƶ��10Y�ո���Forward PE���¶��룩��QDII �޹��½���С���Ͷ |
| ����500 | SPX | ���� | 824 | 0 | 42,121 | ��Ƶ��10Y�ո���Forward PE�������룩��QDII �޹��½���С���Ͷ |
| ��˹���100 | NDX | +185.6% | +9.2% | 0.71 | 0.70 | -35.6% | �� |
| ����500 | SPX | +126.7% | +7.1% | 0.60 | 0.56 | -33.9% | �� |
| ��ҵ��ָ | 399006 | +87.3% | +5.6% | 0.52 | 0.21 | -35.8% | �� |
| �����Ͳ�100 | 930955 | +81.8% | �� | 0.41 | 0.40 | -21.2% | ƫ�� |
| ��֤�����Ͳ��� | H30269 | +107.1% | �� | 0.40 | 0.41 | -27.8% | ƫ�� |
| ��֤���� | 000922 | +84.2% | �� | 0.32 | 0.39 | -27.1% | ƫ�� |
| �ƴ�50 | 000688 | +68.3% | +8.8% | 0.18 | 0.05 | -48.5% | ƫ�� |

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: Found a concrete discrepancy: for NDX and SPX, buy **counts** match but the HTML's embedded invested amounts are flat 50×count (50300/41200) while the report shows 54935/42121. Let me confirm the root cause before calling it.
**user [peer=github.com-tyvt-fund]**: <path>D:\repository\fund\_verify_html_vs_backtest.py</path>
<type>file</type>
<content>
Updated file
</content>
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
=== buy_amounts distribution per code (embedded HTML) ===
H30269   n= 1049 sum=  52825.00 uniq_count=  51 min=25.00 max=94.00 first10=[25.0, 27.0, 28.0, 29.0, 31.0, 32.0, 34.0, 35.0, 36.0, 37.0]
000922   n= 1148 sum=  57803.00 uniq_count=  52 min=25.00 max=95.00 first10=[25.0, 27.0, 30.0, 31.0, 33.0, 34.0, 35.0, 36.0, 37.0, 38.0]
930955   n=  660 sum=  33305.00 uniq_count=  37 min=30.00 max=92.00 first10=[30.0, 33.0, 34.0, 38.0, 39.0, 40.0, 41.0, 42.0, 43.0, 44.0]
000688   n=  320 sum=  39302.00 uniq_count= 128 min=43.00 max=242.00 first10=[43.0, 44.0, 45.0, 47.0, 49.0, 50.0, 51.0, 52.0, 53.0, 54.0]
399006   n=  764 sum=  80625.00 uniq_count= 168 min=26.00 max=244.00 first10=[26.0, 28.0, 30.0, 37.0, 38.0, 39.0, 40.0, 41.0, 42.0, 43.0]
NDX      n= 1006 sum=  50300.00 uniq_count=   1 min=50.00 max=50.00 first10=[50.0]
SPX      n=  824 sum=  41200.00 uniq_count=   1 min=50.00 max=50.00 first10=[50.0]

=== sidecar byCode amount/changePct/mult ===
H30269   amount=52 changePct=-0.0036 mult=1.036 signal=����
000922   amount=52 changePct=-0.0033 mult=1.033 signal=����
930955   amount=52 changePct=-0.0039000000000000003 mult=1.039 signal=����
000688   amount=42 changePct=0.015300000000000001 mult=0.847 signal=����
399006   amount=54 changePct=-0.0084 mult=1.084 signal=����
NDX      amount=46 changePct=0.009000000000000001 mult=0.91 signal=����
SPX      amount=48 changePct=0.0048 mult=0.952 signal=����

=== __ADVICE_INLINE__ keys === ['generated_at', 'schema_version', 'basis', 'config']
  H30269   amount=None changePct=None mult=None
  000922   amount=None changePct=None mult=None
  930955   amount=None changePct=None mult=None
  000688   amount=None changePct=None mult=None
  399006   amount=None changePct=None mult=None
  NDX      amount=None changePct=None mult=None
  SPX      amount=None changePct=None mult=None

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: Found a real mismatch. Let me find the root cause in how buy amounts are computed/passed for US indices.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=108; matchedTotal=108.]
D:\repository\fund\backtest_trade_signals.py:28 |     format_backtest_amount_note,
D:\repository\fund\backtest_trade_signals.py:29 |     get_backtest_buy_amount,
D:\repository\fund\backtest_trade_signals.py:30 |     get_chart_buy_amount,
D:\repository\fund\backtest_trade_signals.py:32 |     get_us_index_sell_config,
D:\repository\fund\backtest_trade_signals.py:34 |     resolve_backtest_amounts,
D:\repository\fund\backtest_trade_signals.py:36 |     us_index_sell_enabled,
D:\repository\fund\backtest_trade_signals.py:38 | from buy_amount_config import resolve_simulate_amount
D:\repository\fund\backtest_trade_signals.py:112 |     amt, amounts, code, panel, start_date, end_date, buy_fn, name, **kwargs
D:\repository\fund\backtest_trade_signals.py:115 |     if not amounts or amt != 0:
D:\repository\fund\backtest_trade_signals.py:117 |     if not is_ranking_excluded(code, amounts):
D:\repository\fund\backtest_trade_signals.py:169 |     if not us_index_sell_enabled(key):
D:\repository\fund\backtest_trade_signals.py:247 |             amount=sim_amt,
D:\repository\fund\backtest_trade_signals.py:259 |         amount=sim_amt,
D:\repository\fund\backtest_trade_signals.py:352 |     amount,
D:\repository\fund\backtest_trade_signals.py:369 |         amount,
D:\repository\fund\backtest_trade_signals.py:378 | def _resolve_buy_amount(amount, row):
D:\repository\fund\backtest_trade_signals.py:379 |     if callable(amount):
D:\repository\fund\backtest_trade_signals.py:380 |         return float(amount(row))
D:\repository\fund\backtest_trade_signals.py:381 |     return float(amount)
D:\repository\fund\backtest_trade_signals.py:388 |     amount=100.0,
D:\repository\fund\backtest_trade_signals.py:398 |     amount 可为固定金额（float），或 amount_fn(row) 按行计算分档金额。
D:\repository\fund\backtest_trade_signals.py:448 |         buy_amount = _resolve_buy_amount(amount, row) if is_buy else 0.0
D:\repository\fund\backtest_trade_signals.py:449 |         if is_buy and buy_amount > 0:
D:\repository\fund\backtest_trade_signals.py:450 |             units += buy_amount / price
D:\repository\fund\backtest_trade_signals.py:451 |             total_bought += buy_amount
D:\repository\fund\backtest_trade_signals.py:454 |             trade_capital.record_buy(dt, buy_amount)
D:\repository\fund\backtest_trade_signals.py:492 | def _resolve_trade_amount(
D:\repository\fund\backtest_trade_signals.py:495 |     amounts,
D:\repository\fund\backtest_trade_signals.py:505 |     return resolve_simulate_amount(
D:\repository\fund\backtest_trade_signals.py:506 |         code, base_amt, amounts, panel, start_date, end_date, buy_fn, date_col
D:\repository\fund\backtest_t

[...]

32 |         by_code = amounts.get("by_code") or {}
D:\repository\fund\backtest_trade_signals.py:1133 |         change = amounts.get("change_scale")
D:\repository\fund\backtest_trade_signals.py:1137 |             f"> {format_backtest_amount_note(amounts)}",
D:\repository\fund\backtest_trade_signals.py:1159 | def format_markdown(results, start_date, end_date, amounts, portfolio=None):
D:\repository\fund\backtest_trade_signals.py:1170 |         f"> 每次买入金额：{format_backtest_amount_note(amounts)}  ",
D:\repository\fund\backtest_trade_signals.py:1179 |         *_format_amount_snapshot(amounts),
D:\repository\fund\backtest_trade_signals.py:1261 | def print_table(results, start_date, end_date, amounts, portfolio=None):
D:\repository\fund\backtest_trade_signals.py:1267 |         f"（{format_backtest_amount_note(amounts)}，截至 {val_date}） ==="
D:\repository\fund\backtest_trade_signals.py:1317 |     if write_html and html_kwargs.get("daily_tables"):
D:\repository\fund\backtest_trade_signals.py:1324 |             html_kwargs["daily_tables"],
D:\repository\fund\backtest_trade_signals.py:1361 |         "--amount",
D:\repository\fund\backtest_trade_signals.py:1370 |     from buy_amount_ranking import _preload_ranking_panels
D:\repository\fund\backtest_trade_signals.py:1376 |     if args.amount is not None and args.amount <= 0:
D:\repository\fund\backtest_trade_signals.py:1377 |         amounts = None
D:\repository\fund\backtest_trade_signals.py:1378 |     elif args.amount is not None:
D:\repository\fund\backtest_trade_signals.py:1379 |         amounts = resolve_backtest_amounts(args.amount, tier_enabled=tier_enabled)
D:\repository\fund\backtest_trade_signals.py:1381 |         amounts = resolve_backtest_amounts(
D:\repository\fund\backtest_trade_signals.py:1385 |         amounts = resolve_backtest_amounts(tier_enabled=tier_enabled, panels=panels)
D:\repository\fund\backtest_trade_signals.py:1391 |             amounts=amounts,
D:\repository\fund\backtest_trade_signals.py:1394 |         print_table(results, args.start, args.end, amounts, portfolio=portfolio)
D:\repository\fund\backtest_trade_signals.py:1395 |         daily_tables = collect_trade_chart_tables(
D:\repository\fund\backtest_trade_signals.py:1396 |             args.start, args.end, amounts=amounts, panels=panels
D:\repository\fund\backtest_trade_signals.py:1398 |         md = format_markdown(results, args.start, args.end, amounts, portfolio=portfolio)
D:\repository\fund\backtest_trade_signals.py:1405 |             daily_tables=daily_tables,
D:\repository\fund\backtest_trade_signals.py:1409 |             subtitle=format_backtest_amount_note(amounts),
D:\repository\fund\backtest_trade_signals.py:1411 |                 amounts=amounts, rows=results
[Notice: 108 items displayed; complete=true; TruncatedBy: none; nextOffset=108; omitted=0; total=108; failed=0.]

(Omitted 5279 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-fcd607003660\35085012f886-ops_grep.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=github.com-tyvt-fund]**: The embedded `buy_amounts` come from `collect_trade_chart_tables` via `get_chart_buy_amount`. Let me inspect that path — likely US indices bypass the change-scaling there.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=19; matchedTotal=19.]
D:\repository\fund\backtest_trade_signals.py:29 |     get_backtest_buy_amount,
D:\repository\fund\backtest_trade_signals.py:30 |     get_chart_buy_amount,
D:\repository\fund\backtest_trade_signals.py:31 |     get_cn_broad_signal_config,
D:\repository\fund\backtest_trade_signals.py:32 |     get_us_index_sell_config,
D:\repository\fund\backtest_trade_signals.py:30 |     get_chart_buy_amount,
D:\repository\fund\backtest_trade_signals.py:31 |     get_cn_broad_signal_config,
D:\repository\fund\backtest_trade_signals.py:32 |     get_us_index_sell_config,
D:\repository\fund\backtest_trade_signals.py:33 |     BACKTEST_OUTPUT_DIR,
D:\repository\fund\backtest_trade_signals.py:38 | from buy_amount_config import resolve_simulate_amount
D:\repository\fund\backtest_trade_signals.py:39 | from cyb_signal import evaluate_cyb_signal
D:\repository\fund\backtest_trade_signals.py:40 | from dividend_data import is_buy_signal_row
D:\repository\fund\backtest_trade_signals.py:41 | from sell_trailing import _normalize_sell_result, simulate_trades_trailing
D:\repository\fund\backtest_trade_signals.py:378 | def _resolve_buy_amount(amount, row):
D:\repository\fund\backtest_trade_signals.py:379 |     if callable(amount):
D:\repository\fund\backtest_trade_signals.py:380 |         return float(amount(row))
D:\repository\fund\backtest_trade_signals.py:381 |     return float(amount)
D:\repository\fund\backtest_trade_signals.py:448 |         buy_amount = _resolve_buy_amount(amount, row) if is_buy else 0.0
D:\repository\fund\backtest_trade_signals.py:449 |         if is_buy and buy_amount > 0:
D:\repository\fund\backtest_trade_signals.py:450 |             units += buy_amount / price
D:\repository\fund\backtest_trade_signals.py:451 |             total_bought += buy_amount
D:\repository\fund\backtest_trade_signals.py:449 |         if is_buy and buy_amount > 0:
D:\repository\fund\backtest_trade_signals.py:450 |             units += buy_amount / price
D:\repository\fund\backtest_trade_signals.py:451 |             total_bought += buy_amount
D:\repository\fund\backtest_trade_signals.py:452 |             buy_count += 1
D:\repository\fund\backtest_trade_signals.py:450 |             units += buy_amount / price
D:\repository\fund\backtest_trade_signals.py:451 |             total_bought += buy_amount
D:\repository\fund\backtest_trade_signals.py:452 |             buy_count += 1
D:\repository\fund\backtest_trade_signals.py:453 |             buy_dates.append(day)
D:\repository\fund\backtest_trade_signals.py:451 |             total_bought += buy_amount
D:\repository\fund\backtest_trade_signals.py:452 |             buy_count += 1
D:\repository\fund\ba

[...]

 = get_backtest_buy_amount(code, amounts)
D:\repository\fund\backtest_trade_signals.py:591 |         sell_on = cn_broad_sell_enabled(code)
D:\repository\fund\backtest_trade_signals.py:592 |         trail_cfg = _cn_broad_trailing_cfg(code) if sell_on else None
D:\repository\fund\backtest_trade_signals.py:593 |         buy_fn, sell_fn = _cn_broad_signal_fns(code)
D:\repository\fund\backtest_trade_signals.py:651 |     cyb_amt = get_backtest_buy_amount(cyb_code, amounts)
D:\repository\fund\backtest_trade_signals.py:652 |     cyb_buy, cyb_sell = _cyb_signal_fns()
D:\repository\fund\backtest_trade_signals.py:653 |     excluded = _skip_or_excluded_trade(
D:\repository\fund\backtest_trade_signals.py:654 |         cyb_amt,
D:\repository\fund\backtest_trade_signals.py:709 |         us_amt = get_backtest_buy_amount(meta["code"], amounts)
D:\repository\fund\backtest_trade_signals.py:710 |         us_buy = lambda r, k=key, g=growth: _us_buy_snapshot(k, r, g)
D:\repository\fund\backtest_trade_signals.py:711 |         excluded = _skip_or_excluded_trade(
D:\repository\fund\backtest_trade_signals.py:712 |             us_amt,
D:\repository\fund\backtest_trade_signals.py:785 |     amt = get_chart_buy_amount(code, amounts)
D:\repository\fund\backtest_trade_signals.py:786 |     if amt <= 0:
D:\repository\fund\backtest_trade_signals.py:787 |         return []
D:\repository\fund\backtest_trade_signals.py:788 |     sim_amt = _resolve_trade_amount(
D:\repository\fund\backtest_trade_signals.py:895 | def collect_trade_chart_tables(
D:\repository\fund\backtest_trade_signals.py:896 |     start_date,
D:\repository\fund\backtest_trade_signals.py:897 |     end_date=None,
D:\repository\fund\backtest_trade_signals.py:898 |     amounts=None,
D:\repository\fund\backtest_trade_signals.py:940 |             base = get_backtest_buy_amount(code, amounts)
D:\repository\fund\backtest_trade_signals.py:941 |             if base <= 0:
D:\repository\fund\backtest_trade_signals.py:942 |                 return
D:\repository\fund\backtest_trade_signals.py:943 |             sim_amt = base
D:\repository\fund\backtest_trade_signals.py:1121 |         from buy_amount_ranking import format_ranking_markdown_table
D:\repository\fund\backtest_trade_signals.py:1122 |
D:\repository\fund\backtest_trade_signals.py:1123 |         return format_ranking_markdown_table(
D:\repository\fund\backtest_trade_signals.py:1124 |             {
D:\repository\fund\backtest_trade_signals.py:1370 |     from buy_amount_ranking import _preload_ranking_panels
D:\repository\fund\backtest_trade_signals.py:1371 |
D:\repository\fund\backtest_trade_signals.py:1372 |     # 先预热全局面板，供排名分配与回测共用，避免重复构建
D:\repository\fund\backtest_trade_signals.py:1373 |     panels = get_panels()
[Notice: 19 items displayed; complete=true; TruncatedBy: none; nextOffset=19; omitted=0; total=19; failed=0.]

(Omitted 1332 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-fcd607003660\b33b58648d3e-ops_grep.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=github.com-tyvt-fund]**: Let me read the `collect_trade_chart_tables` function (lines 895-1000) where the chart's buy_amount is set.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\backtest_trade_signals.py (Lines 895-1009 of 1426) ===
[Notice: revision=08fa72435816dd38ca7b2dba00cdb6d65c197d144d65061e1d63f709ca3d8cf7; bytes=45567.]
895 | def collect_trade_chart_tables(
896 |     start_date,
897 |     end_date=None,
898 |     amounts=None,
899 |     panels=None,
900 | ):
901 |     """收集波段回测各指数图表数据（含买卖标记）。"""
902 |     from backtest_buy_signals import (
903 |         build_daily_table_range,
904 |         daily_conditions_by_code,
905 |         CYB_INDEX,
906 |     )
907 |
908 |     if amounts is None:
909 |         amounts = resolve_backtest_amounts(panels=panels)
910 |     from backtest_buy_signals import get_panels
911 |
912 |     panels = panels or get_panels()
913 |     tables = []
914 |
915 |     def _maybe_add(
916 |         panel,
917 |         code,
918 |         name,
919 |         buy_fn,
920 |         sell_dates_fn=None,
921 |         date_col="date",
922 |         price_col="close",
923 |         cond_kind=None,
924 |         cond_growth=None,
925 |     ):
926 |         from backtest_buy_signals import BacktestRange, _chart_simulate_amount
927 |
928 |         if amounts is not None:
929 |             date_range = BacktestRange(
930 |                 start=start_date,
931 |                 end=end_date,
932 |                 label=f"{start_date}_{end_date or 'present'}",
933 |             )
934 |             sim_amt = _chart_simulate_amount(
935 |                 code, amounts, panel, date_range, buy_fn, date_col
936 |             )
937 |             if sim_amt == 0:
938 |                 return
939 |         else:
940 |             base = get_backtest_buy_amount(code, amounts)
941 |             if base <= 0:
942 |                 return
943 |             sim_amt = base
944 |         cond_by_date = None
945 |         if cond_kind:
946 |             cond_by_date = daily_conditions_by_code(
947 |                 code, panel, cond_kind, date_col=date_col, historical_growth=cond_growth
948 |             )
949 |         table = build_daily_table_range(
950 |             panel,
951 |             start_date,
952 |             end_date,
953 |             buy_fn,
954 |             date_col=date_col,
955 |             price_col=price_col,
956 |             amount=sim_amt,
957 |             index_code=code,
958 |             cond_by_date=cond_by_date,
959 |         )
960 |         if table.empty:
961 |             return
962 |         if sell_dates_fn:
963 |             sell_dates = sell_dates_fn()
964 |             table = _append_sell_dates_column(table, sell_dates)
965 |         tables.append({"name": name, "code": code, "table": table})
966 |
967 |     # 红利低波底仓（如 H30269）：与 backtest_all 的 INDICES 分支保持一致，
968 |     # 使其进入图表下拉；仅接受含估值列的面板，避免未来配置扩展引入非红利指数时绘图异常。
969 |     for item in INDICES:
970 |         code = item["code"]
971 |         dividend_panel = panels.dividend_panel(code)
972 |         if "total_return_close" not in dividend_panel.columns:
973 |             continue
974 |         buy_fn = lambda r, c=code: is_buy_signal_row(r, c)  # noqa: E731
975 |         _maybe_add(
976 |             dividend_panel,
977 |             code,
978 |             item["name"],
979 |             buy_fn,
980 |             price_col="close",
981 |             cond_kind="dividend",
982 |         )
983 |
984 |     for item in CN_BROAD_BACKTEST_INDICES:
985 |         code = item["code"]
986 |         panel = panels.cn_broad_panel(code)
987 |         sell_on = cn_broad_sell_enabled(code)
988 |         buy_fn, _ = _cn_broad_signal_fns(code)
989 |
990 |         def _cn_sell_dates(c=code, p=panel, bf=buy_fn, enabled=sell_on):
991 |             if not enabled:
992 |                 return []
993 |             return resolve_chart_sell_dates(
994 |                 c, p, start_date, end_date, amounts, bf,
995 |             )
996 |
997 |         _maybe_add(
998 |             panel,
999 |             code,
1000 |             item["name"],
1001 |             buy_fn,
1002 |             sell_dates_fn=_cn_sell_dates if sell_on else None,
1003 |             cond_kind="cn_broad",
1004 |         )
1005 |
1006 |     cyb_panel = panels.cyb_panel()
1007 |     cyb_buy, _ = _cyb_signal_fns()
1008 |
1009 |     def _cyb_sell_dates(c=CYB_INDEX["code"], p=cyb_panel, bf=cyb_buy):
[Notice: 115 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1010; omitted=417; matched=1426; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: I need lines 1010-1060 where US indices are added.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\backtest_trade_signals.py (Lines 1010-1064 of 1426) ===
[Notice: revision=08fa72435816dd38ca7b2dba00cdb6d65c197d144d65061e1d63f709ca3d8cf7; bytes=45567.]
1010 |         return resolve_chart_sell_dates(c, p, start_date, end_date, amounts, bf)
1011 |
1012 |     _maybe_add(
1013 |         cyb_panel,
1014 |         CYB_INDEX["code"],
1015 |         CYB_INDEX["name"],
1016 |         cyb_buy,
1017 |         sell_dates_fn=_cyb_sell_dates,
1018 |         cond_kind="cyb",
1019 |     )
1020 |
1021 |     for key in US_INDEX_KEYS:
1022 |         daily, growth = panels.us_index_panel(key)
1023 |         meta = US_INDEX_META[key]
1024 |         us_buy = lambda r, k=key, g=growth: _us_buy_snapshot(k, r, g)
1025 |
1026 |         def _us_sell_dates(c=meta["code"], p=daily, bf=us_buy, enabled=us_index_sell_enabled(key)):
1027 |             if not enabled:
1028 |                 return []
1029 |             return resolve_chart_sell_dates(c, p, start_date, end_date, amounts, bf)
1030 |
1031 |         _maybe_add(
1032 |             daily,
1033 |             meta["code"],
1034 |             meta["name"],
1035 |             us_buy,
1036 |             sell_dates_fn=_us_sell_dates if us_index_sell_enabled(key) else None,
1037 |             cond_kind="us",
1038 |             cond_growth=growth,
1039 |         )
1040 |
1041 |     return tables
1042 |
1043 |
1044 | def _md_money(value):
1045 |     if value is None:
1046 |         return "—"
1047 |     return f"{value:,.0f}"
1048 |
1049 |
1050 | def _md_pct(value, digits: int = 1):
1051 |     if value is None:
1052 |         return "—"
1053 |     return f"{value:+.{digits}f}%"
1054 |
1055 |
1056 | def _md_sharpe(value):
1057 |     if value is None:
1058 |         return "—"
1059 |     return f"{value:.2f}"
1060 |
1061 |
1062 | def _trade_totals(results, portfolio=None):
1063 |     total_bought = sum(r.total_bought for r in results)
1064 |     trade_value = sum(r.final_value for r in results)
[Notice: 55 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1065; omitted=362; matched=1426; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: The chart tables use `_chart_simulate_amount`; the report's `总投入` uses the main simulation. US indices show flat 50 in chart → the two paths differ. Let me inspect these functions.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=3; matchedTotal=3.]
D:\repository\fund\backtest_buy_signals.py:694 |     if amounts.get("change_scale") or amounts.get("tier_scheme") or amounts.get(
D:\repository\fund\backtest_buy_signals.py:710 | def _chart_simulate_amount(
D:\repository\fund\backtest_buy_signals.py:721 |     if amounts.get("change_scale") or amounts.get("tier_scheme") or amounts.get(
[Notice: 3 items displayed; complete=true; TruncatedBy: none; nextOffset=3; omitted=0; total=3; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "amount_discrepancy_found",
  "goal": "Identify report amount mismatch",
  "summary": "On 2026-12-09, verification of the fund backtest repository showed that for NDX and SPX the embedded HTML buy amounts were a flat 50 per buy (NDX: 1006 buys totaling 50300; SPX: 824 buys totaling 41200), while the report showed 54935 and 42121, unlike the other indices whose HTML and report amounts matched. The assistant confirmed the concrete mismatch and began tracing the root cause, noting that the chart data path (collect_trade_chart_tables through get_chart_buy_amount) may skip the change-scaling applied by the report's main simulation for US indices.",
  "ranges": "1-192",
  "source_extraction_id": "aa5cb8608da14ed9b01b27198d084f74",
  "version": 1,
  "memory_type": "events"
}
-->