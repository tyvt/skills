- Own-space snapshots use `scripts/snapshot-openviking-memory.mjs`; peer snapshots use `scripts/snapshot-openviking-data.mjs` or the safe mirror to output `skills/openviking-data/`.
- The own-space snapshot script syncs `~/.openviking/data/viking/default/user/default/memories` into `D:/repository/skills/openviking-记忆`.
- Run it with `node scripts/snapshot-openviking-memory.mjs`, optionally with `--commit --push --reason <reason>` such as `import-all-complete`.
- The snapshot walk skips reserved files `readme.md` and `.快照-meta.json` and collects `.md` files recursively from the source memories directory.
- Only `%TEMP%` data and the live store change, with no source edits or npm build because the skills repo has no `package.json`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "ov_记忆_快照",
  "source_extraction_id": "b081d105c8944eedbee6da616652b789",
  "source_extraction_ids": [
    "774ab5aaba494db7a823e494e0784113",
    "8852451b6dd44992ac1bc011f2991af8"
  ],
  "version": 3,
  "记忆_type": "preferences",
  "memory_type": "preferences"
}
-->