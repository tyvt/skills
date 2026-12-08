# Summary
On 2026-12-07, the assistant confirmed from the provided code context that has_sell=False means buy-and-hold: sell_fn is not evaluated at backtest_trade_signals.py:444-446, so CYB_SELL_ENABLED=False corresponds to true buy-without-selling behavior.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\backtest_trade_signals.py (Lines 438-467 of 1412) ===
[Notice: revision=56daab8d75ac26c83bad21f0e428adca52ff74e2ac7651a0e200c25ab3670135; bytes=45078.]
438 |         price = float(row[val_col])
439 |         dt = row["_dt"]
440 |         day = dt.strftime("%Y-%m-%d")
441 |         is_buy = buy_fn(row) if buy_fn else False
442 |         is_sell = (
443 |             _normalize_sell_result(sell_fn(row))[0]
444 |             if sell_fn and has_sell
445 |             else False
446 |         )
447 |
448 |         buy_amount = _resolve_buy_amount(amount, row) if is_buy else 0.0
449 |         if is_buy and buy_amount > 0:
450 |             units += buy_amount / price
451 |             total_bought += buy_amount
452 |             buy_count += 1
453 |             buy_dates.append(day)
454 |             trade_capital.record_buy(dt, buy_amount)
455 |         elif is_sell and units > 0:
456 |             proceeds = units * price
457 |             total_sold += proceeds
458 |             trade_capital.record_sell(dt, proceeds)
459 |             units = 0.0
460 |             sell_count += 1
461 |             sell_dates.append(day)
462 |
463 |         trade_capital.record_day(units * price)
464 |
465 |     final_value = total_sold + units * latest_price
466 |     profit = final_value - total_bought
467 |     return_pct = profit / total_bought * 100 if total_bought > 0 else None
[Notice: 30 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=468; omitted=945; matched=1412; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: 已确认 `has_sell=False` 表示“只买入、持有”（`backtest_trade_signals.py:444-446`），因此 `CYB_SELL_ENABLED=False` 确实是真正的“只买不卖”，而不是口径变化。现在我来精确验证“移动止盈是死代码”这个说法。

<!-- MEMORY_FIELDS
{
  "event_name": "sell_flag_confirmed",
  "goal": "Confirm sell flag",
  "summary": "On 2026-12-07, the assistant confirmed from the provided code context that has_sell=False means buy-and-hold: sell_fn is not evaluated at backtest_trade_signals.py:444-446, so CYB_SELL_ENABLED=False corresponds to true buy-without-selling behavior.",
  "ranges": "0-13",
  "source_extraction_id": "e98fdf34ec404f62955c940f70b2d576",
  "version": 1,
  "memory_type": "events"
}
-->