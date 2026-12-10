# Tencent 时间戳显示修复
基金建议面板的 Tencent 时间戳显示修复将 14 位 A 股 feed 值转换为可读时间，同时保留带连字符的 US 时间戳。

## 解析细节
- 时间戳来源是 Tencent feed 字段 30：在 backtest_html.py:906/:966 中为 parsed.time = fields[30]；hop6 仍看到 time: fields[30] || ''。
- 生成的 HTML 在 product :563 使用正则 (\d{4})...，并在 :564 进行拼接以生成 YYYY-MM-DD HH:MM:SS；product :653 有 setInterval(liveRefresh, 5000)，比旧文档记载晚三行。
- 在 2026-12-07，重新生成的 HTML 中的 web/advice_engine.js parseTencentLine 从 Tencent 行提取 payload，按 '~' 拆分，解析 price、previous price、change percentage 和字段 30 中的 rawTime。
- 2026-12-07 的逻辑将 14 位 A 股 YYYYMMDDHHMMSS 值转换为可读的 YYYY-MM-DD HH:MM:SS，并保留带连字符的 US 时间戳不变。

## 重新生成与验证
- 在 2026-12-07，需要运行 python backtest.py -m trade，因为 push.py 只替换了 daily_block 且未重新内联 JS；完整的 trade 回测作业 bash-98f9f507e3294b99 以 exit 0 完成，并自动刷新了 D:\repository\fund\output\backtest\trade_inception_present.html。
- 重新生成的 HTML 中 NEW_LOGIC_IN_HTML 为 True，git status 显示 M web/advice_engine.js；output/ 下的 HTML 输出被 gitignore。
- 2026-12-07 的浏览器检查显示，在有效的 1256x886 截图中，A 股 930955 的时间为 2026-12-07 14:15:33，随后为 2026-12-07 14:17:48，而 NDX 保持为 2026-12-04 17:15:59；用户确认验证通过。
- 验证截图 C:/Users/Administrator/AppData/Local/Temp/tsfix-930955-20261207-141804.png（1256x886，100250 字节）已展示、自检并随后删除；没有留下临时残留。

## 提交状态
- 2026-12-07 仅 web/advice_engine.js 被提交并推送到 master，提交标识为 0e2e0d4，完整 SHA 为 0e2e0d4f59aca8fa6c7a1c86564c32c8d54a7f3d；本地和远程 SHA 一致。
- 排除了无关的脏文件，包括 .cursor/rules 删除、.plan 删除和 _review.json。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "technical_pattern",
  "name": "timestamp_display_fix",
  "source_extraction_id": "917472e9af4e4a3d9810e5f923349ae1",
  "version": 1,
  "memory_type": "entities"
}
-->