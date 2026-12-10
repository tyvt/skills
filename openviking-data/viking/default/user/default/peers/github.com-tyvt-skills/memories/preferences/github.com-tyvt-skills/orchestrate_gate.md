（技术记忆摘要。）

- For real command execution, builds, or local file searches, use orchestrate with op:"full"; it runs generate_command, security_guard, and _run_pwsh and returns exit code, stdout, and stderr.
- orchestrate op:"tool" only performs text processing and never executes pwsh; do not use it for builds, commands, or disk reads.
- Repository-wide or large-directory grep returns ORCHESTRATION_REQUIRED; switch to orchestrate {op:"full", request:"..."} instead of host-direct execution.
- Phrase repo-wide search requests to run pwsh Select-String or rg and return matching files with line numbers.
- This rule is globally enforced; only narrow single-file or single-module commands may be run directly when truly needed.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "orchestrate_gate",
  "source_extraction_id": "f3b1f379600b45f5b7267d7cb199a7a7",
  "version": 1,
  "memory_type": "preferences"
}
-->