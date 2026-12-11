# 摘要
The github.com-tyvt-skills peer's extract_decisions.py memory-pipeline run on 2026-12-10 failed with exit code 1 when ov write --from-file to the bug_root_cause entity memory returned an OpenViking API Error after two retries; processed repositories reported written=0 skipped=0.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: [retry] uri=viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md attempt=1/3 delay=2s err=entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp5dur1t_9.md

�q�� OpenViking API Error ��������������������������������
[retry] uri=viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md attempt=2/3 delay=2s err=entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp5dur1t_9.md

�q�� OpenViking API Error ��������������������������������
Traceback (most recent call last):
[estate-manage/common-flowable] written=0 skipped=0
[estate-manage/common-framework] written=0 skipped=0
[estate-manage/common-网关] written=0 skipped=0
[estate-manage/common-utils] written=0 skipped=0
[estate-manage/data-property] written=0 skipped=0
[estate-manage/service-expand] written=0 skipped=0
[estate-manage/zhi2-autonomy] written=0 skipped=0
[estate-manage/zhi2-benefit-api] written=0 skipped=0
[estate-manage/zhi2-benefit-server] written=0 skipped=0
[estate-manage/zhi2-credit] written=0 skipped=0
[estate-manage/zhi2-evaluation] written=0 skipped=0
[estate-manage/zhi2-external] written=0 skipped=0
[estate-manage/zhi2-maintenance] written=0 skipped=0
[estate-manage/zhi2-property] written=0 skipped=0
[estate-manage] written=0 skipped=0
[estate-manage-v3/common-api] written=0 skipped=0
[estate-manage-v3/common-utils] written=0 skipped=0
[estate-manage-v3/data-property] written=0 skipped=0
[estate-manage-v3/external-common] written=0 skipped=0
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 532, in <module>
[estate-manage-v3/service-property] written=0 skipped=0
[estate-manage-v3] written=0 skipped=0
[iHomePC] written=0 skipped=0
[iHomeС����] written=0 skipped=0
[i����H5] written=0 skipped=0
[i��������/zhi2-mobile-admin-h5-c-unlimited] written=0 skipped=0
[i��������] written=0 skipped=0
[MicroCommunityWeb] written=0 skipped=0
[��Ʒ2.0/zhi2-web-admin] written=0 skipped=0
[��Ʒ2.0] written=0 skipped=0
[���Ϸ�G/zhi2-web-admin] written=0 skipped=0
[���Ϸ�G] written=0 skipped=0
[�˻����/zhi1-web-admin] written=0 skipped=0
[�˻����] written=0 skipped=0
[԰��V0] written=0 skipped=0
[԰��V0APP���] written=0 skipped=0
[԰��V0H5] written=0 skipped=0
[԰��V2H5] written=0 skipped=0
[԰����������/zhi2-web-admin] written=0 skipped=0
[԰����������] written=0 skipped=0
[԰�����2.0/zhi2-web-admin] written=0 skipped=0
[԰�����2.0] written=0 skipped=0
[԰������H5] written=0 skipped=0
[�ǽ���G��/zhi2-web-admin] written=0 skipped=0
[�ǽ���G��] written=0 skipped=0
[�ǽ����οͺ���/zhi2-mobile-visitor] written=0 skipped=0
[�ǽ����οͺ���] written=0 skipped=0
[�ǽ����ο�ԤԼ/zhi2-mobile-visitor] written=0 skipped=0
[�ǽ����ο�ԤԼ] written=0 skipped=0
[���V0] written=0 skipped=0
[̫��G/zhi1-web-admin] written=0 skipped=0
[̫��G] written=0 skipped=0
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
RuntimeError: ov ʧ��: write viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md --from-file :: ov write viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp5dur1t_9.md

�q�� OpenViking API Error ��������������������������������
[status: completed, exit code: 1]


<!-- MEMORY_FIELDS
{
  "event_name": "extraction_write_failure",
  "goal": "Record failed extraction write",
  "summary": "The github.com-tyvt-skills peer's extract_decisions.py memory-pipeline run on 2026-12-10 failed with exit code 1 when ov write --from-file to the bug_root_cause entity memory returned an OpenViking API Error after two retries; processed repositories reported written=0 skipped=0.",
  "ranges": "0-32",
  "source_extraction_id": "993ee2ddfd484df6a1c03f3502bc5eab",
  "version": 1,
  "memory_type": "events"
}
-->