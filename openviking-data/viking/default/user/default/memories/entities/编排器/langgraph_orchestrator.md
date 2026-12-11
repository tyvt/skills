# langgraph-orchestrator
DSH 本地 Python/LangGraph 编排器项目，经 dsh-orchestrator 插件的 orchestrate 工具调用，模型调用走本机 magpie 网关 127.0.0.1:3425；2026-11-29T07:52:05+08:00 复核 valid（文件存在、路径吻合、证据齐全、无矛盾，按现状一致）。

## 模型池（2026-11-12 实测）
- planner（规划推理）：workbuddy/hy3 → cursor/grok-4.7@256k；pwsh（自然语言→命令）：workbuddy/deepseek-v4.1-flash → auto/hy3。
- file_reader（摘要器，无磁盘读取权限，真实读文件走 pwsh）：auto/deepseek-v4.1-flash → workbuddy/glm-5.3-flash → workbuddy-ai/hy3 → cursor/deepseek-v41-flash-1017。
- code_editor（写代码）与 code_edit_with_signal（2026-11-13 新增，带验证信号编辑，刻意排除峰时 glm 提首）：降级链均为 cursor/composer-2.5 → workbuddy/glm-5.3-flash → auto/deepseek-v4.1-flash。
- image_analyst（看图）：cursor/deepseek-v41-flash-1017 → auto/deepseek-v4.1-flash；security_guard（审查写操作）：cursor/grok-4.7@256k；security_guard_fast：workbuddy/deepseek-v4.1-flash。

## 工具与模型池（2026-12-11 op:list 实测）
- 网关 `http://127.0.0.1:3425/v1`；planner（复杂规划推理）：workbuddy/hy4flash-free → auto/hy4flash-free → workbuddy/hy4flash；file_reader（摘要已提供文本、无磁盘读取，读文件用 pwsh Get-Content）：auto/hy4flash-free → workbuddy/hy4flash-free。
- code_editor（纯文本写码、无磁盘读写）：cursor/composer-2.5 → workbuddy/hy4flash-free → auto/hy4flash-free；code_edit_with_signal（有可执行验证手段的编辑，不适用纯片段/改写/格式化/解释）：workbuddy/kimi-k3.1-pro → cursor/composer-2.5 → workbuddy/hy4flash-free。
- image_analyst（看图）：auto/hy4flash-free → workbuddy/hy4flash-free；security_guard（审查 pwsh/写库参数，只输出 JSON）：workbuddy/kimi-k3.1-pro → workbuddy/hy4flash-free；security_guard_fast（写操作一审，只输出 JSON）：workbuddy/hy4flash-free。
- summarizer（node_summarize 汇总）：workbuddy/hy4flash-free → auto/hy4flash-free；plan_reviewer（严格审 Markdown 计划、只输出 JSON，plan_review op 用、不进规划工具列表）：cursor/grok-4.7@256k → workbuddy/hy4flash-free → auto/hy4flash-free；verifier（核对执行证据、只输出 JSON，node_verify 专用）：cursor/grok-4.7@256k → workbuddy/hy4flash-free → auto/hy4flash-free。
- git（本地只读 Git 摘要、不经模型）：默认仅 git status --short 与 git diff --stat、超 20 行截断，rebase/stash 冲突只返回冲突文件名与 Conflict detected，禁用于 pull/rebase/push；pwsh（自然语言→单条 PowerShell 命令并执行）：适用于查看目录、跑 Python 单测读失败；Git 状态改用 git 工具、不用本工具跑 git status/diff/pull/rebase；每步只做一件事，禁做 git push --force、reset --hard、删库或递归强删。

## 运行与执行异常
- op=full 完整编排为规划→分派→汇总、逐模型降级链运行；真实 pwsh 执行仅在 op=full 的 graph 路径（_run_pwsh + security_guard）。
- op=tool 仅做文本加工（摘要/改写/判读），不执行命令；误用其跑 pwsh 会导致构建不执行（2026-11-12 session-26c1c52d 实证）。
- 成本记录写于项目目录 `langgraph-orchestrator\.sessions\session-*.costs.jsonl`（非 `~/.dsh/sessions`）；2026-11-12 实测 op=full：plan→grok-4.7、execute→glm-5.3-flash、summarize→glm-5.3-flash，token 明细落盘。
- 56 条真实调用中 workbuddy-ai/hy3 与 free hy3 均 0 次，hy3 12% 命中率告警在本编排器不成立；真正成本大户是 cursor/grok-4.7@256k 规划；config.yaml 已备份为 .bak-20261112-modelpool。
- 2026-12-11 orchestrator `op:full` 连续多次返回"编排失败"/`Error: orchestrator: 编排失败`，其间出现 `Error: dbx: tool not found`；即使网关健康、`op:list` 能列出工具，full 执行仍失败，assistant 推测复杂 prompt 可能是诱因，可简化请求或按已知精确文件路径直接窄读兜底；2026-12-11 OpenViking 服务健康（service initialized, storage: VikingFS）。

## 配置调优与计划审批
- 2026-11-12 config.yaml 超时调优：pwsh_timeout 30→180（build 不再必然超时）、code_editor/planner 单请求 300→120（故障转移更快）、request_timeout 120→90。
- 新增 op:plan_review：reviewer 池首选 cursor/grok-4.7@256k，由 src/api.py 的 run_plan_review + jsonbridge 分支实现；与 dsh/plan-gate 插件配合：欠完整计划→reject/46，完整计划→pass/78（grok-4.7 实测）。
- 2026-11-13 改造 plan_review 为 P0/P1/P2 分级制：仅 P0（阻断落地）reject，P1/P2 仅提示，score 不参与判定，灰度区按 P1 待人确认，security_guard 独立兜底。
- 改造涉及 src/api.py 的 _PLAN_REVIEW_SYSTEM 与 _normalize_review、dsh/orchestrator/lib/index.js 的 renderPlanReview，新增 tests/test_plan_review_p0.py（6/6 通过）。


<!-- MEMORY_FIELDS
{
  "category": "编排器",
  "name": "langgraph_orchestrator",
  "source_extraction_id": "d39df88339f2443bbed625add1cc6deb",
  "version": 11,
  "memory_type": "entities"
}
-->