# Summary
As of 2026-12-08, output/backtest/trade_inception_present.html was an untracked generated artifact that still inlined pre-change advice_engine.js and window.__ADVICE_INLINE__ config containing dividend ladder_text/addon_ladder. It must be fully regenerated because backtest_html.py reads web/advice_engine.js inline and writes config through _config_payload(); refreshing only daily advice cards with push.py will not update inline JS/config. The identified full-page entry points were backtest_trade_signals.py save_result through save_backtest_html around line 1307 or backtest_buy_signals.py save_backtest_html around line 1332.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...26 | - 测试基线：改动前 54 passed；改动后相关 47 passed、全量 103 passed、新增 2 passed。
27 |
28 | ## 未完成（按优先级）
29 | 1. **重生成前端产物（正确性必需）**：`output/backtest/trade_inception_present.html` 是未跟踪生成产物，内联的 `advice_engine.js` 与 `window.__ADVICE_INLINE__` config 仍是改动前旧内容（红利 ladder_text/addon_ladder 仍在）。`backtest_html.py:416` 读 web/advice_engine.js 内联、`:188` 由 `_config_payload()` 写 config；需整页重生成（入口 `backtest_trade_signals.py:1307` 或 `backtest_buy_signals.py:1332` 的 `save_backtest_html`，或 `push.py`）。
30 | 2. **前端验证门**：因含 .js 改动，agent-browser 实机打开重生成页面 → 截图（$env:TEMP、带时间戳）→ read_image/analyze_image 自检 → present+内嵌图发会话 → ask_user_question 用户确认。本仓无部署面板登记（query_env.py fund local/dev/test 均无记录），用本地 HTML 文件实机打开即可；如无法打开需注明原因。
31 | 3. **收尾**：用户确认后问提交方式（仅提交/提交并推送/暂不处理），按用户明示处理；...
...
**user [peer=github.com-tyvt-fund]**: ...py`、`core.py`、`export_advice_sqlite.py`、`web/advice_engine.js`、`backtest_break_even.py`、`tests/test_valuation_trend_sell.py`、`tests/test_dividend_b_gate.py`、`tests/test_addon_removed.py`（新增）。
45 | - 待重生成：`output/backtest/trade_inception_present.html`（未跟踪产物）。
46 | - 计划文件：`D:\\plan\\fund\\c73da9c5b898.md`（approved，sha256 见第 3 节）。
47 | - 勿动：`tests/test_sell_a_plan....
...
**user [peer=github.com-tyvt-fund]**: ...`config/buy_amount.py:231-233` 用 `get_addon_ladder("399006")` 判断双创，保留逻辑正常。
59 | - HTML 产物是内联快照，只刷新当日卡片（push.py）不会更新内联 js/config，必须整页重生成。
60 | - 工作区大量未提交改动，提交前一次性 `git status --short` 核对，勿误提交无关文件。
61 | - 工具参数报错先加载 tool-call-hygiene；...

<!-- MEMORY_FIELDS
{
  "event_name": "html_regeneration_pending",
  "goal": "regenerate present html",
  "summary": "As of 2026-12-08, output/backtest/trade_inception_present.html was an untracked generated artifact that still inlined pre-change advice_engine.js and window.__ADVICE_INLINE__ config containing dividend ladder_text/addon_ladder. It must be fully regenerated because backtest_html.py reads web/advice_engine.js inline and writes config through _config_payload(); refreshing only daily advice cards with push.py will not update inline JS/config. The identified full-page entry points were backtest_trade_signals.py save_result through save_backtest_html around line 1307 or backtest_buy_signals.py save_backtest_html around line 1332.",
  "ranges": "19-24,29-31,37-38",
  "source_extraction_id": "b845fd579e9f41b78cdd9f42eec50143",
  "version": 1,
  "memory_type": "events"
}
-->