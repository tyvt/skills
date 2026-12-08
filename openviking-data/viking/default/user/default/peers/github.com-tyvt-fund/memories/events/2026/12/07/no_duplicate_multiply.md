# Summary
On 2026-12-07 the assistant ruled out duplicate-multiply risk after confirming that front-end data.amount in backtest_html.py is computed by changeMultiplierFromPct from BUY_AMOUNT_BASE but is not rendered by renderAdviceCard (which uses only conditions), so step 5 was narrowed to config-only delivery with no change to JS amount logic.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...962 |         sellPoints: chartData.sellPoints,
963 |       }});
964 |
965 |     }}
966 |
967 |     const BUY_AMOUNT_BASE = {BUY_AMOUNT_DEFAULT:g};
968 |     const CHANGE_SENSITIVITY = {BUY_AMOUNT_CHANGE_SENSITIVITY:g};
969 |     const CHANGE_MIN_MULT = {BUY_AMOUNT_CHANGE_MIN_MULT:g};
970 |     const CHANGE_MAX_MULT = {BUY_AMOUNT_CHANGE_MAX_MULT:g};
971 |     function changeMultiplierFromPct(pct) {{
972 |       if (pct == null || Number.isNaN(pct)) return 1;
973 |       const raw = 1 - CHANGE_SENSITIVITY * pct;
974 |       return Math.max(CHANGE_MIN_MULT, Math.min(CHANGE_MAX_MULT, raw));
975 |     }}
976 |     const adviceHost = document....
...
**user [peer=github.com-tyvt-fund]**: ...= null) {{
1097 |             const mult = changeMultiplierFromPct(parsed.pct);
1098 |             data.mult = Math.round(mult * 100) / 100;
1099 |             data.amount = Math.round(BUY_AMOUNT_BASE * data.mult);
1100 |           }}
1101 |           const pctStr = parsed.pct != null ? (parsed.pct * 100).toFixed(2) + '%' : '—';
1102 |           adviceLive.textContent = `盘中 ${{parsed.price.toLocaleString('zh-CN', {{maximumFractionDigits: 2}})}}（${{pctStr}}）` + (parsed.time ? ` · ${{parsed.time}}` : '');
1103 |           renderAdviceCard(data);
1104 |         }} finally {{ finish(); }}
1105 |       }};
1106 |       s.onerror = () => {{ adviceLive.textContent = '行情请求失败'; finish(); }};
1107 |       document.body.appendChild(s);
1108 |     }}
1109 |
[Notice: 60 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1110; omitted=89; matched=1198; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: 前端 JS 的 `data.amount` 未被卡片渲染（renderAdviceCard 只用 conditions），不涉及重复乘风险——步骤5 收敛为仅下发配置、JS 金额逻辑不动。先起基线测试，同时读取待改文件的 import 段。

<!-- MEMORY_FIELDS
{
  "event_name": "no_duplicate_multiply",
  "goal": "Record risk ruling",
  "summary": "On 2026-12-07 the assistant ruled out duplicate-multiply risk after confirming that front-end data.amount in backtest_html.py is computed by changeMultiplierFromPct from BUY_AMOUNT_BASE but is not rendered by renderAdviceCard (which uses only conditions), so step 5 was narrowed to config-only delivery with no change to JS amount logic.",
  "ranges": "41-45,69-76",
  "source_extraction_id": "be07b1dcd55241a08d5c14b0e07d2410",
  "version": 1,
  "memory_type": "events"
}
-->