# Advice Snapshot 2026-12-08
This card records the inspected fund backtest advice snapshot from 2026-12-08.

## Snapshot Metadata
- Inspected `output/backtest/trade_inception_present_advice.json` on 2026-12-08: revision `854f0e5466ae97637d084a17b0bbd7b760d6fe4260906ef09cbd238ac3d48cf8`, 6,825 bytes, 223 lines, `generatedAt` `2026-12-08 15:09:55`, populated `conditions` arrays for all seven entries, and Tencent symbols `csH30269`, `sh000922`, `cs930955`, `sh000688`, `sz399006`, `usNDX`, and `usINX`.
- Status/amount/multiplier/change/displayed-close values: H30269 hold 52/1.03/-0.003/11,355.34; 000922 hold 47/0.943/0.0057/5,531.30; 930955 hold 50/0.991/0.0009/11,938.79; 000688 hold 36/0.716/0.0284/1,328.37; 399006 buy 42/0.849/0.0151/2,301.07; NDX buy 58/1.164/-0.0164/26,895.39; SPX buy 55/1.102/-0.0102/7,297.07.

## Dividend Conditions
- H30269 CSI Dividend Low Volatility, 000922 CSI Dividend, and 930955 Dividend Low Volatility 100 were hold: interest-rate differential percentile 7.3%/1.2%/15.1% versus need ≥20%, PE percentile 98.5%/98.7%/96.3% versus need ≤90%, and intraday price pullback 2.3%/7.4%/2.9% versus need ≥10%; the note said intraday satisfaction may fall back by close and daily-close basis governs.

## Broad and Growth Conditions
- 000688 STAR 50 was hold: near-120-day low failed because close 1,328.37 exceeded buy cap 1,277.92 (low 1,151.28 × 1.11, rise ≤11%), while stock-bond spread percentile 99.4% ≥54%, near-252-day-high cap 1,898.76 (high 2,207.86 × 0.86, drawdown ≥14%), one-year range cap 1,552.78 (low plus 38% of range, 1,151.28–2,207.86), and market PE percentile 47.6 ≤50 passed.
- 399006 ChiNext was buy: PEG (5-year growth) 1.56 ≤2.2 with growth 16.6%, near-30-day-low cap 2,401.94 (low 2,183.58 × 1.10, rise ≤10%), market PE percentile 47.6 ≤60, and drawdown add-on current drawdown 47.4% with >20% → 2x and >30% → 3x strict thresholds, giving 3x.
- NDX Nasdaq 100 and SPX S&P 500 were buy: trend fuse 13.9% and 6.7% respectively versus need ≥5%, each with the tip that reaching near-252-day-high drawdown and closing below the buy cap permits DCA, and buy caps 29,663.46 and 7,427.98 respectively.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project_report",
  "name": "advice_snapshot_1208",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->