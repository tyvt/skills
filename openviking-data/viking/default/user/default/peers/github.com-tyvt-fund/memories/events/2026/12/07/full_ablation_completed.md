# Summary
On 2026-12-07, the full eight-group dividend B-gate dual-indicator ablation completed across H30269, 000922, and 930955; output\ablation\b_gate_ablation.md was generated and presented, covering 2015-01-01 to present with a 20-trading-day forward-return window, and discount rate was deferred because the current backtest did not produce it.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ��������: spread_floor=0, pe_ceil=90
��������: spread_floor=20, pe_ceil=90
��������: spread_floor=30, pe_ceil=90
��������: spread_floor=40, pe_ceil=90
��������: spread_floor=50, pe_ceil=90
��������: spread_floor=20, pe_ceil=100
��������: spread_floor=20, pe_ceil=80
��������: spread_floor=20, pe_ceil=70

���ڶԱȱ��ѱ���: output\ablation\b_gate_ablation.md
[status: completed, exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 全量 8 组跑完。读对比表汇总结论。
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
**assistant [peer=github.com-tyvt-fund]**: 全量消融完成，数据充分，可以下结论了。先更新任务状态。
**user [peer=github.com-tyvt-fund]**: Updated todo list: 0 pending, 0 in progress, 5 completed.
...
**user [peer=github.com-tyvt-fund]**: Presented D:\repository\fund\output\ablation\b_gate_ablation.md
Presented D:\repository\fund\scripts\ablation_b_gate.py

<!-- MEMORY_FIELDS
{
  "event_name": "full_ablation_completed",
  "goal": "Complete eight-group ablation",
  "summary": "On 2026-12-07, the full eight-group dividend B-gate dual-indicator ablation completed across H30269, 000922, and 930955; output\\ablation\\b_gate_ablation.md was generated and presented, covering 2015-01-01 to present with a 20-trading-day forward-return window, and discount rate was deferred because the current backtest did not produce it.",
  "ranges": "15-18,19-37,39",
  "source_extraction_id": "aab16300e1e7453baad4827e73676807",
  "version": 1,
  "memory_type": "events"
}
-->