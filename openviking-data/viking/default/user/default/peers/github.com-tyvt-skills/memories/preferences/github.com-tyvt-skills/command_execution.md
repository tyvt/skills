（技术记忆摘要。）

- For real command execution, builds, or local-file searches, use `orchestrate {op:"full", ...}`: it runs generate_command -> security_guard -> _run_pwsh and returns exit/stdout/stderr; host-direct runs are blocked.
- Use `op:"tool"` only for pure text processing; it does not execute pwsh or read files.
- This rule is globally mandatory; if a narrow command is truly needed, first reduce scope to a single file or module.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "command_execution",
  "source_extraction_id": "077cec6cf89048e19ef0e3670f63e4a1",
  "version": 1,
  "memory_type": "preferences"
}
-->