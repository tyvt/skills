# 摘要
On 2026-12-10, `ov reindex viking://user/default/memories --mode vectors_only --wait true` failed twice with `[CONFLICT] lock acquire timed out` after 53ms and 50ms; the assistant reported titles processed 953/962 and that it was retrying rescan and snapshot.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: PID=8752 out=C:\Users\Administrator\.dsh\cache\ov-reindex\reindex-memories.log
**user [peer=github.com-tyvt-skills]**: TITLE_TODO 962 done 217
RESULT ok 953 fail 9
**user [peer=github.com-tyvt-skills]**: ov reindex viking://user/default/memories --mode vectors_only --wait true

╭─ OpenViking API Error ───────────────────────────────────────────────╮
│ [CONFLICT] lock acquire timed out after 53ms                         │
╰──────────────────────────────────────────────────────────────────────╯
**assistant [peer=github.com-tyvt-skills]**: 标题已处理 953/962；reindex 因写锁冲突失败，正在重试复扫与快照。
**user [peer=github.com-tyvt-skills]**: REAL_MD=14779 CANDIDATES=785 title=688 body=188 errors=27
SIDECARS=6039 SIDECAR_FOREIGN=134
CAND_DIST={"memories": 48, "peers": 737}
DONE
**user [peer=github.com-tyvt-skills]**: ov reindex viking://user/default/memories --mode vectors_only --wait true

╭─ OpenViking API Error ───────────────────────────────────────────────╮
│ [CONFLICT] lock acquire timed out after 50ms                         │
╰──────────────────────────────────────────────────────────────────────╯
[exit code: 1]


<!-- MEMORY_FIELDS
{
  "event_name": "reindex_lock_conflict",
  "goal": "Handle OpenViking reindex failure",
  "summary": "On 2026-12-10, `ov reindex viking://user/default/memories --mode vectors_only --wait true` failed twice with `[CONFLICT] lock acquire timed out` after 53ms and 50ms; the assistant reported titles processed 953/962 and that it was retrying rescan and snapshot.",
  "ranges": "0-8",
  "source_extraction_id": "aacf4a596de1408ab5656dd2870dace4",
  "version": 1,
  "memory_type": "events"
}
-->