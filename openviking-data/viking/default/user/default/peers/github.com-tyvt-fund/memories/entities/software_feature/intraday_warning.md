# Intraday Warning（记录）
The intraday warning is the dividend B-gate feature that shows why an intraday signal did not meet its buying thresholds.

## Behavior
- Added 2026-12-08: `live_snapshot.py` writes real-time values to `live_close` / `*_live` keys so `close` and `pct_below_high` keep daily values; `row_price_position_fields` uses `setdefault` to prevent in-row `close` backfill.
- `core.py` `_div_buy_eval_fn` excludes `_live` keys from B-mode buy judgment and adds `build_intraday_warning` / `format_intraday_warning`; `config/signal.py` `INTRADAY_WARNING_ENABLED` only toggles the warning section, never enabling intraday buying.
- `signal_format.py:30-31` defines `MARK_PASS = "✓"` and `MARK_FAIL = "✗"`; console printing needs `PYTHONIOENCODING=utf-8`.

## Visibility Fix
- Root causes: `backtest_html.py:78` `_CONDITION_LINE_RE = ^\s*([✓✗])\s+(.+)$` makes `_parse_conditions` collect only ✓/✗ lines, dropping the warning conclusion; `core.py` `_div_buy_eval_fn` unpacks `snap.items()` while `attach_buy_signal_column` (`sell_trailing.py:25`) uses `itertuples` namedtuple, causing AttributeError that broke dividend generation.
- Local unpushed commits: `fb32998` exposed `section["intraday_warning"]` + namedtuple compatibility, added `backtest_html.py` `_advice_intraday` / `build_advice_by_code` `intraday`, `export_advice_sqlite.py` payload, inline `renderAdviceCard` and `web/advice_engine.js` rendering + `_DAILY_ADVICE_CSS` `.advice-intraday`, and `tests/test_intraday_warning.py` test; `5e5069e` made `build_intraday_warning` conclusions list unmet items with readings and thresholds, e.g. "盘中未达标: 利差分位 7.3%（需≥20%，T-1 日频）；PE 分位 98.5%（需≤90%，T-1 日频）；价格回撤 2.1%（需≥10%，盘中推演）".
- Verified: `pytest tests/ -q` 116 passed; `python push.py` exit 0 with three dividend indices' `intraday.conclusion` carrying numbers; agent-browser verification passed (screenshot `C:/Users/Administrator/AppData/Local/Temp/intraday-warning-detail-20261208-140436.png`).
- Rules: only the conclusion line is shown (no ✓/✗ details); spread/PE use T-1 daily with annotation, retracement uses intraday simulation; commits local-only, no push; many unrelated dirty files exist so `git add` must be path-specific; do not re-run `plan_review` or isolation verification; do not read all of `backtest_html.py` (1400+ lines), use anchors.

## Code Anchors and Plans
- Anchors: `core.py` `build_intraday_warning` (`:36`, conclusion `:95-103`), `section["intraday_warning"]` (`:470`), `_div_buy_eval_fn` (`:430`); `backtest_html.py` `_advice_intraday` (`:110`), `build_advice_by_code` `intraday` (`:138`), inline `renderAdviceCard` `intradayBlock` (`:1040`), CSS `.advice-intraday` (`:41`); `export_advice_sqlite.py` `_build_payload` `"intraday"` (`:180`); `web/advice_engine.js` `computeCard` `intraday` (`:170`), `renderCard` `intradayHtml` (`:193`).
- Plan `D:\plan\fund\session-intraday-warning-fix-20261208.md` (plan_review 82/100, `approved_sha256=1c5f53616960534eb8834be5f0f44e162ec20e2dbef3657fb5f00f4da3c4547d`); prior handoff `D:\plan\fund\session-intraday-warning-handoff-20261208.md`.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "software_feature",
  "name": "intraday_warning",
  "source_extraction_id": "5f525b22d87344c29df159da8e92b6d5",
  "version": 1,
  "memory_type": "entities"
}
-->