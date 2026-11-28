- When console output mangles Chinese text because of codepage issues, dump readable UTF-8 text to a cache file and read it with the UTF-8 file tool instead of relying on console rendering.
- When shell redirection corrupts Chinese output, write the file directly with Python using explicit UTF-8 encoding instead of relying on shell redirection.
- When a redirected output file contains non-UTF-8 bytes, read it with decoding errors ignored (`errors='ignore'`) to salvage readable content before regenerating a clean UTF-8 dump.
- When subprocess-captured output has encoding problems, correct the subprocess decoding parameters and rerun the batch.
- When output is truncated and omits a middle range, re-read that specific range before compiling verdicts.
- Treat capped sample-count fields (for example n_sample meaning at least N files) and generic tokens such as moduleName or nginx as non-evidence; dump the actual matched file paths for distinctive tokens and confirm they align with each memory's claimed files before judging.
- When a memory file display elides candidate contents or truncates long lines, split candidates into separate files with real newlines and read the missing candidates and ranges in bounded chunks before compiling verdicts.
- Exclude generated memory-dump and archive files, such as files under `skills/memory-migration-archive`, from real-code evidence counts; rerun the probe after those mirrors are excluded before judging a candidate.
- In this environment the `read` tool may be unavailable; switch to `ops_inspect_local_file` for local files.
- When a read guard flags an unbounded read, use a paged read with explicit offset/limit; the guard then treats the file as fully read.
- The grep/glob tool's `glob` parameter must be an array of patterns, not a bare string; fix the shape when the call rejects it.
- For large candidate batches, write one deterministic verification script that checks distinctive tokens across all candidates and emits a compact evidence digest plus a per-candidate signal table; then narrow to weak-signal or borderline candidates with targeted passes instead of manual greps.
- For large batch verification tasks, delegate code-evidence verification to the orchestrator in parallel per batch-parallel rules and have it write the UTF-8 result file directly, avoiding large reads in the main context.
- If orchestration fails during verification, switch directly to a local evidence-gathering script with a different approach instead of retrying the same orchestration form (no same-form retry).
- If a batch verifier reports FAIL because it selected the wrong duplicate file, list all same-name files with token presence and snippets and run a targeted whole-repo token search before accepting the FAIL.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_verification_tooling",
  "source_extraction_id": "68d2ed0ced2b4824989e68b8f0e89d5c",
  "peer_id": "github.com-tyvt-skills",
  "version": 10,
  "memory_type": "preferences"
}
-->