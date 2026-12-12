# Summary
用户于 2026-12-11 请求将技能 A/B 对照测试从 3 个试点扩展到全量 30 个 skill。此前试点以离线 A/B 对照测了 worktree-snapshot、vite-build-profiler、token-frugal 共 36 次调用，结论为 worktree-snapshot 有效、token-frugal 有效但偏重、vite-build-profiler 方向对但未测准、反例误触发净增全为 0，报告在 skill-ab-bench/REPORT-pilot.md。助手说明扩展需先修改 runner 支持卡集参数、新建约 60 张卡、跑约 360 次调用，并须先出计划送审。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: 扩到全量 30 个
**assistant [peer=github.com-tyvt-skills]**: 扩到全量要改脚本（runner 支持卡集参数）+ 新建 60 张卡 + 跑 360 次调用，属于新范围的实现，按规则先出计划送审。第一步先拿准"30 个"的确切名单——以 `~/.dsh/skills` 的在册 junction 为准，不靠记忆里的数字。

<!-- MEMORY_FIELDS
{
  "event_name": "全量技能A/B测试扩展请求",
  "goal": "扩展全量测试",
  "summary": "用户于 2026-12-11 请求将技能 A/B 对照测试从 3 个试点扩展到全量 30 个 skill。此前试点以离线 A/B 对照测了 worktree-snapshot、vite-build-profiler、token-frugal 共 36 次调用，结论为 worktree-snapshot 有效、token-frugal 有效但偏重、vite-build-profiler 方向对但未测准、反例误触发净增全为 0，报告在 skill-ab-bench/REPORT-pilot.md。助手说明扩展需先修改 runner 支持卡集参数、新建约 60 张卡、跑约 360 次调用，并须先出计划送审。",
  "ranges": "11-12",
  "source_extraction_id": "066ce44544f0448f9ece7e267d69e4c4",
  "version": 1,
  "memory_type": "events"
}
-->