# 强制生成HTML开关移除
投资推送项目于 2026-12-06 通过交接链移除 `--no-refresh-panel` 开关，使每次回测成功都无条件刷新 `trade_inception_present.html`，仅本地提交未推送。

## 需求与验收
- 用户目标（逐字）：「`--no-refresh-panel` 这个功能去掉，每次必须生成 HTML，因为我只看 HTML」。
- 验收：删除开关；每次回测成功无条件刷新 `trade_inception_present.html`；仅本地提交不推送。
- 三处代码改动与全部验证沿用上一跳结果，本跳仅完成精确暂存、本地 commit 与清理 TEMP。
- 交接链 chain_id=backtest强制生成HTML，hop=1/maxHops=10；第4节 4 项未完成全部清空后终止，不排下一跳。

## 实现与提交
- backtest.py 精确 2 hunk（1 insertion/6 deletions）：删除 flag 定义与 `if rc == 0:` 条件；README.md 1 处改动。
- 暂存区仅 README.md(1处)+backtest.py(2 hunk)，无 break-even / backtest_html.py / 未跟踪文件混入。
- 别人的 break-even / backtest_html.py / 未跟踪文件全部原留在工作区，未暂存未改动。
- 本地提交 `f657ba3 移除 --no-refresh-panel 开关，每次回测成功强制刷新 HTML 面板`，中文 message 正常，未推送。
- TEMP 的 select_bt_hunks.py / bt-selected.patch / bt-select.log 已删并复核；无遗留后台 job。

## 验证与坑点
- 沿用上跳验证（未重跑）：py_compile、`--help` 去 flag、完整回测强制刷新 HTML（时间戳 Dec 6 09:45）、指标 762/+13.8% 不变，均通过。
- `select_bt_hunks.py` 重跑（编码已修 utf-8）：total hunks=3 selected=2，patch 内无 break-even（grep -c=0 致 exit 1 属预期）。
- 坑点：Windows 下 Python 写 patch 默认把 `\n` 转 `\r\n`（25 行全带 `\r`）致 `git apply` 失败，转 LF 后成功，未改任何源码。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "project",
  "name": "force_html_refresh",
  "source_extraction_id": "3481e5c1d2524ef4a77d8182ecbb706a",
  "version": 1,
  "memory_type": "entities"
}
-->