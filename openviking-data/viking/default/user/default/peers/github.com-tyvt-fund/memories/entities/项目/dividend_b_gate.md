# 分红定投 B 策略闸门落地
投资推送项目 2026-12-06 完成 B 短分位闸门生产落地与本地提交，三指数逐行对拍通过，链路终止。

## 目标与范围
- chain_id=fund-dividend-b-gate，hop=2/maxHops=10；用户确认「确认实施 + 仅提交（本地 commit，不推送）」。
- B 闸门：spread 分位 <20% 或 PE 分位 >90% 停投，否则每日定投；NaN 不触发。
- 回撤加码限三指数白名单 H30269/000922 >10%→2x、>20%→3x，930955 >8%→2x（浅加码保留）。
- 坚决放弃 C 策略、不再跑 10 年低分位口径；「货基蓄水+触发日申购」属实盘资金管理、本仓无交易执行模块，范围外不改。
- AGENTS.md P0（2026-11-23）规定链路不设 maxHops，与文档 maxHops=10 冲突；按指示以文档为准，hop=2 未触顶不影响推进。

## 实现改动
- config/dividend.py 新增 B 常量（DIVIDEND_B_STOP_SPREAD_PCT_FLOOR=20 / PE_PCT_CEIL=90，独立 env 名）、get_dividend_buy_gate_mode（默认 B、env 可切 veto）、DIVIDEND_ADDON_LADDER。
- dividend_data.py:236 在 is_buy_signal 加 B 闸门分支、限三指数白名单，其余走旧 veto。
- valuation_trend_sell.py:24 drawdown_amount_multiplier 加 index_code 参数，三指数走阶梯（严格 >、0-1 小数），缺省/非三指数保持 legacy。
- buy_amount_change.py:63,80,122 与 buy_amount_config.py:65,70,76,120,124,132 透传 index_code，展示与实盘同口径。
- 新增 tests/test_dividend_b_gate.py，补 tests/test_valuation_trend_sell.py 阶梯/legacy 断言。

## 验证
- 本仓为纯 Python 项目（无 package.json/pyproject.toml），无 npm build；全量 pytest 基线为预存 5 个收集错误（缺 data.parquet_loader、nbformat）。
- 定向单测 16 passed；排除 5 个预存收集错误文件后全量 55 passed，改后同基线无新增失败。
- 三指数近3年逐行对拍生产闸门 vs B 规则：不一致=0；买入占比 23.8%/34.7%/33.5%，与回测预期一致。
- review P1 三点落实：白名单限三指数、阶梯单位统一 0-1 小数、对拍覆盖三指数。

## 提交与收尾
- 本地提交 1e65be2（7 文件 +155/−13），仅提交未推送；如需推送待用户告知。
- 两个无关未跟踪文件 _review.json、docs/backtest_validation.md 按要求未改动，工作区干净、无残留过程产物。
- 第 4 节待办清空、完成判定达成，链路终止不排下一跳。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "项目",
  "name": "dividend_b_gate",
  "source_extraction_id": "2a4556565621460c8fce12d1fce665bf",
  "version": 1,
  "memory_type": "entities"
}
-->