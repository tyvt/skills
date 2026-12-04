# Summary
中证红利 (000922) was added to trade_inception_present.html on 2026-12-02 by rerunning python backtest.py --mode trade --start 2015-01-01; no generation-logic change was needed because the dropdown and chart source from INDICES via collect_trade_chart_tables and advice cards source from push.refresh_panel. The regenerated HTML at D:/repository/fund/output/backtest/trade_inception_present.html (generated 2026-12-02 10:06:48) contains 000922 in the footer meta, dropdown option, DAILY_ADVICE_BY_CODE advice card (point 5,452.75, sh000922), ALL_DATA series, and backtest table (XIRR +9.0%). Config changes remain in commit 3ee6510; the HTML is a generated artifact and is generally not committed.
# 2026-12-02 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: trade_inception_present.html里面也要加上
**assistant [peer=github.com-tyvt-fund]**: 在 `trade_inception_present` 相关文件中窄搜索指数下拉/列表的注册位置。
**assistant [peer=github.com-tyvt-fund]**: 查找生成 `trade_inception_present.html` 的 Python 入口（窄 grep）。
**assistant [peer=github.com-tyvt-fund]**: 窄 grep：面板数据与建议卡片的指数来源。
**assistant [peer=github.com-tyvt-fund]**: 先验证 000922 能否进入图表面板数据，再决定是否重跑回测生成 HTML。
**assistant [peer=github.com-tyvt-fund]**: 窄读回测默认日期参数，随后用短窗重生成面板 HTML。
**assistant [peer=github.com-tyvt-fund]**: 后台重跑 trade 回测以重写 `trade_inception_present.html`（含 000922）。
**assistant [peer=github.com-tyvt-fund]**: **`trade_inception_present.html` 已包含 000922**（无需再改生成逻辑：下拉/图表走 `INDICES` → `collect_trade_chart_tables`，建议卡片走 `push.refresh_panel`）。

本会话已重跑 `python backtest.py --mode trade --start 2015-01-01`，面板已刷新，证据如下：

| 位置 | 内容 |
|------|------|
| 页脚 meta | `000922 **50**` |
| 下拉 | `<option value="000922">中证红利 (000922)</option>` |
| `DAILY_ADVICE_BY_CODE` | 000922 建议卡，点位 `5,452.75`，`sh000922` |
| `ALL_DATA` | 含 000922 历史序列 |
| 回测表 | 中证红利 000922 **XIRR +9.0%** |

文件路径：`D:/repository/fund/output/backtest/trade_inception_present.html`（生成时间 **2026-12-02 10:06:48**）。

配置改动仍在提交 **`3ee6510`**；HTML 为生成物，一般不入库。需要的话我可以帮你在浏览器里打开该面板核对下拉与联动，或顺带 **git push**。

<!-- MEMORY_FIELDS
{
  "event_name": "dividend_index_added",
  "goal": "Add dividend index to panel",
  "summary": "中证红利 (000922) was added to trade_inception_present.html on 2026-12-02 by rerunning python backtest.py --mode trade --start 2015-01-01; no generation-logic change was needed because the dropdown and chart source from INDICES via collect_trade_chart_tables and advice cards source from push.refresh_panel. The regenerated HTML at D:/repository/fund/output/backtest/trade_inception_present.html (generated 2026-12-02 10:06:48) contains 000922 in the footer meta, dropdown option, DAILY_ADVICE_BY_CODE advice card (point 5,452.75, sh000922), ALL_DATA series, and backtest table (XIRR +9.0%). Config changes remain in commit 3ee6510; the HTML is a generated artifact and is generally not committed.",
  "ranges": "0-41",
  "source_extraction_id": "cd843256bfca49d983b52763c04bd35b",
  "version": 1,
  "memory_type": "events"
}
-->