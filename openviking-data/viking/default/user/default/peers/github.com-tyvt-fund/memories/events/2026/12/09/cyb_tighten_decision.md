# Summary
On 2026-12-09, a multi-arm A/B backtest of ChiNext Index (399006) buy-point tightening was completed via a TEMP harness without changing repo files. Baseline: 881 buys, XIRR 10.73%, discount rate 23.09%, fwdGap6 3.05%. PEG<=2.0: 771 buys (-110, -12.5%), XIRR 11.07% (+0.34pp), discount rate 24.09% (+1.00pp), fwdGap6 4.03% (+0.98pp), the only arm passing all three criteria. Gate 60 to 50: 824 buys (-57), XIRR 10.83%, discount rate 24.16%, fwdGap6 3.75%, passed but with limited buy reduction. Near-low 6% to 4%: 746 buys, XIRR 11.20%, discount rate 20.56% (-2.53pp), fwdGap6 1.82% (-1.22pp), failed two criteria. Conclusion: recommend tightening PEG 2.2 to 2.0 by changing config/cyb.py:23, pending plan approval; not yet applied. Absolute values differ from the 12-06 record (762 buys, 13.82% XIRR) because of pre-existing uncommitted workspace changes (config/cyb.py CYB_SELL_EXTREME_ENABLED True to False, backtest_html.py 12 lines deleted) and use of the inception window with Python-computed fwdGap6, so only within-harness comparisons are valid.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: case            buy   dBuy     XIRR   dXIRR     disc   dDisc   fwdGap6    dGap
baseline        881     +0    10.73   +0.00    23.09   +0.00      3.05   +0.00
peg_2_0         771   -110    11.07   +0.34    24.09   +1.00      4.03   +0.98
near_low_4      746   -135    11.20   +0.47    20.56   -2.53      1.82   -1.22
gate_50         824    -57    10.83   +0.11    24.16   +1.07      3.75   +0.70
[status: completed, exit code: 0]
...
**assistant [peer=github.com-tyvt-fund]**: ## 结论：可以收紧，旋钮是 **PEG 2.2 → 2.0**（唯一三标准全过且明显减少买点）

多臂 A/B（env 覆盖、不碰仓库、同 harness 同基线）结果，399006 全历史：

| 臂 | 买入次数 | XIRR | 折价率 | fwdGap6 | 判定 |
|---|---|---|---|---|---|
| 基线 | 881 | 10.73% | 23.09% | +3.05% | — |
| **PEG≤2.0** | **771 (−110)** | **11.07% (+0.34)** | **24.09% (+1.00)** | **4.03% (+0.98)** | **✅ 三标准全过** |
| 闸门60→50 | 824 (−57) | 10.83% (+0.11) | 24.16% (+1.07) | 3.75% (+0.70) | ✅ 过但减买入有限（−6.5%） |
| 距低点6%→4% | 746 (−135) | 11.20% (+0.47) | 20.56% (**−2.53**) | 1.82% (**−1.22**) | ❌ 折价率与 gap 双破线 |

**关键点**
- PEG 2.0 把买点砍掉 **12.5%**，同时 XIRR/折价率/fwdGap6 三项同步改善——证据最扎实，且不动你 12-05/12-06 已验证有效的低点与闸门结构。
- **价格位置收紧（6%→4%）明确不成立**：折价率掉 2.53pp、gap 转差 1.22pp，与 12-05「低点过滤对折价率有保护作用」的结论一致——再收紧买点贴近度反而伤质量。
- 闸门 60→50 虽过线，但只否决 57 次（−6.5%），印证 12-06「闸门边际有限」。

**口径说明**：本轮绝对数值（基线 881 次 / XIRR 10.73%）与 12-06 记录（762 / 13.82%）不同，原因是工作区有**预存的未提交改动**（`config/cyb.py` 把 `CYB_SELL_EXTREME_ENABLED` 由 True 改为 False、`backtest_html.py` 删了 12 行）且本次用 inception 全窗口 + Python 自算 fwdGap6。因此**只在同一 harness 内做横向对比**，绝对值不与历史直接比较。仓库源码未改动，TEMP 脚本已删。

下一步若要落地 PEG 2.0，需走计划审批（改 `config/cyb.py:23`）；要我出计划就说一声。

<!-- MEMORY_FIELDS
{
  "event_name": "cyb_tighten_decision",
  "goal": "CYB tightening A/B outcome",
  "summary": "On 2026-12-09, a multi-arm A/B backtest of ChiNext Index (399006) buy-point tightening was completed via a TEMP harness without changing repo files. Baseline: 881 buys, XIRR 10.73%, discount rate 23.09%, fwdGap6 3.05%. PEG<=2.0: 771 buys (-110, -12.5%), XIRR 11.07% (+0.34pp), discount rate 24.09% (+1.00pp), fwdGap6 4.03% (+0.98pp), the only arm passing all three criteria. Gate 60 to 50: 824 buys (-57), XIRR 10.83%, discount rate 24.16%, fwdGap6 3.75%, passed but with limited buy reduction. Near-low 6% to 4%: 746 buys, XIRR 11.20%, discount rate 20.56% (-2.53pp), fwdGap6 1.82% (-1.22pp), failed two criteria. Conclusion: recommend tightening PEG 2.2 to 2.0 by changing config/cyb.py:23, pending plan approval; not yet applied. Absolute values differ from the 12-06 record (762 buys, 13.82% XIRR) because of pre-existing uncommitted workspace changes (config/cyb.py CYB_SELL_EXTREME_ENABLED True to False, backtest_html.py 12 lines deleted) and use of the inception window with Python-computed fwdGap6, so only within-harness comparisons are valid.",
  "ranges": "118-120,129-136",
  "source_extraction_id": "ef5d0dc746ff4694ab8554d41fac9994",
  "version": 1,
  "memory_type": "events"
}
-->