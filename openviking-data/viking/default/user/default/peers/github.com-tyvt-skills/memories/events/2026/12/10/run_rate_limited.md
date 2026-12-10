# Summary
On 2026-12-10, the full-history extraction run hit repeated OpenViking API errors and Request Timeouts and stopped in estate-manage/data-property when one write failed all three retries, exiting with code 1.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: [stderr]
[retry] uri=viking://user/default/memories/entities/decisions/estate-manage/data-property-777beeb9.md attempt=1/3 delay=2s err=entities/decisions/estate-manage/data-property-777beeb9.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp09jum01c.md --wait

╭─ OpenViking API Error ─────
[retry] uri=viking://user/default/memories/entities/decisions/estate-manage/data-property-f576f3d9.md attempt=1/3 delay=2s err=entities/decisions/estate-manage/data-property-f576f3d9.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp97y21u2m.md --wait

╭─ Request Timeout ──────────
[retry] uri=viking://user/default/memories/entities/decisions/estate-manage/data-property-08c9c194.md attempt=1/3 delay=2s err=entities/decisions/estate-manage/data-property-08c9c194.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpo_mk4s1i.md --wait

╭─ OpenViking API Error ─────
[retry] uri=viking://user/default/memories/entities/decisions/estate-manage/data-property-53ced81a.md attempt=1/3 delay=2s err=entities/decisions/estate-manage/data-property-53ced81a.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpy18cq6c_.md --wait

╭─ Request Timeout ──────────
[retry] uri=viking://user/default/memories/entities/decisions/estate-manage/data-property-fe1bebc2.md attempt=1/3 delay=2s err=entities/decisions/estate-manage/data-property-fe1bebc2.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpvyp_3u9j.md --wait

╭─ OpenViking API Error ─────
[retry] uri=viking://user/default/memories/entities/decisions/estate-manage/data-property-b23362aa.md attempt=1/3 delay=2s err=entities/decisions/estate-manage/data-property-b23362aa.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp9_koj290.md --wait

╭─ OpenViking API Error ─────
[status: running]
**assistant [peer=github.com-tyvt-skills]**: 全量重跑进行中，重试逻辑正常生效（连续超时/API Error 都自动重试未崩）。写入量远大于之前（1934 条决策），继续等待。
**user [peer=github.com-tyvt-skills]**: [estate-manage/common-flowable] written=0 skipped=0
[estate-manage/common-framework] written=0 skipped=0
[estate-manage/common-gateway] written=0 skipped=0
[estate-manage/common-utils] written=0 skipped=0
[stderr]
[retry] uri=viking://user/default/memories/entities/decisions/estate-manage/data-property-249e4269.md attempt=1/3 delay=2s err=entities/decisions/estate-manage/data-property-249e4269.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp5czdx8a_.md --wait

╭─ OpenViking API Error ─────
[retry] uri=viking://user/default/memories/entities/decisions/estate-manage/data-property-6188a8a0.md attempt=1/3 delay=2s err=entities/decisions/estate-manage/data-property-6188a8a0.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpgqiw279s.md --wait

╭─ OpenViking API Error ─────
[retry] uri=viking://user/default/memories/entities/decisions/estate-manage/data-property-6188a8a0.md attempt=2/3 delay=2s err=entities/decisions/estate-manage/data-property-6188a8a0.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpgqiw279s.md --wait

╭─ Request Timeout ──────────
Traceback (most recent call last):
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 245, in <module>
    main()
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 235, in main
    w, s = process_repo(name, path, a.dry_run, a.limit, state)
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 179, in process_repo
    _write_with_retry(f"{URI_PREFIX}{did}.md", tmp)
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 135, in _write_with_retry
    ov(["write", uri, "--from-file", tmp, "--wait"])
  File "D:\repository\skills\scripts\memory-pipeline\write_memory.py", line 33, in ov
    raise RuntimeError(f"ov 失败: {' '.join(args[:3])} :: {p.stderr[:200]}")
RuntimeError: ov 失败: write viking://user/default/memories/entities/decisions/estate-manage/data-property-6188a8a0.md --from-file :: ov write viking://user/default/memories/entities/decisions/estate-manage/data-property-6188a8a0.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpgqiw279s.md --wait

╭─ Request Timeout ──────────
[status: completed, exit code: 1]
**assistant [peer=github.com-tyvt-skills]**: 全量写入量激增导致服务端限流更严重（同一条连续 3 次 fail），但重试日志显示大部分超时后能推进。不重复读同一个 job——改用外层循环（轮间给服务端恢复时间），并把进度写日志，之后读日志尾部监控。

<!-- MEMORY_FIELDS
{
  "event_name": "run_rate_limited",
  "goal": "record rate limiting",
  "summary": "On 2026-12-10, the full-history extraction run hit repeated OpenViking API errors and Request Timeouts and stopped in estate-manage/data-property when one write failed all three retries, exiting with code 1.",
  "ranges": "61-81",
  "source_extraction_id": "b4924477ff4d4a2fa22003ae7f6bd05e",
  "version": 1,
  "memory_type": "events"
}
-->