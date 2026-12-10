# Agent Browser 技能
Agent-browser 是一个面向 AI agents 的快速浏览器自动化 CLI，它通过 CDP 驱动 Chrome/Chromium，并使用 accessibility-tree snapshots 和紧凑的 @eN element refs。

## 设置与发现
- 使用 `npm i -g agent-browser && agent-browser install` 安装。
- 技能基础目录是 `C:\Users\Administrator\.`；引用的相对路径是 `dsh\skills\agent-browser`，因此应相对于该基础目录解析相对路径。
- 提供的 `agent-browser` skill 文件是 discovery stub，而不是 usage guide；仅在需要时加载引用的资源。
- 在运行任何 `agent-browser` 命令之前，使用 `agent-browser skills get core` 加载实际 workflow；core 指南末尾有一个参考表，而 `agent-browser skills get core --full` 要大数倍，仅当需要每一条参考时才应使用。
- CLI 提供与已安装版本匹配的 skill 内容，而 stub 只指向 `skills get core`。

## 专用技能
- 专用命令包括用于 VS Code、Slack、Discord 和 Figma 等 Electron 桌面应用的 `agent-browser skills get electron`，以及用于 Slack workspace automation 的 `agent-browser skills get slack`。
- 其他专用命令包括用于 exploratory testing、QA 和 bug hunts 的 `dogfood`；用于录制 HAR 并派生独立 API client 的 `derive-client`；用于构建和验证 WebMCP tools 的 `webmcp-gen`；以及用于应用 Modern Web Guidance 并验证页面的 `modern-web-guidance`。
- 部署/浏览器 skill 包括用于 Vercel Sandbox microVMs 的 `vercel-sandbox`、用于受保护的 Vercel deployments 的 `protected-vercel-deployments`，以及用于 AWS Bedrock AgentCore cloud browsers 的 `agentcore`；运行 `agent-browser skills list` 可查看所安装版本上所有可用内容。

## 截图
- `agent-browser screenshot [path]` 默认只捕获 viewport，不会捕获首屏下方或可见窗口之外的内容。
- 对于 bug、UI 修复和部署检查等前端验证证据，始终使用 `agent-browser screenshot --full` 捕获整页。

## Sessions and Core Loop
- Before the first command, get a stable task session name with `agent-browser session id --scope worktree --prefix task`, then pass `--session <name>` on every command.
- The default unnamed session is one browser shared with every other agent and persists across conversations; avoid it so you do not take over another agent's page.
- Core loop: `agent-browser open <url>`, `agent-browser snapshot -i` to list interactive elements with `@eN` refs, `agent-browser click @eN`, then re-snapshot after each page change.
- Prefer snapshots over screenshots; take a screenshot only when the user asks or for content the DOM cannot represent, such as a canvas.
- When several sessions share one Chrome over `--cdp <port>`, add `--pin-tab` so each session keeps its own tab.

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "agent_browser_skill",
  "source_extraction_id": "c104aa9aeb0a4d168cd8c69d03b13cfb",
  "version": 2,
  "memory_type": "entities"
}
-->