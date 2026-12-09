# Summary
On 2026-12-09, the peer selected Direction A to empirically test changing the dual-PE clear-sell rule for STAR 50, with options including raising the 90% threshold to 95% or changing the OR condition to AND; the assistant acknowledged and planned to inspect the backtest entry, parameter override mechanism, and per-index support.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 分析完了。基于当前代码和历史回测记录，可以给你一个有依据的判断。

## 结论

**有空间，但旋钮不在你已经调过的"极值首档"，而在 12-07 才启用的双PE清仓。** 你 12-08 把极值首档 85→90 只动了第二层，真正让科创50提前卖出的第一层没碰。

## 当前科创50是三层卖出结构

1. **双PE清仓（优先级最高）**：全指PE分位>90% **或** 自身PE分位>90% → 无条件清仓，**不看浮盈**。阈值 `DUAL_PE_CLEAR_SELL_PCT=90`，全局共享（[config/backtest_risk.py:18](config/backtest_risk.py#L18)、[cn_broad_signal.py:100](cn_broad_signal.py#L100)）。
2. **分层极值止盈**：PE分位≥90%（你12-08从85改来）且浮盈≥50% → 卖50%；≥95%清仓；A后高点回撤15%清仓（[sell_trailing.py:493](sell_trailing.py#L493)、[config/cn_broad.py:121](config/cn_broad.py#L121)）。
3. 旧移动止盈 fallback（已不生效，12-08 从面板移除）。

## "卖得早"的来源

12-07 启用双PE清仓后，科创50卖点就从 2025-11-21 **提前到 2025-09-24**（早了近2个月）。这层是"或"关系、且不看浮盈——全指PE分位一过90%就清仓，比分层止盈激进得多。这才是体感的来源。

## 可测方向（按治"卖早"的针对性排序）

- **A** 双PE清仓对科创50单独提阈值（90→95）或把"或"改"且"（全指+自身同时>90%才清）——最直接。但这规则 12-07 刚验证能把科创50从 +56.5% 提到 +65.7%，动它有收益回退风险，必须完整回测。
- **B** 分层极值首档继续上移（90→95）——空间有限，会和清仓档95撞车。
- **C** 不动规则：12-06 那次系统测试（切2015/2021/924三段行情，测估值/移动/均线/A/B/C共6种）结论是"卖晚"类改法全不如现规则，现规则科创50净值1.50、MaxDD−18%是综合最优。**"卖飞一点"可能本身就是双创止盈换回撤控制的必要代价。**

要不要我实测？测哪个方向：
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"sell_opt","selected":["实测方向A（推荐）"]}]}
**assistant [peer=github.com-tyvt-fund]**: 收到，执行方向A。先拿事实：回测入口、参数覆盖机制、双PE清仓是否支持按指数覆盖。

<!-- MEMORY_FIELDS
{
  "event_name": "dual_pe_test_selected",
  "goal": "Test dual-PE options",
  "summary": "On 2026-12-09, the peer selected Direction A to empirically test changing the dual-PE clear-sell rule for STAR 50, with options including raising the 90% threshold to 95% or changing the OR condition to AND; the assistant acknowledged and planned to inspect the backtest entry, parameter override mechanism, and per-index support.",
  "ranges": "13-15",
  "source_extraction_id": "6c19059d8ef342cf90dacb29dbe735fd",
  "version": 1,
  "memory_type": "events"
}
-->