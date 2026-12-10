# 摘要
# Summary
On 2026-12-08, the approved fixes were implemented in the fund repository at D:\repository\fund: export_advice_sqlite.py now parses the price lookback from the condition name with an added re import; valuation_trend_sell.py gained a shared formatter normalizing NaN/inf/out-of-range pct_below_high to "—", wired into cyb_signal.py and cn_broad_signal.py. Python compilation passed, focused verification assertions passed, and all 32 tests passed.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: Now I'll implement fix 1: parse lookback from the condition name as authoritative.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\export_advice_sqlite.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: I used `re` — let me confirm it's imported.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=0; matchedTotal=0.]
[Notice: 0 items displayed; complete=true; TruncatedBy: none; nextOffset=0; omitted=0; total=0; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: `re` is not imported. Let me add it.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\export_advice_sqlite.py has been updated successfully.
...
**assistant [peer=github.com-tyvt-fund]**: I'll add a shared formatter with NaN/inf/out-of-range handling, then wire both call sites.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\valuation_trend_sell.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: Now wire the formatter into both call sites.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\cyb_signal.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\cn_broad_signal.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: Updated todo list: 2 pending, 1 in progress, 3 completed.
**assistant [peer=github.com-tyvt-fund]**: Now static checks and focused assertions. Let me run py_compile and a focused test script.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
PY_COMPILE_OK

[exit code: 0]
**user [peer=github.com-tyvt-fund]**: <path>C:\Users\Administrator\AppData\Local\Temp\fund_verify_display.py</path>
<type>file</type>
<content>
Created file
</content>
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
FIX1_OK lookback= 30
FIX1_OK name-over-snapshot lookback= 30
FIX1_OK non-matching name returns None
FIX2_OK format cases passed: 8
FIX2_OK missing field handled
FIX2_OK template: ��ǰ�س� 32.4%��>20%��2����>30%��3�����ϸ���ڣ�����ǰ 3��

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: All assertions passed (console shows GBK-mangled Chinese but assertions compared Unicode correctly). Let me run the relevant existing tests.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=17; skippedFiles=9; skipReasons={"pattern":9}; matchedObserved=8; matchedTotal=8.]
D:\repository\fund\tests\test_backtest_html.py
D:\repository\fund\tests\test_calibrate_dividend_ratio.py
D:\repository\fund\tests\test_dividend_b_gate.py
D:\repository\fund\tests\test_dual_pe_clear_sell.py
D:\repository\fund\tests\test_sell_a_plan.py
D:\repository\fund\tests\test_sell_extreme_tracker.py
D:\repository\fund\tests\test_us_trend_fuse_dca.py
D:\repository\fund\tests\test_valuation_trend_sell.py
[Notice: 8 items displayed; complete=true; TruncatedBy: none; nextOffset=8; omitted=0; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
................................                                         [100%]
32 passed in 2.04s

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 32 passed. Let me run the full suite quickly for safety.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "export_fixes_verified",
  "goal": "Apply and verify approved code fixes",
  "summary": "On 2026-12-08, the approved fixes were implemented in the fund repository at D:\\repository\\fund: export_advice_sqlite.py now parses the price lookback from the condition name with an added re import; valuation_trend_sell.py gained a shared formatter normalizing NaN/inf/out-of-range pct_below_high to \"—\", wired into cyb_signal.py and cn_broad_signal.py. Python compilation passed, focused verification assertions passed, and all 32 tests passed.",
  "ranges": "43-49,84-108",
  "source_extraction_id": "91ab164e360d4528a3ca5afda066d45c",
  "version": 1,
  "memory_type": "events"
}
-->