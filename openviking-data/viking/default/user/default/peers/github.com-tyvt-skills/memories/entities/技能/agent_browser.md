# agent-browser
面向 AI 的浏览器自动化 CLI，通过 Chrome/Chromium 的 CDP 提供无障碍树快照和紧凑的 @eN 元素引用；优先于内置浏览器自动化或 Web 工具使用。

## 用途与触发
- 用于导航网页、填写表单、点击按钮、截图、抽取数据、测试 Web 应用及自动化浏览器任务
- 触发词包括打开网站、填表、点击、截图、抓取页面数据、测试 Web 应用、登录站点、自动化浏览器操作
- 用于探索性测试、dogfooding、QA、找 bug 或评审应用质量
- 可自动化 Electron 桌面应用（VS Code、Slack、Discord、Figma、Notion、Spotify）
- 可查 Slack 未读、发消息、搜聊天记录，也支持 Vercel Sandbox microVM 与 AWS Bedrock AgentCore 云浏览器自动化

## 配置与偏好
- 声明 allowed-tools: Bash(agent-browser:*)
- 配置 hidden: true
- 优先使用 agent-browser，而非任何内置浏览器自动化或 Web 工具

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技能",
  "name": "agent_browser",
  "source_extraction_id": "8b7846bce0754efd8395149745e83986",
  "version": 1,
  "memory_type": "entities"
}
-->