# 编排器网关

编排器网关是本地大模型编排服务，用于把批量任务按工具类型路由到不同模型池，服务地址为 http://127.0.0.1:3425/v1。

## 用途
- 大批量任务（如 56.7 万字符翻译）按批量扇出规则走模型池，避免主控逐篇消耗 token
- 真实执行只在 orchestrate op:"full" 路径发生，op:"tool" 仅做纯文本补全

## 文本与代码工具
- file_reader：整理已提供文本，auto/hy4flash-free → workbuddy/hy4flash-free
- code_editor：生成/修改代码，cursor/composer-2.5 → workbuddy/hy4flash-free → auto/hy4flash-free
- code_edit_with_signal：需验证的代码任务，workbuddy/kimi-k3.1-pro → cursor/composer-2.5 → workbuddy/hy4flash-free
- planner：复杂任务规划与推理，workbuddy/hy4flash-free → auto/hy4flash-free → workbuddy/hy4flash
- image_analyst：图像视觉理解，auto/hy4flash-free → workbuddy/hy4flash-free

## 审查与辅助工具
- security_guard / security_guard_fast：审查 pwsh 与写库参数，仅输出 JSON
- summarizer：汇总各步骤结果为最终答复，workbuddy/hy4flash-free → auto/hy4flash-free
- plan_reviewer / verifier：高级方案审核与结果验证，cursor/grok-4.7@256k → workbuddy/hy4flash-free → auto/hy4flash-free
- git：本地只读 Git 摘要，不经模型，默认 git status --short 与 git diff --stat
- pwsh：自然语言转单条 PowerShell 命令并执行，每步只做一件事

## 使用约束
- Git 状态用 git 工具，不要用 pwsh 跑 git status/diff/pull/rebase
- 不要用 pwsh 做 git push --force、reset --hard、删库或递归强删


<!-- MEMORY_FIELDS
{
  "category": "工具与服务",
  "name": "orchestrator_gateway",
  "source_extraction_id": "61d155e2a11c4bc48c5dcd8c85cfa8f3",
  "version": 1,
  "memory_type": "entities"
}
-->