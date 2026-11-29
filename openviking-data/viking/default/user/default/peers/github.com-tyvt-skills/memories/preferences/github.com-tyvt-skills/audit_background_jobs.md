- Allow time for background OpenViking writebacks over many entries; 45 sequential read/write operations can remain running, so poll until completion and collect output before finalizing.
- The apply loop can make three `ov` CLI calls per memory and take over ten minutes without printing progress; absence of errors during polling means it is still progressing.
- When apply uses `ov write --wait`, per-item embedding can keep output silent until all writes finish, so use the per-item audit log to gauge progress.
- When a background apply script prints only at the end, inspect the per-item audit log it appends to in order to gauge progress before finalizing.
- If OllamaException blocks apply, kill the job, restore the service, and rerun apply without reselecting or overwriting `result.json`; embedding rebuild disconnects can self-recover when health checks and a direct embedding test pass.
- On Windows/MSYS setups, stdout redirect can drop Chinese lines and GBK consoles can display garbled Chinese even when files are UTF-8; write helper outputs directly to UTF-8 files and read those files instead of relying on console stdout.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_background_jobs",
  "source_extraction_id": "1e212bb62cbf453abfb2f19446624b1d",
  "version": 1,
  "memory_type": "preferences"
}
-->