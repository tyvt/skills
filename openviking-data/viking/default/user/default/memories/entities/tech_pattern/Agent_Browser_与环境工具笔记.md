# Agent Browser CLI 操作笔记
agent-browser 是 CDP 驱动 Chrome/Chromium 的浏览器自动化 CLI；本卡记录本地工作区中的会话、快照、命令、网络与排障经验。

## 会话与进程
- 首次命令前用 `agent-browser session id --scope worktree --prefix task` 获取稳定会话名，每条命令传 `--session <name>`；默认 unnamed session 跨 agents 共享且跨对话持久，避免占用他人页面，观察过 `zt-login`、`zt-nav2`。
- 本工作区用于 H5 E2E checks、screenshots、network mocking、local UI validation、login、navigation、snapshots、artifact validation；socket 目录 `C:\Users\Administrator\.agent-browser`。
- daemon 未运行时每条命令启动新实例，页面状态、焦点、refs 不跨调用；多步流程需持久 daemon 保留登录和导航状态。
- CLI 因 CDP keepalive 可能在输出后挂起；阶段内将命令批量合并到写日志的后台作业，阶段末清理；输出后浏览器仍连接时不要中途杀 CLI bridge，否则破坏 bridge。
- 用 `</dev/null` 让命令自行终止；若 kill job 连带关闭浏览器，下次会重启，需让浏览器后台复用（无 “launched browser” 即复用成功）。

## 快照与页面操作
- 核心循环：`open <url>` → `snapshot -i` → `click @eN` → 页面变化后重新 snapshot；refs 只对同文档更新有效且只属活动 tab；tab labels 不自动生成且同 session 内唯一。
- snapshot 默认完整树，`-i` interactive（首选）、`-u` link hrefs、`-c` compact、`-s "<selector>"` CSS-scoped、`--delta` changes only、`--json` machine-readable。
- 优先 snapshots；元素存在/加载完成用 `wait --text` 或 `wait @eN` 后重 snapshot；用户要求或 DOM 无法表示（canvas）才截图；前端验证证据用 `screenshot --full`，默认 screenshot 仅 viewport。
- 登录按钮被遮挡可用 eval `button.click()`，或聚焦字段后 `agent-browser press Enter`；按键用 `press <key>`，contenteditable 用 `keyboard type/inserttext <text>`。
- uni-app H5 忽略纯 hash query 更改，用例间用 `about:blank` 重置；driver.js 新手引导覆盖层 `div#driver-highlighted-element-stage` 会阻止点击，交互前关闭。

## 命令与网络
- 常用工具：`agent_browser_open/snapshot/click/fill/eval/screenshot/tab_new/tab_list/close`；安装 CLI 暴露 33 tools，`browser_navigate` 不是有效工具。
- `agent_browser_read` 把 URL 抓为代理可读文本并优先 text/markdown；`read <url>` 用于文档/文本页且不启动 Chrome；`get` 支持 text、attr、url、title、value、html、count，`get_text/get_url/get_title` 检查活动页。
- `wait_for_selector/wait_for_text/wait_for_load` 显式等待；waits 默认 25 秒，`--timeout` 或 `AGENT_BROWSER_DEFAULT_TIMEOUT` 调整；不要把 `wait --load networkidle` 当通用 SPA 等待，仅用于会安静的页面。
- `--init-script <path> open <url>` 在首次导航前注册可复用脚本；identifiers session-wide，`removeinitscript` 从所有 tab 移除并阻止未来重放；全局 flags 放外层 batch call，命令选项与 literal arguments 放每项，命令用 `tool=<name>`、`arguments=<object>`。
- `agent_browser_open` 接受 `headed/url/webgpu/webmcp`，不接受 `viewportWidth/viewportHeight`；`click` 接受 `human/newTab/selector`，本轮 `ref` 不是顶层参数；共享参数有 `session/namespace/restore/allowedDomains/capture/relaunch/extraArgs/timeoutMs`。

## 网络、视口与排障
- `network route <url>` 拦截请求，`--abort` 阻止，`--body '{}'` mock；跨源 API 用 `--allow-origin <origin>`；`network requests` 列请求、`--filter api` 过滤；`open` 不带 URL 让拦截规则和 cookies 在首次导航前生效；network MCP profile 覆盖 routes、request inspection、HAR、headers、credentials、offline。
- 视口用 `set viewport <w> <h>` 调整（旧笔记写过 `viewport <w> <h>`，以 CLI 版本为准）；即使 `--full`，内部滚动容器也需更大 viewport；黑色 WebGPU 截图用 `--webgpu` 重启、等首帧后截图；`agent-browser --args` 必须逗号分隔字符串而非数组；CLI 支持 `network requests` 和 `network console`。
- `references/commands.md` 覆盖 commands/flags、global options、环境变量、command JSON keys、MCP profiles、eve integration、network mocking/HAR、accessibility audits、React/Web Vitals、dashboard、WebMCP、doctor；`references/proxy-support.md` 覆盖 proxies/CA certificates；`references/webgpu.md` 覆盖 Linux/Windows WebGPU guidance。
- 遇 `Unknown command`、`Failed to connect`、stale daemon、upgrade 后 version mismatch、missing Chrome 先 `agent-browser doctor`；`doctor --fix` 有破坏性修复。
- `page_wedged` 表示页面停止响应，启动浏览器且 tab 两次超时会换空白 tab，需重新导航并 snapshot；在 `--cdp`、`--auto-connect` 或策略限制 `tab_new/tab_close` 时保留 wedged tab；`Target closed: CDP session ... detached` 表示执行中 tab 关闭，运行 `agent-browser tab` 切换剩余 tab 并 snapshot。

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "browser_tool_notes",
  "source_extraction_id": "ba6c2ea76aa64fda8b0f716d51366f2d",
  "version": 5,
  "memory_type": "entities"
}
-->