# Summary
The user chose multi-arm A/B screening as the approach for tightening ChiNext Index (399006) buy-point rules, with the final option to be decided by backtest data.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: I now have enough grounded facts. Here's my assessment.

## 创业板指买点现状（当前是「三条件硬与」）

`is_buy` 由三条同时满足构成（[cyb_signal.py:237](cyb_signal.py#L237)）：

| 条件 | 当前阈值 | 定义位置 |
|---|---|---|
| PEG(近5年增速) | ≤ **2.2**，增速下限 floor 0.1663 | [config/cyb.py:23](config/cyb.py#L23)、[:20](config/cyb.py#L20) |
| 价格距近低点 | ≤ **6%**，近一年低位再放宽 **+4%**（实际≤10%） | [config/cyb.py:29](config/cyb.py#L29)、[config/price_position.py:11](config/price_position.py#L11) |
| 近低点回看窗口 | **30 日** | [config/cyb.py:30](config/cyb.py#L30) |
| 大盘PE分位闸门 | 000906 ≤ **60%** | [config/cyb.py:25](config/cyb.py#L25) |

## 关键历史（避免重复踩坑）

- **12-05**：A/B 验证低点条件——「仅PEG(移除低点)」1154次但折价率掉 1.41pp、**不合格**；「252日低点」gap 仍为负、**不合格** → 退回基线。结论：低点过滤对**折价率**有保护作用，不能撤。
- **12-06**：回看窗口 90→30 + 新增 gate60，baseline 556→786 次、fwdGap6 −1.12%→+3.39%。**30 日窗口是被验证过的更优档**，不建议回退到 90（那才是真正更严但更差的方向）。
- 闸门 60 否决仅 24 次——因为 762/786 买点本就在大盘分位≤60%，靠收紧闸门削减买入的空间有限。

## 可以收紧的三个旋钮（按对你的体感针对性排序）

1. **PEG 2.2 → 2.0**：最干净的单旋钮，直接砍掉「贵但增速高」的买点，不动已验证有效的低点/闸门结构。
2. **距低点 6% → 4%**（近低点放宽 4%→2%）：让买点更贴近低点，直接抬升折价率。
3. **大盘闸门 60 → 50**：更严的宏观否决，但 12-06 显示边际有限。

按你的既定纪律（**每次只动一个条件、env 覆盖不碰仓库、三标准同时满足才算有效**：fwdGap6 不恶化 + XIRR≥基线−0.5pp + 折价率≥基线−1pp），我建议跑一轮多臂 A/B 让数据裁决。

在动手前先定方向：
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"cyb_tighten_dir","selected":["多臂A/B一次筛（推荐）"]}]}

<!-- MEMORY_FIELDS
{
  "event_name": "cyb_tighten_ab",
  "goal": "Screen buy tightening options",
  "summary": "The user chose multi-arm A/B screening as the approach for tightening ChiNext Index (399006) buy-point rules, with the final option to be decided by backtest data.",
  "ranges": "23-24",
  "source_extraction_id": "74fae36743e54cc98d5c4d008bc80685",
  "version": 1,
  "memory_type": "events"
}
-->