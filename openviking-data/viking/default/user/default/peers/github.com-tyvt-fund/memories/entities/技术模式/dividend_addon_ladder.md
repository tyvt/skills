# 红利加码阶梯代码现状
红利类指数按近252日高点回撤触发加码，阈值判定为严格大于，等于阈值不触发。

## 阶梯规则
- H30269 / 000922：回撤 >10% → 2x；>20% → 3x。
- 930955（浅加码）：回撤 >8% → 2x，无 3x 档。
- 未达阈值或回撤为 NaN → 1x；仅这三指数使用新阶梯。
- 其余指数保持旧规则：回撤 ≥25% → 1.5x、≥35% → 2x。

## 代码位置
- 配置在 `config/dividend.py` 的 `DIVIDEND_ADDON_LADDER`。
- 消费端在 `valuation_trend_sell.py:24`；透传 index_code 后买入金额会乘 1x/2x/3x。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "技术模式",
  "name": "dividend_addon_ladder",
  "source_extraction_id": "e7497a7ed16141999383c364e6f02ed5",
  "version": 1,
  "memory_type": "entities"
}
-->