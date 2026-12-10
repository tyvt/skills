
# 摘要
On 2026-12-10, a memory-pipeline extract_decisions.py run failed when _write_with_retry executed `ov write --from-file` for viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md; the ov CLI raised RuntimeError with OpenViking API Error.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...17:58:40 pending=48
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 532, in <module>
    main()
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 516, in main
    w, s = process_repo(name, path, a.dry_run, a.limit, state,
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 356, in process_repo
    _write_commit(content, uri)
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 275, in _write_commit
    return _write_with_retry(uri, tmp)
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 228, in _write_with_retry
    ov(["write", uri, "--from-file", tmp])   # ȥ --wait���ύ�����أ������ verify_written У��
  File "D:\repository\skills\scripts\memory-pipeline\write_memory.py", line 33, in ov
    raise RuntimeError(f"ov ʧ��: {' '.join(args[:3])} :: {p.stderr[:200]}")
RuntimeError: ov ʧ��: write viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md --from-file :: ov write viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp212q13k8.md

�q�� OpenViking API Error ��������������������������������

�q�� OpenViking API Error ��������������������������������
�q�� OpenViking API Error ��������������������������������
Traceback (most recent call last):
    ov(["write", uri, "--from-file", tmp])   # ȥ --wait���ύ�����أ������ verify_written У��
    raise RuntimeError(f"ov ʧ��: {' '.join(args[:3])} :: {p.stderr[:200]}")
RuntimeError: ov ʧ��: write viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md --fro
m-file :: ov write viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md --from-file C:
\Users\ADMINI~1\AppData\Local\Temp\tmp212q13k8.md
�q�� OpenViking API Error ��������������������������������


<!-- MEMORY_FIELDS
{
  "event_name": "ov_write_failure",
  "goal": "Record pipeline write failure",
  "summary": "On 2026-12-10, a memory-pipeline extract_decisions.py run failed when _write_with_retry executed `ov write --from-file` for viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md; the ov CLI raised RuntimeError with OpenViking API Error.",
  "ranges": "2-16",
  "source_extraction_id": "da66514626174fcc92ed6cd22cdbe157",
  "version": 1,
  "memory_type": "events"
}
-->