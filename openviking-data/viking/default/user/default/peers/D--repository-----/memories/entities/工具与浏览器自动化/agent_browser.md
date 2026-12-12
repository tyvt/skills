# Agent Browser 浏览器自动化工具
agent-browser 是面向 AI 代理的浏览器自动化 CLI，通过 CDP 驱动 Chrome/Chromium，并提供可访问性树快照与紧凑 @eN 元素引用。

## 安装与会话
- 安装命令是 `npm i -g agent-browser && agent-browser install`。
- 首次命令前用 `agent-browser session id --scope worktree --prefix task` 获取稳定会话名，并在每条命令加 `--session <name>`；默认匿名会话会被多个代理共享，可能接管或导航走他人的页面。
- 使用前应从 CLI 加载实际工作流：`agent-browser skills get core`；特殊场景加载 electron、slack、dogfood、derive-client、webmcp-gen、modern-web-guidance、vercel-sandbox、protected-vercel-deployments、agentcore 等专门技能，也可用 `agent-browser skills list` 查看可用技能。

## 核心循环
- 基本循环是 `agent-browser open <url>`、`agent-browser snapshot -i`、`agent-browser click @e3`、页面变化后重新 snapshot；同一文档更新后仍存在的元素保留 @eN 引用。
- 优先使用快照；只有在用户要求或 DOM 无法表达（如 canvas）时截图。不要用截图判断元素是否存在或页面是否加载完成；缺失元素时用 `wait --text` 或 `wait @eN` 后重快照。
- 若 open 暴露与已授权任务匹配的 WebMCP 工具，优先使用它，可用 `agent-browser webmcp list <tool> --frame <frame-id> --json` 获取 schema。

## 截图与验证
- `agent-browser screenshot [path]` 默认只截视口；前端验证证据必须截整页：`agent-browser screenshot --full <path>`。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository-----",
  "category": "工具与浏览器自动化",
  "name": "agent_browser",
  "source_extraction_id": "7eee50336c694f74827ad8409414bd3a",
  "version": 1,
  "memory_type": "entities"
}
-->