# Backtest Panel Buy/Sell Condition Display Refactor
The investment-push project started a backtest-panel refactor on 2026-12-05 and, by 2026-12-06, reran with a refreshed panel to surface the new conditions.

## Requirements And Boundaries
- Remove circled copy: title "自基准日指数买卖回测"; meta "固定基准金额 + 涨跌幅…" line; "当日买卖建议" subtitle; and "生成时间… 单次基准 50 元 × 越跌越买倍率 · 交易时段每5s刷新行情" line.
- Keep realtime quote refresh and the price row under cards; delete only descriptive copy.
- Conditions come from `criteria` (`name`/`passed`/`detail`), including condition name, pass state, and threshold detail; they already exist in section text, are parseable, and require no signal-module change.
- Parsing boundaries: split with `split(':', 1)` for details containing colons, handle HTML escaping, and provide an empty-conditions fallback.

## Implementation And Validation
- `plan_review` PASS (86/100), user manually confirmed, approved SHA backfilled, py_compile passed, and the pre-change baseline `tests/test_backtest_html.py` had 12 passing tests.
- `backtest_html.py` gained `_parse_conditions`; `build_advice_by_code` carries `conditions`; cards render each condition with CSS; the four circled text blocks plus pageTitle/pageMeta/generation-time/amount-multiplier JavaScript were removed.
- The "大盘PE分位" criterion defaults to `applicable=True`; rendering `{mark} {name}: {detail}` matches `_CONDITION_LINE_RE`, so refreshing the panel surfaces it without panel-code changes.
- Historical pitfall: `--no-refresh-panel` rebuilt only backtest chart data with gate60 and skipped `DAILY_ADVICE_BY_CODE`, so new conditions did not enter the panel; `push.refresh_panel()` was needed then. On 2026-12-06 the flag was removed and HTML generation is forced every run (see the "回测强制生成HTML" card).

## Handoff And Remaining Work
- At handoff nothing was committed or pushed; the frontend validation gate required the next hop to verify and get user confirmation before committing.
- Cost handoff: effective cost 1.01M > 1.00M, mid model with 10-hop limit; payload `D:/plan/fund/HANDOFF-CHAIN-fund-advice-conditions-hop1-20261205-1012.md`, chain_id=fund-advice-conditions, hop=1/10.
- Next hop was `schedule-89c70ccd-e57a-4ac3-89b4-bbb25c135b8c` (new_once, local trigger 2026-12-05 10:12:30) in session `session-04633890-7d46-4ecd-85cd-ce8139f1e95f`.
- TODOs: update the `:128` refresh-copy assertion and add conditions assertions with pytest green; run `python push.py` to regenerate HTML/sidecar; use agent-browser verification with screenshot in the session and user confirmation before committing.
- Project: investment push; main file `backtest_html.py`; artifact `output/backtest/trade_inception_present.html` is gitignored; this is distinct from the 2026-12-04 copy cleanup (`backtest_panel_cleanup`) and 5s refresh (`fund_5s_trading`) work items.


<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "fund_advice_conditions",
  "source_extraction_id": "cd3ef84187bd46dc93eacada1668ef68",
  "peer_id": "github.com-tyvt-fund",
  "version": 7,
  "memory_type": "entities"
}
-->