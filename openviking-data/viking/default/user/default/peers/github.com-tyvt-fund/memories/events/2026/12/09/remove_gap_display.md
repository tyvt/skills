# Summary
On 2026-12-09 the user requested removing the triggered-vs-non-triggered subsequent gap and valid-count display text and corresponding panel logic because they considered it low-value; no code change had been made before the conversation ended.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: 触发-非触发后续差是什么含义？有效X次是什么含义？
**assistant [peer=github.com-tyvt-fund]**: ## 触发-非触发后续差

衡量**买入信号有没有预测力**的指标，不是收益率本身。

- 算法（[L999-1007](output/backtest/trade_inception_present.html#L999-L1007)）：对每个交易日算「未来 6 个月（126 个交易日）收益」；信号日（`vBuy[k]=true`）归触发组，其余归非触发组，取两组均值之差，单位为百分点。
- 解读：
  - **正值** → 信号买在了后续相对更强的日子（信号有效）
  - **负值** → 买在了后续相对更弱的日子（信号无效甚至反向）
  - **接近 0** → 信号对后续收益没有区分度
- 一句话：回答「按信号买入，相比随便挑一天买，后续半年平均多赚/少赚多少」。

## 有效 X 次

这个差值背后**参与统计的有效样本天数**（[L1006](output/backtest/trade_inception_present.html#L1006)：`fwdValidCount = trigCnt + nonCnt`）。

- 「有效」= 该日之后还剩 ≥126 个交易日，能凑齐完整 6 个月前瞻收益；样本末端不足的剔除（[L968](output/backtest/trade_inception_present.html#L968)）。
- 它是**样本量标记**，不是买入次数。如「有效99次」= 99 个交易日贡献了有效前瞻收益 = 触发组天数 + 非触发组天数。
- 注意它只保证"有样本"，不保证"两组都非空"——所以才会出现上一轮的「有效99次但没有值」：99 天全落在同一组，差值无法计算（[L1007](output/backtest/trade_inception_present.html#L1007) 的 `if (trigCnt && nonCnt)`）。

> 口径提醒：页面这版是 **6 个月/126 交易日**；`scripts/ablation_b_gate.py:32`、`ablation_cyb_dual.py:253` 那套同名指标用的是 **20 个交易日**，两者数值不能直接比。
...
**user [peer=github.com-tyvt-fund]**: 这些文字和对应面板里面的逻辑移除吧，我看着意义不大

<!-- MEMORY_FIELDS
{
  "event_name": "remove_gap_display",
  "goal": "Remove panel metric",
  "summary": "On 2026-12-09 the user requested removing the triggered-vs-non-triggered subsequent gap and valid-count display text and corresponding panel logic because they considered it low-value; no code change had been made before the conversation ended.",
  "ranges": "94-101,122",
  "source_extraction_id": "9f7bf796844b4f789436389966778a4b",
  "version": 1,
  "memory_type": "events"
}
-->