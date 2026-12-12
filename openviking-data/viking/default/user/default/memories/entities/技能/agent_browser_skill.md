# Agent Browser Skill
Agent-browser 是面向 AI agents 的快速浏览器自动化 CLI，通过 CDP 驱动 Chrome/Chromium，提供 accessibility-tree 快照和紧凑 `@eN` 引用；本卡记录其技能发现与指南入口。

## 安装与发现
- 安装命令是 `npm i -g agent-browser && agent-browser install`；技能基础目录是 `C:\Users\Administrator\.`，相对路径 `dsh\skills\agent-browser` 按该目录解析。
- 技能文件是 discovery stub 而不是 usage guide；运行任何 agent-browser 命令前先执行 `agent-browser skills get core`。
- CLI 提供与安装版本匹配的内容；stub 只指向 `skills get core`，不能靠修改 stub 适配新版本。
- core 指南覆盖 snapshot-and-ref 工作流、导航、点击/填写/输入/选择、文本与数据提取、截图、标签页、表单与登录、等待、并行会话和排障。
- core 末尾有参考表；详细 flags/edge cases/workflows 在 references 和其他 skill，按 `Load more when you need it` 加载，必要时才用 `agent-browser skills get core --full`（体积大数倍）。
- 用 `agent-browser skills list` 查看当前安装版本可用 skills。

## 专用技能
- `electron` 用于 VS Code、Slack、Discord、Figma 等 Electron 桌面应用；`slack` 用于 Slack workspace；`dogfood` 用于探索性测试、QA 和 bug hunts。
- `derive-client` 从 HAR 派生独立 API client；`webmcp-gen` 构建并验证 WebMCP tools；`modern-web-guidance` 应用 Modern Web Guidance 后验证页面。
- 部署/云浏览器技能包括 `vercel-sandbox`、`protected-vercel-deployments`、`agentcore`。

## 截图与证据约束
- 默认 `agent-browser screenshot [path]` 只截 viewport；前端验证证据（bugs、UI fixes、deploy checks）应捕获整页。
- 用户要求或 DOM 无法表示的场景才截图；元素存在性和页面加载应优先用 snapshot 与 wait 检查。
- skill 文档提示前端验证证据应使用 `agent-browser screenshot --full`。


<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "agent_browser_skill",
  "source_extraction_id": "6da9d2dbbfb445eba19e449acb23228e",
  "version": 7,
  "memory_type": "entities"
}
-->