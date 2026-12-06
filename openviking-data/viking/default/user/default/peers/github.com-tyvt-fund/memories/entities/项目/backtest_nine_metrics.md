# 回测面板九项指标改造
投资推送项目 2026-12-05 将回测 HTML 面板红框改造为九项筛选区间指标。

## 需求与口径
- 用户原要求红框十项：筛选区间、总样本日、买入次数、XIRR、平均持仓成本折价率、加码资金边际收益率、最大回撤、回撤持续时间、触发日和非触发日后续收益差、资金利用率；前四项已有定义，后五项代码库与 git 历史无定义，口径由用户给出。
- 加码基准/期限、后续收益 N、资金利用率呈现方式需具体参数；按显式默认口径处理并经用户条件性确认。
- 与 fund_advice_conditions（买卖条件展示）、backtest_metrics_update（收益指标精简）为 2026-12-05 不同工作项。

## 实现与验证
- `backtest_html.py` 完成九项口径、回撤索引追踪、forward 末端剔除、区间内低位深度散点、textContent 重写；实现/重生成/agent-browser 验证完成且用户确认，py_compile、node --check 通过。
- 指标由 JS `simulateTradeStats` 从 ALL_DATA 现算、无落盘（XIRR:672 / 折价率:704 / fwdGap6m:755 / 最大回撤:823），面板数据在 `market.duckdb`。
- 计划 `3d2d7c9ba16b…` 两轮审核 78/100→82/100 通过，approved、人工确认、sha256 回填；HTML 从内嵌 ALL_DATA payload 直接重生成，未跑全量回测。
- 2026-12-05 agent-browser 切 000852（中证1000）：全量 2898日/买入238次 → 近三年 728日/123点（文案转「123日」）；文案/资金利用率散点随区间变化；截图 `C:/Users/Administrator/AppData/Local/Temp/backtest-redbox-verify-20261205-110704.png`（1256×1263，162KB）已入会话。
- 全量读数：XIRR +3.3%、折价率 +24.3%、加码边际6/12月 +20.9%/+18.1%（有效187次）、最大回撤 -26.6%、回撤持续「未收复（至样本末140日）」、触发-非触发差 +9.8%（有效2772次）；未收复布尔文案与有效样本次数标注生效。

## 交接与提交
- P0 成本交接：等效成本 1.05M 触顶，hop1/10；9 节文档 `D:/plan/fund/HANDOFF-CHAIN-回测HTML红框九项指标-hop1-20261205-110309.md`；下一跳 `session-6358039b…`，11:03:47 投递（new_once，hop1→2），会话按硬指令停止。
- 用户明示“提交并推送”且不再二次询问；仅 `backtest_html.py` 改动（173+/44-，无子模块），upstream `origin/master`，`git commit` 已成功（代码本地提交）。
- `git push origin master` 先遇瞬时网络重置，再确认 github.com:443 真实故障（curl 20s 超时）；gh-proxy.com 镜像可达但推送挂起 10+ 分钟，判定为交互式凭据提示，排查凭据中，推送尚未完成。
- 待办：恢复推送至 origin/master 并核对远端 head；清理 `_regen_html.py` / `_check.js`。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "backtest_nine_metrics",
  "source_extraction_id": "1cc31d72c20e448096b8246311e94638",
  "peer_id": "github.com-tyvt-fund",
  "version": 9,
  "memory_type": "entities"
}
-->