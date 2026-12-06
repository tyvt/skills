# 回测面板核心指标精简
投资推送项目 2026-12-06 将回测 HTML 面板统计行精简为五项核心指标、样本量降级为副标题，并推送 origin/master。

## 需求与取舍
- 用户给出统计串（总样本日 3000日、买入 1005次、XIRR +18.5%、持仓成本折价率 +26.7%、加码边际6/12月 —/—（有效951次）、最大回撤 -25.5%、回撤持续 306日、触发-非触发后续差 +5.2%（有效2874次））问保留哪些，确认按建议改。
- 核心五项：XIRR、持仓成本折价率、最大回撤、回撤持续、触发-非触发后续差；样本量「3000日 / 1005次买入」降级为副标题；删除空值「加码边际」。
- 缺口提醒：按既有评估偏好，核心还应含「深坑资金消耗率 / 资金耗尽风险」，本组数据未提供，若面板缺建议补上。

## 实现与验证
- 改 `backtest_html.py:797-810` 的 `buildStatsText`（JS 模板字符串）为五项；`:434/:463/:477/:940` 新增淡色样本副标题行（0.72rem 灰色）。
- 生成产物 `output/backtest/trade_inception_present.html` 做对应 4 处文本替换保持同步；该文件为 git 未跟踪的生成产物，不入库。
- 单测 13 passed（改前改后一致）、py_compile 与 node --check 通过；agent-browser 实机确认主行 5 项 + 副标题「样本 3000日 · 买入 1005次」。
- 截图 `C:/Users/Administrator/AppData/Local/Temp/backtest-stats-20261206-172650.png` 经用户确认通过，后清理。

## 提交与边界
- 提交 `23eed85` 已推送 origin/master，本地与远端 SHA 一致；ahead=2 中 `582fc8a`、`15fd283` 为此前已有提交，非本次引入。
- 开工快照脏文件 `_review.json`、`docs/backtest_validation.md` 与本次无关，未触碰。
- 与 backtest_nine_metrics（九项指标，2026-12-05）、backtest_panel_cleanup（文案精简，2026-12-04）、fund_advice_conditions（买卖条件）为不同工作项。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "项目",
  "name": "backtest_stats_simplify",
  "source_extraction_id": "5ea29ad4763445c388fad6c523cf0ca6",
  "version": 1,
  "memory_type": "entities"
}
-->