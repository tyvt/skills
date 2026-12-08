# Summary
On 2026-12-07, a new test was inserted into `tests/test_backtest_html.py` after `test_refresh_interval_and_label` covering the all-unselected assertion; pytest rose from 13 to 14 passed with one DeprecationWarning at `backtest_html.py:418` for the invalid escape sequence `'\.'` in the `<!DOCTYPE html>` f-string.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 在 `test_refresh_interval_and_label` 后插入新测试，覆盖审核建议的全部断言。
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\tests\test_backtest_html.py has been updated successfully.
**assistant [peer=github.com-tyvt-fund]**: JS 文件改过，按规则 `node --check` 不适用（这是 Python/HTML），跑 pytest 验证。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
..............                                                           [100%]
============================== warnings summary ===============================
backtest_html.py:418
  D:\repository\fund\backtest_html.py:418: DeprecationWarning: invalid escape sequence '\.'
    return f"""<!DOCTYPE html>

-- Docs: https://docs.pytest.org/en/stable/how-to/capture-warnings.html
14 passed, 1 warning in 0.46s

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 14 passed（基线 13 + 新增 1）。现在需要重新生成 HTML 做浏览器验证。先确认 `backtest.py -m trade` 参数与产物路径（审核建议 3）。

<!-- MEMORY_FIELDS
{
  "event_name": "filter_test_added",
  "goal": "Add filter test",
  "summary": "On 2026-12-07, a new test was inserted into `tests/test_backtest_html.py` after `test_refresh_interval_and_label` covering the all-unselected assertion; pytest rose from 13 to 14 passed with one DeprecationWarning at `backtest_html.py:418` for the invalid escape sequence `'\\.'` in the `<!DOCTYPE html>` f-string.",
  "ranges": "28-35",
  "source_extraction_id": "1bb207f5d9c545d9914edb0eb54a3759",
  "version": 1,
  "memory_type": "events"
}
-->