# MA 趋势字段
该 fund 仓库使用 `ma_slope_pct` 和 `below_ma` 作为面板、信号评分和回测的移动平均趋势字段。

## 字段含义与计算
- `price_position.py:122` 将这些面板字段描述为移动平均趋势列：`ma_slope_pct` 是 N 日 MA 变化率，`below_ma` 标记收盘价低于 MA。
- `price_position.py:128` 使用 `pd.to_numeric` 将 `ma_slope_pct` 规范化为数值；`price_position.py:131` 通过 `out[close_col].astype(float) < ma` 计算 `below_ma`。
- `live_snapshot.py:150` 使用 `ma_slope_for_simulated_close` 计算 `out["ma_slope_pct"]`；`live_snapshot.py:159` 在 `ma_val` 存在时将 `below_ma` 设为 `live_close < ma_val`，否则保留当前值。
- `drop_to_buy.py:318` 和 `drop_to_buy.py:464` 将 `ma_slope` 赋值给 `ma_slope_pct`；`drop_to_buy.py:405` 为模拟收盘价调用 `ma_slope_for_simulated_close`。

## 数据读取与快照
- `cn_broad_data.py:216-218` 在非空时以 float 读取 `ma_slope_pct`；`cn_broad_data.py:221-222` 在非空时以 bool 读取 `below_ma`；`cn_broad_data.py:252` 将 `ma_slope_pct` 包含在行字段中。
- `cyb_data.py:427-428` 在非空时以 float 读取 `ma_slope_pct`；`cyb_data.py:432-433` 在非空时以 bool 读取 `below_ma`；`cyb_data.py:463` 将 `ma_slope_pct` 包含在行字段中。
- `us_index_data.py:681-683` 在非空时以 float 读取 `ma_slope_pct`。
- `signal_scoring.py:97` 读取 `slope = snapshot.get("ma_slope_pct")`。

## 回测与配置
- `backtest_buy_signals.py` 在第 491、512、702 和 791 行从行数据读取 `ma_slope_pct`。
- `backtest_trade_signals.py` 在第 306 和 332 行读取 `ma_slope_pct`，在第 333 行读取 `below_ma`。
- `config/cn_broad.py:37` 将 `buy_trend_min_ma_slope_pct` 映射到 `BUY_TREND_MIN_MA_SLOPE_PCT`；`config/cn_broad.py:89` 将默认值设为 -0.02。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "codebase",
  "name": "ma_trend_fields",
  "source_extraction_id": "353b790066ed4e28abb37a8386a901e9",
  "version": 1,
  "memory_type": "entities"
}
-->