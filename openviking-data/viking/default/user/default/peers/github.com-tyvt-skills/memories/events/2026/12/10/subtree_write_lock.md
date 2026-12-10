# 摘要
On 2026-12-10, a trial `ov write` to `viking://user/default/memories/entities/bug_root_cause/_probe-hop4.md` failed because the resource was busy, confirming the subtree was still locked; an earlier CLI form also failed because `ov write` did not accept `--file`.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: 先探针写入一条，确认子树是否仍 busy。
**user [peer=github.com-tyvt-skills]**: ov write viking://user/default/memories/entities/bug_root_cause/_probe-hop4.md --file C:\Users\Administrator\AppData\Local\Temp\tmptuls4f.tmp --mode replace

Usage: ov.exe write <uri>
Try: ov.exe write --help

╭─ Command Error ──────────────────────────────────────────────────────╮
│ Unexpected argument: --file.                                         │
╰──────────────────────────────────────────────────────────────────────╯

Next:
  ov.exe write --help  Show this command's help
**user [peer=github.com-tyvt-skills]**: Error: Error executing tool write: resource is busy and cannot be written now: viking://user/default/memories/entities/bug_root_cause/_probe-hop4.md


<!-- MEMORY_FIELDS
{
  "event_name": "subtree_write_lock",
  "goal": "confirm subtree still busy",
  "summary": "On 2026-12-10, a trial `ov write` to `viking://user/default/memories/entities/bug_root_cause/_probe-hop4.md` failed because the resource was busy, confirming the subtree was still locked; an earlier CLI form also failed because `ov write` did not accept `--file`.",
  "ranges": "129-134",
  "source_extraction_id": "dcb8fa0b6b8042968028f6322cb50683",
  "version": 1,
  "memory_type": "events"
}
-->