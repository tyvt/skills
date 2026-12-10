# snapshot openviking memory（事件记录）
An OpenViking memory snapshot script that syncs memory Markdown 文件 into a repository directory.

## Description
- Stored memory topic: ov_memory_snapshot.
- It syncs ~/.openviking/data/viking/default/user/default/memories into D:/repository/skills/openviking-memory.

## Location And Usage
- Script file: snapshot-openviking-memory.mjs at D:/repository/skills/scripts/.
- Run it with node scripts/snapshot-openviking-memory.mjs.
- Optional flags --commit --push --reason <reason> commit and push the snapshot; import-all-complete is an example reason.

## Collection Rules
- The walk skips reserved 文件 readme.md and .snapshot-meta.json.
- It collects .md 文件 recursively from the source memories directory.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "script",
  "name": "snapshot_openviking_memory",
  "source_抽取ion_id": "774ab5aaba494db7a823e494e0784113",
  "version": 1,
  "memory_type": "entities"
}
-->