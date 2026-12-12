# Summary
2026-12-11 确认采用独立离线 runner 做技能 A/B 测试：复刻 `run-bench.ps1` 的 `Invoke-PlannerCore`（第75-96行，system 注入 + curl 直连网关），A 组注入目标 skill 的 SKILL.md 正文、B 组不注入，同一任务卡、同一模型；试点 `worktree-snapshot`（高频）、`vite-build-profiler`（零调用）、`token-frugal`（易误触发）；落点新目录 `skill-ab-bench\`，与在用 `controller-bench`、junction、preset 完全隔离。用户已确认实施。
# 2026-12-11 (Friday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: 方案定稿。约束已经收敛清楚：**不碰 junction/preset，复刻 `run-bench.ps1` 的 `Invoke-PlannerCore`（第75-96行，system 注入 + curl 直连网关）做独立测试 runner**——A 组 system 注入目标 skill 的 SKILL.md 正文，B 组不注入，同一任务卡、同一模型跑，纯离线、完全不影响在用的功能。试点 3 个：`worktree-snapshot`（高频）、`vite-build-profiler`（零调用）、`token-frugal`（易误触发）。

这属于"实现"，按规则先出计划送审。我先拿计划所需的 sessionId 和 plan root。
...
**assistant [peer=github.com-tyvt-skills]**: 方案与底座都核实完毕。写计划文件（4 段式骨架），落点用独立新目录 `skill-ab-bench\`，与在用的 `controller-bench`、junction、preset 完全隔离。
...
**user [peer=github.com-tyvt-skills]**: {"answers":[{"id":"confirm","selected":["确认实施（推荐）"]}]}

<!-- MEMORY_FIELDS
{
  "event_name": "技能 AB 测试方案确认",
  "goal": "确认测试方案",
  "summary": "2026-12-11 确认采用独立离线 runner 做技能 A/B 测试：复刻 `run-bench.ps1` 的 `Invoke-PlannerCore`（第75-96行，system 注入 + curl 直连网关），A 组注入目标 skill 的 SKILL.md 正文、B 组不注入，同一任务卡、同一模型；试点 `worktree-snapshot`（高频）、`vite-build-profiler`（零调用）、`token-frugal`（易误触发）；落点新目录 `skill-ab-bench\\`，与在用 `controller-bench`、junction、preset 完全隔离。用户已确认实施。",
  "ranges": "0,12,36",
  "source_extraction_id": "c03c1216bc6c495ab4bdfb6a7e52ca79",
  "version": 1,
  "memory_type": "events"
}
-->