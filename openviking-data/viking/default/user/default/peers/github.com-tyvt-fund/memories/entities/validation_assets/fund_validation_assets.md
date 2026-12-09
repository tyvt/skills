# Fund Validation Assets
The fund repository's validation assets include tests, prior validation docs, ablation artifacts, and generated-output rules.

## Tests and Docs
- `tests/test_us_trend_fuse_dca.py` tests US trend-fuse DCA; `tests/test_backtest_html.py` tests the trading-panel artifact; `docs/backtest_validation.md` stores prior validation conclusions and was untracked on 2026-12-07; `scripts/ablation_price_gate.py` details are in `price_gate_ablation`.

## Ablation Artifacts
- `output\ablation\b_gate_ablation.md` stores B-gate dual-indicator ablation results; `scripts\ablation_b_gate.py` is the B-gate ablation script; `D:\plan\fund\20261207-1722-price-position-ablation.md` is the second-round price-position ablation plan.

## Generated Outputs
- On 2026-12-09 `output/` was ignored at `.gitignore:33`; reports under `D:\repository\fund\output\backtest\` had no before/after git diff; intraday-warning and HTML-refresh workflows are stored in `intraday_warning` and `html_refresh` entities.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "validation_assets",
  "name": "fund_validation_assets",
  "source_extraction_id": "f149cda2ea534446b64ba47855221454",
  "version": 1,
  "memory_type": "entities"
}
-->