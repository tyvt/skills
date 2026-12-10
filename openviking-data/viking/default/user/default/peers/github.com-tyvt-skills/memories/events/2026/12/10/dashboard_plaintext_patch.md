# 摘要
# Summary
On 2026-11-25, api.py was patched with exact source-line replacements, avoiding tool-masked lines 137, 139, and 328, so the dashboard state endpoint returned plaintext passwords read from the DB.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...==219==
# Summary
On 2026-11-25 api.py was patched with exact source-line replacements, avoiding the tool-masked lines 137/139/328, so the dashboard state endpoint returns plaintext passwords read from the DB.
# 2026-11-25 (Wednesday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: Migration succeeded (backup, 10 refs fixed, 5 accounts added/1 updated). Now patching api.py with exact source-line replacements (avoiding redacted lines).
**assistant [peer=github.com-tyvt-skills]**: Now update selftest to the approved new design (plaintext in state intended per `index.html:57`; stale portal/local + port assertions).


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "dashboard_plaintext_patch",
  "goal": "Patch dashboard passwords",
  "summary": "On 2026-11-25, api.py was patched with exact source-line replacements, avoiding tool-masked lines 137, 139, and 328, so the dashboard state endpoint returned plaintext passwords read from the DB.",
  "ranges": "92-95",
  "source_extraction_id": "fc2a4516bbdd4beebb4baefe9428e670",
  "version": 1,
  "memory_type": "events"
}
-->