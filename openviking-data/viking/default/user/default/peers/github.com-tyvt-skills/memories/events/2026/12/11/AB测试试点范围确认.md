# Summary
2026-12-11，用户决定技能 A/B 全量扩展先以 5 个 skill 的 pilot 进行，而非直接扩到此前提出的全量 30 个 skill。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...com-tyvt-skills]**: 扩到全量 30 个
**assistant [peer=github.com-tyvt-skills]**: 扩到全量要改脚本（runner 支持卡集参数）+ 新建 60 张卡 + 跑 360 次调用，属于新范围的实现，按规则先出计划送审。第一步先拿准"30 个"的确切名单——以 `~/.dsh/skills` 的在册 junction 为准，不靠记忆里的数字。
**assistant [peer=github.com-tyvt-skills]**: The critique is correct and I'll redesign. Key constraint found: the current harness (`run-ab.ps1:60-82`) is pure-text `chat/completions` with no tool execution, and `controller-bench` has no real-execution harness either — so requirement #2 (real execution) needs a design decision. Let me check the plan scaffold before writing.
...
**user [peer=github.com-tyvt-skills]**: {"answers":[{"id":"env","selected":["搭建最小 agentic harness"]},{"id":"scope","selected":["先跑 5 skill pilot(推荐)"]},{"id":"commit","selected":["仅提交"]}]}

<!-- MEMORY_FIELDS
{
  "event_name": "AB测试试点范围确认",
  "goal": "确定试点范围",
  "summary": "2026-12-11，用户决定技能 A/B 全量扩展先以 5 个 skill 的 pilot 进行，而非直接扩到此前提出的全量 30 个 skill。",
  "ranges": "10-11,31",
  "source_extraction_id": "4513bc5735094e8f8b68715c74e8ebbe",
  "version": 1,
  "memory_type": "events"
}
-->