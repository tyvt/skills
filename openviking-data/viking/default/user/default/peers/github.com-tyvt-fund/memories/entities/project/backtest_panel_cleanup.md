# 回测面板文案精简修正
投资推送项目在 2026-12-04 对回测面板的冗余文案与错误描述做了精简修正，并本地提交。

## 修改内容
- 用户要求修正冗余与错误，确认范围为标题、头部、金额行三处及生成产物同步。
- `backtest_html.py:156` 标题去掉「（与工具栏指数联动）」开发术语。
- `backtest_html.py:649-653` 头部精简：标题只留主标题、meta 只留 config 行，去掉与图表重复的指数名/区间/统计，保留 `buildStatsText` 供图表使用。
- `backtest_html.py:860-863` 金额行去掉「当日 +X%」「越跌越买」冗余字样，输出「基准 50 元 × 0.91 = 46 元」。
- 生成产物 `output/backtest/trade_inception_present.html` 同步文案，「约 60s 刷新」→「交易时段每 5s 刷新行情」（源码 `:158` 与定时器 `:997` 本就是 5s，产物此前过期）。

## 验证
- `python -m py_compile` 通过；13 项 grep 断言全 PASS（新字符串存在、旧字符串消失、`buildStatsText` 保留）。
- agent-browser 实机打开页面并截图，确认四处展示位均正确，用户确认验证通过。
- 证据截图 `C:/Users/Administrator/AppData/Local/Temp/fund-advice-text-20261204-145135.png`。

## 提交与推送
- 本地提交 `5b85b6c style(backtest): 精简面板头部/建议文案并修正刷新口径描述`，按用户选择仅本地提交、未推送。
- `output/` 被 gitignore，生成产物改动不入库；源码提交在下次回测重生成时生效，本轮已直接同步产物供即时查看。
- 远端 fetch 因网络不可达失败，不影响本地提交。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "backtest_panel_cleanup",
  "source_extraction_id": "3606c1c19e6d4cada51d75921d938d68",
  "version": 1,
  "memory_type": "entities"
}
-->