# Summary
On 2026-12-07, cashflow-adjusted unit NAV validation found that PE sell-rule thresholds could not reduce drawdown to -15%. CYB/399006: baseline -81.87% MDD, 879 buys, 0 sells, XIRR 7.50; no-sell -81.87%/7.50; or_85 -78.45%/9.79 with 3 sells; or_90 -81.87%/10.75 with 3 sells; or_95 -81.87%/7.47 with 2 sells. KC/000688: baseline -17.98%, 320 buys, 2 sells, XIRR 15.72; no-sell -45.58%/16.07; or_85 -17.98%/17.25; or_90 -17.98%/18.40; or_95 -19.27%/21.05, each with 1 sell. The interpretation was that CYB PE rules triggered only 2-3 times near highs, so -15% was unattainable; KC's drawdown defense came from the existing sell rule, not the new PE rule. Threshold 90 improved returns but did not reduce drawdown, and earlier constant -60%/-46% results were `sell_fn` measurement artifacts.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
baseline   399006 {'nav_mdd': -81.87, 'buys': 879, 'sells': 0, 'xirr': 7.5}
baseline   000688 {'nav_mdd': -17.98, 'buys': 320, 'sells': 2, 'xirr': 15.72}
no_sell    399006 {'nav_mdd': -81.87, 'buys': 879, 'sells': 0, 'xirr': 7.5}
no_sell    000688 {'nav_mdd': -45.58, 'buys': 320, 'sells': 0, 'xirr': 16.07}
or_85      399006 {'nav_mdd': -78.45, 'buys': 879, 'sells': 3, 'xirr': 9.79}
or_85      000688 {'nav_mdd': -17.98, 'buys': 320, 'sells': 1, 'xirr': 17.25}
or_90      399006 {'nav_mdd': -81.87, 'buys': 879, 'sells': 3, 'xirr': 10.75}
or_90      000688 {'nav_mdd': -17.98, 'buys': 320, 'sells': 1, 'xirr': 18.4}
or_95      399006 {'nav_mdd': -81.87, 'buys': 879, 'sells': 2, 'xirr': 7.47}
or_95      000688 {'nav_mdd': -19.27, 'buys': 320, 'sells': 1, 'xirr': 21.05}

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: NAV-level numbers are now sane. Let me clean up and close the task list.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
cleaned

[exit code: 0]
**user [peer=github.com-tyvt-fund]**: Updated todo list: 0 pending, 0 in progress, 4 completed.
**assistant [peer=github.com-tyvt-fund]**: NAV 级验证完成（现金流调整后单位净值，临时脚本已删）。

**结论：这条 PE 卖出规则无法把回撤收窄到 −15%；它的价值只在收益，不在防守。**

| 规则 | CYB NAV回撤 | KC NAV回撤 | CYB XIRR | KC XIRR |
|---|---|---|---|---|
| 基线（现规则） | −81.87% | −17.98% | 7.50 | 15.72 |
| 只买不卖 | −81.87% | −45.58% | 7.50 | 16.07 |
| or_85 | −78.45% | −17.98% | 9.79 | 17.25 |
| **or_90** | **−81.87%** | **−17.98%** | **10.75** | **18.40** |
| or_95 | −81.87% | −19.27% | 7.47 | 21.05 |

**怎么读**
- **CYB**：基线全程 0 次卖出，−81.87% 是 879 次定投一路扛过 2015 股灾的累计回撤。PE 规则全程只触发 2–3 次、且都在高位顶部，对深跌段毫无保护；90/95 与「只买不卖」回撤完全相同。−15% 在 CYB 上根本做不到。
- **KC**：基线已有卖出，把回撤从「只买不卖」的 −45.58% 砍到 −17.98%——**这个防守是现有卖出规则做的，不是新 PE 规则**；or_90 的 −17.98% 与基线一分不差。95 反而略恶化到 −19.27%。
- 所以之前回测里恒定的 −60%/−46% 是 `sell_fn` 口径的假象；真实单位净值回撤是 −81.87%/−17.98%，且对这条规则不敏感。

**净判断**：阈值 90 仍是收益最优（两指数 XIRR 都高于基线），但它**只提收益、不降回撤**。如果你加这条规则的初衷是「收窄回撤到 −15%」，那应当放弃这个预期；若初衷只是「高位保住利润、多赚一点」，90 成立。

<!-- MEMORY_FIELDS
{
  "event_name": "nav_drawdown_validation",
  "goal": "validate sell rule impact",
  "summary": "On 2026-12-07, cashflow-adjusted unit NAV validation found that PE sell-rule thresholds could not reduce drawdown to -15%. CYB/399006: baseline -81.87% MDD, 879 buys, 0 sells, XIRR 7.50; no-sell -81.87%/7.50; or_85 -78.45%/9.79 with 3 sells; or_90 -81.87%/10.75 with 3 sells; or_95 -81.87%/7.47 with 2 sells. KC/000688: baseline -17.98%, 320 buys, 2 sells, XIRR 15.72; no-sell -45.58%/16.07; or_85 -17.98%/17.25; or_90 -17.98%/18.40; or_95 -19.27%/21.05, each with 1 sell. The interpretation was that CYB PE rules triggered only 2-3 times near highs, so -15% was unattainable; KC's drawdown defense came from the existing sell rule, not the new PE rule. Threshold 90 improved returns but did not reduce drawdown, and earlier constant -60%/-46% results were `sell_fn` measurement artifacts.",
  "ranges": "91-99",
  "source_extraction_id": "922a8c6c01f54773b1dd9e9dfa27eb9c",
  "version": 1,
  "memory_type": "events"
}
-->