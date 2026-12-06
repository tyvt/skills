# 回测强制生成HTML
投资推送项目于 2026-12-06 移除 `--no-refresh-panel`，改为每次运行都强制生成并刷新 HTML 建议面板。

## 需求与范围
- 用户表示只看 HTML，要求删除 `--no-refresh-panel` 开关，每次必须生成 HTML。
- 引用面很小：`backtest.py:41-45` 的 argparse 定义、`backtest.py:54` 的条件判断、`README.md:188` 文档；无测试引用。
- 代码改动经 plan_review PASS（无 P0 阻断），用户确认「实施 + 仅提交本地」，approved SHA 回填计划文件后实施。

## 实现与验证
- 已删除 flag、将刷新条件改为 `if rc == 0:` 强制刷新，并同步 README。
- py_compile 通过；`--help` 已无该 flag。
- 无参数完整回测通过：日志出现「已自动刷新当日建议面板」，HTML 时间戳更新为 09:45，创业板指仍为 762 / +13.8%。
- 验证后清理日志；子进程输出曾因 GBK 解码出编码问题，改用 UTF-8 解码处理。

## 提交状态与交接
- 工作区混有别的任务未完成改动：`backtest_html.py` 面板条件展示改造 +129 行、`backtest.py` break-even mode 及未跟踪 `backtest_break_even.py`；禁止裸 `git add`。
- 代码改动和验证全部完成，唯一未完成是精确暂存本次两处 hunk 并仅本地提交。
- P0 成本触顶后完成 9 节交接并停手；交接文档 `D:/plan/fund/HANDOFF-CHAIN-backtest强制生成HTML-hop1-20261206-0940.md`（含 chain 元信息）。
- 下一跳 `schedule-950a9099-5e07-4657-806c-7aad679d3d4b`，本地 2026-12-06 09:46:58 触发，new_once 新会话接续；待办清空后链路自然终止，若再触顶按 skill 交接 hop=2。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "项目",
  "name": "backtest_force_html",
  "source_extraction_id": "5848dd8f2d4b4bcf8f80ee25a6af1cdf",
  "version": 1,
  "memory_type": "entities"
}
-->