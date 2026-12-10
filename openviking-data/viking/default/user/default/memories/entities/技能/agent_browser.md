# agent-browser 浏览器自动化技能
基于 CDP 的浏览器自动化 CLI，提供 a11y 快照与 `@eN` 元素引用，用于页面复现与前端验证。

## 入门
- 安装 `npm i -g agent-browser && agent-browser install`；执行任何命令前先 `agent-browser skills get core` 载入真实用法，仅在需要全部参考时用 `agent-browser skills get core --full`。
- 专用技能按需加载：electron、slack、dogfood、derive-client、webmcp-gen、modern-web-guidance、vercel-sandbox、protected-vercel-deployments、agentcore；用 `agent-browser skills list` 查看全部。

## 截图与验证
- 默认 `agent-browser screenshot [path]` 只截视口；前端验证证据须用 `agent-browser screenshot --full <path>` 截整页。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "agent_browser",
  "source_extraction_id": "caf71e933cf14baeab2038eb2f9d4e67",
  "version": 1,
  "memory_type": "entities"
}
-->