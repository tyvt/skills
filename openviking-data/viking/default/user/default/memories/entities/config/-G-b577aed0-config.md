---
decision_id: -G-b577aed0-config
source_repo: 苏住房G
commit_sha: b577aed0b58c0da38b87ec15805ffb8ce58c8285
created: 2026-10-26
dedup_key: config:45685bc4216f9cd1
memory_type: config
---

# chore: 更新依赖管理脚本，添加 bun 支持并修改 .gitignore



- 修改 package.json 中的 dev 和 install-dependencies 脚本，支持 bun 和 npm。
- 新增 scripts/install.mjs 和 scripts/pm.mjs，提供 bun 优先的依赖安装和开发服务器启动功能。
- 更新 .gitignore，添加 bun.lock 和 bun.lockb 文件的忽略规则。
- 修改 .env 文件，调整 VITE_APP_PROXY_ADDRESS 的注释和内容。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->