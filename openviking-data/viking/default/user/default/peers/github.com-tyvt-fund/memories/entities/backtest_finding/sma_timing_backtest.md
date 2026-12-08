# 10-Month SMA Timing Backtest
Month-end 10-month SMA timing was backtested offline on six non-US indices; it helped bear-market indices but dragged slow-bull dividend indices.

## Method
- Rule: month-end close above 10-month SMA means hold the index next month; below means sell to cash.
- Each index started with 10000 yuan, fully invested; cash earned the 10Y government bond yield compounded monthly as a short-bond proxy (current 1.56%).
- Inputs were price indices; total-return variants H20269/H00922/H20955 would raise absolute returns but leave relative conclusions unchanged.
- Cash-proxy return is slightly overestimated (low current rates); transaction costs and month-end slippage were excluded.

## Bear-Market Winners
- ChiNext 399006 (2011-03~2026-12): end 43200, timing 332.0% total / 9.7% annualized vs buy-hold 134% / 5.5%; max drawdown -62.1%, in market 49%.
- CSI 800 000906 (2007-10~2026-12): end 16029, timing 60.3% / 2.5% vs buy-hold -18% / -1.0%; max drawdown -33.2%, in market 52%.
- STAR 50 000688 (2021-04~2026-12): end 12332, timing 23.3% / 3.8% vs buy-hold 2.9% / 0.5%; max drawdown -30.7%, in market 47%.

## Dividend Indices
- CSI Dividend 000922 (2005-10~2026-12): end 76658, timing 666.6% / 10.1% vs buy-hold 545% / 9.2%; max drawdown -33.4%, in market 56%.
- Dividend Low Vol 100 930955 (2006-09~2026-12): end 69434, timing 594.3% / 10.0% vs buy-hold 689% / 10.7%; max drawdown -32.7%, in market 62%.
- CSI Dividend Low Volatility H30269 (2009-09~2026-12): end 17447, timing 74.5% / 3.3% vs buy-hold 200% / 6.6%; max drawdown -27.6%, in market 61%.
- Equal-weight annualized: timing 6.6% vs buy-hold 5.3%.

## Conclusions
- Timing doubled or turned positive annualized returns for bear-market indices by staying in cash about half the time to avoid declines.
- Timing dragged slow-bull dividend indices through repeated false breakouts that shook positions out.
- CSI Dividend 000922 was the only dividend index where timing clearly outperformed buy-hold.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "backtest_finding",
  "name": "sma_timing_backtest",
  "source_extraction_id": "2693ef2053364bf2b15c240c5f93ae3c",
  "version": 1,
  "memory_type": "entities"
}
-->