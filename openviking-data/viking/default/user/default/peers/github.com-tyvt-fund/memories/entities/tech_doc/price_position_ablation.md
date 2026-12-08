# Price Position Gate Ablation
The fund repository's 2026-12-07 second-round price-position gate ablation is complete and closed; a later user message raised production changes.

## Goal And Caliber
- Goal: advance a second-round ablation using price position (drawdown from the 252-day high) logically ANDed with the current B gate.
- Acceptance: test whether the gate suppresses buys at price highs by comparing buy count, max drawdown, XIRR, and trigger-versus-non-trigger 20-day return difference without production-code changes.
- Gate: original B decision AND `pct_below_high >= floor`; backtest 2015-01-01 to present; baseline B spread=20/PE=90; trigger-diff window=20 trading days.
- Annualized return was not produced because this backtest emits only XIRR; discount-rate and 79-day rolling-window analyses were follow-ups and were not done.
- chain_id=fund-price-position-ablation, hop=1; the user said "do not submit", so there was no commit or push; the cost cap avoided reruns because quick and full runs exited 0.

## Conclusions And Data
- Conclusion: the gate suppressed high-point buys; buy counts fell monotonically with floor and signal quality improved, while return/drawdown gains were stable only at mid floors around 3%-10%; floor 15% over-filtered and worsened results, so extreme floors were not adopted.
- Buy counts, floor 0 to 15%: H30269 1861→507, 000922 2046→583, 930955 1763→291.
- Trigger-minus-non-trigger 20-day return difference: H30269 −0.46% turned to +0.08%~+0.77% at floors 3%-10%; 930955 0.96%→1.20%~1.80%.
- XIRR: 930955 8.81%→9.30% at floor 10%; 000922 8.10%→8.25%; H30269 stayed near 10.02% at mid floors but fell to 9.84% at floor 15%.
- Max drawdown was unstable: 000922 reached −14.19% at floor 10% versus baseline −37.71%, rebounded to −18.08% at floor 15%; H30269 worsened to −17.64% versus baseline −15.04%.

## Implementation And Pitfalls
- Added `scripts/ablation_price_gate.py`: a worker patches `dividend_data.is_buy_signal_row` before importing the backtest modules to implement original B AND `pct_below_high >= floor`; floor<=0 passes the original decision; env vars are process-local and production code is unchanged.
- Pitfall: patch before importing `backtest_trade_signals` because it top-level from-imports the function; otherwise the patch fails.
- Pitfall: at floor=0 return True to pass the original decision including NaN rows; otherwise 930955 has 19 fewer buys; keep `sys.path.insert(0, repo root)`.
- Full result `output/ablation/price_gate_ablation.md` has 26 lines; floor=0 matched the first-round baseline item by item (H30269 1861/−15.04%/10.00%/−0.46%, 000922 2046/−37.71%/8.10%/1.08%, 930955 1763/−12.80%/8.81%/0.96%), confirming no patch side effects.
- Verification passed: py_compile, quick smoke test, and full backtest (job bash-42d9a8212d4a4513, exit 0); six floors 0/0.03/0.05/0.08/0.10/0.15 produced results for all three indices.

## Delivery And Closure
- Deliverables were presented: result table and `ablation_price_gate.py`.
- Todo closed with 0 pending, 0 in progress, 3 completed; the chain terminated with no next hop.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "price_position_ablation",
  "source_extraction_id": "8f5cac3b9b344d9db417ecad95d7c934",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->