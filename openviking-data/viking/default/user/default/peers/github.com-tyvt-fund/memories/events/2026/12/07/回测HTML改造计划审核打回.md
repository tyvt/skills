# Summary
2026-12-07，投资推送项目计划 fund/session-c34f6d7d19f8.md 第 1 轮送审被审核模型 workbuddy/hy4flash-free 判为 REJECT（58/100，sha256=e87db892fc7f4fac3ca7154a520912049683171177d8e5790080e80684716273，version=1）。P0 阻断项 1 个：步骤 6 直接删除 output/backtest/advice_history.sqlite 及 vendor 副本，无备份、无确认可再生、无回滚或 git 纳管说明，属不可逆删库。P1 两项：_build_payload 数据源链路未说明（是否依赖旧导出产物或旧 SQLite），window.__ADVICE_INLINE__ 与 advice_engine.js 初始化时序需在 e2e 覆盖。审核建议仅修 P0 即可通过，修完重新送审。
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: {"plan_key":"fund/session-c34f6d7d19f8.md","approved_sha256":"e87db892fc7f4fac3ca7154a520912049683171177d8e5790080e80684716273","approved_version":1,"verdict":"reject"}
## 计划审核结果：❌ REJECT（打回修改）
- 评分：58/100
- 审核模型：workbuddy/hy4flash-free

- P0 阻断项：1 个

### 问题（issues）
1. [P0] 步骤6直接删除 output/backtest/advice_history.sqlite（及vendor副本），无备份、无确认可再生、无回滚/git纳管说明，属删库/历史数据不可逆操作。
2. [P1] 步骤1/5未说明 _build_payload 的数据源：若它依赖 export_advice_sqlite.py 产物或旧SQLite，删除导出调用/库后HTML会拿到空或旧基准。（灰区，待人确认）
3. [P1] 步骤2-4未声明 window.__ADVICE_INLINE__ 与 advice_engine.js 初始化顺序；若JS先执行loadDb，读不到内联数据。需在前门e2e中覆盖初始化时序。（灰区，待人确认）

### 修改建议（suggestions）
1. 将步骤6改为先备份sqlite到TEMP，确认可再生且无引用后再删除。
2. 补充 _build_payload 数据源链路，明确每日重生成不依赖旧导出产物。
3. 在e2e前确认内联script先于JS初始化，并断言state来自内联对象。

> 审核未通过：仅需修 P0 项即可通过，P1/P2 可在实施中处理。修完重新送审。

[Tokens] Prompt: 1573, Completion: 4610

<!-- MEMORY_FIELDS
{
  "event_name": "回测HTML改造计划审核打回",
  "goal": "计划打回",
  "summary": "2026-12-07，投资推送项目计划 fund/session-c34f6d7d19f8.md 第 1 轮送审被审核模型 workbuddy/hy4flash-free 判为 REJECT（58/100，sha256=e87db892fc7f4fac3ca7154a520912049683171177d8e5790080e80684716273，version=1）。P0 阻断项 1 个：步骤 6 直接删除 output/backtest/advice_history.sqlite 及 vendor 副本，无备份、无确认可再生、无回滚或 git 纳管说明，属不可逆删库。P1 两项：_build_payload 数据源链路未说明（是否依赖旧导出产物或旧 SQLite），window.__ADVICE_INLINE__ 与 advice_engine.js 初始化时序需在 e2e 覆盖。审核建议仅修 P0 即可通过，修完重新送审。",
  "ranges": "1-6",
  "source_extraction_id": "bfc3bc66721542248212f9872a006b0d",
  "version": 1,
  "memory_type": "events"
}
-->