
- `eslint --fix` 只修复新增的行；之后检查 `git diff`，防止误改历史行；从一开始就用项目风格写新代码，以避免使用 `--fix`。
- 不再重复询问用户已经确认过的方案选择（合并交互确认）。
- 当 `plan_review` 连续多轮获得 grok PASS（0 个 P0）时，主动停止循环并置 `review_override: true` 交用户确认，避免在验证路径上浪费 token。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "code_change_review",
  "source_extraction_id": "7f7eb3911112412b8e0c07cf29567ff3",
  "version": 1,
  "memory_type": "preferences"
}
-->