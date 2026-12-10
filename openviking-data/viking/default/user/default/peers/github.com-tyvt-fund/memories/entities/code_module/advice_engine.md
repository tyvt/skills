
# 建议引擎
基金仓库中的前端推荐引擎，根据内联基线数据和腾讯实时行情重新计算买入建议。

## 架构
- Python 脚本 `export_advice_sqlite.py` 的 `build_inline_payload()` 输出 `generated_at`、`schema_version`、`basis` 和 `config`。
- `backtest_html.py` 的 `render_daily_advice_block()` 把载荷作为 `window.__ADVICE_INLINE__={data_json}` 注入生成的 HTML。
- `web/advice_engine.js` 的 `loadDb()` 消费 `inline.basis` 和 `inline.config`；二者都是必需的，否则报告内联数据缺失。
- 实现中载荷使用 `basis`；文档里提到的 `byCode` 并不准确，因此以代码为准。

## 数据模型
- `basis` 按指数代码设键；每个条目有 `code`、`name`、`title`、`tencentSymbol`、`signal`、`signalClass`、`reason`、`priceDisplay`、`baseClose`、`conditions` 和 `intraday`。
- 每个条件可能包含 `recompute` 对象，其 `kind` 为 `low`、`high`、`range`、`trend` 或 `trend_aux`，外加回看期和价格/阈值。
- 条件 `detail` 字符串采用 `买入需≤X` 格式，前端从该标记中提取价格上限。

## 重算行为
- 实时价格通过 JSONP 来自 `https://qt.gtimg.cn/q=`；A 股时间戳是 14 位 `YYYYMMDDHHMMSS` 字符串，会规范化为可读形式。
- 买入金额使用按配置最小/最大值钳制的涨跌幅乘数，回退基础金额为 50，最小金额为 10。
- 美股指数 `NDX` 和 `SPX` 在实时价格下通过 `趋势熔断` 条件翻转其信号。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_module",
  "name": "advice_engine",
  "source_extraction_id": "875f99afc18d40fea57e67f73aa27ab8",
  "version": 1,
  "memory_type": "entities"
}
-->