# 摘要
于 2026-12-10, the extract_decisions.py memory pipeline script crashed with a traceback at line 516 in main() and line 532 in <module> after batch-processing estate-manage repositories, all showing written=0 skipped=0. Output was truncated by token-guard (logRef=555474733c144a46877f9b2d722f3639).
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...[estate-manage/common-flowable] written=0 skipped=0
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
Traceback (most recent call last):
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 532, in <module>
    main()
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 516, in main
    w, s = process_repo(name, path,
[token-guard] 结果已截断；logRef=555474733c144a46877f9b2d722f3639，用 p0_log_read 窄读（2000字符/40行）。


<!-- MEMORY_FIELDS
{
  "event_name": "extract_decisions_failed",
  "goal": "Record script failure",
  "summary": "On 2026-12-10, the extract_decisions.py memory pipeline script crashed with a traceback at line 516 in main() and line 532 in <module> after batch-processing estate-manage repositories, all showing written=0 skipped=0. Output was truncated by token-guard (logRef=555474733c144a46877f9b2d722f3639).",
  "ranges": "4-25",
  "source_extraction_id": "4638e81ba60d400485aae12a299db525",
  "version": 1,
  "memory_type": "events"
}
-->