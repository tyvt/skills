
# 资金工作流约束
资金工作流约束定义了在资金仓库上工作时获批的规划、前端验证和工具使用边界。

## 规划与审批
- 任何编辑或写回都需要已审核且 `human_confirmed` 的计划；计划放在 `D:/plan/fund/`，而非工作区 `.plan`；`plan_review` 使用 `plan_path`，旧的 sha `153128ccd0...` 已失效。
- `D:/plan/TEMPLATE.md` uses frontmatter `status: draft`, `human_confirmed: false`, `risk: low`, `review_override: false`, `session`, and `title`, followed by sections for background, evidence, implementation steps, risk/rollback, verification, and scope.
- 前端验证要求真实 agent-browser 验证，并在会话中用 present 附上截图证据、使用正斜杠绝对路径，且在提交或推送前获得用户确认；未经确认不得提交。
- 用户明确否决了历史日期语义，包括取用 `涨跌幅` 并套用到所有指数上的做法。

## 工具使用与产物处理
- 避免全仓 grep 和整文件读取； `output/backtest/trade_inception_present.html` 约 1.1 MB，因此使用窄范围 grep 或 offset/limit 读取。
- `agent-browser screenshot` 使用相对路径会在工作目录下解析；请在项目内生成截图后移动到 `$env:TEMP`,，或 cd 到 TEMP 后使用绝对路径。
- 提交方式问题不得在计划确认轮提出；前端计划须写明提交或推送前的 agent-browser 证据与用户确认。


<!-- MEMORY_FIELDS
{
  "category": "project_constraints",
  "name": "fund_workflow_constraints",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_id": "5041107f8a6541a483f48814d65cbed4",
  "version": 3,
  "memory_type": "entities"
}
-->