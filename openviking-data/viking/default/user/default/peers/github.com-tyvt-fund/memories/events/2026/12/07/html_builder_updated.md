# Summary
On 2026-12-07, `D:\repository\fund\backtest_html.py` was updated successfully; the displayed `build_advice_by_code` imported `tencent_symbol_for_index` and added `tencentSymbol` to each `by_code` entry.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: Baseline 9 passed. Now editing the three source files.
...
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\backtest_html.py (Lines 114-163 of 1198) ===
[Notice: revision=af3255b6c28d76f7760eb1ffdef73f07095b5e27ba5d543650c7973f651c5d28; bytes=47354.]
114 |
115 | def build_advice_by_code(sections) -> dict:
116 |     from realtime_quote import tencent_symbol_for_index
117 |
118 |     by_code = {}
119 |     for s in sections or []:
120 |         code = str(s.get("code") or "").strip()
121 |         if not code:
122 |             continue
123 |         text = str(s.get("text") or "")
124 |         signal = str(s.get("signal_short") or "")
125 |         change_pct, mult, amount = _advice_change_and_amount(s)
126 |         reason = _REASON_SIGNALS.get(signal, "按信号与仓位自行决策")
127 |         pm = _REALTIME_PRICE_RE.search(text)
128 |         price_display = pm.group(1) if pm else "—"
129 |         name = str(s.get("name") or "")
130 |         by_code[code] = {
131 |             "code": code,
132 |             "name": name,
133 |             "title": " ".join(x for x in (code, name) if x),
134 |             "signal": signal,
135 |             "signalClass": _advice_signal_class(signal),
136 |             "changePct": change_pct,
137 |             "mult": mult,
138 |             "amount": amount,
139 |             "reason": reason,
140 |             "priceDisplay": price_display,
141 |             "conditions": _parse_conditions(text),
142 |             "tencentSymbol": tencent_symbol_for_index(code),
143 |         }
144 |     return by_code
145 |
146 |
147 | def write_advice_sidecar(html_path, by_code, generated_at=None) -> Path:
148 |     generated_at = generated_at or datetime.now()
149 |     sidecar = advice_sidecar_path(html_path)
150 |     payload = {
151 |         "generatedAt": generated_at.strftime("%Y-%m-%d %H:%M:%S"),
152 |         "byCode": by_code,
153 |     }
154 |     sidecar.parent.mkdir(parents=True, exist_ok=True)
155 |     sidecar.write_text(
156 |         json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8"
157 |     )
158 |     return sidecar
159 |
160 |
161 | def _advice_change_and_amount(section):
162 |     """从报告文本解析实时涨跌幅，按基准50元×越跌越买倍率算本次买入金额。"""
163 |     from buy_amount_change import change_multiplier
[Notice: 50 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=164; omitted=1035; matched=1198; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "html_builder_updated",
  "goal": "record builder edit",
  "summary": "On 2026-12-07, `D:\\repository\\fund\\backtest_html.py` was updated successfully; the displayed `build_advice_by_code` imported `tencent_symbol_for_index` and added `tencentSymbol` to each `by_code` entry.",
  "ranges": "48,53,59-77",
  "source_extraction_id": "9fc4bc9c4099418fb3cbee9369aedd7b",
  "version": 1,
  "memory_type": "events"
}
-->