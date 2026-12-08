# push.py
push.py refreshes the daily buy/sell advice panel for the fund backtest HTML report.

## Role
- The scheduled task originally pushed to WeChat; that was stopped and replaced by generating a panel.
- The panel is `trade_inception_present.html`, shared by the daily advice card and historical charts.
- `PANEL_PATH` is built from `BACKTEST_OUTPUT_DIR` and `BACKTEST_TRADE_PRESENT_LABEL` as `<dir>/<label>.html`.

## Refresh
- `refresh_panel(modules=None)` calls `refresh_daily_advice(PANEL_PATH, modules=modules)` and returns the path after validation.
- It reads the HTML and raises `RuntimeError` if `DAILY_ADVICE_START` or `DAILY_ADVICE_END` is missing, no advice marker is present, or `生成失败` appears.
- Accepted advice markers are `advice-card`, `advice-card-host`, or `DAILY_ADVICE_BY_CODE`.

## CLI
- `main` uses argparse with `-m`/`--module`, appended choices from `report.MODULE_CHOICES`, including `dividend`, `cn_broad`, `cyb`, `us`, and `all`.
- On failure it prints the exception and returns 1; on success it prints the refreshed path and returns 0.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "push_py",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->