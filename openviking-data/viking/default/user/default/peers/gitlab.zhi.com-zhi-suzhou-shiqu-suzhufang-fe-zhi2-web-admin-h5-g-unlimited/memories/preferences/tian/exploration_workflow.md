# 摘要
- Requires a read-only dsh-explore subagent before the first exploration in a session for unknown roots, cross-module work, or batches of at least three targets; precise reads and direct PowerShell reads are exempt.
- Keeps main-agent exploration output to at most 30 lines of conclusions and uses offset/limit for local reads.
- Uses narrow PowerShell commands for git-repository exploration because grep/glob against the repository root is blocked and orchestrate op:full repeatedly failed.
- Passes task-watchdog.ps1 cwd through the PowerShell workdir parameter because the script has no -WorkDir option.
- Avoids reading SysMenuController.java in full; uses offset/limit because the 326-line file is rejected by token-guard.
- Runs frontend ESLint with node ./node_modules/eslint/bin/eslint.js from the zhi2-web-admin directory.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tian",
  "topic": "exploration_workflow",
  "source_extraction_id": "45df54fe1aac4f7b84112f40d9e1638c",
  "version": 1,
  "memory_type": "preferences"
}
-->