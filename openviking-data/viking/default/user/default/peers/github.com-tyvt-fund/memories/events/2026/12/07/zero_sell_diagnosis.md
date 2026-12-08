# Summary
On 2026-12-07, diagnosis found that the 2015-01-01-to-present backtest range produced zero sells for both 399006 and 000688 (sell_count: 0), so all C-group sell-side ablations silently matched baseline; a full-history run showed sells did occur (000688: 320 buys and 2 sells, XIRR 15.72%; 399006: 879 buys and 4 sells, XIRR 6.78%).
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
unified: {'trailing_drawdown_pct': 0.15, 'min_unrealized_gain_pct': 0.5, 'min_hold_days': 90}
000688 {'has_sell': True, 'buy_count': 320, 'sell_count': 0, 'sell_dates': []}
399006 {'has_sell': True, 'buy_count': 762, 'sell_count': 0, 'sell_dates': []}

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 关键发现：`sell_count: 0` 表示在 2015 年以来的回测区间内，两个指数都从未触发卖出。我会用全部历史和 2010 年以来的数据验证，确认这是真实情况还是数据问题。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
start= None
  000688 buys 320 sells 2 mdd -46.24 xirr 15.72
  399006 buys 879 sells 4 mdd -60.01 xirr 6.78
start= 2010-06-01
  000688 buys 320 sells 2 mdd -46.24 xirr 15.72
  399006 buys 879 sells 4 mdd -60.01 xirr 6.78

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 根因已找到：2015 年以来的区间完全没有任何卖出，因此 C 组全部静默退化为与基线相同。我会改用全历史区间重新运行，卖出实际上都发生在这一区间。

<!-- MEMORY_FIELDS
{
  "event_name": "zero_sell_diagnosis",
  "goal": "Diagnose zero-effect sell ablations",
  "summary": "On 2026-12-07, diagnosis found that the 2015-01-01-to-present backtest range produced zero sells for both 399006 and 000688 (sell_count: 0), so all C-group sell-side ablations silently matched baseline; a full-history run showed sells did occur (000688: 320 buys and 2 sells, XIRR 15.72%; 399006: 879 buys and 4 sells, XIRR 6.78%).",
  "ranges": "90-95",
  "source_extraction_id": "968cb1fcf3504d3aa34abd669bbd3bae",
  "version": 1,
  "memory_type": "events"
}
-->