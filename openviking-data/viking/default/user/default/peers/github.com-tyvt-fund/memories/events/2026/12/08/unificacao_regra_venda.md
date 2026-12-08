# Summary
Em 2026-12-08, o código backtest_trade_signals.py mostrava a venda trailing unificada para três índices, com ganho não realizado mínimo de 50%, retração mínima de 15% desde o pico e permanência mínima de 90 dias. A lógica antiga de venda por faixa de valuation, spread, MA200, PEG e TTM-PE foi removida, restando apenas essa regra.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\backtest_trade_signals.py (Lines 145-179 of 1412) ===
[Notice: revision=56daab8d75ac26c83bad21f0e428adca52ff74e2ac7651a0e200c25ab3670135; bytes=45078.]
145 |
146 |
147 | # A 方案单一粗移动止盈：三指数统一口径（浮盈≥50% 且自峰值回撤≥15% 且持有≥90日）。
148 | # 旧估值分档 / 利差 / MA200 / PEG / TTM-PE 卖出逻辑已删除，仅保留此一条规则。
149 | _UNIFIED_SELL_TRAILING = {
150 |     "trailing_drawdown_pct": 0.15,
151 |     "min_unrealized_gain_pct": 0.50,
152 |     "min_hold_days": 90,
153 | }
154 |
155 |
156 | def _cn_broad_trailing_cfg(code):
157 |     if not cn_broad_sell_enabled(code):
158 |         return None
159 |     return dict(_UNIFIED_SELL_TRAILING)
160 |
161 |
162 | def _cyb_trailing_cfg():
163 |     if not CYB_SELL_ENABLED:
164 |         return None
165 |     return dict(_UNIFIED_SELL_TRAILING)
166 |
167 |
168 | def _us_trailing_cfg(key):
169 |     if not us_index_sell_enabled(key):
170 |         return None
171 |     if key.lower() == "spx":
172 |         min_gain = 0.0
173 |     return dict(_UNIFIED_SELL_TRAILING)
174 |
175 |
176 | def _cooldown_buy_fn(
177 |     panel,
178 |     buy_fn,
179 |     index_code,
[Notice: 35 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=180; omitted=1233; matched=1412; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "unificacao_regra_venda",
  "goal": "Registrar regra de venda",
  "summary": "Em 2026-12-08, o código backtest_trade_signals.py mostrava a venda trailing unificada para três índices, com ganho não realizado mínimo de 50%, retração mínima de 15% desde o pico e permanência mínima de 90 dias. A lógica antiga de venda por faixa de valuation, spread, MA200, PEG e TTM-PE foi removida, restando apenas essa regra.",
  "ranges": "56-65",
  "source_extraction_id": "05f561256673496582b5f1ec71e02477",
  "version": 1,
  "memory_type": "events"
}
-->