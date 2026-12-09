# Summary
As of the 2026-12-08 handoff, implementation for chart hover daily metrics was completed but not committed: per-day criteria generators, cond_json data channel, payload exposure, and D-day advice generation were added; py_compile, pytest 22 passed, node --check, regeneration, and data-layer checks passed.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...**计划已审核已人工确认，禁止重跑 plan_review/人工确认。**
17 | - **本跳（hop8）代码全部落地（未提交）**，基于已批计划第③节 6 步：
18 |   1. 新增逐日 criteria 生成器：`backtest_buy_signals.py` L518 `_daily_criteria_snapshot`（行→evaluator snapshot，row_field 逐日取值）、L565 `_criteria_to_rows`（过滤 applicable + 展平 display_rows）、L589 `_dividend_daily_criteria`（红利 bool evaluator 自组 detail，B 闸门读 describe_dividend_b_gate）、L645 `daily_conditions_by_code(code,panel,kind,...)`（kind∈cn_broad/cyb/us/dividend，逐行调 evaluator 取 criteria，异常/缺列回退 []，不硬失败）。
19 |   2. 数据通道：`backtest_buy_signals.py:1004` `build_daily_table_range` 增 `cond_by_date=None`，L1050 写 `cond_json` 列（json.dumps，不影响原 5 列调用方）；`backtest_trade_signals.py:902` 导入 `daily_conditions_by_code`，`_maybe_add`(L914) 增 `cond_kind/cond_growth`，四类指数分别传 cond_kind=dividend(L966)/cn_broad(L987)/cyb(L1001)/us(L1019，带 cond_growth)。
20 |   3. 透出：`backtest_html.py:314/320/326/330-334/360` `_table_to_series` 解析 cond_json→cond_by_date；`build_chart_payload` 经 **_table_to_series 自动带出。
21 |   4. 建议生成：`backtest_html.py:485/499-507` `build_advice_by_date` 优先用 D 日真实 criteria（name/passed/detail 直出），缺失/空回退原 recompute；changePct 与双创倍数口径（仅 399006/000688）不变。
22 |   5. 测试：`tests/test_backtest_html.py` 改 `test_build_advice_by_date_recompute_and_lookback`（删被否决「无 recompute 原样回显分位 20%」断言，改断言窗口随日变化），新增 `test_build_advice_by_date_uses_daily_conditions`（逐日 detail/passed 随日期变化、买入日达标）。
23 | - **验证已过**：`python -m py_compile backtest_buy_signals.py backtest_trade_signals.py backtest_html.py` → COMPILE_OK；`python -m pytest tests/test_backtest_html.py -q` → **22 passed

[...]

trics.md`（approved，sha256 见上）。
43 | - 改动文件（本跳全部已落地，未提交）：
44 |   - `backtest_buy_signals.py`：L518/L565/L589/L645 新增生成器；L1004 参数 + L1050 cond_json。
45 |   - `backtest_trade_signals.py`：L902 导入、L914 `_maybe_add` 参数、L966/987/1001/1019 四类 cond_kind。
46 |   - `backtest_html.py`：L314/320/326/330-334/360 透出 cond_by_date；L485/499-507 build_advice_by_date 优先逐日。
47 |   - `tests/test_backtest_html.py`：L404-422 改 recompute 断言 + 新增 uses_daily_conditions 测试（22 passed）。
48 |   - 重生成产物：`output/backtest/trade_inception_present.html`（10.8MB，勿整读，只 grep 窄模式）。
49 | - 前端结构（hop4 已落地，未改）：`web/chart_canvas.js:293` hover 透传 `labels[idx2]`、`buildAdviceTipLines(code,date)`；`web/advice_engine.js` 条件渲染。
50 |
51 | ## 验证状态
52 | - build/test：**已通过**（py_compile COMPILE_OK；pytest 22 passed；node --check JS_OK）。
53 | - 重生成：**已通过**（backtest.py -m trade EXIT=0）。
54 | - 数据层核对：**已通过**（逐日条件随日期变化、买入日全达标、非双创无倍数，详见第 3 节）。
55 | - 前端 hover 截图/用户确认：**未执行**（本会话 agent-browser CDP 反复失效，见第 5 节调用要点）；...

<!-- MEMORY_FIELDS
{
  "event_name": "daily_metrics_implementation",
  "goal": "Track implementation status",
  "summary": "As of the 2026-12-08 handoff, implementation for chart hover daily metrics was completed but not committed: per-day criteria generators, cond_json data channel, payload exposure, and D-day advice generation were added; py_compile, pytest 22 passed, node --check, regeneration, and data-layer checks passed.",
  "ranges": "9-26",
  "source_extraction_id": "be9591c12d3d471eac3301d13fa60c33",
  "version": 1,
  "memory_type": "events"
}
-->