
- 评估 DCA 回测时，要暴露资金耗尽风险，并用最差窗口切片展示该风险，例如熊市期间的买单成交率、历史低点处已投入资金的比例。
- 核心指标包括平均成本折价率、XIRR 和深跌资金消耗率。
- 回测面板主要指标应保留 XIRR、持仓成本折价率、最大回撤、回撤持续时间、触发与未触发的后续差异；样本量（总样本天数/买入次数）应作为副标题；空指标（如边际加仓收益）应移除或补全；若面板中缺少深跌资金消耗率则补上。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "user": "github.com-tyvt-fund",
  "topic": "backtest_evaluation",
  "source_extraction_id": "5f525b22d87344c29df159da8e92b6d5",
  "version": 1,
  "memory_type": "preferences"
}
-->