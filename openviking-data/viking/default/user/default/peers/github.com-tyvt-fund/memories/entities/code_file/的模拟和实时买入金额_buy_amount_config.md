# buy amount config.py（实体记录）
buy_amount_config.py 使用基础金额、年度预算和日涨跌缩放来解析 fund repository 的模拟和实时买入金额。

## 配置和导入
- `ALL_BUY_INDEX_CODES` 为 ("H30269", "000922", "930955", "000688", "399006", "NDX", "SPX")。
- 该模块从 `buy_amount_change` 导入 `format_change_amount_line`、`make_change_amount_fn`、`resolve_change_scaled_amount` 和 `row_daily_change_pct`。
- 当存在时，`_change_scale_enabled(amounts)` 会采用 `amounts["change_scale"]`；否则使用 `config.BUY_AMOUNT_CHANGE_SCALE_ENABLED`。

## 模拟
- 当 `base_amt <= 0` 时，`resolve_simulate_amount` 返回 0。
- 当启用年度预算时，如果可用，它会使用 `amounts["reference_by_code"][code]` 作为 `reference_base`，并委托给 `make_annual_amount_fn`。
- 当禁用日涨跌缩放时，它返回 `base_amt`；否则它会以 `date_col`、`close_col="close"` 和 `index_code=code` 委托给 `make_change_amount_fn`。

## 实时展示
- 当 `BUY_AMOUNT_CHANGE_SCALE_ENABLED` 为 true 时，`format_live_buy_amount_line` 使用 `format_change_amount_line`。
- 否则，它会将当前收盘价、前一收盘价和 `live_price_delta_pct` 格式化到实时金额行中。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "buy_amount_config",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "code_file",
  "name": "buy_amount_config",
  "source_extraction_id": "43644dd0c2174e5d8fcd1be7b0c457dc",
  "version": 1,
  "memory_type": "entities"
}
-->