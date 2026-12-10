# 摘要
On 2026-12-10, an initial ov write of decision memory estate-manage-v3/common-api-9b7cac62 failed with a truncated OpenViking API error (RC=1), and the script aborted before saving extract_state.json. The OpenViking health check passed (Connected, server ok, version 0.5.5). Direct writes to a top-level path, a nested estate-manage-v3 path, and the exact generated content all succeeded (RC=0), confirming the failure was a transient API hiccup rather than a path or content problem; probe memories were deleted after testing.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: Traceback (most recent call last):
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 228, in <module>
    main()
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 218, in main
    w, s = process_repo(name, path, a.dry_run, a.limit, state)
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 162, in process_repo
    ov(["write", f"{URI_PREFIX}{did}.md", "--from-file", tmp, "--wait"])
  File "D:\repository\skills\scripts\memory-pipeline\write_memory.py", line 33, in ov
    raise RuntimeError(f"ov 失败: {' '.join(args[:3])} :: {p.stderr[:200]}")
RuntimeError: ov 失败: write viking://user/default/memories/entities/decisions/estate-manage-v3/common-api-9b7cac62.md --from-file :: ov write viking://user/default/memories/entities/decisions/estate-manage-v3/common-api-9b7cac62.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpawz4mrzw.md --wait

╭─ OpenViking API Error ─────
RC=1
...
**user [peer=github.com-tyvt-skills]**: --- ov health ---
OPENVIKING HEALTH

Connection
  Status        Connected (Healthy)
  Server        ok
  Version       0.5.5
  Auth          Dev

Identity
  Account       unknown
  User          unknown
  Role          unknown

Details
  ov status                 Full system diagnostics
  ov config validate        Validate active config
HEALTH_RC=0
--- direct ov write (full stderr) ---
uri              viking://user/default/memories/entities/decisions/__probe__.md
root_uri         viking://user/default/memories/entities/decisions
context_type     memory
mode             replace
written_bytes    90
content_updated  true
semantic_status  skipped
vector_status    complete
queue_status     {"Semantic":{"processed":0,"requeue_count":0,"error_count":0,"errors":[]},"Embedding":{"processed":2,"requeue_count":0,"error_count":0,"errors":[]}}
overview_status  complete

WRITE_RC=0
...
**user [peer=github.com-tyvt-skills]**: --- nested write full stderr ---
uri              viking://user/default/memories/entities/decisions/estate-manage-v3/__probe2__.md
root_uri         viking://user/default/memories/entities/decisions/estate-manage-v3
context_type     memory
mode             replace
written_bytes    139
content_updated  true
semantic_status  skipped
vector_status    complete
queue_status     {"Semantic":{"processed":0,"requeue_count":0,"error_count":0,"errors":[]},"Embedding":{"processed":2,"requeue_count":0,"error_count":0,"errors":[]}}
overview_status  complete

WRITE_RC=0
...
**user [peer=github.com-tyvt-skills]**: REPOS= [('estate-manage-v3/common-api', WindowsPath('D:/repository/estate-manage-v3/common-api'))]
=== DID === estate-manage-v3/common-api-9b7cac62
=== CONTENT ===
'---\ndecision_id: estate-manage-v3/common-api-9b7cac62\nsource_repo: estate-manage-v3/common-api\ncommit_sha: 9b7cac62338ba64d9d4d291a05540d29b1acf93d\ncreated: 2026-03-31\ndedup_key: 8b30e7b622de6a20\n---\n\n# fix(facility): 修改维保设施服务FeignClient路径\n\n\n\n- 将FeignClient常量中维保设施服务的路径从/maintenance/facility修改为/dataProperty/facility\n- 更新RemoteFacilityService接口上的FeignClient注解路径对应调整\n- 保证路径与服务端接口保持一致，修正调用错误风险\n'
=== LEN === 392
...
**user [peer=github.com-tyvt-skills]**: TMPFILE= C:\Users\ADMINI~1\AppData\Local\Temp\tmprtlmswx7.md
URI= viking://user/default/memories/entities/decisions/estate-manage-v3/common-api-9b7cac62.md
**user [peer=github.com-tyvt-skills]**: TMP_EXISTS=True
--- full write ---
uri              viking://user/default/memories/entities/decisions/estate-manage-v3/common-api-9b7cac62.md
root_uri         viking://user/default/memories/entities/decisions/estate-manage-v3
context_type     memory
mode             replace
written_bytes    578
content_updated  true
semantic_status  skipped
vector_status    complete
queue_status     {"Semantic":{"processed":0,"requeue_count":0,"error_count":0,"errors":[]},"Embedding":{"processed":2,"requeue_count":0,"error_count":0,"errors":[]}}
overview_status  complete

WRITE_RC=0
**assistant [peer=github.com-tyvt-skills]**: The exact same write now succeeds (RC=0) — the first failure was a transient API hiccup. The script aborted before `_state_save`, so state wasn't written. Let me clean up the temp file and rerun the script cleanly.


<!-- MEMORY_FIELDS
{
  "event_name": "transient_api_failure",
  "goal": "Diagnose transient write failure",
  "summary": "On 2026-12-10, an initial ov write of decision memory estate-manage-v3/common-api-9b7cac62 failed with a truncated OpenViking API error (RC=1), and the script aborted before saving extract_state.json. The OpenViking health check passed (Connected, server ok, version 0.5.5). Direct writes to a top-level path, a nested estate-manage-v3 path, and the exact generated content all succeeded (RC=0), confirming the failure was a transient API hiccup rather than a path or content problem; probe memories were deleted after testing.",
  "ranges": "38-43,45-50,54-57,61-62,64-70",
  "source_extraction_id": "e644d887859e495ea4cae56382ccdf1d",
  "version": 1,
  "memory_type": "events"
}
-->