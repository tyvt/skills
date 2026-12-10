# ov memory snapshot（实体记录）


# ov_memory_snapshot

技术记忆（ov_memory_snapshot）。

- The OpenViking memory snapshot script is snapshot-openviking-memory.mjs at D:/repository/skills/scripts/, and it syncs ~/.openviking/data/viking/default/user/default/memories into D:/repository/skills/openviking-memory.
- Run it with node scripts/snapshot-openviking-memory.mjs, optionally with --commit --push --reason <reason> such as import-all-complete to commit and push the snapshot.
- The snapshot walk skips reserved files readme.md and .snapshot-meta.json and collects .md files recursively from the source memories directory.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "ov_memory_snapshot",
  "source_extraction_id": "6a7a0bb858f14aeabb90659419a078c3",
  "version": 1,
  "memory_type": "preferences"
}
-->