- When delegating complex multi-file code generation to the orchestrator via op:"full", a trace showing ROUTE-MISS / planner fallback ("guard skip tool=planner", "verify skipped: 无改动步") means only a plan was produced and no file was written; run an EXISTS check before trusting the output.
- The orchestrator gateway tools file_reader, code_editor, and code_edit_with_signal only summarize or generate/edit text and have no local disk read/write; use the pwsh tool for directory listing, file reads, and running commands.
- op:"tool" is text-only completion and never executes commands; real execution (builds, commands, disk reads and writes) happens only through op:"full".
- For deterministic bulk generation such as translation scripts, a planner-only fallback is a dead end; do the work directly instead of re-delegating.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "orchestrator_delegation",
  "source_extraction_id": "1d98c4ce7fb843af9d984857584fe79b",
  "version": 1,
  "memory_type": "preferences"
}
-->