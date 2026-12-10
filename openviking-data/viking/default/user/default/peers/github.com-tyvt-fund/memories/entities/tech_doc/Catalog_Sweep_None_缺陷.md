# Catalog Sweep None 缺陷
`build_signal_param_catalog()` 在 `signal_param_catalog.py:151` 已有一个预先存在的问题：由于 H30269 的 `buy_max_above_low_pct=None`，会执行到 `_sweep(None)`。

## 原因
- `buy_max_above_low_pct=None` 这个值已经存在于 HEAD，并由较早的 A/B3 变更引入。
- 该失败发生在到达新增的 930955 catalog block 之前；该 block 参照 000922，并且恰好添加了五个参数。

## 范围
- `build_signal_param_catalog()` 只在 `signal_param_catalog.py` 的 CLI helpers 中被自引用。
- Backtest 没有调用 `build_signal_param_catalog()`，因此这个 bug 不影响 930955 backtest task。

## 状态
- 2026-12-05，该问题在变更后验证期间被发现；由于超出任务范围，未作改动。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "catalog_sweep_none",
  "source_extraction_id": "a5c9590d7d7d4d0dbf4c8b96d6c5ce8e",
  "version": 1,
  "memory_type": "entities"
}
-->