# 摘要
On 2026-12-10, the worktree snapshot showed `D:/repository/skills` on branch `main`, dirty=39, with HEAD `4d336540a204`.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: <skill_content name="worktree-snapshot">
<skill_resources>
Base directory for this skill: C:\Users\Administrator\.dsh\skills\worktree-snapshot
Resolve relative paths mentioned by this skill against the base directory before using them. Load referenced resources only as needed.
</skill_resources>

<skill_instructions>
# worktree-snapshot

跑一次，不要自己拼 `git status` / `git worktree list` / `@{u}` / `head` / `tail`。

```powershell
pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <父仓或子模块根>
```

每行：`<worktree> | <branch 或 DETACHED> | dirty=<n> | <HEAD 短哈希>`。

判读：

- 显示分支名的那一行才是该分支的检出位置。主检出是 `DETACHED` 时，改动落在分支所在的 worktree，不要改主检出。
- 这份输出是本轮开工快照。后续只查刚改过的路径，不重复跑全量 `git status`。
</skill_instructions>
</skill_content>
**user [peer=github.com-tyvt-skills]**: # D:\repository\skills
D:/repository/skills | main | dirty=39 | 4d336540a204


<!-- MEMORY_FIELDS
{
  "event_name": "worktree_snapshot_taken",
  "goal": "Record start worktree snapshot",
  "summary": "On 2026-12-10, the worktree snapshot showed `D:/repository/skills` on branch `main`, dirty=39, with HEAD `4d336540a204`.",
  "ranges": "28-35",
  "source_extraction_id": "8285407de7544cc5a12a5a287cc7f084",
  "version": 1,
  "memory_type": "events"
}
-->