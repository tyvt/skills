# Summary
On 2026-12-10, `-n 200` was removed from `extract_decisions.py` lines 149-150 to enable full scans; `py_compile` and selftests returned rc=0.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...`--limit 20` 未截断任何仓。例：`产品2.0/zhi2-web-admin` 全量107/扫到9，`苏州市房地产监测V3` 全量162/扫到0。
15: - 去掉扫描上限：`extract_decisions.py:149-150` 删除 `-n 200`，改后 `py_compile` rc=0、`--selftest` rc=0。
16: - 外部逐仓驱动脚本已写好：`C:\Users\Administrator\AppData\Local\Temp\drive_extract_full....

<!-- MEMORY_FIELDS
{
  "event_name": "scan_limit_removal",
  "goal": "Remove scan limit",
  "summary": "On 2026-12-10, `-n 200` was removed from `extract_decisions.py` lines 149-150 to enable full scans; `py_compile` and selftests returned rc=0.",
  "ranges": "9-10",
  "source_extraction_id": "ee0319e66f574005829313e3a2f3bc6c",
  "version": 1,
  "memory_type": "events"
}
-->