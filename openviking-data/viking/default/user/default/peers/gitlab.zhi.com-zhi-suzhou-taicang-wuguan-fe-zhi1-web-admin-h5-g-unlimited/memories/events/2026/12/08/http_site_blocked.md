# Summary
On 2026-12-08, an attempt to open an HTTP site after disabling HTTPS upgrades failed with net::ERR_BLOCKED_BY_CLIENT; after 60000 ms, the command moved to background job bash-24a1cdb66cff4775 and cancellation was requested.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\太仓G"; cwdSource="workingDirectory"]
✗ Navigation failed: net::ERR_BLOCKED_BY_CLIENT

[still running after 60000ms; moved to background job bash-24a1cdb66cff4775 ("禁用 HTTPS 升级后打开 HTTP 站点")]
Collect output with job_output, or stop the command with job_kill. job_kill terminates the whole process tree, including daemons this command started and left attached to it (an adb server, a dev-server watcher); stop such daemons on their own channel first, or start them detached, so a job kill cannot reach them. Daemon-like or long-lived work belongs in run_in_background from the start.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: requested cancellation of job bash-24a1cdb66cff4775

<!-- MEMORY_FIELDS
{
  "event_name": "http_site_blocked",
  "goal": "record blocked access",
  "summary": "On 2026-12-08, an attempt to open an HTTP site after disabling HTTPS upgrades failed with net::ERR_BLOCKED_BY_CLIENT; after 60000 ms, the command moved to background job bash-24a1cdb66cff4775 and cancellation was requested.",
  "ranges": "126-129,131",
  "source_extraction_id": "d83c0ece80de4d93a808042d67461f4d",
  "version": 1,
  "memory_type": "events"
}
-->