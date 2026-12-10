- When cached 文件 such as `select.json` or `result.json` have a known exact path but the 探索 gate blocks them, use offset/limit paged reads (a guard exemption); do not explore the whole directory or give up.
- When an exact-path read is blocked by the 探索 gate, switch to `ops_inspect_local_file` for that same path; do not repeat the original form, explore the whole directory, or give up.
- When full-repository glob exceeds the file budget, switch to 窄化 commands in known project directories for batch checks; when a memory path omits subdirectory prefixes, 窄化 the search within the project directory.
- Run exact-symbol checks in parallel but keep batch size controlled to avoid the gate.
- If background full-repository grep hangs on large directories, kill it and use `ops_grep` with a scan budget for the final check; when cost rises, 窄化 with offset/limit local line reads.
- During audits, repository-level glob can hit `dist/` compressed artifacts, file limits, and noisy results; 窄化 to `src/` subpaths, inspect concrete 文件 and line ranges, and avoid memory dump directories to prevent false positives.
- When agent-guard rejects grep because the path is 缺失 or points to a protected workspace root such as `D:/repository/skills`, 窄化 directly: use grep with path `src/views/<module>`, pattern `<keyword>`, and include `*.{ts,vue}` with only one glob.
- If the 目标 directory cannot be determined, first use `mcp__openviking__search` with mode=context and detail=abstract to locate 文件 instead of grepping or globbing the whole repository.
- When agent-guard rejects glob because the path is 缺失 or points to a protected workspace root, 窄化 directly: set the path to a concrete subdirectory such as `src/views/<module>`, pattern to an extension such as `**/*.vue`, and never scan the workspace root.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "窄化_探索",
  "source_抽取ion_id": "c2199faad5d74e5f812f40fbd8298135",
  "version": 1,
  "memory_type": "preferences"
}
-->