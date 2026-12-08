# Backtest Risk Config
The config/backtest_risk.py module in the fund repository defines backtest risk defaults and sell gates for the investment push project.

## Risk Defaults
- BACKTEST_RISK_FREE_RATE defaults to 0.024.
- BACKTEST_TRADING_DAYS_PER_YEAR defaults to 252.
- The file imports _env_bool, _env_float, _env_int, _env_float_any, and _env_int_any from config.env.

## Sell Gates
- CN_BROAD_SELL_ENABLED_CODES is frozenset({"000688"}); cn_broad_sell_enabled(index_code) returns true only for 000688.
- US_INDEX_SELL_ENABLED defaults to True; us_index_sell_enabled(key=None) returns that setting.
- SELL_REBUY_GATE_ENABLED defaults to False, matching the comment that there is no artificial frequency limit.
- SELL_REBUY_MAX_GAIN_PCT defaults to 0.30; the comment says after staged or trailing take-profit, rebuy is allowed only when floating gain falls to that threshold or below.

## US Index Sell Parameters
- get_us_index_sell_config(key) returns US index trailing take-profit parameters; its docstring says the key is ndx/spx and notes "A plan: only a single coarse trailing take-profit".
- It uppercases the key as a prefix, so NDX_* and SPX_* environment variables supply the three parameters.
- sell_trailing_drawdown_pct reads {prefix}_SELL_TRAILING_DRAWDOWN_PCT, default 0.12.
- sell_min_unrealized_gain_pct reads {prefix}_SELL_MIN_UNREALIZED_GAIN_PCT, default 0.50.
- sell_trailing_min_hold_days reads {prefix}_SELL_TRAILING_MIN_HOLD_DAYS, default 90.

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "backtest_risk_config",
  "source_extraction_id": "a7685c016a28446fbee3ca3eba0109e2",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->