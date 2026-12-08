# Summary
On 2026-12-07, an investigation found that the dual-innovation drawdown add-on code is complete and correct on disk (53 matched code locations; Python confirmed the add-on ladder ((0.3,3.0),(0.2,2.0)) for indices 399006 and 000688 and the amount-note text). However, the generated HTML artifact trade_inception_present.html is stale: it contains no drawdown-addon label text, no addon_ladder in the embedded config, and no amount-note line, while the .md report has 2 note-hit lines. The verification gate therefore cannot pass until the panel is regenerated via push.py / backtest_html.refresh_daily_advice. Handoff document line 22, which claims the HTML already contains the new amount-note line, is inaccurate.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
"{\"每次买入金额\":\"MISSING\",\"买入金额\":\"MISSING\",\"subtitle\":\"MISSING\",\"amountNote\":\"MISSING\"}"

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: The HTML artifact contains no addon text at all, while the code does. Decisive check: run the actual functions in Python to see whether the **code** produces the right output (→ artifact is stale) or whether the code itself is buggy (→ needs a fix).
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
ladder 399006: ((0.3, 3.0), (0.2, 2.0))
ladder 000688: ((0.3, 3.0), (0.2, 2.0))
note: ģ��Ĭ�Ͻ�� + �ǵ����ţ����ж� 10��0.5�C2���� + ˫���س����루��252�ոߵ�س�>20%��2����>30%��3�����ϸ���ڣ�
payload keys: ['BUY_AMOUNT_DEFAULT', 'BUY_AMOUNT_CHANGE_SENSITIVITY', 'BUY_AMOUNT_CHANGE_MIN_MULT', 'BUY_AMOUNT_CHANGE_MAX_MULT', 'US_TREND_STOP_NEAR_HIGH_PCT', 'dividend', 'cn_broad', 'cyb']
�س����� 0
addon_ladder 5
000688 1
399006 0

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: Code is correct (functions return the ladder and note), but the generated HTML artifact lacks the addon content — so the artifact is stale or the emit gate isn't firing there. Let me pin down the gate and confirm the `.md` state in one batch.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\config\buy_amount.py (Lines 225-242 of 272) ===
[Notice: revision=b7885707b0aa2a11371006815e53508848c8293d20c3ff35f50964fd7e685706; bytes=11111.]
225 |     change_suffix = (
226 |         f" + 涨跌缩放（敏感度 {BUY_AMOUNT_CHANGE_SENSITIVITY:g}，"
227 |         f"{BUY_AMOUNT_CHANGE_MIN_MULT:g}–{BUY_AMOUNT_CHANGE_MAX_MULT:g}×）"
228 |         if change
229 |         else ""
230 |     )
231 |     from config import get_addon_ladder
232 |
233 |     if get_addon_ladder("399006"):
234 |         change_suffix += (
235 |             " + 双创回撤加码（近252日高点回撤>20%→2倍、>30%→3倍，严格大于）"
236 |         )
237 |     if amounts.get("unified"):
238 |         return f"每次买入 **{amounts['cn_broad']:.0f}** 元{change_suffix}"
239 |     if amounts.get("ranking") and amounts.get("by_code"):
240 |         active = {c: a for c, a in amounts["by_code"].items() if a and a > 0}
241 |         parts = [f"{c} **{a:.0f}**" for c, a in sorted(active.items())]
242 |         from buy_amount_ranking import format_ranking_note
[Notice: 18 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=243; omitted=30; matched=272; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\export_advice_sqlite.py (Lines 80-107 of 210) ===
[Notice: revision=baa587d7df57006b127d141dfdaa1e60059053c48895db8066d527e6c67b6cca; bytes=7540.]
80 |         }
81 |     kc = get_cn_broad_signal_config("000688")
82 |     cfg["cn_broad"]["000688"] = {
83 |         k: _num(v)
84 |         for k, v in kc.items()
85 |         if isinstance(v, (int, float)) and not isinstance(v, bool)
86 |     }
87 |     # 双创回撤加码阶梯下发前端，供实时金额重算按同一口径乘倍数
88 |     cfg["cn_broad"]["000688"]["addon_ladder"] = [
89 |         [_num(t), _num(m)] for t, m in (get_addon_ladder("000688") or [])
90 |     ]
91 |     try:
92 |         from config import CYB_BUY_MAX_ABOVE_LOW_PCT, CYB_BUY_PEG_HIST_MAX, CYB_BUY_MARKET_PE_PCT_MAX
93 |
94 |         cfg["cyb"] = {
95 |             "CYB_BUY_MAX_ABOVE_LOW_PCT": _num(CYB_BUY_MAX_ABOVE_LOW_PCT),
96 |             "CYB_BUY_PEG_HIST_MAX": _num(CYB_BUY_PEG_HIST_MAX),
97 |             "CYB_BUY_MARKET_PE_PCT_MAX": _num(CYB_BUY_MARKET_PE_PCT_MAX),
98 |             "addon_ladder": [
99 |                 [_num(t), _num(m)] for t, m in (get_addon_ladder("399006") or [])
100 |             ],
101 |         }
102 |     except Exception:  # noqa: BLE001 - 配置项缺失时前端按静态条件展示
103 |         cfg["cyb"] = {}
104 |     return cfg
105 |
106 |
107 | def _recompute_meta(section: dict, condition: dict) -> dict | None:
[Notice: 28 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=108; omitted=103; matched=210; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=4; skippedFiles=2; skipReasons={"pattern":2}; matchedObserved=2; matchedTotal=2.]
D:\repository\fund\output\backtest\trade_inception_present.md: count=2
[Notice: 1 item displayed; complete=true; TruncatedBy: none; nextOffset=1; omitted=0; total=1; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: The code is correct (Python confirms ladder + note are produced), but the HTML artifact has no addon text — while the `.md` report has 2 hits. Before concluding, one last narrowing: verify the `.md` note text and check whether the HTML note is HTML-escaped (`&gt;`) or injected at runtime.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=4; skippedFiles=3; skipReasons={"pattern":3}; matchedObserved=2; matchedTotal=2.]
D:\repository\fund\output\backtest\trade_inception_present.md:5 | > 每次买入金额：固定基准金额 + 涨跌缩放（敏感度 10，0.5–2×） + 双创回撤加码（近252日高点回撤>20%→2倍、>30%→3倍，严格大于）：000688 **50**；000922 **50**；399006 **50**；930955 **50**；H30269 **50**；NDX **50**；SPX **50**
D:\repository\fund\output\backtest\trade_inception_present.md:26 | > 固定基准金额 + 涨跌缩放（敏感度 10，0.5–2×） + 双创回撤加码（近252日高点回撤>20%→2倍、>30%→3倍，严格大于）：000688 **50**；000922 **50**；399006 **50**；930955 **50**；H30269 **50**；NDX **50**；SPX **50**
[Notice: 2 items displayed; complete=true; TruncatedBy: none; nextOffset=2; omitted=0; total=2; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
"{\"&gt;20%\":-1,\"回撤加码\":-1,\"&es;\":-1,\"addon_ladder\":8291,\"回撤&gt;\":-1,\"subtitle\":-1,\"每次买入\":-1}"

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: I've found a decisive discrepancy: the **code is correct** (all 53 hits present; Python confirms the ladder `((0.3,3.0),(0.2,2.0))` and the note are produced), but the **HTML artifact is stale** — it has zero "回撤加码" text, and the advice cards for 399006/000688 lack the criterion. The `.md` report does contain the note (2 hits). So handoff line 22 ("HTML 已含新金额说明行") is not accurate for the HTML.

I will not fabricate a passing verification. Let me find the regeneration pipeline so the artifact matches the code.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\push.py (Lines 1-62 of 62) ===
[Notice: revision=9ebc26d157af13d81eec2fbe67fd7d89c7028258bfdc1ade24d5907d23fe673e; bytes=1979.]
1 | """生成当日买卖建议 HTML 面板（供定时任务使用；原微信推送已停用，改为生成面板）。
2 | 当日建议卡片刷新到买卖口径回测面板 trade_inception_present.html，与历史图表共用一个 HTML。
3 | """
4 |
5 | import argparse
6 | import sys
7 |
8 | from backtest_html import (
9 |     DAILY_ADVICE_END,
10 |     DAILY_ADVICE_START,
11 |     refresh_daily_advice,
12 | )
13 | from config import BACKTEST_OUTPUT_DIR, BACKTEST_TRADE_PRESENT_LABEL
14 | from report import MODULE_CHOICES
15 |
16 | PANEL_PATH = BACKTEST_OUTPUT_DIR / f"{BACKTEST_TRADE_PRESENT_LABEL}.html"
17 |
18 |
19 | def refresh_panel(modules=None):
20 |     """刷新买卖面板的当日建议卡片并断言有效；供 push.py 与回测入口共用。"""
21 |     path = refresh_daily_advice(PANEL_PATH, modules=modules)
22 |     content = path.read_text(encoding="utf-8")
23 |     if (
24 |         DAILY_ADVICE_START not in content
25 |         or DAILY_ADVICE_END not in content
26 |         or (
27 |             "advice-card" not in content
28 |             and "advice-card-host" not in content
29 |             and "DAILY_ADVICE_BY_CODE" not in content
30 |         )
31 |         or "生成失败" in content
32 |     ):
33 |         raise RuntimeError(
34 |             f"面板 {path} 未包含有效的当日建议卡片（缺标记/空卡片/生成失败）"
35 |         )
36 |     return path
37 |
38 |
39 | def main(argv=None):
40 |     parser = argparse.ArgumentParser(description="刷新回测面板中的当日买卖建议卡片")
41 |     parser.add_argument(
42 |         "-m",
43 |         "--module",
44 |         action="append",
45 |         choices=MODULE_CHOICES,
46 |         dest="modules",
47 |         help="生成模块：dividend、cn_broad、cyb、us、all(全部，默认)",
48 |     )
49 |     args = parser.parse_args(argv)
50 |
51 |     try:
52 |         path = refresh_panel(modules=args.modules)
53 |     except Exception as exc:  # noqa: BLE001 - 定时任务需可观测失败
54 |         print(f"刷新当日建议失败：{exc}")
55 |         return 1
56 |
57 |     print(f"已刷新回测面板当日建议：{path}")
58 |     return 0
59 |
60 |
61 | if __name__ == "__main__":
62 |     sys.exit(main())
[Notice: 62 items displayed; complete=true; TruncatedBy: none; nextOffset=63; omitted=0; matched=62; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: Important correction: the cost-meter warnings are at **150k**, far below the 1M handoff threshold — so I have not "再次触顶" and should not hand off yet. The real finding stands: **code is correct, but the HTML advice cards + embedded config are stale** (no "回撤加码", no dual-innovation addon_ladder), even though the `.md` regenerated with the note. I won't fake a passing gate. Let me find which step regenerates the advice-card data.

<!-- MEMORY_FIELDS
{
  "event_name": "stale_html_artifact",
  "goal": "Diagnose stale HTML artifact",
  "summary": "On 2026-12-07, an investigation found that the dual-innovation drawdown add-on code is complete and correct on disk (53 matched code locations; Python confirmed the add-on ladder ((0.3,3.0),(0.2,2.0)) for indices 399006 and 000688 and the amount-note text). However, the generated HTML artifact trade_inception_present.html is stale: it contains no drawdown-addon label text, no addon_ladder in the embedded config, and no amount-note line, while the .md report has 2 note-hit lines. The verification gate therefore cannot pass until the panel is regenerated via push.py / backtest_html.refresh_daily_advice. Handoff document line 22, which claims the HTML already contains the new amount-note line, is inaccurate.",
  "ranges": "99-159",
  "source_extraction_id": "33a7f6b53d8b437dad16a985fae99b8f",
  "version": 1,
  "memory_type": "events"
}
-->