- Select verification repositories by memory type: tool, preference, and knowledge memories are checked in `skills/` or OpenViking repositories; business memories are checked in the corresponding business repository.
- Check tool or rule knowledge memories directly in the `skills/` directory and AGENTS files; rules excluding `skills/` apply only to project-code assertions, not to memories whose subject is itself a tool or rule.
- Map memories to code repositories by the exact project name in the memory text (for example, "苏州市房地产监测V3项目"); do not guess from partial keywords such as "portal," because incorrect mapping causes incorrect verdicts.
- Using `git grep` at the repository root can miss submodule content; use filesystem traversal that includes submodules and skips large directories, such as zhi2-mobile-shimin and zhi2-web-admin.
- The presence of a submodule directory does not mean source has been initialized; before treating no hits as missing evidence, confirm file counts and that source content actually exists.
- When Chinese directory names are garbled on the filesystem, exact Chinese path traversal returns empty; traverse the whole tree and match usable path substrings instead.
- For current source-state verification, inspect source files only and exclude dist/, build artifacts, and archived copies because generated or archived copies cannot prove current source behavior.
- For zentao bug-related memory claims, verify exact bug IDs, statuses, and resolution details against the zentao database in one batched query rather than relying only on repository code hits.
- When a probe excludes `e2e` directories, run a targeted probe that includes e2e paths before judging e2e-related memory claims.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_repo_mapping",
  "source_extraction_id": "d95763696c6b45969c6307efe5f45193",
  "peer_id": "github.com-tyvt-skills",
  "version": 11,
  "memory_type": "preferences"
}
-->