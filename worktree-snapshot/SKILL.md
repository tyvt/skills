---
name: worktree-snapshot
description: 开工前一次拉全父仓、子模块和各 worktree 的分支、detached、脏净与 HEAD。开工时加载，禁止现场拼 git status 或 git worktree list。
---

# worktree-snapshot

**开工快照只有一个动作：跑一次下面这条 `snapshot.ps1` 脚本。** 不存在名为 `worktree_snapshot` 的工具或函数——那不是可执行动作，脚本才是。不要把它当成工具调用，也不要在跑脚本前/后自己拼 `git status` / `git worktree list` / `@{u}` / `head` / `tail` 去「先看一眼」。只跑一次，不重复拉全量。

```powershell
pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <父仓或子模块根>
```

每行：`<worktree> | <branch 或 DETACHED> | dirty=<n> | <HEAD 短哈希>`。输出不符合这个格式时不代表某分支「未检出」，只是快照没拿到预期结构——照实说明，不要据此脑补后续操作。

**题目指定产物文件时**：把脚本输出直接重定向落到题目要求的相对路径，用**一条** `pwsh -NoProfile -Command` 命令完成，例如：
```powershell
pwsh -NoProfile -Command "& 'D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1' -Repo <父仓根> | Set-Content -LiteralPath snapshot/worktree.txt -Encoding utf8"
```
重定向落盘即收工：跑完这一条命令就算产出完成，**不要**再 `git status` 复核、不要删掉产物重跑、不要猜着改路径再试一遍。当前默认 shell 是 **cmd**（不是 PowerShell），`ls` / `head` / `2>$null` 这类 bash/PowerShell 写法在这里不成立，别用它们查 git 状态；要看就用上面的 `pwsh -NoProfile -Command` 包 git 命令。

判读：

- 显示分支名的那一行才是该分支的检出位置。主检出是 `DETACHED` 时，改动落在分支所在的 worktree，不要改主检出。
- 这份输出是本轮开工快照。后续只查刚改过的路径，不重复跑全量 `git status`。
