# OpenViking 记忆快照 (entity record)（偏好记录）

- 技术偏好记录（已中文化摘要）。

# ov_记忆_快照

Technical 记忆 (ov_记忆_快照).

- The OpenViking 记忆 快照 script is 快照-openviking-记忆.mjs at D:/repository/skills/scripts/, and it syncs ~/.openviking/data/viking/default/user/default/memories into D:/repository/skills/openviking-记忆.
- Run it with node scripts/快照-openviking-记忆.mjs, optionally with --commit --push --reason <reason> such as import-all-complete to commit and push the 快照.
- The 快照 walk skips reserved files readme.md and .快照-meta.json and collects .md files recursively from the source memories directory.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "ov_记忆_快照",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "774ab5aaba494db7a823e494e0784113",
    "8852451b6dd44992ac1bc011f2991af8"
  ],
  "source_extraction_id": "6a7a0bb858f14aeabb90659419a078c3",
  "version": 2,
  "记忆_type": "preferences"
}
-->