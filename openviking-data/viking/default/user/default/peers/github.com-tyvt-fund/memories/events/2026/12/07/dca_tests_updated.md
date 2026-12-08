# Summary
On 2026-12-07, tests/test_us_trend_fuse_dca.py was updated so its assertions match the new three-card display format and the 5% near-high threshold; all 9 tests passed.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\tests\test_us_trend_fuse_dca.py (Lines 40-79 of 137) ===
[Notice: revision=2579622a21408987b492b41834f3e7c39a649cce3fda7ae78e2718a335c32523; bytes=5008.]
40 |
41 | def test_single_criterion_and_recovery_line():
42 |     result = evaluate_signal("ndx", _snapshot(0.03))
43 |     assert len(result["criteria"]) == 1
44 |     assert result["total"] == 1
45 |     detail = result["criteria"][0]["detail"]
46 |     assert "当前停投" in detail
47 |     assert "3.0%" in detail
48 |     assert result["trend_fuse_recover_price"] == 21000.0 * 0.95
49 |
50 |     buying = evaluate_signal("ndx", _snapshot(0.06))
51 |     assert "当前定投" in buying["criteria"][0]["detail"]
52 |
53 |
54 | def test_display_rows_render_as_multiple_card_conditions():
55 |     from backtest_html import build_advice_by_code
56 |
57 |     snap = _snapshot(0.06)
58 |     result = evaluate_signal("ndx", snap)
59 |     criterion = result["criteria"][0]
60 |     # 判定结构与 detail 原文保持不变
61 |     assert len(result["criteria"]) == 1
62 |     assert result["total"] == 1
63 |     assert "当前定投" in criterion["detail"]
64 |     assert len(criterion["display_rows"]) == 3
65 |
66 |     section = format_section("ndx", snap, result)
67 |     check_lines = [line for line in section["text"].splitlines() if line.startswith("✓")]
68 |     assert len(check_lines) == 3
69 |
70 |     conds = build_advice_by_code([section])["NDX"]["conditions"]
71 |     assert len(conds) == 3
72 |     assert conds[0]["name"] == "趋势熔断"
73 |     assert conds[0]["tip"] == "距近252日高点"
74 |     assert conds[1]["name"] == "近252日高点"
75 |     assert conds[2]["name"] == "买入上限"
76 |     assert "收盘≤此价方可定投" in conds[2]["detail"]
77 |     assert all("收盘" != c["name"] and "定投状态" != c["name"] for c in conds)
78 |
79 |
[Notice: 40 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=80; omitted=58; matched=137; failed=0.]
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\tests\test_us_trend_fuse_dca.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\tests\test_us_trend_fuse_dca.py has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "dca_tests_updated",
  "goal": "Update trend fuse assertions",
  "summary": "On 2026-12-07, tests/test_us_trend_fuse_dca.py was updated so its assertions match the new three-card display format and the 5% near-high threshold; all 9 tests passed.",
  "ranges": "41-59",
  "source_extraction_id": "67b088e4337a47cf996b3feb44e96a55",
  "version": 1,
  "memory_type": "events"
}
-->