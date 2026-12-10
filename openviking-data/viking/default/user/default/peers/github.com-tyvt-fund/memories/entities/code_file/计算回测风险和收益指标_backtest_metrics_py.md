# backtest metrics.py（实体记录）
backtest_metrics.py 是 fund 仓库中的 Python 模块，用于计算回测风险和收益指标。

## 用途
- 路径：D:\repository\fund\backtest_metrics.py。
- 为回测计算 Sharpe ratio、max drawdown、annualized return、capital time utilization 和 XIRR。
- 默认将 `capital_utilization_pct` 定义为 None；可计算时定义为 `avg_deployed / total_bought * 100`；并以键 `"capital_utilization_pct"` 返回。
- 定义 `unitized_nav(nav, cash_flows: pd.Series | None = None)`，并在 `cash_flows` 不为 None 时用该函数计算策略指标。
- 使用 config 中的 BACKTEST_RISK_FREE_RATE 和 BACKTEST_TRADING_DAYS_PER_YEAR。

## 回撤计算
- max_drawdown_pct(nav) 计算 peak = nav.cummax()、dd = (nav - peak) / peak，并返回 dd.min() * 100，其中负值表示回撤。
- compute_strategy_metrics 对 simulate_nav_series 返回的 nav 序列调用 max_drawdown_pct。
- simulate_nav_series 将每天的 nav 构造为 cash + units * price，因此注入的买入资金包含在用于 max drawdown 的序列中。
- _daily_returns_with_cash_flows 使用 returns = (nav - cf - prev) / prev 为 Sharpe 剔除现金流。

<!-- MEMORY_FIELDS
{
  "category": "code_file",
  "name": "backtest_metrics_py",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "code_file",
  "name": "backtest_metrics_py",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->