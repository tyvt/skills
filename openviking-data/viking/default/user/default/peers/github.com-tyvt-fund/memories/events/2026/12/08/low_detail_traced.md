# Summary
On 2026-12-08, exploration traced the 30-day-versus-90-day detail mismatch to web/advice_engine.js recomputeCondition, where low-detail text is generated from rc.lookback while the displayed condition name can remain a fixed 30-day label.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ✓
PEG(近5年增速)
1.56（需≤2.2，增速 16.6%）
✓
近30日低点
近90日低 2,183.58（买入需≤2,401.94）
✓
大盘PE分位
47.6（需≤60）
✓
回撤加码
>20%→2倍、>30%→3倍（严格大于）；当前 3倍
近30日和近90日冲突了，到底是什么，回撤加码，当前盘中点位回撤百分之是多少没展示
...
**assistant [peer=github.com-tyvt-fund]**: I see the issue. Let me locate where these criterion strings are generated with targeted searches.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
changed=0
[Notice: scanComplete=false; pageComplete=true; scannedFiles=12; skippedFiles=5; skipReasons={"invalid-encoding":5}; matchedObserved=0.]
Next: Narrow path to a smaller readable subdirectory and start a fresh query. Check skipReasons for exclusions and scan gaps. No stable continuation is available for an incomplete traversal.
[Notice: 0 items displayed; complete=false; TruncatedBy: none; nextOffset=0; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=2; skippedFiles=0; skipReasons={}; matchedObserved=5; matchedTotal=5.]
D:\repository\fund\web\advice_engine.js:86 |       // 这里用 detail 中「买入需≤X」的数值，保证与 Python 口径一致。
D:\repository\fund\web\advice_engine.js:90 |         '（买入需≤' + fmtPrice(ceil) + '）';
D:\repository\fund\web\advice_engine.js:96 |         '（买入需≤' + fmtPrice(ceilH) + '）';
D:\repository\fund\web\advice_engine.js:101 |         '（买入需≤' + fmtPrice(ceilR) + '）';
D:\repository\fund\web\advice_engine.js:115 |     var m = String(detail).match(/买入需≤\\s*([\\d,\\.]+)/);
[Notice: 5 items displayed; complete=true; TruncatedBy: none; nextOffset=5; omitted=0; total=5; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: The scripts directory has encoding issues. Let me look at the file structure and the JS engine details.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=12; skippedFiles=7; skipReasons={"pattern":7}; matchedObserved=5; matchedTotal=5.]
D:\repository\fund\scripts\ablation_b_gate.py
D:\repository\fund\scripts\ablation_cyb_dual.py
D:\repository\fund\scripts\ablation_cyb_monthly_take_profit.py
D:\repository\fund\scripts\ablation_cyb_sell_sensitivity.py
D:\repository\fund\scripts\ablation_price_gate.py
[Notice: 5 items displayed; complete=true; TruncatedBy: none; nextOffset=5; omitted=0; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\web\advice_engine.js (Lines 60-139 of 272) ===
[Notice: revision=0fcad80ebcf0f6b23b710f8639b22236a998a92f552d3555c07d1587ed0f4d2f; bytes=11195.]
60 |         + ' ' + rawTime.slice(8, 10) + ':' + rawTime.slice(10, 12) + ':' + rawTime.slice(12, 14);
61 |     }
62 |     return { price: price, prev: prev, pct: pct, time: time };
63 |   }
64 |
65 |   function recomputeCondition(entry, code, live, baseClose) {
66 |     var rc = entry.recompute;
67 |     if (!rc) return entry;
68 |     var out = Object.assign({}, entry);
69 |     var kind = rc.kind;
70 |     if (kind === 'trend_aux') return out;
71 |     var high = Number(rc.high);
72 |     var low = Number(rc.low);
73 |     var threshold = Number(rc.threshold);
74 |     // null/空串 → Number 得 0 且 isFinite(0)=true，必须显式挡掉，否则阈值被 0 覆盖
75 |     // （回显百分号归一、买入上限被算成高点本身）。
76 |     if (rc.threshold == null || rc.threshold === '' || !isFinite(threshold)) {
77 |       threshold = Number(state.config.US_TREND_STOP_NEAR_HIGH_PCT);
78 |     }
79 |     if (!isFinite(threshold) || threshold <= 0) threshold = 0.05;
80 |     var lookback = Number(rc.lookback) || 252;
81 |
82 |     if (kind === 'low') {
83 |       if (!isFinite(low) || low <= 0) return out;
84 |       var above = live / low - 1;
85 |       // 买入上限口径：近N日低点 × (1 + 动态放宽)。导出端已把上限写入 detail 的解析中，
86 |       // 这里用 detail 中「买入需≤X」的数值，保证与 Python 口径一致。
87 |       var ceil = extractCeil(entry.detail);
88 |       out.passed = ceil != null ? live <= ceil : above <= 0.07;
89 |       out.detail = '近' + lookback + '日低 ' + fmtPrice(low) +
90 |         '（买入需≤' + fmtPrice(ceil) + '）';
91 |     } else if (kind === 'high') {
92 |       if (!isFinite(high) || high <= 0) return out;
93 |       var ceilH = extractCeil(entry.detail);
94 |       out.passed = ceilH != null ? live <= ceilH : (1 - live / high) >= 0.1;
95 |       out.detail = '近' + lookback + '日高 ' + fmtPrice(high) +
96 |         '（买入需≤' + fmtPrice(ceilH) + '）';
97 |     } else if (kind === 'range') {
98 |       var ceilR = extractCeil(entry.detail);
99 |       out.passed = ceilR != null ? live <= ceilR : out.passed;
100 |       out.detail = '区间 ' + fmtPrice(low) + '–' + fmtPrice(high) +
101 |         '（买入需≤' + fmtPrice(ceilR) + '）';
102 |     } else if (kind === 'trend') {
103 |       if (!isFinite(high) || high <= 0) return out;
104 |       var below = 1 - live / high;
105 |       out.passed = below >= threshold;
106 |       // 只回显回撤读数与阈值；收盘价卡片头部已有、高点/买入上限由独立 detail 行展示，
107 |       // 不再在此重复拼接，避免阈值归一错值与买入上限错显。
108 |       out.detail = pctText(below * 100) + '（需≥' + (threshold * 100).toFixed(0) + '%）';
109 |     }
110 |     return out;
111 |   }
112 |
113 |   function extractCeil(detail) {
114 |     if (!detail) return null;
115 |     var m = String(detail).match(/买入需≤\\s*([\\d,\\.]+)/);
116 |     if (!m) return null;
117 |     var v = parseFloat(m[1].replace(/,/g, ''));
118 |     return isFinite(v) ? v : null;
119 |   }
120 |
121 |   function computeCard(code, live) {
122 |     var base = state.basis[code];
123 |     if (!base) return null;
124 |     var baseClose = Number(base.baseClose);
125 |     var pct = live.pct;
126 |     if (pct == null && isFinite(baseClose) && baseClose > 0) pct = live.price / baseClose - 1;
127 |     var mult = changeMultiplier(pct);
128 |     var baseAmount = Number((state.config || {}).BUY_AMOUNT_DEFAULT);
129 |     if (!isFinite(baseAmount)) baseAmount = 50;
130 |     var amount = Math.max(10, Math.round(baseAmount * mult));
131 |
132 |     var conditions = (base.conditions || []).map(function (c) {
133 |       return recomputeCondition(c, code, live.price, baseClose);
134 |     });
135 |     // 信号：以静态信号为基准；美股趋势熔断随实时价可翻转。
136 |     var signal = base.signal;
137 |     var signalClass = base.signalClass;
138 |     if (code === 'NDX' || code === 'SPX') {
139 |       var trend = conditions.find(function (c) { return c.name === '趋势熔断'; });
[Notice: 1 rendered line(s) use reversible escapes; ops_edit_file matches oldText as raw bytes first, then as this displayed form decoded.]
[Notice: 80 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=140; omitted=133; matched=272; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "low_detail_traced",
  "goal": "Locate lookback mismatch",
  "summary": "On 2026-12-08, exploration traced the 30-day-versus-90-day detail mismatch to web/advice_engine.js recomputeCondition, where low-detail text is generated from rc.lookback while the displayed condition name can remain a fixed 30-day label.",
  "ranges": "0,39-90",
  "source_extraction_id": "8630398bb495433f854b52da00cc86df",
  "version": 1,
  "memory_type": "events"
}
-->