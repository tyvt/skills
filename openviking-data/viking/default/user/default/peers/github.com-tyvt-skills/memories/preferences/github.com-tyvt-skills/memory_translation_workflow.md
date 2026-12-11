- Before on-disk writes in a memory translation batch, create a todo list first to avoid the 编排器-gate, then write the translations.
- For a pure data-writeback chain with no source-code changes, the build-gate does not apply because no build is run; execute the generation, assembly, and apply pipeline directly.
- After confirming the breakpoint, write a handoff document and queue the next jump.
- Run translation batches in-session and continue all remaining tasks one by one without intermediate confirmation.
- Local Python scripts are used because Orchestrate code_editor stalls at 120s; full batches must not be sent to the planner; pwsh Chinese garbling does not affect UTF-8 write-back.
- Use the 编排器 code_editor with `op:"tool"` for pure-text translation, returning idx-to-translation JSON; keep short natural-language batches at 20 or fewer and avoid code-intensive bodies or disputed mojibake-frontmatter items.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "memory_translation_workflow",
  "source_extraction_id": "b081d105c8944eedbee6da616652b789",
  "peer_id": "github.com-tyvt-skills",
  "version": 5,
  "memory_type": "preferences"
}
-->