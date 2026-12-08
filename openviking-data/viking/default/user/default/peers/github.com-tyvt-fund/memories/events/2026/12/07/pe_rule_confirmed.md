# Summary
On 2026-12-07, after the NAV-level validation showed that threshold 90 raised XIRR but did not narrow drawdown, the user selected the option to still implement the PE sell rule with threshold 90 as the default. The assistant stated that a written plan, review, and human confirmation were required before touching code.
# 2026-12-07 (Monday) ChatLog:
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
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"final","selected":["仍落地，阈值 90（默认）"]}]}
**assistant [peer=github.com-tyvt-fund]**: User confirmed implementation at threshold 90. Per the mandatory plan-approval gate, I need to write a plan, get it reviewed, then get human confirmation before touching code. Let me gather the exact facts needed for an accurate plan.

<!-- MEMORY_FIELDS
{
  "event_name": "pe_rule_confirmed",
  "goal": "confirm pe sell threshold",
  "summary": "On 2026-12-07, after the NAV-level validation showed that threshold 90 raised XIRR but did not narrow drawdown, the user selected the option to still implement the PE sell rule with threshold 90 as the default. The assistant stated that a written plan, review, and human confirmation were required before touching code.",
  "ranges": "99-101",
  "source_extraction_id": "922a8c6c01f54773b1dd9e9dfa27eb9c",
  "version": 1,
  "memory_type": "events"
}
-->