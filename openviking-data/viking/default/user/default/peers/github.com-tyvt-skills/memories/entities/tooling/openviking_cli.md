# OpenViking ov CLI（记录）
ov CLI retrieval quirks, write conflicts, reindex states and service health observed for the bug_root_cause memory tree.

## Retrieval Quirks
- ov overview on bug_root_cause/ only lists delete_id_mismatch; grep finds new files; subtree find usually yields 1-2 false matches.
- ov grep URI in bug_/root_cause.md breaks and requires extract_viking_uris (already in rerank).
- After reindex, `ov find --uri=viking://user/default/memories/entities/ -n 12 "RLockUtil 分布式锁 死锁 redisson"` ranked the data-property bug_root_cause anchor #1 with score 0.823.

## Write Conflicts
- 于 2026-12-10, repo names sanitizing to an empty or leading-dash prefix (several Chinese-named repos) produced URIs with leading dashes, such as `viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md` and `-C--3dee5abd-bug_root_cause.md`; these failed like hop194.
- A bug_root_cause dry-run listed 7 leading-dash candidates with commits c27be0a2, ca03a468, 43cac42c, 1ffe880b, 3dee5abd, c57b437e, and 87b10c4e; repo names rendered as mojibake without PYTHONIOENCODING=utf-8.
- `ov write` to the bug_root_cause tree returned `[CONFLICT] resource is busy and cannot be written now` even for the normal path `test-slug-fix-hop197.md`, indicating a whole-tree lock rather than only a bad-path problem.
- A probe write to `viking://user/default/memories/entities/bug_fix/hop197-probe-bug_fix.md` succeeded on 2026-12-10 (written_bytes=84, content_updated=true, semantic_status=skipped, vector/overview queued, task_id 21757243-d58b-4b67-b6a4-acce218e7d04), showing the bug_fix tree stayed writable while bug_root_cause was locked.

## Reindex State
- `ov reindex --wait` on `viking://user/default/memories/entities/bug_root_cause` returned `CONFLICT: URI viking://user/default/memories/entities/bug_root_cause already has a reindex in progress`; the Reindex queue showed Pending=0 and In Progress=1.
- Four `admin_reindex` tasks on `viking://user/default/memories/entities` failed with "Failed to enqueue reindex processing" on 2026-12-10 at 13:07:30, 13:09:14, 13:11:01, and 13:11:56 UTC (task IDs 51f4484b, 452446f5, c22696b3, f21e57f0).
- 于 2026-12-10 `admin_reindex` on entities completed and native `ov find` then ranked the anchor #1.
- `ov observer` subcommands are queue, vikingdb, models, retrieval, filesystem, and system; `ov task` subcommands are status, cancel, list, and watch, including `ov task cancel <task-id>`.

## Service Health
- The OpenViking MCP endpoint at http://127.0.0.1:1933/mcp can fail with "Could not reach OpenViking"; on 2026-12-10 a down period showed connection refused on /health while port 1933 was listening, followed by /health status ok with version 0.5.5 and auth_mode dev.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tooling",
  "name": "openviking_cli",
  "source_extraction_id": "6f0e8ea0097041cc8556cc22448343fc",
  "version": 1,
  "memory_type": "entities"
}
-->