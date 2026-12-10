# CYB 双指数消融实验
`D:\repository\fund` 中的消融实验覆盖 399006（ChiNext）和 000688（STAR 50）。

## 计划与产物
- 计划：`D:\plan\fund\session-cyb-dual-index-ablation-20261207.md`。
- 脚本 `D:\repository\fund\scripts\ablation_cyb_dual.py` 和 `scripts\ablation_cyb_sell_sensitivity.py` 使用 subprocess env/monkey-patch 注入，不改动生产代码；语法检查通过；没有 npm baseline。
- 结果 `output/ablation/cyb_dual_index_ablation.md` 和 `output/ablation/cyb_dual_sell_sensitivity.md` 已被 gitignore 忽略；只有脚本仍是未跟踪的新文件。
- 扫描 `cn_broad_signal.py` 发现 `evaluate_cn_broad_buy`、`evaluate_cn_broad_sell`、`cn_broad_valuation_sell_fn`、mask/format 辅助函数；`evaluate_cn_broad_buy(snapshot, *, buy_only=False)` 要求 keyword-only 的 `buy_only`（按位置使用会报错）。

## 回测与技术状态
- CYB 路径使用 `panels.cyb_panel()`、`CYB_INDEX["code"]`、`get_backtest_buy_amount`、`_cyb_signal_fns()`。
- CYB 交易由 `_skip_or_excluded_trade(... has_sell=CYB_SELL_ENABLED ...)` 跳过，由 `_resolve_trade_amount` 解析交易金额，由 `_run_index_trades(... CYB_SELL_ENABLED, trailing_cfg=_cyb_trailing_cfg())` 执行。
- `_attach_risk_metrics` 附加风险指标；交易统计包含 `return_pct`；结果对象暴露 `buy_count`、`max_drawdown_pct`、`xirr_pct`、`annualized_return_pct`（`scripts\ablation_price_gate.py:62-74`）。
- 2026-12-07，`backtest_trade_signals.py:396` 表示 `has_sell=False` 仅指 buy-and-hold；`:662/:701` 处传入了 `CYB_SELL_ENABLED`，所以关闭卖出意味着 buy-and-hold，而不是移除了卖出逻辑。
- 2026-12-07 扫描：`signal_scoring.py:97` 的 `_trend_component` 和 `:129` 的 `compute_signal_strength` 中有 `ma_slope_pct`；`signal_enrich.py:26` 导入了 `compute_signal_strength` 和 `detect_near_buy`，因此在核查前，`ma_slope_pct` 不能被视为纯展示字段。

## Gate 结果
- 12 个案例使用完整历史（每个指数从基准日期至今，约 3 分钟）；trigger-diff 窗口为 20 个交易日；变化量均相对于 baseline。
- Price-position gate 最重要：禁用后 399006 买入 +218 / XIRR -0.29pp，000688 买入 +222（+69%）/ XIRR -2.82pp；两者都变差，保留它。
- Broad PE percentile gate 稳定/有效：禁用后两个指数买入均 +49，XIRR -0.21pp / -1.57pp。
- PEG 只影响 399006：禁用后买入 +407，XIRR -1.04pp，回撤恶化 3.98pp；000688 使用 stock-bond spread 且没有 PEG，变化为 0。
- Price-position 子参数大多无影响：no_drawdown/no_trend/no_mid_range 对两者均无变化；`cyb_signal.py:214-218` 的 `is_buy` 只使用 PEG + price position + broad PE；`below_ma`/`pct_below_high` 对 `is_buy` 仅用于展示；只有 `no_year_range` 对 000688 有轻微影响（买入 +12，XIRR -0.04pp）。

## 卖出侧与后续跟进
- 只有 valuation-extreme sell 有效（`no_extreme_sell`=`no_sell`）；loose/strict trailing 与 baseline 相同；trailing 设为 `{}`/0.15/0.25 时 sell_count/XIRR 不变，因为一次 valuation sell 会在 `backtest_trade_signals.py:459` 清空所有持仓（`units = 0.0`），使 trailing 成为 fallback，而不是 dead code。
- 在 single-endpoint run 中，valuation sell 是负贡献项：禁用后 399006 XIRR +0.72pp、000688 +0.35pp；2026-12-07 复查发现 399006 在 6/8 个 endpoint 上如此，但 000688 存在 endpoint 偏差，仅在 1/5 个 endpoint 上如此，因此卖出处理必须按指数分别处理，一刀切地设置 `CYB_SELL_ENABLED=False` 会损害 000688。
- 399006 的 timing value 较弱（20 日 forward trigger diff 为 -0.22%，买入日略差），而 000688 为 +1.35%；baseline 买入 879/320 与 README:296-297 的 3913/1467 不同，因为 README 包含 multi-tier additions 和不同起点，报告中已说明。
- 2026-12-07 计划：仅对 399006 禁用 valuation sell，保持 000688 不变，保留 `CYB_BUY_MID_RANGE_*`，因为 `effective_max_above_low_pct()` 会动态修改经过验证的 price-position gate。
- 双层 take-profit SOP 只有在月度近似下才可行：000906 PE percentile 覆盖 2007 年至今，全市场 `trading_value` 60 日均值完整，BIAS 60/120 日 MA 数据可用，而 ChiNext PE 只有 204 行月度数据且没有日线数据。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "cyb_dual_ablation",
  "source_extraction_id": "ad025b7cede34280a2a5ed855630f96a",
  "peer_id": "github.com-tyvt-fund",
  "version": 6,
  "memory_type": "entities"
}
-->