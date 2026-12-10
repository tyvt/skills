# sell trailing.py（实体记录）
sell_trailing.py 是 fund 仓库中的一个 Python 文件，实现带有平均成本跟踪的 trailing-sell 逻辑。

## 平均成本
- 当 units > 0 时计算 `avg_cost = cost_basis / units`，否则为 None（第 246 行）。
- 将 `avg_cost` 用于 `val_cost`（第 253 行），并仅在 `avg_cost > 0` 时用于 `gain = (price - avg_cost) / avg_cost`（第 267 行）。

## 成本基准交接
- 当 units 被耗尽、trailing 已启用且 avg_cost 存在时，在部分卖出时传递 `cost_basis=avg_cost`（第 293-296 行）。
- 当 units > 0 且 avg_cost 存在时，在买入时传递 `cost_basis=avg_cost`（第 304-307 行）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "sell_trailing_py",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "sell_trailing_py",
  "source_extraction_id": "b718d6547ba340e4a87f1e0a5d425824",
  "version": 1,
  "memory_type": "entities"
}
-->