# Summary
On 2026-12-07, the advice card live-line timestamp display was fixed so Tencent 14-digit strings are converted to YYYY-MM-DD HH:MM:SS. The root cause was advice-live-line being driven by parseTencentLine at web/advice_engine.js:46, which returned f[30] unchanged; the formatted same-named function in the third script block was a separate code path. At web/advice_engine.js:54, formatting was added only when the value matched ^\d{14}$, while dashed US-stock timestamps were preserved. python backtest.py -m trade was rerun to inline the JavaScript into the HTML artifact.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: Updated todo list: 0 pending, 0 in progress, 7 completed.
**assistant [peer=github.com-tyvt-fund]**: 已完成并推送。

**结论**：修复了建议卡实时行的时间戳显示，14 位串已转为可读的年月日时分秒。

- **根因**：`advice-live-line` 由 `web/advice_engine.js:46` 的 `parseTencentLine` 驱动，原样返回 `f[30]`；带格式化的同名函数在第三个 script 块，属另一条线。
- **改动**：`web/advice_engine.js:54` 增加格式化——严格匹配 `^\d{14}$` 才转 `YYYY-MM-DD HH:MM:SS`，其余（美股带横杠）原样保留。已重跑 `python backtest.py -m trade` 使 JS 内联进 HTML 产物。...

<!-- MEMORY_FIELDS
{
  "event_name": "advice_timestamp_fix",
  "goal": "Format live advice timestamps",
  "summary": "On 2026-12-07, the advice card live-line timestamp display was fixed so Tencent 14-digit strings are converted to YYYY-MM-DD HH:MM:SS. The root cause was advice-live-line being driven by parseTencentLine at web/advice_engine.js:46, which returned f[30] unchanged; the formatted same-named function in the third script block was a separate code path. At web/advice_engine.js:54, formatting was added only when the value matched ^\\d{14}$, while dashed US-stock timestamps were preserved. python backtest.py -m trade was rerun to inline the JavaScript into the HTML artifact.",
  "ranges": "0-3",
  "source_extraction_id": "a39f0a7d176d48d4918f2782c8bc02d4",
  "version": 1,
  "memory_type": "events"
}
-->