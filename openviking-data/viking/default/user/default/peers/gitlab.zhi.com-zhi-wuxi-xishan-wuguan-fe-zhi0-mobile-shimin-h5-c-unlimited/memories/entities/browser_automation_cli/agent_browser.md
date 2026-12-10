# Agent 浏览器


# Agent Browser
Agent Browser 是一个面向 AI agent 的快速浏览器自动化 CLI，通过 CDP 控制 Chrome 或 Chromium。

## 描述
- 它提供无障碍树快照和紧凑的 `@eN` 元素引用。
- 其 skill 资源使用基目录 `C:\Users\Administrator\.` 和相对路径 `dsh\skills\agent-browser`。
- skill 文件只是发现用的桩，不是使用指南。

## 安装与工作流
- 通过 `npm i -g agent-browser && agent-browser install` 安装。
- 将 skill 中提到的相对路径基于 `C:\Users\Administrator\.` 解析。
- 仅按需加载引用的资源。
- 运行任何 `agent-browser` 命令前，先用 `agent-browser skills get core` 加载工作流。
- 核心指南以参考表格结尾；仅在需要全部参考内容时才使用 `agent-browser skills get core --full`。

## 专用 skill
- `agent-browser skills list` 显示已安装版本上所有可用内容。
- `electron` 涵盖 VS Code、Slack、Discord、Figma 等 Electron 桌面应用。
- `slack` 涵盖 Slack 工作区自动化。
- `dogfood` 涵盖探索性测试、QA 和 bug 排查。
- `derive-client`、`webmcp-gen` 和 `modern-web-guidance` 分别涵盖由 HAR 派生的 API 客户端、WebMCP 工具和 Modern Web Guidance 校验。

## 截图与版本
- 默认的 `agent-browser screenshot [path]` 只捕获视口内容，不捕获首屏以下或可见窗口之外的内容。
- 对于 bug、UI 修复、部署检查等前端验证证据，务必捕获整页。
- `vercel-sandbox` 涵盖在 Vercel Sandbox 微虚拟机内运行的 agent-browser。
- `protected-vercel-deployments` 涵盖访问受保护的 Vercel 部署。
- `agentcore` 涵盖 AWS Bedrock AgentCore 云端浏览器；CLI 提供与已安装版本匹配的 skill 内容，桩文件在各版本间不会变化。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "category": "browser_automation_cli",
  "name": "agent_browser",
  "source_extraction_id": "f48bc41d80d04715887fc36cfdaa06ce",
  "version": 1,
  "memory_type": "entities"
}
-->