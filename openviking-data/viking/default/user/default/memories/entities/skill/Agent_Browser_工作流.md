# Agent Browser 工作流
用于 Zendao 和 uni-app UI 工作的可复用 agent-browser 复现、前端验证和排障工作流。

## 复现门槛
- 可在浏览器复现的 bug 按 Zendao 步骤执行，用 a11y 快照和 `@eN` refs 锁定页面、组件、接口，并在导航或页面变化后重新抓快照。
- 截图和录屏保存在 `$env:TEMP\zentao-<id>\` 而非项目目录；用后删除，并记录症状、页面、组件、接口和证据路径。
- 先从部署配置查地址，再查项目 `.env`；不要硬编码端口或键名；探索门槛阻止读取本地文件时用 offset/limit 分段读取。
- 2026-11-25 登录复现因算术验证码和 login POST 未触发受阻；把 “login failed” 记为非阻塞，继续用代码/截图证据。
- 2026-11-26 devel 任务无需浏览器复现：通过 `index.php?m=task&f=view&id=<id>` 定位，查询 `zt_task` 和 `zt_action` 评论，且 `zt_task` 没有 `steps` 列。

## 交互与输入
- 2026-11-26 被 span 覆盖的 `data-testid="login-submit"` 按钮可 JS 点击；侧边栏折叠/展开用 `.hamburger-svg`。
- Registry 的 `frontend_url` 可能过期，需探测端口；截图 OCR 可能误读被遮挡标题，需精确裁剪；几何无重叠但仍遮挡时检查父级固定高度和 overflow。
- 2026-12-01 bug7153 的 `/code` 验证码和 login API 可访问；可将 token 注入 localStorage `user`，但完整复现缺少 A/B 区域真实 complexId。
- 对忽略 `fill`/`type` 的自定义输入框，聚焦 ref 后 `keyboard inserttext/type`；uni-app 验证码框需 `type`，图片 base64 去掉导致 “Incorrect padding” 的 JSON 引号后再 vision 识别。
- 验证前检查残留后台任务，创建 handoff 命名 session，打开本地站点（如 port 8101），先抓 worktree 快照，避免触碰任务范围外脏改动。

## 验证证据与排障
- 瞬时 toast 可能不会被 snapshot 捕获；验证 toast 要在点击后立即截图或用 evaluate/DOM 检查，并可看 console。
- Windows PowerShell 中 `grep` 不可用，源码/产物检索用 `Select-String`；`agent-browser click` 的 `@eN` selector 应放 selector 位置（selector 放最前），避免跟在 `--session <name>` 后被解析成 `Missing arguments for: click`。
- 直接路径进入 hash 路由 uni-app 页面可能回退首页，应使用 `#/pages/...` 并在导航后用快照确认实际 URL 和页面标题。

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "agent_browser_workflow",
  "source_extraction_id": "ba6c2ea76aa64fda8b0f716d51366f2d",
  "version": 15,
  "memory_type": "entities"
}
-->