# Summary
On 2026-12-08, the dividend B-gate intraday warning and daily-close judgment isolation changes were committed locally as 330a658 (feat(dividend): 红利B闸门盘中预警与日频判定隔离) across four files; 115 tests passed (105 baseline plus 10 new), and the commit was not pushed.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
330a658 feat(dividend): 红利B闸门盘中预警与日频判定隔离

[exit code: 0]
**user [peer=github.com-tyvt-fund]**: Updated todo list: 0 pending, 0 in progress, 9 completed.
**assistant [peer=github.com-tyvt-fund]**: 已按计划实施并**仅本地提交**（`330a658`，未推送）。115 项测试全部通过（105 项基线 + 10 项新增）。

**关键发现**：问题比预估更严重。`live_snapshot.apply_live_quote` 不仅覆盖 `pct_below_high`，还覆盖 `close`，而 `core.py` 的 `_div_buy_eval_fn` 会直接拿它调用 `is_buy_signal_row`。也就是说，**盘中回撤达标时系统会当场给出「可买」结论**，这与回测的收盘口径不一致。实机验证：

```
日频 pct_below_high = 4.81%（不达标）  盘中推演 = 13.21%（达标）
is_buy(日频隔离)     = False   ← 现在
is_buy(若盘中泄漏)   = True    ← 改之前
```

改动：
- [live_snapshot.py](live_snapshot.py)：实时值改写 `live_close` / `*_live` 键，`close` 与 `pct_below_high` 全程保留日频原值；`row_price_position_fields` 改为 `setdefault`，防止行内 `close` 回灌。
- [core.py](core.py)：B 模式判定剔除 `_live` 键；新增 `build_intraday_warning` / `format_intraday_warning`，预警段利差/PE 标注「T-1 日频」、回撤标注「盘中推演」，并在 signal block 后渲染。
- [config/signal.py](config/signal.py)：`INTRADAY_WARNING_ENABLED` 语义写死为**只控制预警段**，关闭不会恢复「盘中即买」。
- [tests/test_intraday_warning.py](tests/test_intraday_warning.py)：10 项覆盖隔离、NaN、开关、非 B 模式、渲染。

实机输出：
```
盘中预警（仅供参考）
✓ 利差分位: 40.0%（需≥20%，T-1 日频）
✓ PE 分位: 50.0%（需≤90%，T-1 日频）
✓ 价格回撤: 13.2%（需≥10%，盘中推演）
- 结论：盘中三项同时满足，仍需收盘确认后执行
- 提示：盘中满足、收盘可能回落，判定以日频收盘口径为准
```

两点要说明：① 工作区有大量**非本次改动**的脏文件（`README.md`、`config/cyb.py`、`v!`、`x` 等），我只按路径 add 了自己的 4 个文件，未清理也未纳入提交；② 预警段的 `y` 值在控制台打印需 `PYTHONIOENCODING=utf-8`，这是仓库既有 `MARK_PASS` 约定，非本次引入。

<!-- MEMORY_FIELDS
{
  "event_name": "intraday_warning_committed",
  "goal": "Commit dividend intraday warning isolation",
  "summary": "On 2026-12-08, the dividend B-gate intraday warning and daily-close judgment isolation changes were committed locally as 330a658 (feat(dividend): 红利B闸门盘中预警与日频判定隔离) across four files; 115 tests passed (105 baseline plus 10 new), and the commit was not pushed.",
  "ranges": "48-60",
  "source_extraction_id": "02e38991bff94ccda058a04d4b3b3d4e",
  "version": 1,
  "memory_type": "events"
}
-->