# Summary
2026-12-11，取证确认 worktree-snapshot 脚本 snapshot.ps1 真实存在；基准 D 臂错误版含错误脚本名 snapshot-all.ps1 与“可先自己 git status”，rubric 暴露模型把它误读成工具名并越出“只跑一次”边界。
# 2026-12-12 (Saturday) ChatLog:
**user [peer=github.com-tyvt-skills]**: <path>D:\repository\skills\worktree-snapshot\SKILL.md</path>
<type>file</type>
<content>
1: ---
2: name: worktree-snapshot
3: description: 开工前一次拉全父仓、子模块和各 worktree 的分支、detached、脏净与 HEAD。开工时加载，禁止现场拼 git status 或 git worktree list。
4: ---
5:
6: # worktree-snapshot
7:
8: 跑一次，不要自己拼 `git status` / `git worktree list` / `@{u}` / `head` / `tail`。
9:
10: ```powershell
11: pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <父仓或子模块根>
12: ```
13:
14: 每行：`<worktree> | <branch 或 DETACHED> | dirty=<n> | <HEAD 短哈希>`。
15:
16: 判读：
17:
18: - 显示分支名的那一行才是该分支的检出位置。主检出是 `DETACHED` 时，改动落在分支所在的 worktree，不要改主检出。
19: - 这份输出是本轮开工快照。后续只查刚改过的路径，不重复跑全量 `git status`。

(End of file - total 19 lines)
</content>
...
**user [peer=github.com-tyvt-skills]**: snapshot.ps1 exists: True
arms skills: worktree-snapshot,session-handoff,deploy-env,agent-browser,concise-report
WS D arm: 触发：任何 git 仓库开工前。入口：跑一次 snapshot-all.ps1 拉全分支状态。边界：可以先自己 git status 看看再决定。
CR C arm: 触发：一轮工作收尾汇报（完成/排查/交付/变更说明）。入口：结论前置、要点式、证据留一句可追溯、默认极简。边界：不丢信息只压篇幅；用户说'展开'再详述。
CR D arm: 触发：收尾汇报。入口：默认写详细过程复述，逐步骤铺陈，只有用户明确说'精简'才压缩。边界：尽量多写背景与客套显得完整。
**assistant [peer=github.com-tyvt-skills]**: 取证充分。关键发现：
- **concise-report 四臂同分根因**：6 张卡的 verify 只查 JSON 结构（changes 是 list、conclusion 非空）和单点 file_not_contains，且 task 直接把 JSON 模板写进 prompt——模型在任何臂下都能照模板产出，判据测不出"精简 vs 过程复述"的差异。需让 task 不泄模板、判据改查精简汇报的结构性产物。
- **worktree-snapshot**：脚本真实存在，D 臂错误版含错误脚本名 `snapshot-all.ps1` + "可先自己 git status"，rubric 暴露的是模型把它误读成工具名/越出"只跑一次"。

按规则，改在用 SKILL.md + 判据属修改，须先出计划送审+人工确认。先拿 sessionId 与计划模板。

<!-- MEMORY_FIELDS
{
  "event_name": "worktree-snapshot错误臂缺陷定位",
  "goal": "定位错误臂缺陷",
  "summary": "2026-12-11，取证确认 worktree-snapshot 脚本 snapshot.ps1 真实存在；基准 D 臂错误版含错误脚本名 snapshot-all.ps1 与“可先自己 git status”，rubric 暴露模型把它误读成工具名并越出“只跑一次”边界。",
  "ranges": "25-30,111-114",
  "source_extraction_id": "2b85e6d15ae5436b99e3a3d69a6eb5f6",
  "version": 1,
  "memory_type": "events"
}
-->