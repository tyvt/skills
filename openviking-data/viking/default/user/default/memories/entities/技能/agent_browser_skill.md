# Agent Browser
Agent-browser 是面向 AI agents 的快速浏览器自动化 CLI，通过 CDP 驱动 Chrome/Chromium，提供 accessibility-tree snapshots 和紧凑的 @eN element refs。

## 安装与技能发现
- 使用 `npm i -g agent-browser && agent-browser install` 安装；技能基础目录是 `C:\Users\Administrator\.`，相对路径 `dsh\skills\agent-browser` 需相对于该基础目录解析。
- 提供的 `agent-browser` skill 文件是 discovery stub，不是 usage guide；只按需加载引用资源，CLI 提供与已安装版本匹配的 skill 内容，stub 只指向 `skills get core`。
- 运行任何命令前用 `agent-browser skills get core` 加载实际 workflow；core 指南末尾有参考表，`agent-browser skills get core --full` 大数倍，仅在需要每条参考时使用。
- 专用 skill 按需加载：`electron` 用于 VS Code、Slack、Discord、Figma 等 Electron 桌面应用，`slack` 用于 Slack workspace automation，`dogfood` 用于 exploratory testing/QA/bug hunts，`derive-client` 用于录制 HAR 并派生独立 API client，`webmcp-gen` 用于构建和验证 WebMCP tools，`modern-web-guidance` 用于应用 Modern Web Guidance 并验证页面。
- 部署与云浏览器 skill 包括 `vercel-sandbox`、`protected-vercel-deployments`、`agentcore`；用 `agent-browser skills list` 查看所安装版本全部内容，详细 flags、edge cases 和 specialized workflows 在 references 和其他 skills 中，按 `Load more when you need it` 加载。

## 会话与核心流程
- 首次命令前用 `agent-browser session id --scope worktree --prefix task` 获取稳定任务会话名，并在每条命令传 `--session <name>`；默认 unnamed session 是跨 agents 共享并跨对话持久的浏览器，避免占用他人页面。
- daemon 未运行时每条命令启动新实例，页面状态、焦点和 refs 不跨调用保留；多步流程使用一个持久 daemon 实例以保留登录和导航状态；daemon socket 目录是 `C:\Users\Administrator\.agent-browser`。
- 核心循环：`agent-browser open <url>` → `agent-browser snapshot -i` → `agent-browser click @eN` → 页面变化后重新 snapshot；refs 对同文档更新有效且只属于 snapshot 时活动 tab，tab labels 不会自动生成且在同一 session 内必须唯一；snapshot 默认完整树，`-i` interactive（preferred）、`-u` link hrefs、`-c` compact、`-s "<selector>"` CSS-scoped、`--delta` changes only、`--json` machine-readable。
- 优先用 snapshots；仅用户要求或 DOM 无法表示（如 canvas）时截图；`agent-browser screenshot [path]` 默认仅捕获 viewport，前端验证证据（bug、UI 修复、部署检查）始终用 `agent-browser screenshot --full` 捕获整页；黑色 WebGPU 截图用 `--webgpu` 重启、等首帧后截图。
- 多个 session 通过 `--cdp <port>` 共享同一 Chrome 时加 `--pin-tab`；观察到的 session 包括 `zt-login` 和 `zt-nav2`；`agent-browser` 在本工作区用于 H5 E2E checks、screenshots、network mocking、local UI validation、login、navigation、snapshots 和 artifact validation。

## 常用命令与等待
- 常用工具包括 `agent_browser_open`、`agent_browser_snapshot`、`agent_browser_click`、`agent_browser_fill`、`agent_browser_eval`、`agent_browser_screenshot`、`agent_browser_tab_new`、`agent_browser_tab_list`、`agent_browser_close`；安装 CLI 本轮暴露 33 tools，`browser_navigate` 不是有效工具。
- `agent_browser_read` 将 URL 作为 agent-readable text 抓取并优先 text/markdown；`agent-browser read`/`read <url>` 用于文档和文本页面，带 URL 的 read 通过 HTTP 抓取而不启动 Chrome；`get` 支持 text、attr、url、title、value、html、count，`get_text`、`get_url`、`get_title` 检查活动页。
- `agent_browser_wait_for_selector`、`agent_browser_wait_for_text`、`agent_browser_wait_for_load` 支持显式等待；waits 默认 25 秒超时，`--timeout` 或 `AGENT_BROWSER_DEFAULT_TIMEOUT` 改默认值；不要将 `wait --load networkidle` 作为通用 SPA 等待，因为 SSE、WebSockets、polling 会让网络持续忙碌，只用于已知会安静的页面。
- `agent-browser --init-script <path> open <url>` 在首次导航前注册可复用脚本；init-script identifiers 是 session-wide，`removeinitscript` 会从所有打开 tab 移除脚本并阻止未来 tab 重放；全局 flags（如 `--init-script`、`--enable`）放在外层 batch call，命令特定 options 和 literal command arguments 放在每项。
- 命令通过 `tool=<name>` 和 `arguments=<object>` 调用；`agent_browser_open` 接受 `headed`、`url`、`webgpu`、`webmcp`，不接受 `viewportWidth`/`viewportHeight`；`agent_browser_click` 接受 `human`、`newTab`、`selector`，本轮 `ref` 不是顶层参数；共享参数包括 `session`、`namespace`、`restore`、`allowedDomains`、`capture`、`relaunch`、`extraArgs`、`timeoutMs`。

## 网络、参考与故障处理
- `agent-browser network route <url>` 拦截请求，`--abort` 阻止请求，`--body '{}'` mock 响应；跨源 API 使用 `--allow-origin <origin>`；`agent-browser network requests` 列出跟踪请求，`--filter api` 过滤 API 流量；`open` 不带 URL 可干净启动，让拦截规则和 cookies 在首次真实导航前生效。
- `network` MCP tool profile 覆盖 network routes、request inspection、HAR、headers、credentials 和 offline；`references/commands.md` 覆盖 commands/flags、global options、环境变量、command JSON keys、MCP server profiles、eve integration、network mocking/HAR、accessibility audits、React 和 Web Vitals、dashboard、WebMCP commands、doctor。
- `references/proxy-support.md` 覆盖 proxies 和 CA certificates；`references/webgpu.md` 覆盖 Linux 和 Windows WebGPU guidance。
- 遇到 `Unknown command`、`Failed to connect`、stale daemon、upgrade 后 version mismatch 或 missing Chrome 等意外失败，先运行 `agent-browser doctor`；`doctor --fix` 会执行破坏性修复。
- `page_wedged` 表示页面停止响应；若 agent-browser 启动浏览器且 tab 两次超时，会替换为空白 tab，需重新导航并 snapshot；在 `--cdp`、`--auto-connect` 或策略限制 `tab_new`/`tab_close` 时，wedged tab 会保留，需手动关闭或切换；`Target closed: CDP session ... detached` 表示命令执行期间 tab 关闭（如 `window.close()`），运行 `agent-browser tab` 切换剩余 tab 并 snapshot。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "agent_browser_skill",
  "source_extraction_id": "f901a14a5c5f4b4c91d11db6b599c32d",
  "version": 3,
  "memory_type": "entities"
}
-->