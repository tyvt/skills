# advice engine.js（实体记录）
web/advice_engine.js 是 fund 回测面板的每日 advice card 所使用的已跟踪 JavaScript 资源。

## 事实
- 它在 fund 仓库中的路径为 `web/advice_engine.js`，并处于跟踪状态。
- 2026-12-07 时它有 262 行，且没有 `</script>` 序列，因此被认为可安全地内联到生成的 HTML 中。
- inline-advice 工作报告称向 `output\backtest\trade_inception_present.html` 插入了 10,003 个 JavaScript 字符。

## 计划变更
- 对于 inline-data 计划，应移除 `loadDb` fetch、initSqlJs 和 `file://` guards。
- 该引擎应读取 `window.__ADVICE_INLINE__` 到 state，并调用 refresh。
- 应保留 `fetchQuote`、`computeCard` 和 `renderCard`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "advice_engine_js",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "advice_engine_js",
  "source_extraction_id": "5f929588a4984ffe9767b741e3aaa2bf",
  "version": 1,
  "memory_type": "entities"
}
-->