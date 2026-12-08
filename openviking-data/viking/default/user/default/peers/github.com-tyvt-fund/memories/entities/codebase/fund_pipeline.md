# Fund Pipeline
The fund pipeline card records the data-layer map and export contract for the fund repository.

## Codebase Shape and Port Context
- Located at D:\repository\fund; large pure-Python project with 63 top-level files and no `package.json`; signal modules were about 48KB and main backtest HTML `trade_inception_present.html` was about 834KB.
- Config files observed on 2026-12-07: root `buy_amount_config.py`; `config/buy_amount.py`, `config/backtest_risk.py`, `config/cn_broad.py`, `config/cyb.py`, `config/dividend.py`, `config/env.py`, `config/indices.py`, `config/network.py`, `config/paths.py`, `config/price_position.py`, `config/signal.py`, `config/us.py`; YAML under `config/alphapurify` and `config/vectorbt`; `data/market.duckdb` at 30,420,992 bytes.
- Mapping focused on the data layer and HTML data contract ahead of a planned full port of the Python codebase.

## Advice Export Contract
- On 2026-12-07 `export_advice_sqlite.py` was designed to export baseline advice to `output/backtest/advice_history.sqlite` for read-only frontend use and pure frontend recomputation with `FUND_OFFLINE=1` and `SCHEMA_VERSION=1`; it stores latest-close static conditions (interest-rate differential percentile, PE percentile, market PE percentile, PEG, drawdown add-on) and realtime-dependent conditions/parameters (recent N-day low/high/range, US trend fuse, buy caps) so the frontend can substitute Tencent realtime prices and recompute pass/detail.
- Frontend amounts and signals use config thresholds with the same semantics as `change_multiplier` and evaluators, without adding a data source beyond `report.generate_reports` and `build_advice_by_code`.
- On 2026-12-07 `_config_payload()` imported `BUY_AMOUNT_CHANGE_MAX_MULT`, `BUY_AMOUNT_CHANGE_MIN_MULT`, `BUY_AMOUNT_CHANGE_SENSITIVITY`, `BUY_AMOUNT_DEFAULT`, `US_TREND_STOP_NEAR_HIGH_PCT`, `get_cn_broad_signal_config`, `get_dividend_addon_ladder`, `get_dividend_signal_config`, and `describe_dividend_b_gate`.

<!-- MEMORY_FIELDS
{
  "category": "codebase",
  "name": "fund_pipeline",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_id": "2bad360c24cf4e58ab82b7dbffc46037",
  "version": 14,
  "memory_type": "entities"
}
-->