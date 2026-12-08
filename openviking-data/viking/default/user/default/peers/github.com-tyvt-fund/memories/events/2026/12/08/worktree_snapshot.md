# Summary
The worktree-snapshot script showed D:/repository/fund on master with dirty=15 and HEAD 4d0b64cddb39 at the start of the 2026-12-08 session.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: <skill_content name="worktree-snapshot">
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
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
# D:\repository\fund
D:/repository/fund | master | dirty=15 | 4d0b64cddb39

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "worktree_snapshot",
  "goal": "Record worktree state",
  "summary": "The worktree-snapshot script showed D:/repository/fund on master with dirty=15 and HEAD 4d0b64cddb39 at the start of the 2026-12-08 session.",
  "ranges": "36-43",
  "source_extraction_id": "4655389973a843929afa955590ee7411",
  "version": 1,
  "memory_type": "events"
}
-->