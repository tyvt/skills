# Summary
On 2026-12-07, the first quick smoke test of `scripts/ablation_b_gate.py` failed with exit code 1, raising ModuleNotFoundError for `backtest_buy_signals` because the subprocess worker's cwd made `sys.path[0]` point to the `scripts/` directory instead of the repository root.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 编译通过。跑 quick 冒烟，验证 env 注入和三指数产出；这是长任务，后台跑并监听。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-a23ed5578e294f36 ("跑 B 闸门消融 quick 冒烟")
**assistant [peer=github.com-tyvt-fund]**: 后台任务已启动（job `bash-a23ed5578e294f36`）。我用 job_output 收集结果，先读一次看进度。
**user [peer=github.com-tyvt-fund]**: ��������: spread_floor=0, pe_ceil=90
Traceback (most recent call last):
  File "D:\repository\fund\scripts\ablation_b_gate.py", line 181, in <module>
    sys.exit(main())
  File "D:\repository\fund\scripts\ablation_b_gate.py", line 148, in main
    runs.append(_run_one(s, p, args.start, args.end, tmpdir))
  File "D:\repository\fund\scripts\ablation_b_gate.py", line 103, in _run_one
    raise RuntimeError(
RuntimeError: ������� spread=0 pe=90.0 ʧ��: Traceback (most recent call last):
  File "D:\repository\fund\scripts\ablation_b_gate.py", line 181, in <module>
    sys.exit(main())
  File "D:\repository\fund\scripts\ablation_b_gate.py", line 132, in main
    return _worker(args.spread, args.pe, args.start, args.end, args.out)
  File "D:\repository\fund\scripts\ablation_b_gate.py", line 37, in _worker
    from backtest_buy_signals import get_panels
ModuleNotFoundError: No module named 'backtest_buy_signals'
[status: completed, exit code: 1]

<!-- MEMORY_FIELDS
{
  "event_name": "ablation_test_failed",
  "goal": "Diagnose ablation smoke test failure",
  "summary": "On 2026-12-07, the first quick smoke test of `scripts/ablation_b_gate.py` failed with exit code 1, raising ModuleNotFoundError for `backtest_buy_signals` because the subprocess worker's cwd made `sys.path[0]` point to the `scripts/` directory instead of the repository root.",
  "ranges": "81-90",
  "source_extraction_id": "abc5c9ba08c24edea1cc2bd2de3e0b05",
  "version": 1,
  "memory_type": "events"
}
-->