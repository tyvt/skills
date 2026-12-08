# Summary
On 2026-12-07, the user reported that base, no_trailing, and loose backtest settings produced identical results: 000688 had 2 sells and XIRR 15.72, while 399006 had 4 sells and XIRR 6.78. The assistant concluded that this did not prove trailing take-profit was dead code; a single sell clears all units, so trailing only acts as a fallback when valuation sell signals do not fire.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
base 000688 sells 2 xirr 15.72
base 399006 sells 4 xirr 6.78
no_trailing 000688 sells 2 xirr 15.72
no_trailing 399006 sells 4 xirr 6.78
loose 000688 sells 2 xirr 15.72
loose 399006 sells 4 xirr 6.78

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 核实完毕。你的诊断方向大部分正确，但有几条**基于消融数据得出的结论，会被消融测试本身的结构性缺陷误导**，直接实施会亏钱。我先说必须纠正的，再说可以直接落地的。

## 一、必须先纠正的三条

**1. “移动止盈是死代码，可以直接删” —— 结论错误，删了会变成零卖出**

我把 trailing 设为 `{}`、0.15、0.25 三种值跑全历史，`sell_count` 都是 399006=4、000688=2，XIRR 完全相同。但这不代表 trailing 从不触发，真正的原因是**单笔卖出会一次清空全部持仓**（`backtest_trade_signals.py:459` `units = 0.0`），估值卖点先命中之后就没有仓位再触发 trailing 了。它的实际角色是**兜底**，只有在估值卖点没有命中时才会生效。删掉它，等于把所有卖出都押在“估值极值”这一条上。

**2. “关闭全部卖出后 XIRR 更高，所以立刻 `CYB_SELL_ENABLED=False`” —— 这个比较不对等**

关掉卖出是“买入后持有到今天”，而今天（2026-12）双创正处于高位。全历史回测里，**“不卖”之所以赢，部分原因就是回测结束那一刻恰好是高位**，这是典型的终点偏差（endpoint bias）。4 次和 2 次卖出也意味着样本极少，不足以支撑“负贡献”的统计结论。**我建议不要直接关掉卖出，而是先做敏感性验证**：换几个结束日期重跑（比如 2021、2022 年熊市末尾），看“不卖”是否仍然领先。

**3. “剔除 `is_buy` 里没用的展示型指标” —— 部分安全，部分会误伤**

- `ma_slope_pct` / `below_ma`：确认**不参与** `is_buy`（`cyb_signal.py:214-218`），可以只从展示层剔除。**但不要从快照里删字段**，因为 `cyb_data.py` 仍在计算它们，删掉会导致下游 KeyError。
- `CYB_BUY_MID_RANGE_*`：**它不是死参数**。它通过 `effective_max_above_low_pct()`（`cyb_signal.py:126-133`）**动态修改价格位置闸门的阈值**，是价格位置闸门的一部分。消融显示 0 变化，只说明当前数据下没进入中段区间，**删掉会悄悄改掉那个被验证最有效的闸门**。

## 二、你说对、可以直接做的

- **买入端定稿**：创业板 = PEG + 价格位置 + 大盘PE；科创50 = 股债利差 + 价格位置 + 大盘PE。这与代码现状一致，**无需改动**。
- **价格位置 + 大盘PE 保留**：数据明确支持。
- **README 口径更新**：879/320 与 3913/1467 的差异需要你确认口径后我再改。

## 三、你提出的“双层止盈 SOP”评估

方向合理（宏观+微观双确认、分批卖出、趋势破位清仓），但**当前系统缺少两个必需数据**：全市场成交额/60日均额、BIAS 乖离率。要做的话需要先接入数据并回测验证，不能直接写进实盘。

## 需要你定的一件事

<!-- MEMORY_FIELDS
{
  "event_name": "trailing_ablation_result",
  "goal": "Record trailing ablation",
  "summary": "On 2026-12-07, the user reported that base, no_trailing, and loose backtest settings produced identical results: 000688 had 2 sells and XIRR 15.72, while 399006 had 4 sells and XIRR 6.78. The assistant concluded that this did not prove trailing take-profit was dead code; a single sell clears all units, so trailing only acts as a fallback when valuation sell signals do not fire.",
  "ranges": "14-16",
  "source_extraction_id": "e98fdf34ec404f62955c940f70b2d576",
  "version": 1,
  "memory_type": "events"
}
-->