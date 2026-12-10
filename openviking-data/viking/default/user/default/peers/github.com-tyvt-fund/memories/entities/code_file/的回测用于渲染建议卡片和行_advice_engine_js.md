# advice engine.js（实体记录）
advice_engine.js 是 `D:\repository\fund\web\advice_engine.js` 中的前端建议引擎，由生成的回测 HTML 用于渲染建议卡片和 tooltip 行。

## Tooltip 约束
- `recomputeCondition` 在 L48 依赖 `export_advice_sqlite.py::_recompute_meta`，后者使用固定基线日期；前端无法根据历史价格重算历史日指标，因此 Python 必须预生成 `ADVICE_BY_DATE`。
- 没有 `recompute` 的 PEG 和 percentile 项目按原样回显 detail。
- 不要在 AdviceEngine 之外调用数据源；`DAILY_ADVICE_BY_CODE` 为 undefined 是既定事实。

## 相关导出
- `export_advice_sqlite.py` 在 L103 有 `_recompute_meta`，在 L167 设置 `entry["recompute"]`，并在 L185 定义 `build_inline_payload`。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "advice_engine_js",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "advice_engine_js",
  "source_extraction_id": "d617b639fad84382a516af21d0e9c9c4",
  "version": 1,
  "memory_type": "entities"
}
-->