# Summary
On 2026-12-10, seven bug_root_cause write candidates were triaged after OpenViking API failures while the subtree had about 18 files; candidates were 太仓一网通办H5/c27be0a2, 惠山二期H5/ca03a468, 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited/43cac42c, 苏住房C/zhi2-mobile-shimin/1ffe880b, 苏住房防汛C端/3dee5abd with issue 6457, 苏州市房地产检测V3后端仓库/c57b437e, and 苏州市房地产监测V3/87b10c4e.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: 7 条写入因 OpenViking API 失败；子树已有约 18 条。正在不落盘跑验收对比，并查看失败 URI 的生成规则。
...
**user [peer=github.com-tyvt-skills]**: OpenViking is healthy (service initialized, storage: VikingFS)
**user [peer=github.com-tyvt-skills]**: Found 18 file(s):
  viking://user/default/memories/entities/bug_root_cause/-/zhi2-web-admin-4f887dbe-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-/zhi2-web-admin-97f12cbf-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-/zhi2-web-admin-c2c645d8-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-2-0/zhi2-web-admin-666278cd-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-G/zhi1-web-admin-0ae4ef90-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-G/zhi2-web-admin-2022a85b-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-G/zhi2-web-admin-57a2b5e9-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-G/zhi2-web-admin-a64d58b6-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-0fd25ef1-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-22921d88-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-2727444d-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-3389f6d9-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-5065633b-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-6840ab7a-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-6b8fb9c7-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/-V3/zhi2-web-admin-bd4c83f6-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/estate-manage/data-property-2aea534b-bug_root_cause.md
  viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md
...
**user [peer=github.com-tyvt-skills]**: ╭─ OpenViking API Error ───────────────
Traceback (most recent call last):
  File "<string>", line 4, in <module>
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 356, in process_repo
    _write_commit(content, uri)
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 275, in _write_commit
    return _write_with_retry(uri, tmp)
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 228, in _write_with_retry
    ov(["write", uri, "--from-file", tmp])   # 去 --wait：提交即返回，落库由 verify_written 校验
  File "D:\repository\skills\scripts\memory-pipeline\write_memory.py", line 33, in ov
    raise RuntimeError(f"ov 失败: {' '.join(args[:3])} :: {p.stderr[:200]}")
RuntimeError: ov 失败: write viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md --from-file :: ov write viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpgb2zv6d7.md

╭─ OpenViking API Error ───────────────
[dry-run] ov write viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md  (repo=苏州市房地产检测V3后端仓库 sha=c57b437e cat=bug_root_cause key=bug_root_cause:f892066fe30344dc issue=-)
[exit code: 1]
...
**user [peer=github.com-tyvt-skills]**: [dry-run] ov write viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md  (repo=太仓一网通办H5 sha=c27be0a2 cat=bug_root_cause key=bug_root_cause:d34fe498fda311b8 issue=-)
1 太仓一网通办H5
[dry-run] ov write viking://user/default/memories/entities/bug_root_cause/-H5-ca03a468-bug_root_cause.md  (repo=惠山二期H5 sha=ca03a468 cat=bug_root_cause key=bug_root_cause:026324cb540f66f1 issue=-)
1 惠山二期H5
[dry-run] ov write viking://user/default/memories/entities/bug_root_cause/-H5/zhi2-mobile-admin-h5-c-unlimited-43cac42c-bug_root_cause.md  (repo=无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited sha=43cac42c cat=bug_root_cause key=bug_root_cause:b3c74d023aa19434 issue=-)
1 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
[dry-run] ov write viking://user/default/memories/entities/bug_root_cause/-C/zhi2-mobile-shimin-1ffe880b-bug_root_cause.md  (repo=苏住房C/zhi2-mobile-shimin sha=1ffe880b cat=bug_root_cause key=bug_root_cause:865033fadbb81c40 issue=-)
1 苏住房C/zhi2-mobile-shimin
[dry-run] ov write viking://user/default/memories/entities/bug_root_cause/-C--3dee5abd-bug_root_cause.md  (repo=苏住房防汛C端 sha=3dee5abd cat=bug_root_cause key=bug_root_cause:142c2de7c8b1de02 issue=6457)
1 苏住房防汛C端
[dry-run] ov write viking://user/default/memories/entities/bug_root_cause/-V3--c57b437e-bug_root_cause.md  (repo=苏州市房地产检测V3后端仓库 sha=c57b437e cat=bug_root_cause key=bug_root_cause:f892066fe30344dc issue=-)
1 苏州市房地产检测V3后端仓库
[dry-run] ov write viking://user/default/memories/entities/bug_root_cause/-V3-87b10c4e-bug_root_cause.md  (repo=苏州市房地产监测V3 sha=87b10c4e cat=bug_root_cause key=bug_root_cause:3e55954a4bc6770d issue=-)
1 苏州市房地产监测V3
total_candidates 7
[status: completed, exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "write_failure_triage",
  "goal": "Triage failed writes",
  "summary": "On 2026-12-10, seven bug_root_cause write candidates were triaged after OpenViking API failures while the subtree had about 18 files; candidates were 太仓一网通办H5/c27be0a2, 惠山二期H5/ca03a468, 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited/43cac42c, 苏住房C/zhi2-mobile-shimin/1ffe880b, 苏住房防汛C端/3dee5abd with issue 6457, 苏州市房地产检测V3后端仓库/c57b437e, and 苏州市房地产监测V3/87b10c4e.",
  "ranges": "0-0,42-60,66-76,103-116",
  "source_extraction_id": "0ca3b7d830ca469e8720e51bf5b85c13",
  "version": 1,
  "memory_type": "events"
}
-->