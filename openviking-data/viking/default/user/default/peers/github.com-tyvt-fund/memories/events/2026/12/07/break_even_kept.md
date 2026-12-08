# Summary
On 2026-12-07, the dependency audit found that backtest.py dynamically maps the --mode break-even option to backtest_break_even through MODE_MODULES and importlib.import_module, so backtest_break_even.py was treated as part of the panel chain and kept out of the cleanup candidates.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: ...bat
   10677  web/advice_engine.js
=== string/subprocess refs to candidate scripts from KEEP files ===
backtest.py:11:    "break-even": "backtest_break_even",

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: Important catch: `backtest_break_even.py` is loaded dynamically by `backtest.py` via a string module name (a "break-even" mode), so it's actually part of the panel chain. Let me check all such dynamic references before finalizing candidates.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\backtest.py (Lines 1-60 of 61) ===
[Notice: revision=f69c1015750179036808154ac86b9b433ae08155f42bdf17fcf57f7672b3376f; bytes=1989.]
1 | """统一回测入口：按 --mode 分发到各回测实现模块。"""
2 |
3 | from __future__ import annotations
4 |
5 | import argparse
6 | import importlib
7 | import sys
8 |
9 | MODE_MODULES = {
10 |     "trade": "backtest_trade_signals",
11 |     "break-even": "backtest_break_even",
12 | }
13 |
14 | MODE_HELP = {
15 |     "trade": "分指数买卖波段回测（trade_inception_present.md/html）",
16 |     "inception": "分指数买卖回测（等同 python backtest.py --mode trade）",
17 |     "break-even": "回本时间极端测试（仅定投，逐日追踪本金与市值）",
18 | }
19 |
20 |
21 | def _run_mode(mode: str, argv: list[str]) -> int:
22 |     module_name = MODE_MODULES[mode]
23 |     module = importlib.import_module(module_name)
24 |     return int(module.main(argv) or 0)
25 |
26 |
27 | def main(argv: list[str] | None = None) -> int:
28 |     argv = list(sys.argv[1:] if argv is None else argv)
29 |     parser = argparse.ArgumentParser(
30 |         description="统一回测入口",
31 |         formatter_class=argparse.RawDescriptionHelpFormatter,
32 |         epilog="\\n".join(f"  {k:10} {v}" for k, v in MODE_HELP.items()),
33 |     )
34 |     parser.add_argument(
35 |         "--mode",
36 |         "-m",
37 |         choices=list(MODE_MODULES) + ["inception"],
38 |         default="trade",
39 |         help="回测模式（默认 trade）",
40 |     )
41 |     args, rest = parser.parse_known_args(argv)
42 |
43 |     if args.mode == "inception":
44 |         rc = _run_mode("trade", rest)
45 |     else:
46 |         rc = _run_mode(args.mode, rest)
47 |
48 |     # 每次回测成功后自动刷新当日建议面板；失败仅告警，不影响回测结果
49 |     if rc == 0:
50 |         try:
51 |             from push import refresh_panel
52 |
53 |             path = refresh_panel()
54 |             print(f"\\n已自动刷新当日建议面板：{path}")
55 |         except Exception as exc:  # noqa: BLE001 - 面板刷新失败不应使回测失败
56 |             print(f"\\n警告：自动刷新当日建议面板失败（回测结果不受影响）：{exc}")
57 |     return rc
58 |
59 |
60 | if __name__ == "__main__":
[Notice: 3 rendered line(s) use reversible escapes; ops_edit_file matches oldText as raw bytes first, then as this displayed form decoded.]
[Notice: 60 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=61; omitted=1; matched=61; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: Key finding: `backtest_break_even.py` is dynamically loaded by `backtest.py` (a `--mode` option), so it must be kept. I now have enough to build the plan. Let me read the plan template and check the plan directory.

<!-- MEMORY_FIELDS
{
  "event_name": "break_even_kept",
  "goal": "keep dynamic backtest mode",
  "summary": "On 2026-12-07, the dependency audit found that backtest.py dynamically maps the --mode break-even option to backtest_break_even through MODE_MODULES and importlib.import_module, so backtest_break_even.py was treated as part of the panel chain and kept out of the cleanup candidates.",
  "ranges": "21-43",
  "source_extraction_id": "3be5bf0b399d47a6831fc5428069b975",
  "version": 1,
  "memory_type": "events"
}
-->