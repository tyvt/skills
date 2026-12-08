# Summary
On 2026-12-07, the assistant concluded from the full ablation that the three indices reacted very differently to the same thresholds, so sharing one threshold set was unreasonable: H30269 had baseline negative alpha with a -0.46% trigger diff, 000922's spread gate had timing value that weakened when tightened from +1.08% to +0.54%, and 930955 was relatively insensitive with trigger differences around 1% and should mainly use daily DCA.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\output\ablation\b_gate_ablation.md (Lines 1-32 of 32) ===
[Notice: revision=072891224e51f4a74a0f313171f96db9c2db658f819efeb31b457997d0f76633; bytes=2272.]
1 | # 红利 B 闸门双指标消融结果
2 |
3 | 回测区间：2015-01-01 ~ present；后续收益差窗口 20 交易日。
4 |
5 | 折价率：现有回测不产出该字段，本次不臆造口径，列为后续项。
6 |
7 | | 指标 | 档位 | 指数 | 买入次数 | 最大回撤 | XIRR | 年化收益 | 触发-非触发20日收益差 |
8 | |---|---|---|---|---|---|---|---|
9 | | spread=0 | spread=0/pe=90 | H30269 | 1988 | -15.13% | 9.88% | — | -0.48% |
10 | | spread=0 | spread=0/pe=90 | 000922 | 2345 | -35.57% | 7.95% | — | 1.30% |
11 | | spread=0 | spread=0/pe=90 | 930955 | 1870 | -12.83% | 8.72% | — | 0.62% |
12 | | 基线 | spread=20/pe=90 | H30269 | 1861 | -15.04% | 10.00% | — | -0.46% |
13 | | 基线 | spread=20/pe=90 | 000922 | 2046 | -37.71% | 8.10% | — | 1.08% |
14 | | 基线 | spread=20/pe=90 | 930955 | 1763 | -12.80% | 8.81% | — | 0.96% |
15 | | spread=30 | spread=30/pe=90 | H30269 | 1757 | -18.03% | 10.09% | — | 0.12% |
16 | | spread=30 | spread=30/pe=90 | 000922 | 1899 | -37.73% | 8.13% | — | 0.97% |
17 | | spread=30 | spread=30/pe=90 | 930955 | 1652 | -13.34% | 8.81% | — | 1.02% |
18 | | spread=40 | spread=40/pe=90 | H30269 | 1615 | -19.69% | 10.22% | — | 0.31% |
19 | | spread=40 | spread=40/pe=90 | 000922 | 1758 | -38.73% | 8.19% | — | 0.82% |
20 | | spread=40 | spread=40/pe=90 | 930955 | 1583 | -13.41% | 8.82% | — | 0.96% |
21 | | spread=50 | spread=50/pe=90 | H30269 | 1410 | -24.67% | 10.34% | — | 0.42% |
22 | | spread=50 | spread=50/pe=90 | 000922 | 1621 | -35.57% | 8.26% | — | 0.54% |
23 | | spread=50 | spread=50/pe=90 | 930955 | 1428 | -13.41% | 8.88% | — | 1.02% |
24 | | pe=100 | spread=20/pe=100 | H30269 | 1938 | -15.04% | 9.99% | — | -0.03% |
25 | | pe=100 | spread=20/pe=100 | 000922 | 2085 | -37.71% | 8.09% | — | 1.05% |
26 | | pe=100 | spread=20/pe=100 | 930955 | 1844 | -12.36% | 8.80% | — | 0.96% |
27 | | pe=80 | spread=20/pe=80 | H30269 | 1772 | -15.02% | 10.02% | — | -0.81% |
28 | | pe=80 | spread=20/pe=80 | 000922 | 1878 | -37.71% | 8.17% | — | 1.05% |
29 | | pe=80 | spread=20/pe=80 | 930955 | 1692 | -13.43% | 8.81% | — | 0.87% |
30 | | pe=70 | spread=20/pe=70 | H30269 | 1660 | -17.15% | 10.23% | — | -0.27% |
31 | | pe=70 | spread=20/pe=70 | 000922 | 1681 | -37.56% | 8.27% | — | 1.07% |
32 | | pe=70 | spread=20/pe=70 | 930955 | 1589 | -13.60% | 8.79% | — | 0.57% |
[Notice: 32 items displayed; complete=true; TruncatedBy: none; nextOffset=33; omitted=0; matched=32; failed=0.]
...
**assistant [peer=github.com-tyvt-fund]**: 消融跑完，全量 8 组、三指数对比表已生成并展示。

