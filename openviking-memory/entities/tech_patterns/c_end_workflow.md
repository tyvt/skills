# 摘要
# C-End Work Boundaries And Execution Gates
Verified constraints for story1546 C-end leasing work boundaries, file editing, orchestration, and rejected changes.

## Work Boundaries
- Make all changes inside the worktree; `_review.json` and `RegulatorProjectBuildMapper.xml` are prior artifacts and must not be touched.
- The orchestrate op:full planner has no file tools and cannot truly read local files; for locating code, use paths supplied by the user or narrow globs.
- In PowerShell, agent-browser reference selectors such as `@e6` are treated as splatting; quote them, otherwise the click fails with Missing arguments.
- Do not redo rejected items: unit tenant/lessor handling, unified social credit code, house-ownership initiator validation, enterprise profile branches, and management API changes.

## Execution Gates
- Direct `pwsh npm run build` or `pwsh npm run build:h5` is blocked by ORCHESTRATION_REQUIRED; use `orchestrate {"op":"full", ...}` for real command execution, or a background job/watchdog if available.
- `op:"full"` runs generate_command, security_guard, and _run_pwsh and returns exit/stdout/stderr; `op:"tool"` only performs text processing and does not execute pwsh.
- Structured execution requires an absolute workdir, safe program/args, and authorization for shell metacharacters; otherwise it returns INVALID_EXECUTION.
- On 2026-12-10, `D:/repository/dsh/scripts/task-watchdog.ps1` was not recognized as a cmdlet, script file, or executable, so watchdog fallback may be unavailable at that path.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "tech_patterns",
  "name": "c_end_workflow",
  "source_extraction_id": "d6feb231dbbe45b683c32518436f79a5",
  "version": 1,
  "memory_type": "entities"
}
-->