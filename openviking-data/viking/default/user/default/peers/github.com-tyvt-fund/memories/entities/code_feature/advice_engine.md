# Advice Engine（记录）
A client-side JavaScript engine in the fund backtest panel that loads advice data from SQLite and renders advice cards with live quotes.

## Architecture
- Implemented in `web/advice_engine.js`; loads `advice_history.sqlite` exported to `output/backtest/advice_history.sqlite` with 7 indices.
- Loaded codes are 399006, 930955, H30269, 000922, 000688, NDX, and SPX.
- Exposes `window.AdviceEngine` with `load`, `refresh`, `parseTencentLine`, `computeCard`, and `_state`.
- Fetches real-time quotes during refresh, such as SPX 7,297.07 (-1.47%) observed on 2026-12-07.

## Card Rendering
- Since 2026-12-07, `refresh()` renders only the selected index code into `#advice-card-host` and re-renders on `indexSelect` change.
- Before that fix, `refresh()` rendered all 7 codes into the single host via `host.innerHTML =` (last-wins) with no dropdown binding.
- Cards show signal, conditions, and a live price line, e.g. "盘中 1,365.56（0.33%） · 20261207110118" for 000688.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_feature",
  "name": "advice_engine",
  "source_extraction_id": "b5732c6ddc2b419c92b68bb17c0a4c3c",
  "version": 1,
  "memory_type": "entities"
}
-->