# Summary
Em 2026-12-08, o usuário decidiu, após análise de sensibilidade, remover a lógica de investimento dobrado ou agravo por retração dos índices de dividendos H30269/000922/930955. O plano aprovado prevê remoção integral da multiplicação do valor de compra, da linha "agravo por retração" em painel e relatório, do drawdownMult no frontend e do agravo independente em backtest_break_even.py, preservando o agravo dos índices de inovação dual 399006/000688 e o legacy 25%/35%. O plano correspondente estava aprovado, com human_confirmed=true, risk=low e review_override=false.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\plan\fund\c73da9c5b898.md (Lines 1-30 of 50) ===
[Notice: revision=109dac236a0a56aeac2568a4fdf06cd3268c7602047611f6517ea4c76e20e842; bytes=5309.]
1 | ---
2 | status: approved
3 | human_confirmed: true
4 | risk: low
5 | review_override: false
6 | approval_sha256: c9b5fcf70d660cd822a818b9af37bb285cadd9f1688bad33fa054112cace412c
7 | approval_version: 1
8 | session: c73da9c5b898
9 | title: 移除红利类指数回撤加码逻辑（全链路）
10 | ---
11 |
12 | # 移除红利类指数回撤加码逻辑（全链路）
13 |
14 | ## 一、前因后果
15 | - 用户要求「移除红利类指数的倍投或者回撤加码逻辑」。红利三指数（H30269/000922/930955）当前买入金额会乘 252 日回撤加码倍数（2×/3×），用户经敏感性分析后决定直接移除。
16 | - 本次范围（用户 ask_user_question 确认）：全链路删除——买入金额倍数 + 报告/面板「回撤加码」展示行 + 前端 drawdownMult + backtest_break_even.py 独立加码；双创（399006/000688）加码保留，legacy 25%/35% 保留。
17 |
18 | ## 二、已核验事实
19 | > 每条带 文件:行号 证据。
20 | - E1 `config/dividend.py:196-200` `DIVIDEND_ADDON_LADDER`：红利三指数回撤阶梯（H30269/000922 的 0.20→3×、0.10→2×；930955 的 0.08→2×），严格 >。
21 | - E2 `config/dividend.py:204-207` `DUAL_INNOVATION_ADDON_LADDER`：双创阶梯（0.30→3×、0.20→2×），用户确认保留。
22 | - E3 `config/dividend.py:218-228` `get_dividend_addon_ladder` 仅红利、`get_addon_ladder` 红利优先再双创；红利与双创共用统一入口。
23 | - E4 `config/dividend.py:231-254` `describe_dividend_b_gate` 的 `ladder`/`ladder_text` 供面板与导出展示（:243-246 生成、:252-253 返回）。
24 | - E5 `valuation_trend_sell.py:35-57` `drawdown_amount_multiplier`：唯一倍数计算处；红利与双创走 `get_addon_ladder`（:47-52），其余/None 走 legacy 25%/35%（:53-56）。**关键坑**：红利 ladder 置空后若不显式 return 1.0，红利会掉进 legacy 触发 1.5×/2×。
25 | - E6 `buy_amount_change.py:74-77` 与 `:115-119`：两处 `mult *= drawdown_amount_multiplier(...)`，回测/实盘买入金额真正乘倍数处。
26 | - E7 `core.py:70,76,114-121`：B 闸门面板「回撤加码」criterion（mark_passed=dd_mult>1，show_if_buy=True）。
27 | - E8 `export_advice_sqlite.py:52-56,74-77,88-101`：配置下发 `dividend[code].addon_ladder`/`ladder_text` 与双创 ladder；前端实时金额只读 `changeMultiplier`（`web/advice_engine.js:17-26,146-149`）。
28 | - E9 `web/advice_engine.js:28-43` `drawdownMult`：全 web 目录仅定义、无任何调用（grep 仅 1 处匹配），为死代码；删除不影响页面行为。
29 | - E10 `backtest_break_even.py:26-29,186-187`：`LOW_BUY_TRIGGER`/`LOW_BUY_SENSITIVITY` 独立回本测试加码（weights=1+SENS*boost）。
30 | - E11 `tests/test_valuation_trend_sell.py:28-41` 红利阶梯单测；`:17-25` 双创（保留）；`:11-15` legacy（保留）。
[Notice: 30 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=31; omitted=20; matched=50; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "decisao_remocao_agravo_dividendos",
  "goal": "Remover agravo de dividendos",
  "summary": "Em 2026-12-08, o usuário decidiu, após análise de sensibilidade, remover a lógica de investimento dobrado ou agravo por retração dos índices de dividendos H30269/000922/930955. O plano aprovado prevê remoção integral da multiplicação do valor de compra, da linha \"agravo por retração\" em painel e relatório, do drawdownMult no frontend e do agravo independente em backtest_break_even.py, preservando o agravo dos índices de inovação dual 399006/000688 e o legacy 25%/35%. O plano correspondente estava aprovado, com human_confirmed=true, risk=low e review_override=false.",
  "ranges": "15-32",
  "source_extraction_id": "05f561256673496582b5f1ec71e02477",
  "version": 1,
  "memory_type": "events"
}
-->