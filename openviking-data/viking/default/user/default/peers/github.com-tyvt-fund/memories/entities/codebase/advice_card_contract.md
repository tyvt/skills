# Advice Card Contract
The fund repository's advice card pipeline enriches signal evaluations, formats signal text, and builds the client-side advice payload.

## Signal Enrichment
- On 2026-12-07, `core.py:324-338` imported `enrich_signal_buy_amount`, `is_buy_signal_row`, and `format_live_meta_extra`; the dividend buy evaluator returned `{"is_buy": is_buy_signal_row(snap, index_code)}`.
- On 2026-12-07, `core.py:332-338` called `enrich_signal_eval` and then `enrich_signal_buy_amount(index_code, buy_eval, signal_eval)`.
- On 2026-12-07, `buy_amount_config.py:119-139` set `buy_amount` from `resolve_change_scaled_amount` when `BUY_AMOUNT_CHANGE_SCALE_ENABLED`, otherwise from `effective_base`; it set `buy_amount_line` using change-scaled, live-price, or static formatting and added `daily_change_pct` when a daily change was available.

## Signal Text
- On 2026-12-07, `signal_format.py:198-209` appended `signal`, optional `cooldown_note` and `strength_note`, optional buy-trigger/drop-to-buy line when buy or criteria_met, optional `buy_amount_line`, and optional `sell_trigger_line` when sell.
- On 2026-12-07, `signal_format.py:128-137` `make_criterion` created `name`, `passed`, `detail`, `fail_reason`, and `applicable`, while `extra` fields were display-only and not part of scoring.

## Advice Payload
- On 2026-12-07, `backtest_html.py:85-107` `_parse_conditions` parsed "✓/✗ name: current reading (threshold)" lines into `name`, `passed`, `detail`, and optional `tip` from `_CONDITION_TIPS`.
- On 2026-12-07, `backtest_html.py:115-144` `build_advice_by_code` derived `changePct`, `mult`, and `amount` with `_advice_change_and_amount`, mapped signal reasons through `_REASON_SIGNALS`, extracted `priceDisplay`, and added `conditions` and `tencentSymbol` to each sidecar entry.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "codebase",
  "name": "advice_card_contract",
  "source_extraction_id": "4fed3f837f494488b562d80e1cb33dcf",
  "version": 1,
  "memory_type": "entities"
}
-->