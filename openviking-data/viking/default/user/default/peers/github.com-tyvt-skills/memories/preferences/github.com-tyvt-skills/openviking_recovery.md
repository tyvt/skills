（技术记忆摘要。）

- When OpenViking at 127.0.0.1:1933 is unavailable, immediately run the openviking-autostart recovery flow instead of waiting for the OpenViking-Watchdog scheduled task.
- Confirm unavailability with one `/health` check; if it returns `"status":"ok"`, stop.
- Use a global mutex and a lock file to avoid double-starting with Watchdog or other sessions; if locked, only poll `/health` and do not start.
- If port 1933 is listening but `/health` fails three times, preserve the `server.log` tail, then restart `openviking-server.exe` in a controlled way.
- Start via `start-server.bat`, then wait up to 60s for port Listen and up to 60s for `/health` status ok; report for manual handling on timeout without retrying.
- Record recovery fields (detected_at, recovered_at, duration_ms, trigger, version) to OpenViking event memory, falling back to `~/.openviking/.autostart-history.log` with a note that the record was not stored in the database.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "openviking_recovery",
  "source_extraction_id": "6aef95c2295c48c4b1f75a4278e10cf3",
  "version": 1,
  "memory_type": "preferences"
}
-->