# Daily Advice HTML Panel Pipeline（记录）
The daily advice panel is refreshed into `output/backtest/trade_inception_present.html`; the original WeChat push was disabled and replaced by panel generation.

## Generation Paths
- `push.py` refreshes only the daily advice data/cards in the panel and supports `--module` choices dividend, cn_broad, cyb, us, and all (default).
- `push.py` validates that the panel contains the advice markers, an advice-card, and no "生成失败".
- `backtest_html.py:406` embeds `web/advice_engine.js` into the generated HTML, so a push-only refresh leaves a stale embedded JS copy.
- Syncing changes in `web/advice_engine.js` requires a full regeneration via `python backtest.py --mode trade`, not just `push.py`.

## Conventions
- Advice details are normalized uniformly across indices ("所有指数统一处理"), removing the duplicated "收盘 X" prefix from recomputed details.
- Full-regeneration background jobs require `.task-state/` to exist; a missing directory made the first regen job fail before it was created.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "advice_panel_pipeline",
  "source_extraction_id": "67b088e4337a47cf996b3feb44e96a55",
  "version": 1,
  "memory_type": "entities"
}
-->