# worktree-snapshot
DSH 技能仓库中的 Git worktree 开工快照 Skill，位于 D:\repository\skills\worktree-snapshot\SKILL.md（19 行，797 字节），开工时加载一次以避免现场拼 git 命令。

## Description
- 用途：开工前一次拉全父仓、子模块和各 worktree 的分支、detached、脏净与 HEAD，禁止现场拼 git status / git worktree list / @{u} / head / tail
- 实现：调用 scripts\snapshot.ps1 -Repo <父仓或子模块根>，每行输出格式为 `<worktree> | <branch 或 DETACHED> | dirty=<n> | <HEAD 短哈希>`
- 判读：显示分支名的那一行才是该分支的检出位置；主检出是 DETACHED 时改动落在分支所在的 worktree，不要改主检出
- 约束：这份输出是本轮开工快照，后续只查刚改过的路径，不重复跑全量 git status

## Relations
- 隶属 tyvt_skills 仓库，是 skill-ab-bench 的 3 个试点 skill 之一

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "程序",
  "name": "worktree_snapshot",
  "source_extraction_id": "79d9587dda504869bea0b14d1f74dcea",
  "version": 1,
  "memory_type": "entities"
}
-->