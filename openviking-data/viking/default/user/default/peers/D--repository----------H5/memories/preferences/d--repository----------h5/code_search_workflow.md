# code search workflow（实体记录）


# code_search_workflow

技术记忆（code_search_workflow）。

- For this workspace, avoid grep/glob at the git repository root or broad src directories; narrow to a concrete subdirectory and one include glob such as `*.{ts,vue}`.
- When the target directory is unknown, first use `mcp__openviking__search` with `mode=context` and `detail=abstract` to locate files.
- For unknown roots, cross-module searches, or batches of at least three objects, use a read-only `dsh-explore` subagent; the main session should collect a `<=30`-line conclusion and use local offset/limit reads.
- Use `orchestrate {op:"full"}` for real command, build, or large-directory search execution; `op:"tool"` only performs text processing and does not run PowerShell.

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "user": "D--repository----------H5",
  "topic": "code_search_workflow",
  "source_extraction_id": "21fb94ae0aa14312a432d50410f001c9",
  "version": 1,
  "memory_type": "preferences"
}
-->