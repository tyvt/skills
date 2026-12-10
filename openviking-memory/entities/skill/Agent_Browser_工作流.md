# Agent Browser 工作流
用于 Zendao 和 uni-app UI 工作的可复用 agent-browser 复现、前端验证和排障工作流。

## 复现门槛
- 对于可在浏览器中复现的 bug，按 Zendao 步骤执行，使用 a11y 快照和 `@eN` refs 锁定页面、组件和接口，并在导航或页面变化后重新抓取快照。
- 将截图和录屏保存在 `$env:TEMP\zentao-<id>\` 下，而不是项目目录；用完后删除，并记录症状、页面、组件、接口和证据路径。
- 先从部署配置中查找地址，再查项目 `.env`；不要硬编码端口或键名，并且当探索门槛阻止读取本地文件时使用 offset/limit 分段读取。
- 在 2026-11-25，登录复现因算术验证码以及 login POST 未触发而受阻；将 "login failed" 记录为非阻塞，并继续使用代码/截图证据。
- 在 2026-11-26，devel 任务无需浏览器复现：通过 `index.php?m=task&f=view&id=<id>` 定位它们，查询 `zt_task` 和 `zt_action` 的评论，并注意 `zt_task` 没有 `steps` 列。

## UI 交互策略
- 在 2026-11-26，一个被 span 覆盖的 `data-testid="login-submit"` 按钮可以通过 JS 点击；侧边栏折叠/展开使用 `.hamburger-svg`。
- Registry 中的 `frontend_url` 可能过期，因此要探测端口；截图 OCR 可能误读被遮挡的标题，因此要精确裁剪；如果几何信息显示没有重叠但仍有遮挡，检查父级固定高度和 overflow。
- 在 2026-12-01 针对 bug7153，`/code` 验证码和 login API 可访问；可以将 token 注入 localStorage `user`，但完整复现缺少 A/B 区域的真实 complexId。
- 对于忽略 `fill`/`type` 的自定义输入框，聚焦该 ref 并使用 `keyboard inserttext` 或 `keyboard type`；uni-app 验证码输入框需要 `type`，验证码图片可以在去除会导致 base64 "Incorrect padding" 的 JSON 引号后，用 vision 识别。
- 在验证前，检查残留的后台任务，创建 handoff 命名的 session，打开本地站点（例如 port 8101），并先抓取 worktree 快照，以避免触碰任务范围外的脏改动。

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "agent_browser_workflow",
  "source_extraction_id": "4777dec1e87b4400836b48ff1bd01732",
  "version": 13,
  "memory_type": "entities"
}
-->