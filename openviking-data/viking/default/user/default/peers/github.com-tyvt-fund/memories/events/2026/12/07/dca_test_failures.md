# 摘要
# Summary
A pytest run of tests/test_us_trend_fuse_dca.py on 2026-12-07 had 2 failures and 7 passes: test_single_criterion_and_recovery_line and test_display_rows_render_as_multiple_card_conditions failed, with the latter failing because criterion detail lacked the expected investment-status text; a DeprecationWarning for an invalid escape sequence was reported in backtest_html.py at line 415.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
____________ test_display_rows_render_as_multiple_card_conditions _____________

    def test_display_rows_render_as_multiple_card_conditions():
        from backtest_html import build_advice_by_code

        snap = _snapshot(0.06)
        result = evaluate_signal("ndx", snap)
        criterion = result["criteria"][0]
        # �ж��ṹ�� detail ԭ�ı��ֲ���
        assert len(result["criteria"]) == 1
        assert result["total"] == 1
>       assert "��ǰ��Ͷ" in criterion["detail"]
E       AssertionError: assert '��ǰ��Ͷ' in '���252�ոߵ� 6.0%�����5%�������� 20,000.00����252�ոߵ� 21,000.00���������� 19,950.00�����̡ܴ˼۷��ɶ�Ͷ��'

tests\test_us_trend_fuse_dca.py:63: AssertionError
============================== warnings summary ===============================
tests/test_us_trend_fuse_dca.py::test_display_rows_render_as_multiple_card_conditions
  D:\repository\fund\backtest_html.py:415: DeprecationWarning: invalid escape sequence '\.'
    return f"""<!DOCTYPE html>

-- Docs: https://docs.pytest.org/en/stable/how-to/capture-warnings.html
=========================== short test summary info ===========================
FAILED tests/test_us_trend_fuse_dca.py::test_single_criterion_and_recovery_line
FAILED tests/test_us_trend_fuse_dca.py::test_display_rows_render_as_multiple_card_conditions
2 failed, 7 passed, 1 warning in 0.73s
--- node check ---
node OK

[exit code: 0]


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "dca_test_failures",
  "goal": "Record failing DCA tests",
  "summary": "A pytest run of tests/test_us_trend_fuse_dca.py on 2026-12-07 had 2 failures and 7 passes: test_single_criterion_and_recovery_line and test_display_rows_render_as_multiple_card_conditions failed, with the latter failing because criterion detail lacked the expected investment-status text; a DeprecationWarning for an invalid escape sequence was reported in backtest_html.py at line 415.",
  "ranges": "0-10",
  "source_extraction_id": "f4d02d28feb54aa7976c25ac2874b387",
  "version": 1,
  "memory_type": "events"
}
-->