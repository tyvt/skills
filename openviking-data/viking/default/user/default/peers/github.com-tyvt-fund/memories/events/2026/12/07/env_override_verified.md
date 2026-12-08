# Summary
On 2026-12-07, the four-group smoke run of the dividend B-gate dual-indicator ablation verified that environment overrides took effect: H30269 buy counts fell from 1988 to 1410 when spread_floor increased from 0 to 50 and from 1938 to 1660 when pe_ceil decreased from 100 to 70.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\output\ablation\b_gate_ablation.md (Lines 1-20 of 20) ===
[Notice: revision=ebd1db7e625fda7f6c6a1570fb812037522cd35e34466e9879fc93b66072ed29; bytes=1315.]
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
12 | | spread=50 | spread=50/pe=90 | H30269 | 1410 | -24.67% | 10.34% | — | 0.42% |
13 | | spread=50 | spread=50/pe=90 | 000922 | 1621 | -35.57% | 8.26% | — | 0.54% |
14 | | spread=50 | spread=50/pe=90 | 930955 | 1428 | -13.41% | 8.88% | — | 1.02% |
15 | | pe=100 | spread=20/pe=100 | H30269 | 1938 | -15.04% | 9.99% | — | -0.03% |
16 | | pe=100 | spread=20/pe=100 | 000922 | 2085 | -37.71% | 8.09% | — | 1.05% |
17 | | pe=100 | spread=20/pe=100 | 930955 | 1844 | -12.36% | 8.80% | — | 0.96% |
18 | | pe=70 | spread=20/pe=70 | H30269 | 1660 | -17.15% | 10.23% | — | -0.27% |
19 | | pe=70 | spread=20/pe=70 | 000922 | 1681 | -37.56% | 8.27% | — | 1.07% |
20 | | pe=70 | spread=20/pe=70 | 930955 | 1589 | -13.60% | 8.79% | — | 0.57% |
[Notice: 20 items displayed; complete=true; TruncatedBy: none; nextOffset=21; omitted=0; matched=20; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: 冒烟验证通过：env 覆盖确实生效——买入次数随阈值单调变化（H30269 spread 0→50：1988→1410；pe 100→70：1938→1660）。现在跑全量消融（8 组），后台 + 等待。

<!-- MEMORY_FIELDS
{
  "event_name": "env_override_verified",
  "goal": "Verify env override",
  "summary": "On 2026-12-07, the four-group smoke run of the dividend B-gate dual-indicator ablation verified that environment overrides took effect: H30269 buy counts fell from 1988 to 1410 when spread_floor increased from 0 to 50 and from 1938 to 1660 when pe_ceil decreased from 100 to 70.",
  "ranges": "1-12",
  "source_extraction_id": "aab16300e1e7453baad4827e73676807",
  "version": 1,
  "memory_type": "events"
}
-->