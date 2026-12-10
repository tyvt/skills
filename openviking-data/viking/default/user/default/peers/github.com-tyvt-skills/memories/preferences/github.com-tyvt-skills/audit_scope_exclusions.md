# 偏好记录

（技术记忆摘要。）
- Exclude 记忆-store directories such as `skills/openviking-记忆/`, `skills/openviking-data/`, and `skills/记忆-migration-archive/` from code scans; circular hits inside stored memories are not real code evidence.
- Skip `node_modules`, `dist`, and backup directories in bounded searches to avoid invalid hits in dependencies and build artifacts.
- When results are dominated by `dist/` or other build artifacts, narrow verification to source directories with targeted globs and exact source files.
- Worktree copies can inflate scan counts; verify against the main repository's narrow paths.
- When capped grep output lets 记忆-archive files sort ahead of real source, treat archive-only hits as a sampling artifact and rerun the decisive check excluding 记忆-archive directories before judging INVALID.
- If decisive symbol hits fall mostly in `skills/记忆-migration-archive/`, `skills/openviking-data/`, or `skills/openviking-记忆/`, treat them as archive or mirror hits rather than source evidence and exclude the whole `skills/` directory for the rescan.
- Writing 审计 or cache scripts is not a frontend code change; build-gate does not apply, so verification scripts can be run directly.
- When only cache or helper files are written under `~/.dsh/cache/记忆-审计/`, continue without establishing a project code baseline.
- Exclude irrelevant loaded skills from task execution: when a loaded skill addresses a different topic, such as OpenViking troubleshooting during a 记忆-审计 task, do not force-fit it; treat the task reminder prompt as self-contained.
- When many candidates make verification costly, batch the checks into one pass that scans relevant projects for distinctive identifiers instead of running many separate checks.
- Avoid basename-only matching in path checks because it yields false negatives; use precise full-path checks for uncertain items before judging a 记忆 INVALID.
- Do not exclude the entire `skills` repository when checking 快照 scripts that legitimately live under `skills/scripts`; exclude only 记忆-copy directories unless the decisive hits are archive or mirror hits.
- When a candidate list is very large (about 70 KB), use a script to generate a compact summary instead of reading the whole list; if the summary is truncated by the output budget, read the missing segments before judging every entry.
- When a validation script reports an error, rerun a clean compact check first; under the 审计 rule that unproven items are INVALID, entries that remain unproven are INVALID.
- When using grep, always provide an explicit narrow path (never omit path or point to the workspace root) and only one include glob; if the target directory cannot be determined, first use mcp__openviking__search (mode=context, detail=abstract) to locate the file instead of grepping the whole repository.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "审计_范围_排除项",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_id": "8852451b6dd44992ac1bc011f2991af8",
  "version": 7,
  "记忆_type": "preferences"
}
-->