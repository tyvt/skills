# 图表 Tooltip 验收
这张卡片记录了基金回测图表上历史交易日 hover tooltip 的已验收行为。

## 历史交易日 hover 要求
- hover 历史交易日 D 必须显示 D 日真实指标读数（PEG、PE/PB percentiles、spread、drawdown add-on，以及当时其他每项指标的值）、每个条件的 D 日通过/未通过状态、D 日变化百分比，并且 multiplier row 仅对 399006 和 000688 显示。
- 红利指数和美股指数没有 multiplier row；每个指数有不同的指标集合；读数必须真正随日期变化，而不是显示今天的值。
- 历史买入日必须显示当时满足条件；显示今天未满足的条件毫无意义。
- 用户已记录的陈述确认：所有指标必须每行显示一个，红利指数和美股指数没有 multiplier 逻辑，而只有 CYB/STAR 50 组有，历史日期必须显示历史值，并且第四次验证反馈否定了以今天的指标作为决定性依据。

## 决策状态
- 三项早期要求已确认，不得再次询问：按指数区分的指标、红利/美股没有 multiplier row，以及历史交易日值。
- "Real metric values" 是更新的要求；已验收规则已从 hop4 rule 更改，且不得再次使用 hop4 wording。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "chart_tooltip_acceptance",
  "source_extraction_ids": [
    "2bad360c24cf4e58ab82b7dbffc46037",
    "90e429f55a9b48059dfbcf02caa6e214"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->