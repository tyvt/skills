# 摘要
On 2026-12-10, the first background batch run of `extract_decisions.py --wait --limit 20` exited with code 1 after a retry-exhausted `ov write` to `viking://user/default/memories/entities/decisions/-/zhi2-web-admin-5beaa2b1.md` raised a RuntimeError.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...╭─ OpenViking API Error ────────────────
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
RuntimeError: ov 失败: write viking://user/default/memories/entities/decisions/-/zhi2-web-admin-5beaa2b1.md --from-file :: ov write viking://user/default/memories/entities/decisions/-/zhi2-web-admin-5beaa2b1.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp4kfrgq83.md --wait

╭─ OpenViking API Error ────────────────
[status: completed, exit code: 1]

(Omitted 1851 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-vHdke0\session-dc18a0a00086\fa7d13fd17bf-job_output.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=github.com-tyvt-skills]**: 重试机制已验证有效：批量从"第 2 条就崩"变成**跑完 100+ 仓、写入数十条记忆**，仅在末尾一条 `5beaa2b1` 上 3 次重试耗尽（概率性 API Error）。`[retry]` 日志证明重试分支真实生效。

`state` 幂等且已保存绝大多数 SHA，再跑一次收敛剩余少量命中（外层最多 3 轮，每轮内层已 3 次重试）。后台跑，同时并行查提交范围。


<!-- MEMORY_FIELDS
{
  "event_name": "batch_run_failed",
  "goal": "Record batch run failure",
  "summary": "On 2026-12-10, the first background batch run of `extract_decisions.py --wait --limit 20` exited with code 1 after a retry-exhausted `ov write` to `viking://user/default/memories/entities/decisions/-/zhi2-web-admin-5beaa2b1.md` raised a RuntimeError.",
  "ranges": "58-65",
  "source_extraction_id": "40a60b93d9b94a529552bec4826f895c",
  "version": 1,
  "memory_type": "events"
}
-->