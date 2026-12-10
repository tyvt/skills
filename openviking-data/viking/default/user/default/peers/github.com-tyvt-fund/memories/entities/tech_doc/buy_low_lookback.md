# Buy Low Lookback（记录）
The buy-low lookback days in the fund repository flow from config through criterion naming, detail text, snapshot metadata, and frontend recomputation; on 2026-12-08 a 30 vs 90 divergence for the "近30日低点" criterion was traced.

## Criterion Generation
- `price_position.py:make_price_position_criterion` builds the name `f"近{lookback_days}日低点"` and, when `close` and `lookback_low` exist, the detail `收盘 X（近{lookback_days}日低 Y，买入需≤Z）`, both using the passed `lookback_days`.
- `cyb_signal.py:197-203` calls it with `CYB_BUY_LOW_LOOKBACK_DAYS`, so index 399006 yields the name "近30日低点"; when close/lookback_low are absent, `price_position.py:353-356` uses the detail `X%（需≤threshold）` derived from `pct_above_low`.
- `price_position.py:377-402` `build_buy_price_ceilings` defaults `low_lookback_days=90` and labels the low ceiling `近{low_lookback_days}日低`.

## Config Defaults
- `config/cyb.py:30` sets `CYB_BUY_LOW_LOOKBACK_DAYS = _env_int("CYB_BUY_LOW_LOOKBACK_DAYS", 30)` and `CYB_BUY_HIGH_LOOKBACK_DAYS` defaults to 252.
- `config/dividend.py` sets `DIVIDEND_BUY_LOW_LOOKBACK_DAYS` default 90; `config/us.py` sets `NDX_BUY_LOW_LOOKBACK_DAYS` and `SPX_BUY_LOW_LOOKBACK_DAYS` default 90.
- `live_snapshot.py:32-72` returns per-index `low_lookback_days`: 399006 uses `CYB_BUY_LOW_LOOKBACK_DAYS` (30), NDX/SPX use `_cfg(key, "BUY_LOW_LOOKBACK_DAYS")`, dividend indices use their signal config, others use `get_cn_broad_signal_config`.

## Recompute Divergence
- `export_advice_sqlite.py:_recompute_meta` (lines 107-117) matches names ending with "日低点" and sets `lookback = int(sn.get("low_lookback_days") or 90)` plus `low = lookback_low_price`; the `or 90` fallback conflicts with the 30-day name when the snapshot lacks `low_lookback_days`.
- Its other branches: "日高点" lookback defaults 252, "价格区间" defaults 252, "趋势熔断" defaults 252 with trend threshold, and "近252日高点"/"买入上限" map to `trend_aux`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "buy_low_lookback",
  "source_extraction_id": "3c52781c930d4a71b0a69f55db04e1e7",
  "version": 1,
  "memory_type": "entities"
}
-->