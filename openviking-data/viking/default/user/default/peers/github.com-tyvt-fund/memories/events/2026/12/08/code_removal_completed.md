# Summary
On 2026-12-08, the eight-step implementation for removing dividend-index drawdown add-on logic was completed. config/dividend.py removed DIVIDEND_ADDON_LADDER, get_dividend_addon_ladder, and ladder/ladder_text fields; get_addon_ladder now returns only dual-innovation ladders. valuation_trend_sell.py made dividend codes H30269/000922/930955 explicitly return 1.0 before get_addon_ladder, while dual-innovation and legacy behavior stayed unchanged; the early return is required because None would fall into legacy 1.5x/2x behavior. core.py removed the drawdown add-on criterion and dd_mult calculation. export_advice_sqlite.py removed dividend ladder_text/addon_ladder output and the removed import while keeping dual-innovation output. web/advice_engine.js removed the dead drawdownMult function; frontend real-time amounts use changeMultiplier. backtest_break_even.py removed LOW_BUY_TRIGGER/SENSITIVITY and switched the system strategy to equal-weight investment. Tests were rewritten and added accordingly.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...`D:\\plan\\fund\\c73da9c5b898.md` 已回填 status:approved / human_confirmed:true。
15 | - 8 步生产代码改动全部完成：
16 |   1. `config/dividend.py`：删 `DIVIDEND_ADDON_LADDER` 与 `get_dividend_addon_ladder`；`get_addon_ladder` 改为只返双创 ladder；`describe_dividend_b_gate` 删 ladder/ladder_text 字段与 docstring 表述。
17 |   2. `valuation_trend_sell.py:35-57` `drawdown_amount_multiplier`：红利三指数（用 `DIVIDEND_B_GATE_INDEX_CODES` 判定）显式 `return 1.0`，置于 get_addon_ladder 之前；双创/legacy 不变。
18 |   3. `core.py:70,76,114-121`：删「回撤加码」criterion 与 dd_mult 计算。
19 |   4. `export_advice_sqlite.py:52-56,74-77`：删红利 ladder_text/addon_ladder 下发与 get_dividend_addon_ladder import；双创 ladder 下发保留。
20 |   5. `web/advice_engine.js:28-43`：删死函数 `drawdownMult`（全 web 目录仅定义、无调用）。
21 |   6. `backtest_break_even.py:26-29,183-189`：删 LOW_BUY_TRIGGER/SENSITIVITY，system 策略改等权投入。
22 |   7. `tests/test_valuation_trend_sell.py`：红利阶梯单测改为恒 1× 断言。
23 |   8. `tests/test_dividend_b_gate.py`：准则名去「回撤加码」、删 ladder_text 测试与加码行显示口径整段、清理未用 import（SIGNAL_BUY/append_signal_block）。
24 | - 新增 `tests/test_addon_removed.py`：2 条断言（红利导出无 ladder、双创保留；backtest system 等权）。
25 | - 全仓引用扫描无残留；`node --check web/advice_engine.js` = JS_OK。...
...
**user [peer=github.com-tyvt-fund]**: ...41 | - 全链路删除范围已用户确认，勿再重复询问范围。
42 |
43 | ## 文件锚点
44 | - 已改：`config/dividend.py`、`valuation_trend_sell.py`、`core.py`、`export_advice_sqlite.py`、`web/advice_engine.js`、`backtest_break_even.py`、`tests/test_valuation_trend_sell.py`、`tests/test_dividend_b_gate.py`、`tests/test_addon_removed.py`（新增）。
45 | - 待重生成：`output/backtest/trade_inception_present.html`（未跟踪产物）。
46 | - 计划文件：`D:\\plan\\fund\\c73da9c5b898.md`（approved，sha256 见第 3 节）。
47 | - 勿动：`tests/test_sell_a_plan.py` 的 M 状态是工作区原有改动，非本任务所致。
48 |
49 | ## 验证状态
50 | - 已通过：全量单测 103 passed + 新增 2 passed；node --check JS_OK；全仓引用扫描无残留。
51 | - 未验证：前端 HTML 产物未重生成、agent-browser 实机验证门未执行（原因：到交接时才定位到产物内联机制，处于步骤边界）。
52 | - 未执行原因：成本触顶交接，非改代码失败。
53 |
54 | ## 已知坑与禁止重做
55 | - 禁止重做：8 步生产代码改动、单测改写、新增断言测试、计划审批、范围确认——均已完成。
56 | - `drawdownMult` 是死代码（无调用），删除不影响实时金额；前端实时金额走 `changeMultiplier`（advice_engine.js:17-26,146-149）。
57 | - 红利/双创/legacy 三分支共用 `drawdown_amount_multiplier`；红利显式 return 1.0 必须在 get_addon_ladder 之前，否则红利 code 返回 None 会掉进 legacy 1.5×/2×。
58 | - `get_addon_ladder` 现只返双创；`config/buy_amount.py:231-233` 用 `get_addon_ladder("399006")` 判断双创，保留逻辑正常。
59 | - HTML 产物是内联快照，只刷新当日卡片（push....

<!-- MEMORY_FIELDS
{
  "event_name": "code_removal_completed",
  "goal": "complete code removal",
  "summary": "On 2026-12-08, the eight-step implementation for removing dividend-index drawdown add-on logic was completed. config/dividend.py removed DIVIDEND_ADDON_LADDER, get_dividend_addon_ladder, and ladder/ladder_text fields; get_addon_ladder now returns only dual-innovation ladders. valuation_trend_sell.py made dividend codes H30269/000922/930955 explicitly return 1.0 before get_addon_ladder, while dual-innovation and legacy behavior stayed unchanged; the early return is required because None would fall into legacy 1.5x/2x behavior. core.py removed the drawdown add-on criterion and dd_mult calculation. export_advice_sqlite.py removed dividend ladder_text/addon_ladder output and the removed import while keeping dual-innovation output. web/advice_engine.js removed the dead drawdownMult function; frontend real-time amounts use changeMultiplier. backtest_break_even.py removed LOW_BUY_TRIGGER/SENSITIVITY and switched the system strategy to equal-weight investment. Tests were rewritten and added accordingly.",
  "ranges": "10-18,28-37",
  "source_extraction_id": "b845fd579e9f41b78cdd9f42eec50143",
  "version": 1,
  "memory_type": "events"
}
-->