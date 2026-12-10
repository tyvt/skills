# Chart Tooltip 当日真实指标计划
这是 2026-12-08 已批准的 backtest chart hover tooltip 实施计划，用于显示 D-day 真实指标读数和通过状态。

## 批准
- 计划文件：`D:/plan/fund/20261208-1522-chart-tooltip-real-daily-metrics.md`；会话标识符 `20261208-1522-chart-tooltip-real-daily-metrics`；状态为已批准，`human_confirmed=true`、`approved_version=1`、`risk=medium`。
- `approved_sha256=f1034de098acc445523c30ce0557d75c81cdab73e7476e17fb89aa5d43b8bb5c`；新计划为权威版本，hop4 的 `20261208-1455-...md` 计划已归档且失效。
- 它替代了 hop5 的“重写计划” todo 和 hop4 被拒绝的行为，并遵循用户明确要求显示当天的值，使历史买入日显示所有条件均满足。
- 之所以需要批准，是因为 hop4 只重算了类价格 conditions，并对 PEG、percentiles、spread 和 drawdown add-on 回显了当天的 snapshots。

## 实现设计
- 在 `backtest_buy_signals.py` 中新增 `daily_conditions_by_code(code, panel, ...)`：从四个 `BacktestPanels` 日指标列组装 snapshots，针对 `criteria` 调用相关 evaluator，过滤适用 conditions，并生成 `{date: {conditions: [{name, passed, detail}]}}`；如果缺少 evaluator 或列，则记录 detail "—" 和 `passed=false`，而不是失败。
- 精确的 evaluator 维度：broad/CN indices 使用 `evaluate_cn_broad_buy(snapshot, *, buy_only=False)`，CYB 使用 `evaluate_cyb_signal(snapshot)`，US 使用 `evaluate_signal(key, snapshot)`；dividend 的 `is_buy_signal_row(row, index_code)` 只返回 boolean，因此 criteria/detail 必须从 panel rows 组装；evaluator 签名各不相同，不得强行统一为同一种调用形态。
- 向 `build_daily_table_range` 和 `collect_trade_chart_tables` 添加可选的 daily-condition mapping，将每个 code 的 conditions 作为 `cond_json` 列携带，同时不破坏现有 5-column callers。
- 通过 `_table_to_series` 和 `build_chart_payload` 暴露每日 `cond_json`；`build_advice_by_date` 应优先使用每个日期的真实每日 criteria，仅在缺失时回退到 recompute；仅为 399006/000688 保留 changePct 和 multiplier rows，dividend 或 US indices 不保留 multiplier row；前端 hover parameterization 沿用 hop4，`web/chart_canvas.js` 仅在必要时更改；更新 `tests/test_backtest_html.py`，覆盖真实读数、买入日通过状态、按指数区分的指标，以及 dividend/US 无 multiplier。

## 验证与范围
- 验证类型为 unit+generation+e2e+UI screenshot：运行 `pytest -q tests/test_backtest_html.py`、`node --check web/chart_canvas.js` 和 `node --check web/advice_engine.js`，并重新生成 `output/backtest/trade_inception_present.html`（~2.7MB）。
- UI 检查：hover 买入日与非买入日时，读数是否随日期变化、买入日 conditions 是否满足，以及 dividend/US 是否无 multiplier；详细 screenshot 和 user-confirmation gate 记录在 fund_chart_tooltip handoff card 中。
- 范围包括 `backtest_buy_signals.py`、`backtest_trade_signals.py`、`backtest_html.py`、必要时 `web/chart_canvas.js`、`tests/test_backtest_html.py` 以及重新生成的 HTML；不得更改 evaluator thresholds、changePct 或 multiplier semantics，也不得写回 Zentao。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "chart_tooltip_plan",
  "source_extraction_id": "adb511bf35904d6caf20ddaaab9a53b6",
  "version": 2,
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "memory_type": "entities"
}
-->