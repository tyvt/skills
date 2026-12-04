# 交易面板建议联动与盘中刷新修复
fund-trade-inception-advice-live 链修复了 trade_inception_present.html 的指数下拉建议卡联动与盘中自动刷新，并在 2026-12-02 完成 hop 2 的 P2 倍率对齐；相关改动本地提交为 c923a7a，GitHub 推送尚未成功。

## 背景与根因
- push.py 仅替换 HTML 的 DAILY_ADVICE 区块，旧产物主脚本缺少 liveRefresh / syncAdviceCard 函数，调用 window.syncAdviceCard() 会报错
- 整页重建需调用 save_backtest_html（backtest_html.py:993）或运行 python backtest.py，不能只用 refresh_daily_advice

## 修复内容
- backtest_html.py:927 的 f-string JS 模板写成 `${parsed.price` 被误当变量，触发 NameError: parsed；改为 `${{parsed.price` 转义后整页重建成功
- save_backtest_html 写入完整主脚本，产物含 function liveRefresh 与 setInterval(liveRefresh, 60000)
- 下拉切换指数只显示对应单张建议卡；盘中行情约 60s、侧车建议约 120s 自动刷新
- 2026-12-02 的 P2：backtest_html.py 注入 CHANGE_SENSITIVITY/MIN/MAX + changeMultiplierFromPct()，liveRefresh 与 Python 1 - sens * pct 同公式

## 验证、提交与推送状态
- 早期验证：PYTHONPATH=. pytest tests/test_backtest_html.py -q：7 passed；grep 产物含 liveRefresh 与 setInterval
- 早期浏览器验证：NDX 买入单卡 + 盘中 27523.77；切换 H30269 仅观望单卡 + -0.73% 实时
- 已提交并推送 backtest_html.py、push.py、tests/test_backtest_html.py 到 master，commit 098804d
- 2026-12-02 验证：pytest 7 绿、push.py 成功；399006 卡 ×0.87、44 元（+1.34% 与 Python 一致）
- 2026-12-02 Git：本地提交 c923a7a（feat(html): align liveRefresh multiplier…）；GitHub 推送两次失败（连不上 github.com:443），远程未推送，网络恢复后在本机执行 git push

## 当前状态与可选后续
- §4 P0–P2 均已完成；P2 倍率已与 Python change_multiplier 对齐，不再是简化公式 1 - pct * 10
- 可选后续：侧车建议 file:// 协议下 fetch 可能失败，需同目录 trade_inception_present_advice.json + 静态服务验证/说明脚本；补单测断言 HTML 里 changeMultiplierFromPct；网络恢复后执行 git push
- 2026-12-04 后续：盘中行情刷新间隔由 60s 改为 5s 并加交易时段门控（详见「实时行情5秒刷新与交易时段门控」卡）

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "panel_advice_fix",
  "source_extraction_id": "9eda68dd677742769f4e09bc99c5020c",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->