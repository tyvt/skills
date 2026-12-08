# Dual PE Clear Sell
The fund repository implemented a dual-PE clear-sell feature behind a switch on 2026-12-07; a new test file and four modified files were verified, and the switch-off baseline backtest completed with field-by-field baseline equivalence still pending.

## Implementation
- New test file `D:\repository\fund\tests\test_dual_pe_clear_sell.py` with 10 tests; the test monkeypatches the whitelist and config lookup to isolate the whitelist gate.
- Four modified files: `cn_broad_signal.py`, `config/backtest_risk.py`, `cyb_signal.py`, and `sell_trailing.py`; git also showed the test file as untracked.
- A feature switch controls the new sell behavior; switch off reproduces the pre-change baseline behavior.
- `get_cn_broad_signal_config` only has config for index `000688` (STAR 50) and raises for unknown codes, so the whitelist gate restricts valid codes.

## Verification
- On 2026-12-07, 10 new tests passed and the full suite passed 107 tests (10 new plus 97 existing) in 0.80s with exit code 0.
- The backtest CLI supports `--mode {trade,break-even,inception}` with trade as default, and regenerates `trade_inception_present.md/html`.
- The switch-off baseline backtest completed on 2026-12-07 as background job bash-661c7c7cbd584f09, saving to `output/backtest/trade_inception_present.md` and refreshing the HTML panel; market data was current through 2026-12-04.

## Pending
- Verify the plan's strong assertion that switch-off output equals the pre-change baseline field-by-field by inspecting the output file and producing a clean HEAD baseline.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "dual_pe_sell",
  "source_extraction_id": "62db5f8905b846d580803975d94e0d2c",
  "version": 1,
  "memory_type": "entities"
}
-->