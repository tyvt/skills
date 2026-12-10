# 摘要
- Prefers to allow time for background OpenViking writebacks over many entries; up to 45 sequential read/write operations can remain running, so polls until completion and collects output before finalizing.
- Notes that the apply loop can make three `ov` CLI calls per memory and take over ten minutes without progress output; absence of errors during polling means it is still progressing.
- Uses the per-item audit log to gauge progress when `ov write --wait` or a background apply script stays silent until all writes finish.
- If OllamaException blocks apply, kills the job, restores the service, and reruns apply without reselecting or overwriting `result.json`; embedding rebuild disconnects can self-recover when health checks and a direct embedding test pass.
- On Windows/MSYS, writes helper output directly to UTF-8 files and reads those files instead of relying on console stdout because redirects can drop Chinese lines and GBK consoles can display garbled Chinese even when files are UTF-8.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "openviking_apply",
  "source_extraction_id": "a8c29f1ae6ce4b0ca5eb7784d827236a",
  "version": 1,
  "memory_type": "preferences"
}
-->