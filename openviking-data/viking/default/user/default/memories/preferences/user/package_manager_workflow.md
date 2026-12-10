
- 团队项目和门户 monorepo 优先用 `npm install` 作为唯一的依赖安装方式；不要求也不强制 `bun install`。
- 保持安装方式单一，以避免 `bun.lock`/`package-lock` 混用、团队工作流漂移和 `node_modules` 布局漂移；检查时门户根目录同时存在 `package-lock.json` 和 `bun.lock`。
- 本地开发服务器运行时，装有 Bun 的成员可用 `bun run dev`；没有 Bun 的成员继续使用 npm/pm 脚本或 Node 回退方案。
- `bun run` 直接读取已由 npm 安装的 `node_modules` 目录和 `.bin` shim，因此不需要 `bun install`；若依赖缺失、找不到 vite，就运行一次 `npm install`。
- 没有 `node_modules` 的全新克隆可用 `npm install` 或 `bun install`；若用 `bun install` 会生成 `bun.lock`，应将其 gitignore。
- `bun.lock` 的忽略规则已在 Product 2.0、Park Property 2.0、Su Housing G 和 Suzhou Monitoring V3 中检查；`BUN_RUNTIME=1` 这类路径（如 `bun --bun run dev`）只依赖 Bun 运行时，与安装方式无关。
- 用户早先的要求是：有 Bun 的人用 Bun 启动，团队回退到 Node，改动仅限开发服务器；早期记录引用门户文件 `D:/repository/门户/package.json`、`D:/repository/门户/zhi2-web-admin/package.json`、`D:/repository/门户/zhi2-web-admin/README.md`、`D:/repository/门户/scripts/pm.mjs` 和 `D:/repository/门户/zhi2-web-admin/scripts/vite-build.mjs`，校验来源为 `门户/026.md`，会话为 `46380d5c-0a95-41db-8cf9-6ee63ac106ed`。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "package_manager_workflow",
  "source_extraction_id": "b1cf2e9c22244fffa24714be5957cac9",
  "version": 1,
  "memory_type": "preferences"
}
-->