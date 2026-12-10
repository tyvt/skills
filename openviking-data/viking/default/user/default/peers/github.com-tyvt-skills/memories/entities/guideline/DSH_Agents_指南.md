# DSH Agents 指南
dsh/AGENTS.md 定义了该 peer 使用的 screenshot-inline verification gate。

## 验证门禁
- dsh/AGENTS.md:7 设置了 screenshot inline verification gate。
- 在 inlining screenshots 之前必须完成五项 self-checks。

## 路径规则
- Inline screenshot paths 必须锁定到 $env:TEMP。
- 路径必须使用 forward slashes 和 angle brackets，并采用 timestamp-based naming。
- 禁止使用 relative paths 和 attachments paths。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "guideline",
  "name": "dsh_agents_guidelines",
  "source_extraction_id": "e2f409bd407d469e808bee653001c5b7",
  "version": 1,
  "memory_type": "entities"
}
-->