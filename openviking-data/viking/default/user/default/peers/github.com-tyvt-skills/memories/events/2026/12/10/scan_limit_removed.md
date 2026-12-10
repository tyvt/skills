# Summary
On 2026-12-10, extract_decisions.py was updated to remove the `-n 200` commit cap from process_repo's git log call, while --limit remained the per-repository decision cap and defaulted to 20.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...146:
147: def process_repo(name, path, dry, limit, state):
148:     written = skipped = 0
149:     log = _git(path, "log", "--pretty=format:%H%x1f%ad%x1f%s%x1f%b%x1e",
150:                "--date=short", "-n", "200")
151:     for rec in log.split("\x1e"):

(Showing lines 146-151 of 245. Use offset=152 to continue.)
</content>
**assistant [peer=github.com-tyvt-skills]**: 改动极小（去掉扫描上限一行）+ 命令行放开每仓 limit。先改代码：
**user [peer=github.com-tyvt-skills]**: The file D:\repository\skills\scripts\memory-pipeline\extract_decisions.py has been updated successfully.
**assistant [peer=github.com-tyvt-skills]**: `--limit` 默认 20（`MAX_PER_REPO`），命令行传大值放开。先静态检查 + selftest，再全量重跑（这次扫全历史 commit，1934 条决策，写入量大、耗时长，后台跑）。

<!-- MEMORY_FIELDS
{
  "event_name": "scan_limit_removed",
  "goal": "remove commit scan cap",
  "summary": "On 2026-12-10, extract_decisions.py was updated to remove the `-n 200` commit cap from process_repo's git log call, while --limit remained the per-repository decision cap and defaulted to 20.",
  "ranges": "52-56",
  "source_extraction_id": "b4924477ff4d4a2fa22003ae7f6bd05e",
  "version": 1,
  "memory_type": "events"
}
-->