# STAR 50 卖出策略
基金回测代码中的 STAR 50 卖出策略有三层卖出逻辑。

## 卖出层级
- 第一层是高优先级 dual-PE 清仓卖出规则。
- 第二层在 PE 分位至少为 90% 且浮动盈利至少为 50% 时卖出 50%。
- 第二层在 PE 分位至少为 95% 时清仓。
- 第二层在从 A 高点回撤 15% 时清仓。
- 旧的移动止盈兜底规则已不再有效。

## 回测结果
- 2026-12-06 的系统测试覆盖 2015、2021 和 9 月 24 日行情段，以及六个变体：valuation、trailing、moving average、A、B 和 C。
- 测试结论是延后卖出改动比当前规则更差。
- 当前规则产生 STAR 50 净值 1.50、最大回撤 -18%，被描述为整体最佳结果。

## 按日期记录的变更
- 2026-12-07，启用 dual-PE 清仓卖出后，STAR 50 卖点从 2025-11-21 移至 2025-09-24。
- 2026-12-08，极端第一档阈值从 85% 改为 90%。
- 2026-12-08，旧的移动止盈兜底规则从面板中移除。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "trading_strategy",
  "name": "star50_sell_strategy",
  "source_extraction_id": "6c19059d8ef342cf90dacb29dbe735fd",
  "version": 1,
  "memory_type": "entities"
}
-->