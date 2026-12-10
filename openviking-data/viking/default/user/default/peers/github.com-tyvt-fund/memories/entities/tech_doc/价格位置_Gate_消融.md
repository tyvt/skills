# 价格位置 Gate 消融
fund 仓库 2026-12-07 的第二轮 price-position gate 消融已完成并关闭；之后的一条用户消息提出了生产代码变更。

## 目标与口径
- 目标：推进第二轮消融，将 price position（相对 252 日高点的回撤）与当前 B gate 做逻辑 AND。
- 验收：在不修改生产代码的情况下，通过比较 buy count、max drawdown、XIRR 以及 trigger 与 non-trigger 的 20 日 return difference，测试该 gate 是否抑制价格高位时的买入。
- Gate：original B decision AND `pct_below_high >= floor`；回测 2015-01-01 至今；baseline B spread=20/PE=90；trigger-diff window=20 个交易日。
- 由于该 backtest 仅输出 XIRR，因此未产出 annualized return；discount-rate 和 79-day rolling-window 分析属于后续事项，尚未完成。
- chain_id=fund-price-position-ablation，hop=1；用户说 "do not submit"，因此没有 commit 或 push；由于 quick 和 full runs 均 exit 0，cost cap 避免了重跑。

## 结论与数据
- 结论：该 gate 抑制了 high-point buys；buy counts 随 floor 单调下降，signal quality 有所改善，而 return/drawdown 的改善仅在 3%-10% 左右的中等 floor 下稳定；floor 15% 过度过滤并使结果变差，因此未采用极端 floor。
- Buy counts，floor 0 至 15%：H30269 1861→507，000922 2046→583，930955 1763→291。
- Trigger 减 non-trigger 的 20 日 return difference：H30269 −0.46% 在 floor 3%-10% 下转为 +0.08%~+0.77%；930955 0.96%→1.20%~1.80%。
- XIRR：930955 在 floor 10% 下从 8.81%→9.30%；000922 8.10%→8.25%；H30269 在中等 floor 下维持在 10.02% 附近，但在 floor 15% 下降至 9.84%。
- Max drawdown 不稳定：000922 在 floor 10% 下达到 −14.19%，baseline 为 −37.71%，在 floor 15% 下反弹至 −18.08%；H30269 在 baseline −15.04% 的基础上恶化至 −17.64%。

## 实现与陷阱
- 新增 `scripts/ablation_price_gate.py`：worker 在导入 backtest modules 之前 patch `dividend_data.is_buy_signal_row`，以实现 original B AND `pct_below_high >= floor`；floor<=0 时透传 original decision；env vars 为 process-local，production code 未改动。
- 陷阱：在导入 `backtest_trade_signals` 之前 patch，因为它在 top-level from-imports 该函数；否则 patch 会失败。
- 陷阱：在 floor=0 时 return True 以透传 original decision（包括 NaN rows）；否则 930955 会少 19 次 buys；保留 `sys.path.insert(0, repo root)`。
- 完整结果 `output/ablation/price_gate_ablation.md` 有 26 行；floor=0 与 first-round baseline 逐项一致（H30269 1861/−15.04%/10.00%/−0.46%，000922 2046/−37.71%/8.10%/1.08%，930955 1763/−12.80%/8.81%/0.96%），确认 patch 没有副作用。
- 验证通过：py_compile、quick smoke test 和 full backtest（job bash-42d9a8212d4a4513，exit 0）；六个 floor 0/0.03/0.05/0.08/0.10/0.15 均生成了三个指数的结果。

## 交付与关闭
- 已展示交付物：result table 和 `ablation_price_gate.py`。
- Todo 已关闭：0 pending、0 in progress、3 completed；chain 已终止，没有 next hop。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "price_position_ablation",
  "source_extraction_id": "8f5cac3b9b344d9db417ecad95d7c934",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->