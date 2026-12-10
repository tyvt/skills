# Summary
On 2026-12-10, diagnosis showed that `git log -n 200` truncated 45 of 141 repositories, the full corpus had 1934 decisions, and `--limit 20` did not truncate any repository; examples were `产品2.0/zhi2-web-admin` with 107 full decisions versus 9 scanned and `苏州市房地产监测V3` with 162 full decisions versus 0 scanned.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...13: - 本地提交 `b0c0d0b20`（仅管道 3 文件、零填充校验 nul=0）；清理 `diag_hits.py`。
14: - 诊断事实：`git log -n 200` 截断 45/141 仓，全量共 **1934 条决策**；`--limit 20` 未截断任何仓。例：`产品2.0/zhi2-web-admin` 全量107/扫到9，`苏州市房地产监测V3` 全量162/扫到0。
15: - 去掉扫描上限：`extract_decisions....

<!-- MEMORY_FIELDS
{
  "event_name": "truncation_diagnosis",
  "goal": "Diagnose scan truncation",
  "summary": "On 2026-12-10, diagnosis showed that `git log -n 200` truncated 45 of 141 repositories, the full corpus had 1934 decisions, and `--limit 20` did not truncate any repository; examples were `产品2.0/zhi2-web-admin` with 107 full decisions versus 9 scanned and `苏州市房地产监测V3` with 162 full decisions versus 0 scanned.",
  "ranges": "8-9",
  "source_extraction_id": "ee0319e66f574005829313e3a2f3bc6c",
  "version": 1,
  "memory_type": "events"
}
-->