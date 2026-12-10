# Summary
On 2026-12-10, the user decided that retrofitting changed_files into the 405 historical decision memories should be ranked after the bug_root_cause A/B validation and done only if that validation confirms the field's value; because decisions can span many files, only decisions with no more than 10 changed files should be backfilled and decisions spanning too many files should be skipped to avoid noisy fields.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...这件事的价值在于：它回答的是“你的工具到底有没有让记忆变好”这个根本问题，而不是继续堆功能。

如果验证有效，再考虑 405 条 decision retrofit
你提到那 405 条已入库的 decision 是历史基线，没有 changed_files。如果上面的小规模验证显示这个字段确实有用，那么 retrofit 就是一个合理的后续动作。但注意：decision 和 bug_root_cause 的性质不同。decision 的 changed_files 可能跨度很大（一次架构决策可能涉及几十个文件），过滤的价值不如 bug_root_cause 那么直接——后者通常聚焦在少量修复文件上。

所以 retrofit 的优先级应该排在 bug_root_cause 验证之后，而且做的时候可以考虑只补那些 changed_files 数量在合理范围内的 decision（比如 ≤10 个文件的），对涉及文件过多的 decision 不做补全，避免引入噪音字段。

<!-- MEMORY_FIELDS
{
  "event_name": "retrofit_scope_decision",
  "goal": "Limit decision retrofit scope",
  "summary": "On 2026-12-10, the user decided that retrofitting changed_files into the 405 historical decision memories should be ranked after the bug_root_cause A/B validation and done only if that validation confirms the field's value; because decisions can span many files, only decisions with no more than 10 changed files should be backfilled and decisions spanning too many files should be skipped to avoid noisy fields.",
  "ranges": "9-11",
  "source_extraction_id": "a4ec3c0af674436f93208d564eb6d903",
  "version": 1,
  "memory_type": "events"
}
-->