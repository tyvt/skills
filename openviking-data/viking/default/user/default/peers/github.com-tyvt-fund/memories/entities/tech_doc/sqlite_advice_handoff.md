# Fund 前端 SQLite 建议重算交接链
记录 2026-12-07 买卖建议卡片改为纯前端读 SQLite 重算任务的 hop2 交接状态与后续待办。

## Chain State
- chain_id=fund-frontend-sqlite-advice，hop=2，maxHops=10；硬交接因等效成本 1.00M 越过 1.00M 档位（mid），处于步骤边界触发。
- 原始目标：停掉定时任务，改纯前端实现，数据用 sqlite，历史数据存入 sqlite，计算改为纯前端。
- 验收三项：仅当日建议卡片前端重算、历史回测图表仍 Python 生成；保留 Python 同步脚本写 SQLite；运行形态 sql.js + 本地静态服务。
- P1 约束：固定 sql.js 版本与本地 wasm 路径；四组条件字段逐项对齐并导出验证；导出失败保留旧库/降级提示。
- 文档 `D:\plan\fund\HANDOFF-CHAIN-fund-frontend-sqlite-advice-hop2-20261207-1106.md`（hop1 为 ...hop1-20261207-1047.md）。

## Completed
- 停定时任务：schedule_edit 删除 schedule-bd88c4df-7b28-4d55-9ead-748f0a10bcf4（deleted:true），禁止重建。
- 计划审核通过：plan_review pass 86 分，approved_sha256=612d68fc0e74d2e0f111e89f3499f6a7735c5c35b4e5a4f7310eec19daa5489d，用户确认「确认实施」。
- hop0 已建 export_advice_sqlite.py（跑通）、web/vendor/sql-wasm.js/.wasm、web/advice_engine.js；导出 7 指数、SQLite meta/config/basis 齐全。
- backtest_html.py 去内联 DAILY_ADVICE_BY_CODE 改内联 ADVICE_SQLITE_FILE="advice_history.sqlite"、:421 引入 sql-wasm.js/advice_engine.js；daily_sync_and_regen.py:115-124 回测成功后调导出、失败仅 _log 告警；新增 serve_advice.bat（http.server 8000，仅静态服务）。
- advice_engine.js 修卡片不跟随下拉：新增 currentCode()/bindIndexChange()、loadDb() 加 file:// 协议守卫；py_compile 与 node --check 均通过；backtest/export 重生成 rc=0。

## Validation And Files
- 已改：backtest_html.py:186-189/421、daily_sync_and_regen.py:115-124、web/advice_engine.js:205-224/229/254+、serve_advice.bat；产物 output/backtest/advice_history.sqlite、vendor/*、advice_engine.js、trade_inception_present.html。
- http 守卫加入前 sql.js/basis 7、下拉重算、实时价、signal+amount 7/7 一致通过；file:// 守卫显示引导语、cards=0 通过。
- 守卫加入后 http 已 open+wait 但 eval 未执行；旧截图 ...advice-verify-20261207-110220.png 被驳回勿复用；新图未出、用户未确认，前端验证门未通过；无 npm build、未跑 pytest。

## Pitfalls And Next
- agent-browser CLI 会挂起改用 mcp_gateway agent_browser_*；eval 顶层 return 非法用 IIFE；select 用 values 或 eval 设 value+dispatch change。
- 勿全仓 grep trade_inception_present.html 第 109 行巨型内嵌数据（66k token），用 ops_inspect_local_file；orchestrate op:full 曾失败；控制台 GBK 打印中文用 TextIOWrapper(utf-8)。
- Windows TZ 不生效，DTSTART 用 python datetime.now(timezone(timedelta(hours=8)))；ops_inspect_local_file 读 .dsh\ 会 PATH_RESTRICTED。
- 下一步：eval 确认 http→重出截图→自检→present+内嵌→ask_user_question 确认→清理+问提交方式+提交；再次触顶交接 hop=3，勿因跳数主动终止；8000 服务与浏览器 daemon 为后台任务需清理。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "sqlite_advice_handoff",
  "source_extraction_id": "0ed1d83c82eb4924b82923171bbc8542",
  "version": 1,
  "memory_type": "entities"
}
-->