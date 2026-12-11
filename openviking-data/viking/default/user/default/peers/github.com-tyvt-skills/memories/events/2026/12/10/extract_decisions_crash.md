# 摘要
于 2026-12-10, a run of scripts/memory-pipeline/extract_decisions.py ended in a Traceback at line 516 in main() during the process_repo call and line 532 in <module> at main(). Many repositories reported written=0 skipped=0, and the log was truncated by token-guard with logRef=557e1f2e299d46f8a53c7eb30c3d375e.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...Traceback (most recent call last):
[estate-manage/common-flowable] written=0 skipped=0
[estate-manage/common-framework] written=0 skipped=0...
...
**user [peer=github.com-tyvt-skills]**: ...File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 532, in <module>
[estate-manage-v3/service-property] written=0 skipped=0...
...
**user [peer=github.com-tyvt-skills]**: ...File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 516, in main
    w, s = process_repo(name, path,
[token-guard] 结果已截断；logRef=557e1f2e299d46f8a53c7eb30c3d375e，用 p0_log_read 窄读（2000字符/40行）。


<!-- MEMORY_FIELDS
{
  "event_name": "extract_decisions_crash",
  "goal": "Record pipeline run crash",
  "summary": "On 2026-12-10, a run of scripts/memory-pipeline/extract_decisions.py ended in a Traceback at line 516 in main() during the process_repo call and line 532 in <module> at main(). Many repositories reported written=0 skipped=0, and the log was truncated by token-guard with logRef=557e1f2e299d46f8a53c7eb30c3d375e.",
  "ranges": "4,13,24",
  "source_extraction_id": "0693b920324b49389df65918def23506",
  "version": 1,
  "memory_type": "events"
}
-->