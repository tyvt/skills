# Summary
On 2026-12-07, after the user reported that the index investment signal display repeated the same data, the assistant identified duplicate values (close price shown twice, 252-day high three times, the buy condition twice) and a wrong value (the explanation block showed buy limit 31,224.69, which is the high itself, instead of the correct 29,663.46), plus an empty 'buy at ≤—' field and a threshold displayed as ≥0% instead of ≥5%. The assistant proposed a simplification plan and the user approved it by selecting the recommended option. The approved plan keeps only one 'buy limit 29,663.46' field, moves the drawdown percentage, close price, 252-day high and buy condition into an ⓘ hover tooltip without repeating field values, removes the standalone '252-day high' field and the 'current DCA' label, and applies the same rules to all indexes. The threshold discrepancy (≥0% versus ≥5%) was flagged but remained unconfirmed in this session.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 是的，这三块基本在复读同一组数据，而且里面还藏着一处**数值矛盾**：

**重复的地方**
- 收盘 `26,895.39` 出现 2 次（趋势熔断说明块、近252日高点字段）
- 近252日高点 `31,224.69` 出现 3 次（说明块、高点字段、说明块"买入上限"那个位置）
- "收盘≤此价方可定投" 出现 2 次（说明块、买入上限字段）

**不只是冗余，还有错值**
- 说明块写"买入上限 **31,224.69**"，独立字段写"买入上限 **29,663.46**"。31,224.69 是**高点本身**，真正的买入上限是 31,224.69 × 0.95 = 29,663.46。说明块把高点的数贴到了买入上限的标签上。
- 高点字段里"买入需≤—"是空的，没渲染出值。
- "距近252日高点 13.9%（需≥**0%**）"——你 12-07 贴的是"需≥5%"，阈值从 5% 变 0% 了，顺带确认是有意改的还是也带出来的问题。

**精简方向**：字段区只留一个"买入上限 29,663.46"；回撤比例、收盘、高点、判定条件收进 ⓘ 的移入提示（且不要再复读字段区已有的数值）；删掉"近252日高点"独立字段和"当前定投"标签（买入标签已表达）。所有指数按同一规则处理。

确认后我会先出计划再动代码。
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"dedup_plan","selected":["按精简方案改（推荐）"]}]}

<!-- MEMORY_FIELDS
{
  "event_name": "signal_dedup_approved",
  "goal": "Approve signal dedup plan",
  "summary": "On 2026-12-07, after the user reported that the index investment signal display repeated the same data, the assistant identified duplicate values (close price shown twice, 252-day high three times, the buy condition twice) and a wrong value (the explanation block showed buy limit 31,224.69, which is the high itself, instead of the correct 29,663.46), plus an empty 'buy at ≤—' field and a threshold displayed as ≥0% instead of ≥5%. The assistant proposed a simplification plan and the user approved it by selecting the recommended option. The approved plan keeps only one 'buy limit 29,663.46' field, moves the drawdown percentage, close price, 252-day high and buy condition into an ⓘ hover tooltip without repeating field values, removes the standalone '252-day high' field and the 'current DCA' label, and applies the same rules to all indexes. The threshold discrepancy (≥0% versus ≥5%) was flagged but remained unconfirmed in this session.",
  "ranges": "18-19",
  "source_extraction_id": "aa39cc00bd424e13b726a5982ee74642",
  "version": 1,
  "memory_type": "events"
}
-->