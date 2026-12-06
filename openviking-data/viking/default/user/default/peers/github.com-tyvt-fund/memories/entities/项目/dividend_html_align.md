# 红利B闸门与加码面板对齐
投资推送项目于 2026-12-06 启动红利 B 闸门与加码阶梯的 HTML 面板口径对齐工作，用户要求面板与生产逻辑严格一致。

## 核查结论
- 加码阶梯规则当时未写入 HTML 面板；面板买入条件由 `core.py:64-97` 生成，仍是旧 veto 口径：`利差历史分位 需≥40%`、`PE 分位 需≤74%`。
- 面板仍显示近10年利差分位（`core.py:79-89`），属于用户已放弃的 C 规则；B 闸门（spread<20/PE>90 停投）未进入面板。
- `core.py:148-156` 的 `make_drawdown_from_high_criterion` 显示的是「需回撤≥X% 才可买」门槛，不是 2x/3x 加码阶梯。
- 本次 B 闸门提交 `1e65be2` 只改 7 个文件：`config/dividend.py`、`dividend_data.py`、`valuation_trend_sell.py`、`buy_amount_change.py`、`buy_amount_config.py` + 2 个测试，未触及 `core.py` / `backtest_html.py`。

## 展示链路
- HTML 卡片解析报告中的条件文本，不读取 `DIVIDEND_ADDON_LADDER`；规则要显示必须进入报告/条件生成。
- 面板/报告里的买入金额会随 `drawdown_amount_multiplier` 乘 1x/2x/3x（透传 index_code），但只是金额数字，不是规则说明。

## 实施方案与状态
- 修正方向是让面板与生产闸门/加码读取同一份配置常量，并加回归测试断言展示口径等于生产口径。
- 需改 `core.py` 的条件生成与 `backtest_html.py` 的渲染，移除旧 10 年分位/C 规则展示，并明确列出 H30269/000922 >10%→2x、>20%→3x 与 930955 >8%→2x。
- 计划已审核 PASS（84/100，0 个 P0、3 个 P1，approved_sha256 前缀 4fffd207）；生产代码未动，等待人工确认后实施。
- 因属于 HTML 面板改动，提交需在 agent-browser 验证和用户确认截图后再进行。
- 下一跳待办：人工确认 → 改 `core.py`/`config` 让面板 B 口径对齐 + 加码阶梯 → pytest → agent-browser 验证门 → 提交。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "项目",
  "name": "dividend_html_align",
  "source_extraction_id": "e7497a7ed16141999383c364e6f02ed5",
  "version": 1,
  "memory_type": "entities"
}
-->