# Summary
On 2026-12-09, the 6% to 4% price-proximity tightening arm of the CYB (399006) buy-point A/B backtest was rejected: it cut buys to 746 but dropped the discount rate by 2.53pp to 20.56% and worsened fwdGap6 by 1.22pp to 1.82%, breaking two pass criteria. This reinforced the 12-05 finding that low-point filtering protects the discount rate, showing that tightening buy-point proximity further hurts quality.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...peg_2_0         771   -110    11.07   +0.34    24.09   +1.00      4.03   +0.98
near_low_4      746   -135    11.20   +0.47    20.56   -2.53      1.82   -1.22...
...
**assistant [peer=github.com-tyvt-fund]**: ...| 闸门60→50 | 824 (−57) | 10.83% (+0.11) | 24.16% (+1.07) | 3.75% (+0.70) | ✅ 过但减买入有限（−6.5%） |
| 距低点6%→4% | 746 (−135) | 11.20% (+0.47) | 20.56% (**−2.53**) | 1.82% (**−1.22**) | ❌ 折价率与 gap 双破线 |...
...
**assistant [peer=github.com-tyvt-fund]**: ...- **价格位置收紧（6%→4%）明确不成立**：折价率掉 2.53pp、gap 转差 1.22pp，与 12-05「低点过滤对折价率有保护作用」的结论一致——再收紧买点贴近度反而伤质量。
- 闸门 60→50 虽过线，但只否决 57 次（−6.5%），印证 12-06「闸门边际有限」。...

<!-- MEMORY_FIELDS
{
  "event_name": "cyb_proximity_rejected",
  "goal": "Reject CYB proximity tightening",
  "summary": "On 2026-12-09, the 6% to 4% price-proximity tightening arm of the CYB (399006) buy-point A/B backtest was rejected: it cut buys to 746 but dropped the discount rate by 2.53pp to 20.56% and worsened fwdGap6 by 1.22pp to 1.82%, breaking two pass criteria. This reinforced the 12-05 finding that low-point filtering protects the discount rate, showing that tightening buy-point proximity further hurts quality.",
  "ranges": "119,131,133",
  "source_extraction_id": "ef5d0dc746ff4694ab8554d41fac9994",
  "version": 1,
  "memory_type": "events"
}
-->