# Summary
On 2026-12-08, the user decided that if the spread percentile and PE percentile in the intraday warning are T-1 daily values identical to those already shown above the card, those two fields should not be displayed in the warning conclusion.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: **结论**：带数值的盘中预警已在 `trade_inception_present.html` 实机可见，两次修复提交均为本地（`fb32998`、`5e5069e`，未推送），本次相关文件工作区干净。请肉眼确认渲染是否达标。

![验证证据](<C:/Users/Administrator/AppData/Local/Temp/intraday-warning-detail-20261208-140436.png>)

实机显示效果（H30269 卡片底部）：

> 盘中预警（仅供参考） 盘中未达标: 利差分位 7.3%（需≥20%，T-1 日频）；PE 分位 98.5%（需≤90%，T-1 日频）；价格回撤 2.1%（需≥10%，盘中推演）

- 验证：`pytest tests/ -q` 116 passed；`python push.py` exit 0；agent-browser 打开 `http://127.0.0.1:8792/trade_inception_present.html`。
- 待定：截图 `intraday-warning-detail-20261208-140436.png`、`intraday-warning-20261208-135943.png` 暂存 `$env:TEMP`，确认后再清理。
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"confirm_verify","selected":[],"custom":"利差分位和PE分位如果是T-1的，那数值和上面的应该一样，如果是这样，不要显示这两个字段了"}]}

<!-- MEMORY_FIELDS
{
  "event_name": "hide_redundant_fields",
  "goal": "Remove duplicate warning fields",
  "summary": "On 2026-12-08, the user decided that if the spread percentile and PE percentile in the intraday warning are T-1 daily values identical to those already shown above the card, those two fields should not be displayed in the warning conclusion.",
  "ranges": "50-51",
  "source_extraction_id": "de7f3c26394e4f98bc54629d34a2d935",
  "version": 1,
  "memory_type": "events"
}
-->