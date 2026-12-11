# 摘要
于 2026-12-10, OpenViking status showed Connected (Healthy), Pending 8989, and In progress 18; `mcp glob` found 17 bug_root_cause files (below 20), and `ov reindex viking://user/default/memories/entities/bug_root_cause/` returned CONFLICT because a reindex was already in progress.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: OPENVIKING STATUS

Config
  Active        unknown (Custom)
  Server        http://127.0.0.1:1933
  Config home   ~/.openviking

System
  Status        Connected (Healthy)
  Pending       8989
  In progress   18
  Errors        0

Models
  VLM           auto/hy4flash-free
  Embedding     bge-m3-ov

Components
  Component      Health     摘要
  queue          healthy    8989 pending, 18 running, 0 errors
  vikingdb       healthy    unknown
  models         healthy    VLM + embedding available
  lock           healthy    unknown
  retrieval      healthy    613 queries, 7.5% zero-result rate
  filesystem     healthy    3 mounts, 11.2M ops

Details
  ov status --verbose       Show full component tables
  ov observer queue         Inspect queue details
  ov observer models        Inspect model usage
**user [peer=github.com-tyvt-skills]**: Found 17 file(s):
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
**user [peer=github.com-tyvt-skills]**: ov reindex viking://user/default/memories/entities/bug_root_cause/

╭─ OpenViking API Error ───────────────────────────────────────────────╮
│ [CONFLICT] URI                                                       │
│ viking://user/default/memories/entities/bug_root_cause already has a │
│ reindex in progress                                                  │
╰──────────────────────────────────────────────────────────────────────╯
[exit code: 1]
...
**user [peer=github.com-tyvt-skills]**: ov reindex viking://user/default/memories/entities/bug_root_cause/

╭─ OpenViking API Error ───────────────────────────────────────────────╮
│ [CONFLICT] URI                                                       │
│ viking://user/default/memories/entities/bug_root_cause already has a │
│ reindex in progress                                                  │
╰──────────────────────────────────────────────────────────────────────╯
[exit code: 1]


<!-- MEMORY_FIELDS
{
  "event_name": "reindex_conflict_persisted",
  "goal": "Record reindex status",
  "summary": "On 2026-12-10, OpenViking status showed Connected (Healthy), Pending 8989, and In progress 18; `mcp glob` found 17 bug_root_cause files (below 20), and `ov reindex viking://user/default/memories/entities/bug_root_cause/` returned CONFLICT because a reindex was already in progress.",
  "ranges": "17-43,104-106",
  "source_extraction_id": "9e7049504be64603958a100afcd2d5a7",
  "version": 1,
  "memory_type": "events"
}
-->