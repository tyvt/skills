# Summary
On 2026-12-08, the approved plan selected Python-side pregeneration of advice_by_date from daily_tables and inline condition metadata, because the frontend cannot recompute historical rolling windows from live values.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...用户要求 hover 历史某交易日 D 时，tooltip 显示 **D 那一天**的建议指标（每指标一行）+ D 日双创倍数 + D 日涨跌幅，随 hover 日期变化。hop1 已交付「今天实时卡片」口径（无日期参数，所有日期都显示今天的值），被用户明确否决；...
...
**user [peer=github.com-tyvt-fund]**: ...`daily_tables` 已到达 render，条件定义/重算 meta 已由 `export_advice_sqlite.build_inline_payload` 内联为 HTML 中的 `__ADVICE_INLINE__.byCode`。**故 advice_by_date 可在 render 内部用现有两份数据计算，三个函数签名都无需改，调用链不涉及新参数。**
15 | - `backtest_html.py`：`_table_to_series`(L304-347) 产出逐日 `dates/closes/...`；`build_chart_payload`(L350-360) 按 code 汇总；render 内 `<script>` L982 `buildAdviceTipLines(code)` 读 `AdviceEngine.getCurrentCard()`（今天实时口径，需改），L1026 `setOption.tipLines` 调用无参；JS 中 `changeMultiplierFromPct`(L1035) 与 `BUY_AMOUNT_*` 常量定义倍数口径（需抽 Python 等价公共函数复用，避免漂移）。
16 | - `web/chart_canvas.js`：`tipLines` 存于 L39；hover 块 L293 `this.tipLines()` 无参，`labels[idx2]` 即 hover 日期、`closes[idx2]` 即当日收盘。
17 | - `web/advice_engine.js`：`recomputeCondition`(L48) 依赖 `entry.recompute`（`export_advice_sqlite.py::_recompute_meta` L108-140 按基准日固定 high/low/threshold/lookback）+ 实时 live 价，**前端无法用历史价重算历史窗口**，必须 Python 预生成。...
...
**user [peer=github.com-tyvt-fund]**: ...html`（1.1MB）需重生成。
20 |
21 | ## ③ 实施方案
22 | 1. `backtest_html.py` 新增 `build_advice_by_date(daily_tables, inline_by_code) -> dict[code][date]`：对每个 code 用 `_table_to_series` 的逐日 `dates/closes`，逐交易日 D 以 `closes[D]` 为当日价、`closes[D-1]` 算涨跌幅；按 `__ADVICE_INLINE__.byCode[code].conditions` 的定义与 `recompute` kind/lookback，用截至 D 的收盘序列滚动重算 high/low/价格位置/阈值并判 passed、生成 detail；倍数按 D 日涨跌幅用 Python 公共函数（抽自 JS `changeMultiplierFromPct` 的同口径常量）算，仅 399006/000688。结果 `{changePct, conditions:[{name,passed,detail}], mult}`。边界：首日无 D-1 则涨跌幅记 `—`、live 仍取当日 close；窗口不足 lookback 时用截至 D 全部可得数据算 high/low；PEG/分位等无 recompute 输入的项以该条件当日 detail 原样回显。
23 | 2. `render_backtest_html` 内部调用 `build_advice_by_date(build_chart_payload 结果, inline_by_code)`，把结果注入 JS 全局 `ADVICE_BY_DATE`（日期串为键，`json.dumps(ensure_ascii=False).replace('</','<\\\\/')`）；`__ADVICE_INLINE__` 已在同一 script 注入，顺序上先内联后使用。
24 | 3. `buildAdviceTipLines(code, date)` 改为查 `ADVICE_BY_DATE[code][date]`：第 1 行涨跌幅（带符号两位小数），随后每条件一行 `✓/✗ 名称  detail`，仅双创追加 `建议倍数 X×`；无数据回退空数组。
25 | 4. `web/chart_canvas.js` hover 块 L293 改为 `this.tipLines(labels[idx2])` 透传 hover 日期；`setOption.tipLines` 改为 `function(date){ return buildAdviceTipLines(code, date); }`。
26 | 5. 测试：直接调 `build_advice_by_date` 造逐日样本断言（首日/lookback 不足/双创与非双创/日期键格式一致）；...

<!-- MEMORY_FIELDS
{
  "event_name": "daily_precompute_chosen",
  "goal": "Choose daily precomputation",
  "summary": "On 2026-12-08, the approved plan selected Python-side pregeneration of advice_by_date from daily_tables and inline condition metadata, because the frontend cannot recompute historical rolling windows from live values.",
  "ranges": "101,104-110,112-119",
  "source_extraction_id": "2b0ec19ae45a40b58e640026729556b4",
  "version": 1,
  "memory_type": "events"
}
-->