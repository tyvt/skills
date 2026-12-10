# Agent 浏览器


# Agent Browser
Agent Browser 是面向 AI 的快速浏览器自动化 CLI。

## 能力
- 提供浏览器控制命令：open、read、click、type、fill、press、hover、focus、select、drag、upload、download、scroll、wait、screenshot、PDF、snapshot 与 eval。
- 支持导航、元素查找、鼠标操作、cookies、认证配置、Chrome 配置、网络路由、请求检查、HAR 录制、代理以及忽略 HTTPS 错误设置。

## 技能与设置
- 随附版本匹配的技能；核心指南通过 agent-browser skills get core 加载，专项技能涵盖 Electron、Slack、探索性测试、Vercel 部署与云浏览器供应商。
- agent-browser open 启动浏览器，可选地导航到某个 URL；未提供协议时会前置 https://，并支持在导航前暂存状态。

## 配置
- 发现的配置文件是 C:\Users\Administrator\.agent-browser\config.json。
- 浏览器引擎包括 chrome、lightpanda 与实验性的 obscura。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "software_tool",
  "name": "agent_browser",
  "source_extraction_id": "d83c0ece80de4d93a808042d67461f4d",
  "version": 1,
  "memory_type": "entities"
}
-->