- Exclude memory-store directories such as `skills/openviking-memory/`, `skills/openviking-data/`, and `skills/memory-migration-archive/` from code scans; circular hits inside stored memories are not real code evidence.
- Skip `node_modules`, `dist`, and backup directories in bounded searches to avoid invalid hits in dependencies and build artifacts.
- When results are dominated by `dist/` or other build artifacts, narrow verification to source directories with targeted globs and exact source files.
- Worktree copies can inflate scan counts; verify against the main repository's narrow paths.
- When capped grep output lets memory-archive files sort ahead of real source, treat archive-only hits as a sampling artifact and rerun the decisive check excluding memory-archive directories before judging INVALID.
- If decisive symbol hits fall mostly in `skills/memory-migration-archive/`, `skills/openviking-data/`, or `skills/openviking-memory/`, treat them as archive or mirror hits rather than source evidence and exclude the whole `skills/` directory for the rescan.
- Writing audit or cache scripts is not a frontend code change; build-gate does not apply, so verification scripts can be run directly.
- When only cache or helper files are written under `~/.dsh/cache/memory-audit/`, continue without establishing a project code baseline.
- Exclude irrelevant loaded skills from task execution: when a loaded skill addresses a different topic, such as OpenViking troubleshooting during a memory-audit task, do not force-fit it; treat the task reminder prompt as self-contained.
- When many candidates make verification costly, batch the checks into one pass that scans relevant projects for distinctive identifiers instead of running many separate checks.
- Avoid basename-only matching in path checks because it yields false negatives; use precise full-path checks for uncertain items before judging a memory INVALID.
- Do not exclude the entire `skills` repository when checking snapshot scripts that legitimately live under `skills/scripts`; exclude only memory-copy directories unless the decisive hits are archive or mirror hits.
- 候选清单很大（约 70KB）时用脚本先生成紧凑摘要，不要整篇读入以免撑爆上下文；若摘要输出被输出预算截断，分段读取补全后再判定全部条目。
- 校验脚本报错时先重跑一次干净紧凑的核对；按审计规则「无法证明有效即判 INVALID」，不确定项仍无法证实即判 INVALID。
- 使用 grep 时必须给出明确的窄路径（不能省略 path 或指向工作区根），include 只写一个 glob；若连目标目录都无法确定，先用 mcp__openviking__search（mode=context, detail=abstract）定位文件，不要全仓 grep。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_scope_exclusions",
  "source_extraction_id": "b6350555c3064269b3eabb814791d9ab",
  "peer_id": "github.com-tyvt-skills",
  "version": 6,
  "memory_type": "preferences"
}
-->