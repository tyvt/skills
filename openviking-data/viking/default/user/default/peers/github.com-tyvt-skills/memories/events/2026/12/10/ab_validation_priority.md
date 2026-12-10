# Summary
On 2026-12-10, the user directed that a small-scale A/B validation of changed_files' retrieval value be done first: select 3-5 representative repositories (for example, one frontend, one backend, and one config-intensive), run the same bug-root-cause query with and without changed_files, and keep the field in full extraction only if recall is noticeably more relevant; if the difference is small, the priority of the earlier rename-parsing work should be re-evaluated.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: 优先做：小规模 A/B 验证 changed_files 的实际价值
你已经在单仓小批中确认 changed_files frontmatter 落库成功，verify_failed=0。下一步应该选 3–5 个有代表性的仓库（比如一个前端、一个后端、一个配置密集型的），对已经提取的 bug_root_cause 记忆做一次检索对比：同一个查询，带 changed_files 过滤和不带过滤，召回结果的相关性有没有可感知的差异。

具体操作可以很简单：挑一条你知道答案的 bug 根因记忆，用 ov find 分别跑两次——一次不加 changed_files 条件，一次加上（如果 OpenViking 的检索支持按 frontmatter 过滤的话；如果不支持，就人工比对召回列表里哪条更接近目标）。如果带 changed_files 的召回明显更准，那这个字段值得在全量提取时保留；如果差异不大，那你之前花在 rename 解析上的功夫可能需要重新评估优先级。...
...
**assistant [peer=github.com-tyvt-skills]**: 先摸清库里已有多少 `bug_root_cause` 记忆、`ov find` 是否支持按 frontmatter 过滤，再挑 3–5 个代表性仓库做 A/B 对比。

<!-- MEMORY_FIELDS
{
  "event_name": "ab_validation_priority",
  "goal": "Validate changed_files retrieval value",
  "summary": "On 2026-12-10, the user directed that a small-scale A/B validation of changed_files' retrieval value be done first: select 3-5 representative repositories (for example, one frontend, one backend, and one config-intensive), run the same bug-root-cause query with and without changed_files, and keep the field in full extraction only if recall is noticeably more relevant; if the difference is small, the priority of the earlier rename-parsing work should be re-evaluated.",
  "ranges": "6-8,12",
  "source_extraction_id": "a4ec3c0af674436f93208d564eb6d903",
  "version": 1,
  "memory_type": "events"
}
-->