**结论：三指数对同一阈值的反应差异很大，确实不该共用一套阈值；但更关键的是——调这两个指标根本压不住"高点买入"，因为 B 闸门里压根没有价格位置条件。**

## 关键数据（回测 2015至今；触发差=买入日后续20日收益 − 非买入日）

| 指数 | 基线(20/90) | spread 收紧到50 | PE 收紧到70 |
|---|---|---|---|
| H30269 | 买1861 / 回撤-15.0% / XIRR10.0% / **触发差−0.46%** | 买1410 / 回撤−24.7% / XIRR10.3% / 触发差+0.42% | 买1660 / 回撤−17.2% / XIRR10.2% / 触发差−0.27% |
| 000922 | 买2046 / 回撤−37.7% / XIRR8.1% / 触发差+1.08% | 买1621 / 回撤−35.6% / XIRR8.3% / 触发差+0.54% | 买1681 / 回撤−37.6% / XIRR8.3% / 触发差+1.07% |
| 930955 | 买1763 / 回撤−12.8% / XIRR8.8% / 触发差+0.96% | 买1428 / 回撤−13.4% / XIRR8.9% / 触发差+1.02% | 买1589 / 回撤−13.6% / XIRR8.8% / 触发差+0.57% |

## 三个发现

1. **H30269 当前信号是负 alpha**：基线触发差 −0.46%，买入日后续20日反而跑输不买的日子。对它收紧利差下限能把触发差转正（spread=50 时 +0.42%），但买入次数砍掉 1/4 且回撤恶化到 −24.7%——两指标都救不了它。
2. **000922 利差闸门有真择时价值，收紧反而削弱**：触发差基线 +1.08%，spread 收紧到50 降到 +0.54%；PE 收紧几乎无感。它不适合一起收紧。
3. **930955 对两个指标都钝感**：触发差稳定 ~1%，怎么调都差不多——印证它最稳、该以日常定投为主，闸门松紧意义不大。

**回答你最初的疑问**：不同指数反应完全不同，共用阈值不合理。但你想解决的"价格高点还在买"——这两个指标都不是价格位置指标，B 闸门 `dividend_data.py:240-252` 里只有利差分位和 PE 分位两条，价格位置被提前 return 跳过。所以无论怎么调这两个阈值都管不住高点买入，需要在闸门里**新增一条价格位置否决**（如年区间位置上限），那是一个新的生产改动，这次消融没纳入。

## 待定项
- 折价率：现有回测不产出，未臆造口径，列为后续项（计划已注明）。
- 79 窗滚动回测：当前仓库无该脚本，未做。
- 新增脚本与产出按你的选择**暂不提交**；要保留或清理请告知。
- 要不要我接着做"加价格位置闸门"的第二轮消融？（能直接回答高点买入能不能被压住）

<!-- MEMORY_FIELDS
{
  "event_name": "shared_threshold_rejected",
  "goal": "Reject shared thresholds",
  "summary": "On 2026-12-07, the assistant concluded from the full ablation that the three indices reacted very differently to the same thresholds, so sharing one threshold set was unreasonable: H30269 had baseline negative alpha with a -0.46% trigger diff, 000922's spread gate had timing value that weakened when tightened from +1.08% to +0.54%, and 930955 was relatively insensitive with trigger differences around 1% and should mainly use daily DCA.",
  "ranges": "19-35,40-49",
  "source_extraction_id": "aab16300e1e7453baad4827e73676807",
  "version": 1,
  "memory_type": "events"
}
-->