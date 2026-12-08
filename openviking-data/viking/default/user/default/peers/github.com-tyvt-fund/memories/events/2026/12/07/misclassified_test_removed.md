# Summary
On 2026-12-07, tests/test_shared_strategy_adjacent_helpers.py was removed after it was found to import deleted research scripts and was classified as part of the confirmed research subsystem.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: A new failure surfaced: `tests/test_shared_strategy_adjacent_helpers.py` imports `scripts.baseline_validation` (which I deleted). My earlier classification of that test was wrong. Let me inspect it to decide whether to restore the dependency or remove the test.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\tests\test_shared_strategy_adjacent_helpers.py (Lines 1-35 of 35) ===
[Notice: revision=95972f53637a2d00ecc5cd1aed3d30faa8a373cca581f7b89993e9f36c67c373; bytes=1478.]
1 | from __future__ import annotations
2 |
3 | import numpy as np
4 | import pandas as pd
5 |
6 | from scripts.baseline_validation import _fixed_weight_path
7 | from scripts.rqalpha_paths import DEFAULT_RQALPHA_BUNDLE_PATH, resolve_rqalpha_bundle_path
8 | from scripts.rqalpha_symbols import from_rqalpha_id, normalize_stock_code, to_rqalpha_id
9 |
10 |
11 | def test_rqalpha_symbol_conversions():
12 |     assert normalize_stock_code("1") == "000001"
13 |     assert to_rqalpha_id("600000") == "600000.XSHG"
14 |     assert to_rqalpha_id("000001") == "000001.XSHE"
15 |     assert from_rqalpha_id("000001.XSHE") == "000001"
16 |
17 |
18 | def test_bundle_path_resolution(monkeypatch, tmp_path):
19 |     monkeypatch.delenv("RQALPHA_BUNDLE_PATH", raising=False)
20 |     assert resolve_rqalpha_bundle_path() == DEFAULT_RQALPHA_BUNDLE_PATH
21 |     monkeypatch.setenv("RQALPHA_BUNDLE_PATH", "")
22 |     assert resolve_rqalpha_bundle_path() == DEFAULT_RQALPHA_BUNDLE_PATH
23 |     missing = str(tmp_path / "missing-bundle")
24 |     assert resolve_rqalpha_bundle_path(missing) == missing
25 |     custom = str(tmp_path / "custom-bundle")
26 |     assert resolve_rqalpha_bundle_path(custom) == custom
27 |     monkeypatch.setenv("RQALPHA_BUNDLE_PATH", custom)
28 |     assert resolve_rqalpha_bundle_path() == custom
29 |
30 |
31 | def test_fixed_weight_path_remains_available():
32 |     dates = pd.date_range("2024-01-01", periods=2, freq="D")
33 |     returns = pd.DataFrame({"A": [0.1, -0.1]}, index=dates)
34 |     path = _fixed_weight_path(returns, [(dates[0], pd.Series({"A": 1.0}))])
35 |     assert np.allclose(path, [0.1, -0.1])
[Notice: 35 items displayed; complete=true; TruncatedBy: none; nextOffset=36; omitted=0; matched=35; failed=0.]
**assistant [peer=github.com-tyvt-fund]**: This test tests only the deleted research scripts (`baseline_validation`, `rqalpha_paths`, `rqalpha_symbols`) — it's part of the research subsystem, not the panel chain. I misclassified it earlier. It falls within the confirmed C/D clusters, so I'll remove it.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
removed misclassified research test...

<!-- MEMORY_FIELDS
{
  "event_name": "misclassified_test_removed",
  "goal": "Remove obsolete test",
  "summary": "On 2026-12-07, tests/test_shared_strategy_adjacent_helpers.py was removed after it was found to import deleted research scripts and was classified as part of the confirmed research subsystem.",
  "ranges": "29-47",
  "source_extraction_id": "188d84ffbd5a4e54ab4b19ac6841841a",
  "version": 1,
  "memory_type": "events"
}
-->