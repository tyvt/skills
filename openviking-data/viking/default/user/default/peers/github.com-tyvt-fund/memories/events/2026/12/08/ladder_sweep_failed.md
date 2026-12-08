# Summary
The add-on ladder parameter sensitivity sweep failed on 2026-12-08 with KeyError '000688' because a global patch to config.get_addon_ladder also affected the non-dividend index 000688 (STAR 50).
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: EXIT=1
run ladder scenario=none
run ladder scenario=baseline
Traceback (most recent call last):
  File "C:\Users\ADMINI~1\AppData\Local\Temp\sensitivity_ladder.py", line 157, in <module>
    sys.exit(main())
  File "C:\Users\ADMINI~1\AppData\Local\Temp\sensitivity_ladder.py", line 122, in main
    runs.append(_run_one(s, args.start, args.end, td))
  File "C:\Users\ADMINI~1\AppData\Local\Temp\sensitivity_ladder.py", line 101, in _run_one
    raise RuntimeError(f"worker {scenario} ʧ��: {proc.stderr.strip()[-600:]}")
RuntimeError: worker baseline ʧ��: _code))
  File "D:\repository\fund\cn_broad_signal.py", line 286, in evaluate_cn_broad_buy
    _dd_mult = drawdown_amount_multiplier(_dd_pct, snapshot.get("code"))
  File "D:\repository\fund\valuation_trend_sell.py", line 47, in drawdown_amount_multiplier
    ladder = get_addon_ladder(index_code)
  File "C:\Users\Administrator\AppData\Local\Temp\sensitivity_ladder.py", line 46, in <lambda>
    config.get_addon_ladder = lambda code: ladder_for(scenario, code)
  File "C:\Users\Administrator\AppData\Local\Temp\sensitivity_ladder.py", line 32, in ladder_for
    return BASE[code]
KeyError: '000688'
[status: completed, exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "ladder_sweep_failed",
  "goal": "Diagnose ladder sweep failure",
  "summary": "The add-on ladder parameter sensitivity sweep failed on 2026-12-08 with KeyError '000688' because a global patch to config.get_addon_ladder also affected the non-dividend index 000688 (STAR 50).",
  "ranges": "25-33",
  "source_extraction_id": "261568ab05804e3dae8b630f26514d57",
  "version": 1,
  "memory_type": "events"
}
-->