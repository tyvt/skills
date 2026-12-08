# 买卖建议卡片内联数据交接链
本实体记录 fund-frontend-sqlite-advice 交接链在 2026-12-07 从 hop4 到 hop5 的目标、计划 draft、待办与验证门状态，当前处于新计划送审前阶段。

## 目标与决策
- 原始目标（逐字）：停掉这个定时任务，改成纯前端实现，数据的问题可以使用sqlite库，历史数据存入sqlite，计算改为纯前端。
- 最新覆盖口径：python直接写入到HTML，取消掉sqlite数据源；基准数据（≈7.4KB）以 JS 对象内联进 HTML，前端 JS 读内联 + 腾讯实时价重算，保留 fetchQuote 的 JSONP 实时价（file:// 下可用）。
- 计算＝保留前端重算；定时任务＝保留每日拉数据重生成 HTML 任务 schedule-5d62b849...，盘中刷新任务 schedule-bd88c4df... 已删且不重建。
- 完成判定：7 卡双击 HTML 读内联基准 + 实时价前端重算；agent-browser(file://) 截图经用户确认；无活跃盘中刷新、每日任务保留、过程产物清零。
- chain_id=fund-frontend-sqlite-advice，hop=4（当前接续会话为 hop5），maxHops=10；工作区 D:\repository\fund。

## 计划与文件锚点
- 新计划（draft，4 段式，未送审未确认）：D:\plan\fund\session-c34f6d7d19f8.md，送审用 plan_path，勿重写。
- 旧计划 approved_sha256=612d68fc0e74d2e0f111e89f3499f6a7735c5c35b4e5a4f7310eec19daa5489d 作废；作废计划 D:\plan\fund\session-7c39231c-e19a-4cc1-91c9-9139f1d1b453.md。
- 交接文档链：D:\plan\fund\HANDOFF-CHAIN-fund-frontend-sqlite-advice-hop1-20261207-1047.md、hop2-20261207-1106.md、hop3-20261207-1117.md、hop4-20261207-1120.md（本文件，9 节，cost-meter 152k>150k 触发，hop4 未改项目代码）。
- 待改：backtest_html.py:173-189（render_daily_advice_block 内联 window.__ADVICE_INLINE__）、:421（删 sql-wasm）、web/advice_engine.js:5-7/229-256（loadDb 改读内联）、daily_sync_and_regen.py:119-125（删导出调用）、export_advice_sqlite.py:135-171（抽 build_inline_payload）；已有文件一律 edit，backtest_html.py 1247 行须 grep+局部 read 禁整读。
- 待删/产物：serve_advice.bat、web/vendor/sql-wasm.js/.wasm、output/backtest/advice_history.sqlite 及 vendor 副本；产物 output/backtest/trade_inception_present.html。

## 待办与验证门
- 待办：plan_review（用 plan_path）至 pass → ask_user_question 人工确认 → 回填 approved_sha256 原值、status: approved、human_confirmed: true → 开工前基线 py_compile + node --check → 按计划 §三 实施 → 验证门 → 收尾问提交方式。
- 验证门（P0）：py_compile+node --check；python backtest.py --mode trade 重生成 HTML 并断言含内联对象/basis=7/无 sql-wasm；mcp_gateway agent-browser 开 file:// 验证 7 卡+实时价；新截图落 $env:TEMP 带时间戳 → read_image 自检 → 同正文 present+内嵌 → ask_user_question 确认；确认前禁止提交/推送。
- 验证状态：本跳未改项目代码，静态检查基线未建立；旧方案下 py_compile/node --check/backtest.py --mode trade/http eval 均通过，新内联方案未实现未验证；前端验证门未通过（用户驳回静态服务方式，新方案未出图未确认）。
- 硬门/约束：无新截图+用户确认前禁止提交/推送/回写；无禅道链接，确认后仍需问提交方式；无关脏文件 ?? _review.json、?? docs/backtest_validation.md 勿动。
- 数据量实测：advice_history.sqlite=36,864 B；basis 7 行/5,225 B、config 8 行/2,096 B、meta 2 行，≈7.4KB。

## 历史与已知坑
- hop0/1：盘中刷新任务已删不重建；每日重生成任务 active 保留（hop1/2/3 核实）。
- hop0/1/2 SQLite 方案产物在新方案下作废勿复用：export_advice_sqlite.py、web/vendor/sql-wasm.js/.wasm、web/advice_engine.js、backtest_html.py:186-189/421、daily_sync_and_regen.py:115-124、serve_advice.bat。
- 内联取消整套 SQL.js/wasm/SQLite、location.protocol==='file:' 守卫与静态服务依赖；控制台 GBK 中文 UnicodeEncodeError 用 io.TextIOWrapper(sys.stdout.buffer,encoding='utf-8')。
- 坑：agent-browser CLI 会挂起，用 mcp_gateway（open/wait_ms/eval/screenshot）；eval 顶层 return 报错用 IIFE/裸表达式，select 用 values，screenshot 用 fullPage+正斜杠绝对路径；orchestrate op:full 曾编排失败→直跑窄命令。
- 坑：不要全仓 grep trade_inception_present.html:109（巨型内嵌数据回灌 66k token），用 ops_inspect_local_file offset/limit；ops_inspect_local_file 读 C:\Users\Administrator\.dsh\... 被 PATH_RESTRICTED 拒绝勿重试；hop5 接续首读 §5 chain 元信息、回报目标与待办，§4 非空且 hop5<10 链路继续、再触顶交 hop5 不因跳数主动终止。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "技术文档",
  "name": "fund_inline_advice",
  "source_extraction_id": "8481aecf55c14cbeba2db12847bbaf3d",
  "version": 1,
  "memory_type": "entities"
}
-->