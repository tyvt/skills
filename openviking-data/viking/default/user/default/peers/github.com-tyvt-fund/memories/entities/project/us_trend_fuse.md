# US Trend Fuse Tooltip（记录）
The investment-push project reworked the US index trend-fuse advice-card tooltip on 2026-12-07 so the tip contains one phrase and card rows align across indices.

## Plan Review And Confirmation
- Plan file `D:/plan/fund/dsh-session-b9162f4f-d0fb-4130-ac30-68498f5ea331.md`, plan_key `fund/dsh-session-b9162f4f-d0fb-4130-ac30-68498f5ea331.md`; reviewed by workbuddy/hy4flash-free.
- Plan v2 PASS 88/100 (approved_sha256 `a9cb773943027b426d2b73edb9a9982df7714298f81f5c37e0790e7cc6fff923`, approved_version 2); plan v3 PASS 88/100 (approved_sha256 `35b44bcae45601ded96419975bf8d56e306a90c84c045eb8dcbf4520ff552ec6`, approved_version 3); finalized as approved with human_confirmed after a format check.
- The user answered confirm_plan_v2 with custom text "距近252日高点", so the tooltip shows only that phrase; the expanded tip "回撤需≥5%方可定投" was rejected as beyond the stated bracket.
- Review requirements: drop "C3" jargon, add a DOM assertion that the trend-fuse ⓘ title equals "距近252日高点", clarify push.py generation versus commit/push, and list expected rows for other indices.
- Frontmatter format was checked against prior approved plan `session-805f1284-6f64-4999-b7ad-c349e0e88e0a` ("C3 趋势熔断建议卡片按其他卡片风格分行展示", approved_version 1).

## Implementation
- `us_index_signal.py`: dropped "C3" jargon and two duplicate rows.
- `us_index_signal.py:_pct_below_high_valid` checks whether `pct_below_high` is valid for the trend-fuse rule: `pct_below_high >= 5%` (default threshold) means not near the top so DCA buying continues; below the threshold means the close is above 95% of the 252-day high and buying stops.
- `backtest_html.py`: added the tip mapping and front-end rendering (cond-info plus native title).
- `tests/test_us_trend_fuse_dca.py`: updated assertions to 3 rows, a plain condition name, and the tip.

## Verification And State
- Baseline had 9 passing tests; after edits 22 tests passed in 0.71s with one DeprecationWarning at `backtest_html.py:411` for invalid escape sequence `\.`.
- `push.py` is a local file-only HTML/JSON generator (WeChat push discontinued, no network or git), exposing `refresh_panel(modules=None)` and `-m/--module`.
- Panel regenerated to `output/backtest/trade_inception_present.html`; sidecar: NDX/SPX each had 3 rows — 趋势熔断 (tip 距近252日高点), 近252日高点, 买入上限; unchanged others: H30269/000922/930955 (估值分位/PE分位/回撤持续), 000688 (5 rows), 399006 (PEG近5年分位/近30日低点/红利PE分位).
- At handoff the mandatory browser/frontend verification gate was still pending (todos: 1 pending, 1 in progress, 5 completed); nothing was committed or pushed in that session.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "us_trend_fuse",
  "source_extraction_id": "bb1cee7d73e041868c5ff5b830715452",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->