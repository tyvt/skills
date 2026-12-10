
# 多仓库分层记忆抽取流水线方案
本方案是一个规划文档，用于实现一条多仓库分层记忆抽取流水线。

## 身份
- 路径：`D:\plan\skills\session-96956cc5-1e10-46cd-bfef-7a76b20aadd6.md`。
- 会话：`session-96956cc5-1e10-46cd-bfef-7a76b20aadd6`。
- 方案键：`skills/session-96956cc5-1e10-46cd-bfef-7a76b20aadd6.md`。
- 方案 SHA-256：`ae9a4501652a728bd7c84285a37efd77b637ca964768b456bc9e0d2faf762198`。
- 初始 frontmatter 为 `status: draft`、`human_confirmed: false`、`risk: low` 和 `review_override: false`。

## 审核与决策
- 2026-12-10，审核通过，得分 83，P0=0，另有三项非阻断的 P1 问题。
- 审核使用 `workbuddy/hy4flash-free`。
- 2026-12-10，用户选择"提交并推送"作为提交方式。
- 2026-12-10，用户最终的"确认实施"选择取代了早先的"加强 P1 后实施"选择。
- 确认后，用审核的 `plan_sha256` 中的 `approved_sha256` 填入审批字段。

## P1 要求
- 在 Phase0 前确认 `write/search/add_resource` 端点、权限、仓库列表 schema 和 LLM 复用。
- 定义 webhook 幂等性：`commit_sha/decision_id` 唯一约束、raw upsert，以及并发重复投递的自测。
- 把校验扩展到平台和私有仓库、无 PR 或非 API 失败、召回遗漏和误报重复。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "planning_document",
  "name": "layered_memory_plan",
  "source_extraction_id": "8285407de7544cc5a12a5a287cc7f084",
  "version": 1,
  "memory_type": "entities"
}
-->